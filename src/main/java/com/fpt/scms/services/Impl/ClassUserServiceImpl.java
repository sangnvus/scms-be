package com.fpt.scms.services.Impl;

import com.fpt.scms.model.dto.ClassUserDTO;
import com.fpt.scms.model.entity.ClassUser;
import com.fpt.scms.repository.ClassUserRepository;
import com.fpt.scms.services.ClassUserService;
import com.fpt.scms.services.UserService;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class ClassUserServiceImpl implements ClassUserService {
    @Autowired
    private ClassUserRepository classUserRepository;

    @Autowired
    private UserService userService;
    ModelMapper modelMapper = new ModelMapper();

    @Override
    public int getCountTotalUser( Long id) {
        return classUserRepository.countByClassId(id);
    }

    @Override
    public List<ClassUserDTO> getAllClassUser( Long id) {
        List<ClassUser> classUsers = classUserRepository.getAllByClassId(id);
        return classUsers.stream()
                .map(classUser -> modelMapper.map(classUser, ClassUserDTO.class))
                .collect(Collectors.toList());
    }

    // Create a new ClassUser
    public ClassUserDTO create(ClassUserDTO classUserDTO) {
        ClassUser classUser = modelMapper.map(classUserDTO, ClassUser.class);
        classUser = classUserRepository.save(classUser);
        return modelMapper.map(classUser, ClassUserDTO.class);
    }


    @Override
    public void importFromExcel(MultipartFile file, Long classId) throws Exception {
        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);
            int firstDataRowIndex = 1;
            for (int i = firstDataRowIndex; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) {
                    continue;
                }
                Cell cellStudent_roll_number = row.getCell(1);
                Cell cellStudent_Name = row.getCell(2);
                Cell cellTeam = row.getCell(3);
                ClassUserDTO classUserDTO = getClassUserDTO(cellStudent_roll_number,cellStudent_Name, cellTeam,classId);
                create(classUserDTO);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to import data from Excel file: " + e.getMessage());
        }
    }

    private ClassUserDTO getClassUserDTO(Cell cellStudent_roll_number, Cell cellStudent_Name, Cell cellTeam, Long classId) {
        String rollNumber = cellStudent_roll_number.getStringCellValue();
        String studentName = cellStudent_Name.getStringCellValue();
        Double team = cellTeam.getNumericCellValue(); // Use Double for numeric data
        Long userId = userService.getUserIdByRollNumber(rollNumber);
        ClassUserDTO classUserDTO = new ClassUserDTO();
        classUserDTO.setUserId(userId);
        classUserDTO.setRollNumber(rollNumber);
        classUserDTO.setStudentName(studentName);
        classUserDTO.setTeamId(team.longValue()); // Convert to long if needed
        classUserDTO.setClassId(classId);
        return classUserDTO;
    }


}
