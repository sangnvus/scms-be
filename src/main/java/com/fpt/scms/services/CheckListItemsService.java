package com.fpt.scms.services;

import com.fpt.scms.model.dto.CheckListItemsDTO;

import java.util.List;

public interface CheckListItemsService {
    public List<CheckListItemsDTO> getAllCheckListItems();
    public List<CheckListItemsDTO> getCheckListItemsByCheckListId(Long id);
    public CheckListItemsDTO createCheckListItems(CheckListItemsDTO checkListItemsDTO);
    public CheckListItemsDTO updateCheckListItems(CheckListItemsDTO checkListItemsDTO);
    public CheckListItemsDTO deleteCheckListItems(CheckListItemsDTO checkListItemsDTO);

}
