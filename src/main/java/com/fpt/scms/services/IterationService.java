package com.fpt.scms.services;

import com.fpt.scms.model.dto.IterationResponseDTO;
import org.springframework.data.domain.Page;

public interface IterationService {

    Page<IterationResponseDTO> getAllIterations(int page, int size, String keyword);

    IterationResponseDTO createIteration(IterationResponseDTO iterationDTO);

    IterationResponseDTO updateIteration(IterationResponseDTO iterationDTO);

}
