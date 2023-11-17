package com.fpt.scms.repository;

import com.fpt.scms.model.Enum.Status;
import com.fpt.scms.model.dto.UserResponseDTO;
import com.fpt.scms.model.entity.User;
//import com.nimbusds.openid.connect.sdk.assurance.evidences.attachment.Attachment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.Optional;
@Repository
public interface UserRepository  extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    @Query("SELECT u FROM User u WHERE u.fullName LIKE %?1% OR u.email LIKE %?1% OR u.rollNumber LIKE %?1% ")
    Page<User> searchByNameOrEmail(String keyword, Pageable pageable);
//    @Modifying
//    @Transactional
//    @Query("UPDATE User u SET u.status = ?2 WHERE u.userId = ?1")
//    void updateUserStatus(UserResponseDTO userResponseDTO,  Status status);
@Query("SELECT u FROM User u WHERE u.rollNumber LIKE :rollNumber")
Optional<User> findByRollNumber(String rollNumber);

    @Query("SELECT u from User u where u.email = :email")
    User findUserByEmail(String email);
}