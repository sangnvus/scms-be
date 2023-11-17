package com.fpt.scms.services.Impl;

import com.fpt.scms.model.dto.CheckListResponseDTO;
import com.fpt.scms.model.entity.CheckList;
import com.fpt.scms.repository.CheckListRepository;
import com.fpt.scms.services.CheckListService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CheckListServiceImpl implements CheckListService {
    @Autowired
    private CheckListRepository checkListRepository;

    private final ModelMapper modelMapper = new ModelMapper();

    @Override
    public List<CheckListResponseDTO> getAllCheckLists() {
        List<CheckList> checkLists = checkListRepository.findAll();

        return checkLists.stream()
                .map(checkList -> modelMapper.map(checkList, CheckListResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public CheckListResponseDTO createCheckList(CheckListResponseDTO checkListResponseDTO) {
        CheckList checkList = modelMapper.map(checkListResponseDTO,CheckList.class);
        CheckList saveCheckList = checkListRepository.save(checkList);

        return modelMapper.map(saveCheckList, CheckListResponseDTO.class);
    }

    @Override
    public CheckListResponseDTO updateCheckList(CheckListResponseDTO checkListResponseDTO) {
        Optional<CheckList> optionalCheckList = checkListRepository.findById(checkListResponseDTO.getId());
        if(optionalCheckList.isPresent()){
            CheckList checkList = optionalCheckList.get();
            modelMapper.map(checkListResponseDTO,checkList);
            CheckList updateCheckList = checkListRepository.save(checkList);
            return modelMapper.map(updateCheckList, CheckListResponseDTO.class);
        }

    throw new IllegalArgumentException(" Checklist not found with ID: " + checkListResponseDTO.getId());

    }

    @Override
    public CheckListResponseDTO deleteCheckList(CheckListResponseDTO checkListResponseDTO) {
            CheckList checkList = modelMapper.map(checkListResponseDTO, CheckList.class);
             checkListRepository.deleteById(checkList.getId());


        return modelMapper.map(checkList, CheckListResponseDTO.class);
    }


}
