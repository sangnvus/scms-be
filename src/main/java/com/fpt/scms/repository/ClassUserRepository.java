package com.fpt.scms.repository;

import com.fpt.scms.model.dto.ClassUserDTO;
import com.fpt.scms.model.entity.ClassUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ClassUserRepository extends JpaRepository<ClassUser, Long> {
    @Query("SELECT COUNT(cu) FROM ClassUser cu WHERE cu.classId.classId = :classId")
    int countByClassId(@Param("classId") Long classId);
    @Query("SELECT new com.fpt.scms.model.dto.ClassUserDTO(cu.classUserId, cu.classId.classId, cu.teamId.teamId, cu.userId.userId, cu.teamLead, cu.userNotes, cu.ongoingEval1, cu.ongoingEval2, cu.ongoingEval3,cu.ongoingEval4,cu.ongoingEval5,cu.ongoingEval6, cu.totalOngoingEval, cu.finalPresEval, cu.finalGrade, cu.status, u.rollNumber, u.fullName, t.teamName, c.classCode,cu.finalPresentationResit) " +
            "FROM ClassUser cu " +
            "JOIN cu.userId u " +
            "LEFT JOIN cu.teamId t " +
            "LEFT JOIN cu.classId c " +
            "WHERE cu.classId.classId = :classId")
    List<ClassUserDTO> getAllByClassId(@Param("classId") Long classId);

    @Query("SELECT new com.fpt.scms.model.dto.ClassUserDTO(cu.classUserId, cu.classId.classId, cu.teamId.teamId, cu.userId.userId, cu.teamLead, cu.userNotes, cu.ongoingEval1, cu.ongoingEval2, cu.ongoingEval3,cu.ongoingEval4,cu.ongoingEval5,cu.ongoingEval6, cu.totalOngoingEval, cu.finalPresEval, cu.finalGrade, cu.status, u.rollNumber, u.fullName, t.teamName, c.classCode,cu.finalPresentationResit) " +
            "FROM ClassUser cu " +
            "JOIN cu.userId u " +
            "LEFT JOIN cu.teamId t " +
            "LEFT JOIN cu.classId c " +
            "WHERE ?1 IS NULL OR c.semester.semesterId = ?1 AND ?2 IS NULL OR cu.classId.classId = ?2 AND ?3 IS NULL OR cu.teamId.teamId = ?3")
    List<ClassUserDTO> getAllBySemesterIdClassIdTeamId(@Param("semesterId")Long semesterId, @Param("classId") Long classId, @Param("teamId") Long teamId);

    @Query("SELECT cu FROM ClassUser cu WHERE cu.userId = :userId AND cu.classId = :classId")
    ClassUser findByClassIdAndUserId(Long classId,Long userId);
    @Query("SELECT new com.fpt.scms.model.dto.ClassUserDTO(cu.classUserId, cu.classId.classId, cu.teamId.teamId, cu.userId.userId, cu.teamLead, cu.userNotes, cu.ongoingEval1, cu.ongoingEval2, cu.ongoingEval3,cu.ongoingEval4,cu.ongoingEval5,cu.ongoingEval6, cu.totalOngoingEval, cu.finalPresEval, cu.finalGrade, cu.status, u.rollNumber, u.fullName, t.teamName, c.classCode,cu.finalPresentationResit) " +
            "FROM ClassUser cu " +
            "JOIN cu.userId u " +
            "LEFT JOIN cu.teamId t " +
            "LEFT JOIN cu.classId c " +
            "WHERE cu.userId.userId = :studentId")
    List<ClassUserDTO> findClassByStudentId(@Param("studentId") Long studentId);

    void deleteAllByClassUserIdIn(List<Long> ids);
}
