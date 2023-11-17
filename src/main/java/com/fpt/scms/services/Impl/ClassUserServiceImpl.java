package com.fpt.scms.services.Impl;

import com.fpt.scms.model.dto.ClassResponseDTO;
import com.fpt.scms.model.dto.ClassUserDTO;
import com.fpt.scms.model.entity.ClassUser;
import com.fpt.scms.repository.ClassUserRepository;
import com.fpt.scms.services.ClassUserService;
import com.fpt.scms.services.TeamService;
import com.fpt.scms.services.UserService;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class ClassUserServiceImpl implements ClassUserService {
    private static final Logger log = LoggerFactory.getLogger(ClassUserServiceImpl.class);
    @Autowired
    private ClassUserRepository classUserRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private TeamService teamService;
    ModelMapper modelMapper = new ModelMapper();

    @Override
    public int getCountTotalUser( Long id) {
        return classUserRepository.countByClassId(id);
    }

    @Override
    public List<ClassUserDTO> getAllClassUser( Long id) {
        List<ClassUserDTO> classUsers = classUserRepository.getAllByClassId(id);
        return classUsers.stream()
                .map(classUser -> modelMapper.map(classUser, ClassUserDTO.class))
                .collect(Collectors.toList());
    }

    public ClassUserDTO create(ClassUserDTO classUserDTO) {
        ClassUser classUser = modelMapper.map(classUserDTO, ClassUser.class);
        classUser = classUserRepository.save(classUser);
        return modelMapper.map(classUser, ClassUserDTO.class);
    }


    @Override
    public void importFromExcel(MultipartFile file, Long classId) throws Exception {
        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);
            Row firstRow = sheet.getRow(0);
            String formatFile = firstRow.getCell(0).getStringCellValue() +" "+ firstRow.getCell(1).getStringCellValue()+ " "+firstRow.getCell(2).getStringCellValue()+" "+firstRow.getCell(3).getStringCellValue();
            log.error(formatFile);
            if (!"No Student_roll_number Student_name Team".equals(formatFile)) {

                throw new RuntimeException("Your file uploaded has the wrong format");
            }
            System.out.println(formatFile);


            int firstDataRowIndex = 1;
            for (int i = firstDataRowIndex; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row.getCell(1).getStringCellValue() == "") {
                    break;
                }
                Cell cellStudent_roll_number = row.getCell(1);
                Cell cellStudent_Name = row.getCell(2);
                Cell cellTeam = row.getCell(3);
                ClassUserDTO classUserDTO = getClassUserDTO(cellStudent_roll_number,cellStudent_Name, cellTeam,classId);

                try {
                    create(classUserDTO);
                }catch (RuntimeException e) {

                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to import data from Excel file: " + e.getMessage());
        }
    }

    private ClassUserDTO getClassUserDTO(Cell cellStudent_roll_number, Cell cellStudent_Name, Cell cellTeam, Long classId) {
        String rollNumber = cellStudent_roll_number.getStringCellValue();
        String studentName = cellStudent_Name.getStringCellValue();
        Double teamName = cellTeam.getNumericCellValue();




        Long teamId = teamService.createTeamForImport(String.valueOf(teamName), classId);

        Long userId = userService.getUserIdByRollNumber(rollNumber);
        ClassUserDTO classUserDTO = new ClassUserDTO();
        classUserDTO.setUserId(userId);
        classUserDTO.setRollNumber(rollNumber);
        classUserDTO.setStudentName(studentName);
        classUserDTO.setTeamId(teamId);
        classUserDTO.setClassId(classId);
        log.error(rollNumber +" "+ studentName +" " + teamName );
        return classUserDTO;
    }

    @Override
    public List<ClassUserDTO> getClassForStudent(Long id) {
        return  classUserRepository.findClassByStudentId(id)
        .stream()
                .map(classUserDTO -> modelMapper.map(classUserDTO, ClassUserDTO.class))
                .collect(Collectors.toList());

    }

    @Override
    public ClassUserDTO updateClassUserDTO(ClassUserDTO classUserDTO) {
        Optional<ClassUser> optionalClassUser = classUserRepository.findById(classUserDTO.getClassUserId());
       if(optionalClassUser.isPresent()){
           ClassUser classUser = optionalClassUser.get();
           modelMapper.map(classUserDTO,classUser);
           ClassUser updateClassUser = classUserRepository.save(classUser);
           return modelMapper.map(updateClassUser, ClassUserDTO.class);
       }

        throw new IllegalArgumentException("Class user not found with ID: " + classUserDTO.getClassUserId());    }

    @Override
    public ClassUserDTO deleteClassUserDTO(ClassUserDTO classUserDTO) {
        ClassUser classUser = modelMapper.map(classUserDTO, ClassUser.class);
        classUserRepository.deleteById(classUser.getClassUserId());
   return modelMapper.map(classUser,ClassUserDTO.class);
    }

    @Override
    @Transactional
    public void deleteSelectedClassUsers(List<Long> classUserIds) {
        if (classUserIds != null && !classUserIds.isEmpty()) {
            classUserRepository.deleteAllByClassUserIdIn(classUserIds);
        }
    }


}
