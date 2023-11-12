package com.fpt.scms.repository;

import com.fpt.scms.model.dto.CheckListItemsDTO;
import com.fpt.scms.model.entity.CheckListItems;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CheckListItemsRepository extends JpaRepository<CheckListItems,Long> {
    List<CheckListItems> getCheckListItemsByCheckList_Id(Long id);
}
