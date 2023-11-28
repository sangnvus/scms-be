package com.fpt.scms.services.Impl;

import com.fpt.scms.model.dto.ClassUserDTO;
import com.fpt.scms.model.entity.ClassUser;
import com.fpt.scms.model.entity.Team;
import com.fpt.scms.model.entity.User;
import com.fpt.scms.repository.ClassUserRepository;
import com.fpt.scms.repository.TeamRepository;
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

    @Autowired
    private TeamRepository teamRepository;

    ModelMapper modelMapper = new ModelMapper();

    @Override
    public int getCountTotalUser( Long classId) {
        return classUserRepository.countByClassId(classId);
    }

//    @Override
//    public List<ClassUserDTO> getAllClassUser( Long classId) {
//        List<ClassUserDTO> classUsers = classUserRepository.getAllByClassId(classId);
//        return classUsers.stream()
//                .map(classUser -> modelMapper.map(classUser, ClassUserDTO.class))
//                .collect(Collectors.toList());
//    }

    @Override
    public List<ClassUserDTO> getAllClassUserForStudent( Long classId, Long studentId) {
        Team team = teamRepository.findByStudentId(studentId, classId);
        List<ClassUserDTO> classUsers = classUserRepository.getAllByClassIdAndTeam(classId, team.getTeamId());
        return classUsers.stream()
                .map(classUser -> modelMapper.map(classUser, ClassUserDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ClassUserDTO> getAllClassUserFilter(Long semesterId, Long classId, Long teamId) {
        List<ClassUserDTO> classUsers = classUserRepository.getAllBySemesterIdClassIdTeamId(semesterId,classId,teamId);
        return classUsers.stream()
                .map(classUser -> modelMapper.map(classUser, ClassUserDTO.class))
                .collect(Collectors.toList());
    }
    @Override
    public ClassUserDTO create(ClassUserDTO classUserDTO) {
        ClassUser classUser = modelMapper.map(classUserDTO, ClassUser.class);
        classUserRepository.save(classUser);
        return classUserDTO;
    }

    @Override
    public void importFromExcel(MultipartFile file, Long classId) throws Exception {
        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);
            Row fifthRow = sheet.getRow(4);
            String formatFile = fifthRow.getCell(0).getStringCellValue() + " " + fifthRow.getCell(1).getStringCellValue() + " "
                    + fifthRow.getCell(2).getStringCellValue() + " " + fifthRow.getCell(3).getStringCellValue() +" " + fifthRow.getCell(4).getStringCellValue();
            log.error(formatFile);
            if (!"No Student_roll_number Student_name Email Team".equals(formatFile)) {
                throw new RuntimeException("Your file uploaded has the wrong format");
            }
            int firstDataRowIndex = 5;
            for (int i = firstDataRowIndex; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row.getCell(1) == null || row.getCell(1).getStringCellValue().trim().isEmpty()) {
                    break;
                }
                Cell cellStudent_roll_number = row.getCell(1);
                Cell cellStudent_Name = row.getCell(2);
                Cell cellEmail = row.getCell(3);
                Cell cellTeam = row.getCell(4);
                ClassUser existingClassUser = classUserRepository.findClassUserExist(classId, String.valueOf(cellEmail));
                if (existingClassUser == null) {
                    ClassUserDTO classUserDTO = getClassUserDTO(cellStudent_roll_number, cellStudent_Name, cellEmail, cellTeam, classId);
                    try {
                        create(classUserDTO);
                    } catch (RuntimeException ignored) {
                    }
                } else {
                    log.error("ClassUser already exists: " + existingClassUser.getUserId().getFullName());
                }
//                ClassUserDTO classUserDTO = getClassUserDTO(cellStudent_roll_number,cellStudent_Name,cellEmail, cellTeam,classId);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to import data from Excel file: " + e.getMessage());
        }
    }
    private ClassUserDTO getClassUserDTO(Cell cellStudent_roll_number, Cell cellStudent_Name, Cell cellEmail, Cell cellTeam, Long classId) {
        String rollNumber = getStringValue(cellStudent_roll_number);
        String studentName = getStringValue(cellStudent_Name);
        String email = getStringValue(cellEmail);
        String teamName = getStringValue(cellTeam);
        Team team = teamService.createTeamForImport(teamName, classId);
        User user = userService.createUserForImport(rollNumber, studentName, email);
        ClassUserDTO classUserDTO = new ClassUserDTO();
        classUserDTO.setUserId(user.getUserId());
        classUserDTO.setRollNumber(rollNumber);
        classUserDTO.setStudentName(studentName);
        classUserDTO.setTeamId(team.getTeamId());
        classUserDTO.setClassId(classId);
        classUserDTO.setStatus("ACTIVE");

        log.error(rollNumber + " " + studentName + " " + teamName);
        return classUserDTO;
    }
    private String getStringValue(Cell cell) {
        if (cell == null) {
            return "";
        }
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                return String.valueOf((int) cell.getNumericCellValue());
            default:
                return "";
        }
    }

    @Override
    public List<ClassUserDTO> getClassForStudent(Long id) {
        return  classUserRepository.findClassByStudentId(id)
                .stream()
                .map(classUserDTO -> modelMapper.map(classUserDTO, ClassUserDTO.class))
                .collect(Collectors.toList());

    }
    @Override
    public ClassUser getClassUserById(Long classUserId) {
        return classUserRepository.findById(classUserId).orElse(null);
    }

    @Override
    @Transactional
    public void deleteSelectedClassUsers(List<Long> classUserIds) {
        if (classUserIds != null && !classUserIds.isEmpty()) {
            classUserRepository.deleteAllByClassUserIdIn(classUserIds);
        }
    }

    @Override
    public int updateFinalPresEvalByTeamId(float finalPresEval, Long teamId) {
        return classUserRepository.updateFinalPresEvalByTeamId(finalPresEval, teamId);
    }

    @Override
    public int updateFinalPresentationResitByTeamId(float finalPresentationResit, Long teamId) {
        return classUserRepository.updateFinalPresentationResitByTeamId(finalPresentationResit, teamId);
    }
}
