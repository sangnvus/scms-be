package com.fpt.scms.model.dto;

import com.fpt.scms.model.entity.CheckList;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CheckListItemsDTO {
    private Long id;
    private String name;
    private String description;
    private CheckList checkList;

}
