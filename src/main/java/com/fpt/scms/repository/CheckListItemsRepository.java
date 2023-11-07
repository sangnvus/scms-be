package com.fpt.scms.repository;

import com.fpt.scms.model.entity.CheckListItems;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CheckListItemsRepository extends JpaRepository<CheckListItems,Long> {
}
