package com.fpt.scms.services;

import com.fpt.scms.model.dto.CommentRequestDTO;
import com.fpt.scms.model.dto.FunctionCommentDTO;

public interface FunctionCommentService {
    FunctionCommentDTO findByBacklogAndIteration(Long backlogId, Long iterationId);
    CommentRequestDTO addOrEditComment(CommentRequestDTO commentRequestDTO);
}
