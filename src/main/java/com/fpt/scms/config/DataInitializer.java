package com.fpt.scms.config;

import com.fpt.scms.common.Constants;
import com.fpt.scms.model.Enum.Status;
import com.fpt.scms.model.entity.Role;
import com.fpt.scms.model.entity.User;
import com.fpt.scms.repository.RoleRepository;
import com.fpt.scms.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class DataInitializer implements CommandLineRunner {
    private RoleRepository roleRepository;
    private UserRepository userRepository;
    public DataInitializer(RoleRepository roleRepository, UserRepository userRepository) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        List<Role> roles = roleRepository.findAll();
        if (roles.isEmpty()) {
            Role adminRole = new Role();
            adminRole.setRoleName(Constants.ROLE.ADMIN);
            adminRole.setStatus(Status.ACTIVE.name());
            roleRepository.save(adminRole);

            Role userRole = new Role();
            userRole.setRoleName(Constants.ROLE.USER);
            userRole.setStatus(Status.ACTIVE.name());
            roleRepository.save(userRole);

            Role pmRole = new Role();
            pmRole.setRoleName(Constants.ROLE.PM);
            pmRole.setStatus(Status.ACTIVE.name());
            roleRepository.save(pmRole);
            Role leaderRole = new Role();
            leaderRole.setRoleName(Constants.ROLE.LEADER);
            leaderRole.setStatus(Status.ACTIVE.name());
            roleRepository.save(leaderRole);
            Role staffRole = new Role();
            staffRole.setRoleName(Constants.ROLE.STAFF);
            staffRole.setStatus(Status.ACTIVE.name());
            roleRepository.save(staffRole);
            Role trainerRole = new Role();
            trainerRole.setRoleName(Constants.ROLE.TRAINER);
            trainerRole.setStatus(Status.ACTIVE.name());
            roleRepository.save(trainerRole);
            Role studentRole = new Role();
            studentRole.setRoleName(Constants.ROLE.STUDENT);
            studentRole.setStatus(Status.ACTIVE.name());
            roleRepository.save(studentRole);
            Role reviewerRole = new Role();
            reviewerRole.setRoleName(Constants.ROLE.REVIEWER);
            reviewerRole.setStatus(Status.ACTIVE.name());
            roleRepository.save(reviewerRole);
            Role academicStaffRole = new Role();
            academicStaffRole.setRoleName(Constants.ROLE.ACADEMIC_STAFF);
            academicStaffRole.setStatus(Status.ACTIVE.name());
            roleRepository.save(academicStaffRole);
            Role depLeaderRole = new Role();
            depLeaderRole.setRoleName(Constants.ROLE.DEP_LEADER);
            depLeaderRole.setStatus(Status.ACTIVE.name());
            roleRepository.save(depLeaderRole);
        }
        List<User> users = userRepository.findAll();
        if (users.isEmpty()) {
            User adminUser = new User();
//            adminUser.setFullName("Admin User");
//            adminUser.setEmail("sangnv@fpt.edu.vn");
//            adminUser.setStatus(Status.ACTIVE);
//            adminUser.setRollNumber("ADMIN001");
//            adminUser.setFullName("admin");
//            //adminUser.setPassword("Admin@123"); // In a real application, ensure this password is hashed
//            Optional<Role> adminRole = roleRepository.findRoleByRoleName(Constants.ROLE.ADMIN);
//            if (!adminRole.isPresent()) {
//                throw new RuntimeException("Admin role not found. Data initialization failed.");
//            }
//            adminUser.getRoles().add(adminRole.get());
//            userRepository.save(adminUser);
        }
    }
}
