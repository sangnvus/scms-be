package com.fpt.scms.repository;

import com.fpt.scms.model.dto.SettingDTO;
import com.fpt.scms.model.entity.Setting;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SettingRepository extends JpaRepository<Setting, Integer> {
    Setting findSettingByTypeIdAndSettingTitle(Long typeId, com.fpt.scms.model.Enum.Setting settingTitle);
    List<Setting> findByTypeId(Long typeId);
}
