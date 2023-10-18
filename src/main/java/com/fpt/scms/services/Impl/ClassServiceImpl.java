package com.fpt.scms.services.Impl;

import com.fpt.scms.model.dto.ClassResponseDTO;
import com.fpt.scms.model.entity.Class;
import com.fpt.scms.model.dto.ClassRequestDTO;
import com.fpt.scms.repository.ClassRepository;
import com.fpt.scms.repository.SemesterRepository;
import com.fpt.scms.repository.UserRepository;
import com.fpt.scms.services.ClassService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClassServiceImpl implements ClassService {
    @Autowired
    private ClassRepository classRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private SemesterRepository semesterRepository;

    ModelMapper modelMapper = new ModelMapper();
    @Override
    public List<ClassResponseDTO> getAllClasses() {
        return classRepository.findAll()
                .stream()
                .map(classEntity -> modelMapper.map(classEntity, ClassResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public ClassResponseDTO createClass(ClassRequestDTO request, Long userId) {
        Class savedClass = new Class();
        savedClass.setClassCode(request.getClassCode());
        var trainer = userRepository.findById(request.getTrainerId()).orElse(null);
        if (trainer == null) {
            throw new RuntimeException("trainer not found");
        }
        savedClass.setTrainer(trainer);
        if (request.getReviewer1Id() != null) {
            var reviewer1 = userRepository.findById(request.getReviewer1Id()).orElse(null);
            if (reviewer1 == null) {
                throw new RuntimeException("trainer not found");
            }
            savedClass.setReviewer1(reviewer1);
        }


        if (request.getReviewer2Id() != null) {
            var reviewer2 = userRepository.findById(request.getReviewer2Id()).orElse(null);
            if (reviewer2 == null) {
                throw new RuntimeException("trainer not found");
            }
            savedClass.setReviewer2(reviewer2);
        }


        if (request.getSemesterId() != null) {
            var semester = semesterRepository.findById(request.getSemesterId()).orElse(null);
            if (semester == null) {
                throw new RuntimeException("trainer not found");
            }
            savedClass.setSemester(semester);
        }
        var currentUser = userRepository.findById(userId).orElse(null);
        if (currentUser == null) {
            throw new RuntimeException("trainer not found");
        }
        savedClass.setCreatedBy(currentUser);
        savedClass.setUpdatedBy(currentUser);
        savedClass.setIsBlock5(true);
        classRepository.save(savedClass);
        return modelMapper.map(savedClass, ClassResponseDTO.class);
    }

    @Override
    public ClassResponseDTO updateClass(ClassRequestDTO request, Long userId) {
        if (request.getClassId() == null) {
            throw new RuntimeException("Class id must not be null");
        }
        Class savedClass = classRepository.findById(request.getClassId()).orElseThrow(() -> new RuntimeException("Class not found"));
        savedClass.setClassCode(request.getClassCode());
        var trainer = userRepository.findById(request.getTrainerId()).orElse(null);
        if (trainer == null) {
            throw new RuntimeException("trainer not found");
        }
        savedClass.setTrainer(trainer);
        if (request.getReviewer1Id() != null) {
            var reviewer1 = userRepository.findById(request.getReviewer1Id()).orElse(null);
            if (reviewer1 == null) {
                throw new RuntimeException("trainer not found");
            }
            savedClass.setReviewer1(reviewer1);
        }

        if (request.getReviewer2Id() != null) {
            var reviewer2 = userRepository.findById(request.getReviewer2Id()).orElse(null);
            if (reviewer2 == null) {
                throw new RuntimeException("trainer not found");
            }
            savedClass.setReviewer2(reviewer2);
        }


        if (request.getSemesterId() != null) {
            var semester = semesterRepository.findById(request.getSemesterId()).orElse(null);
            if (semester == null) {
                throw new RuntimeException("trainer not found");
            }
            savedClass.setSemester(semester);
        }
        var currentUser = userRepository.findById(userId).orElse(null);
        if (currentUser == null) {
            throw new RuntimeException("trainer not found");
        }

        savedClass.setUpdatedBy(currentUser);
        savedClass.setIsBlock5(true);
        classRepository.save(savedClass);
        Class updatedClass = classRepository.save(savedClass);
        return modelMapper.map(updatedClass, ClassResponseDTO.class);
    }

    @Override
    public List<ClassResponseDTO> getAllClassesByTrainer(Long id) {
        return classRepository.findAllByTrainerId( id)
                .stream()
                .map(classEntity -> modelMapper.map(classEntity, ClassResponseDTO.class))
                .collect(Collectors.toList());
    }
}
