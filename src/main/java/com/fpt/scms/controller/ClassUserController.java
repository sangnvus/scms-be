package com.fpt.scms.controller;

import com.fpt.scms.services.ClassUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/classUser/")
public class ClassUserController {
    @Autowired
    ClassUserService classUserService;

    @RequestMapping(value = "teacher/totalUser/", method = RequestMethod.GET, produces = "application/json")
    public List<Integer> getTotalUserBuClass(@RequestParam Long classId) {
        return Collections.singletonList(classUserService.getCountTotalUser(classId));
    }
}
