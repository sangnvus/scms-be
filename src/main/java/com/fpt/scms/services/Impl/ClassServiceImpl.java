package com.fpt.scms.services.Impl;

import com.fpt.scms.model.Enum.IsBlock5;
import com.fpt.scms.model.Enum.Status;
import com.fpt.scms.model.dto.ClassResponseDTO;
import com.fpt.scms.model.entity.Class;
import com.fpt.scms.model.dto.ClassRequestDTO;
import com.fpt.scms.model.entity.User;
import com.fpt.scms.repository.ClassRepository;
import com.fpt.scms.repository.SemesterRepository;
import com.fpt.scms.repository.UserRepository;
import com.fpt.scms.security.UserPrincipal;
import com.fpt.scms.services.ClassService;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClassServiceImpl implements ClassService {
    private final ClassRepository classRepository;
    private final UserRepository userRepository;
    private final SemesterRepository semesterRepository;

    ModelMapper modelMapper = new ModelMapper();

    public ClassServiceImpl(ClassRepository classRepository, UserRepository userRepository, SemesterRepository semesterRepository) {
        this.classRepository = classRepository;
        this.userRepository = userRepository;
        this.semesterRepository = semesterRepository;
    }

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
        try {
            var trainer = userRepository.findById(request.getTrainerId()).orElse(null);
            if (trainer == null) {
                throw new RuntimeException("trainer not found");
            }
            savedClass.setTrainer(trainer);
        }catch (Exception e){
            System.out.println(e);
        }

        if (request.getReviewer1Id() != null) {
            var reviewer1 = userRepository.findById(request.getReviewer1Id()).orElse(null);
            if (reviewer1 == null) {
                throw new RuntimeException("reviewer1 not found");
            }
            savedClass.setReviewer1(reviewer1);
        }


        if (request.getReviewer2Id() != null) {
            var reviewer2 = userRepository.findById(request.getReviewer2Id()).orElse(null);
            if (reviewer2 == null) {
                throw new RuntimeException("reviewer2 not found");
            }
            savedClass.setReviewer2(reviewer2);
        }


        if (request.getSemesterId() != null) {
            var semester = semesterRepository.findById(request.getSemesterId()).orElse(null);
            if (semester == null) {
                throw new RuntimeException("semester not found");
            }
            savedClass.setSemester(semester);
        }
        var currentUser = userRepository.findById(userId).orElse(null);
        if (currentUser == null) {
            throw new RuntimeException("Current User not found");
        }
        savedClass.setStatus("ACTIVE");
        savedClass.setCreatedBy(currentUser);
        savedClass.setUpdatedBy(currentUser);
        savedClass.setIsBlock5(IsBlock5.NO);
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

        if (request.getStatus() != null)
            savedClass.setStatus(request.getStatus());

        savedClass.setUpdatedBy(currentUser);
        savedClass.setIsBlock5(IsBlock5.NO);
        classRepository.save(savedClass);
        Class updatedClass = classRepository.save(savedClass);
        return modelMapper.map(updatedClass, ClassResponseDTO.class);
    }
    @Override
    public List<ClassResponseDTO> getAllClassesByTrainer(Long id, Long semesterId) {
        if(semesterId == 0L) {
            return classRepository.findAllByTrainerId(id)
                    .stream()
                    .map(classEntity -> modelMapper.map(classEntity, ClassResponseDTO.class))
                    .collect(Collectors.toList());
        }
        else {
            return classRepository.findAllByTrainerAndSemester(id, semesterId)
                    .stream()
                    .map(classEntity -> modelMapper.map(classEntity, ClassResponseDTO.class))
                    .collect(Collectors.toList());
        }
    }


    @Override
    public List<ClassResponseDTO> getAllClassesBySemester(Long semesterId, String status) {
        UserPrincipal currentUserPrincipal = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User currentUser = userRepository.findById(currentUserPrincipal.getId())
                .orElseThrow(() -> new RuntimeException("Current User not found"));
        return classRepository.findBySemester_SemesterIdAndStatusAndTrainer(semesterId, "ACTIVE",currentUser)
                .stream()
                .map(classEntity -> modelMapper.map(classEntity, ClassResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ClassResponseDTO> getAllClassesByReviewer(Long id, Long semesterId) {
        if(semesterId == 0L) {
            return classRepository.findAllByReviewerId(id)
                    .stream()
                    .map(classEntity -> modelMapper.map(classEntity, ClassResponseDTO.class))
                    .collect(Collectors.toList());
        }
        else {
            return classRepository.findAllByReviewerAndSemester(id, semesterId)
                    .stream()
                    .map(classEntity -> modelMapper.map(classEntity, ClassResponseDTO.class))
                    .collect(Collectors.toList());
        }
    }


    @Override
    public ClassResponseDTO getDetailClass(Long id) {
        var cl = classRepository.findById(id).orElseThrow(() ->
                new UsernameNotFoundException("Class not found with id : " + id));
        return modelMapper.map(cl,ClassResponseDTO.class) ;
    }

}
