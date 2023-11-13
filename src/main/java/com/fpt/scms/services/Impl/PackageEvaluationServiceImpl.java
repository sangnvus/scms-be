package com.fpt.scms.services.Impl;

import com.fpt.scms.model.Enum.Setting;
import com.fpt.scms.model.dto.ClassUserDTO;
import com.fpt.scms.model.dto.EvaluationCriteriaDTO;
import com.fpt.scms.model.dto.OngoingDataDTO;
import com.fpt.scms.model.dto.PackageEvaluationDTO;
import com.fpt.scms.model.entity.ClassUser;
import com.fpt.scms.model.entity.EvaluationCriteria;
import com.fpt.scms.model.entity.PackageEvaluation;
import com.fpt.scms.repository.ClassUserRepository;
import com.fpt.scms.repository.PackageEvaluationRepository;
import com.fpt.scms.services.ClassUserService;
import com.fpt.scms.services.PackageEvaluationService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PackageEvaluationServiceImpl implements PackageEvaluationService {
    @Autowired
    private PackageEvaluationRepository packageEvaluationRepository;
    @Autowired
    private ClassUserRepository classUserRepository;
    @Autowired
    private EvaluationCriteriaServiceImpl evaluationCriteriaService;
    @Autowired
    private IterationServiceImpl iterationService;
    @Autowired
    private ClassUserService classUserService;
    ModelMapper modelMapper = new ModelMapper();

    @Override
    public List<PackageEvaluation> getAllEvaluationCriteria(Long semesterId) {
        return null;
    }

    @Override
    public void updatePackageEvaluationOG(OngoingDataDTO ongoingDataDTO) {
        EvaluationCriteria evaluationCriteria = evaluationCriteriaService
                .getEvaluationCriteriaCalculate(ongoingDataDTO.getSemesterId(),
                        ongoingDataDTO.getClassType(),
                        ongoingDataDTO.getIterationName());
        PackageEvaluation existingPackageEvaluation = packageEvaluationRepository
                .findByClassUserIdAndCriteriaId(ongoingDataDTO.getClassUserId(), evaluationCriteria.getCriteriaId());
        com.fpt.scms.model.Enum.Setting classType = Setting.valueOf(ongoingDataDTO.getClassType());

        int totalIter = iterationService.getAllIterationActive(ongoingDataDTO.getSemesterId(),classType).size();

        ClassUser classUser = classUserService.getClassUserById(ongoingDataDTO.getClassUserId());
        if (existingPackageEvaluation != null) {
            existingPackageEvaluation.setSrsGrade(ongoingDataDTO.getSrsGrade());
            existingPackageEvaluation.setSdsGrade(ongoingDataDTO.getSdsGrade());
            existingPackageEvaluation.setLocGrade(ongoingDataDTO.getLocGrade());
            packageEvaluationRepository.saveAndFlush(existingPackageEvaluation);
            if (ongoingDataDTO.getIterationName().equals("Iteration 1")) {
                double ogGrade = (evaluationCriteria.getFinalSRSWeight() * existingPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * existingPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * existingPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval1(ogGrade);
                classUserRepository.saveAndFlush(classUser);
                getupdateOgGrade(ogGrade);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 2")) {
                double ogGrade = (evaluationCriteria.getFinalSRSWeight() * existingPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * existingPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * existingPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval2(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 3")) {
                double ogGrade = (evaluationCriteria.getFinalSRSWeight() * existingPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * existingPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * existingPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval3(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 4")) {
                double ogGrade = (evaluationCriteria.getFinalSRSWeight() * existingPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * existingPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * existingPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval4(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 5")) {
                double ogGrade = (evaluationCriteria.getFinalSRSWeight() * existingPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * existingPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * existingPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval5(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 6")) {
                double ogGrade = (evaluationCriteria.getFinalSRSWeight() * existingPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * existingPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * existingPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval6(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }

        } else {
            PackageEvaluation newPackageEvaluation = new PackageEvaluation();
            newPackageEvaluation.setClassUserId(classUser);
            newPackageEvaluation.setEvaluationCriteria(evaluationCriteria);
            newPackageEvaluation.setSrsGrade(ongoingDataDTO.getSrsGrade());
            newPackageEvaluation.setSdsGrade(ongoingDataDTO.getSdsGrade());
            newPackageEvaluation.setLocGrade(ongoingDataDTO.getLocGrade());
            packageEvaluationRepository.save(newPackageEvaluation);
            if (ongoingDataDTO.getIterationName().equals("Iteration 1")) {
                double ogGrade = (evaluationCriteria.getFinalSRSWeight() * newPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * newPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * newPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval1(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 2")) {
                double ogGrade = (evaluationCriteria.getFinalSRSWeight() * newPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * newPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * newPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval2(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 3")) {
                double ogGrade = (evaluationCriteria.getFinalSRSWeight() * newPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * newPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * newPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval3(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 4")) {
                double ogGrade = (evaluationCriteria.getFinalSRSWeight() * newPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * newPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * newPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval4(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 5")) {
                double ogGrade = (evaluationCriteria.getFinalSRSWeight() * newPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * newPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * newPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval5(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 6")) {
                double ogGrade = (evaluationCriteria.getFinalSRSWeight() * newPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * newPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * newPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval6(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
        }
    }

    @Override
    public double getupdateOgGrade(double ogGrade) {
        return ogGrade;
    }


    @Override
    public List<PackageEvaluation> getPackageEvaluationByClassUserId(Long classUserId) {
        return packageEvaluationRepository.getPackageEvaluationByClassUserId(classUserId);
    }
}
