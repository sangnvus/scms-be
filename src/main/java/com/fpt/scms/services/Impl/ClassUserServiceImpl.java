package com.fpt.scms.services.Impl;
import com.fpt.scms.repository.ClassUserRepository;
import com.fpt.scms.services.ClassUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClassUserServiceImpl implements ClassUserService {
    @Autowired
    private ClassUserRepository classUserRepository;
    @Override
    public int getCountTotalUser(Long id) {
        long userCount = classUserRepository.countByClassId(id);
        return (int) userCount;
    }
}