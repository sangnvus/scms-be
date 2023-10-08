package com.fpt.scms.repository;

import com.fpt.scms.model.entity.User;
//import com.nimbusds.openid.connect.sdk.assurance.evidences.attachment.Attachment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserRepository  extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

}