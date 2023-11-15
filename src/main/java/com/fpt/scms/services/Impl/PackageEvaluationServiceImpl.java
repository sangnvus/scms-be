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
import java.util.Objects;
import java.util.Optional;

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
        ClassUser classUser = classUserService.getClassUserById(ongoingDataDTO.getClassUserId());
        if (existingPackageEvaluation != null) {
            existingPackageEvaluation.setSrsGrade(ongoingDataDTO.getSrsGrade());
            existingPackageEvaluation.setSdsGrade(ongoingDataDTO.getSdsGrade());
            existingPackageEvaluation.setLocGrade(ongoingDataDTO.getLocGrade());
            packageEvaluationRepository.saveAndFlush(existingPackageEvaluation);
            if (ongoingDataDTO.getIterationName().equals("Iteration 1")) {
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * existingPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * existingPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * existingPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval1(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 2")) {
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * existingPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * existingPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * existingPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval2(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 3")) {
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * existingPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * existingPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * existingPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval3(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 4")) {
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * existingPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * existingPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * existingPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval4(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 5")) {
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * existingPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * existingPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * existingPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval5(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 6")) {
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * existingPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * existingPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * existingPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval6(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            double og1 = (classUser.getOngoingEval1() != null ? classUser.getOngoingEval1() : 0.0);
            double og2 = (classUser.getOngoingEval2() != null ? classUser.getOngoingEval2() : 0.0);
            double og3 = (classUser.getOngoingEval3() != null ? classUser.getOngoingEval3() : 0.0);
            double og4 = (classUser.getOngoingEval4() != null ? classUser.getOngoingEval4() : 0.0);
            double og5 = (classUser.getOngoingEval5() != null ? classUser.getOngoingEval5() : 0.0);
            double og6 = (classUser.getOngoingEval6() != null ? classUser.getOngoingEval6() : 0.0);
            double weightOg1 = Optional.ofNullable(evaluationCriteriaService.getEvaluationCriteriaCalculate(ongoingDataDTO.getSemesterId(), ongoingDataDTO.getClassType(), "Iteration 1"))
                    .map(EvaluationCriteria::getEvaluationWeight)
                    .orElse(0.0);
            double weightOg2 = Optional.ofNullable(evaluationCriteriaService.getEvaluationCriteriaCalculate(ongoingDataDTO.getSemesterId(), ongoingDataDTO.getClassType(), "Iteration 2"))
                    .map(EvaluationCriteria::getEvaluationWeight)
                    .orElse(0.0);
            double weightOg3 = Optional.ofNullable(evaluationCriteriaService.getEvaluationCriteriaCalculate(ongoingDataDTO.getSemesterId(), ongoingDataDTO.getClassType(), "Iteration 3"))
                    .map(EvaluationCriteria::getEvaluationWeight)
                    .orElse(0.0);
            double weightOg4 = Optional.ofNullable(evaluationCriteriaService.getEvaluationCriteriaCalculate(ongoingDataDTO.getSemesterId(), ongoingDataDTO.getClassType(), "Iteration 4"))
                    .map(EvaluationCriteria::getEvaluationWeight)
                    .orElse(0.0);
            double weightOg5 = Optional.ofNullable(evaluationCriteriaService.getEvaluationCriteriaCalculate(ongoingDataDTO.getSemesterId(), ongoingDataDTO.getClassType(), "Iteration 5"))
                    .map(EvaluationCriteria::getEvaluationWeight)
                    .orElse(0.0);
            double weightOg6 = Optional.ofNullable(evaluationCriteriaService.getEvaluationCriteriaCalculate(ongoingDataDTO.getSemesterId(), ongoingDataDTO.getClassType(), "Iteration 6"))
                    .map(EvaluationCriteria::getEvaluationWeight)
                    .orElse(0.0);
            double totalOg = og1 * weightOg1 + og2 * weightOg2 + og3 * weightOg3 + og4 * weightOg4 + og5 * weightOg5 + og6 * weightOg6;
            classUser.setTotalOngoingEval(totalOg/100);
            if(totalOg<5.0) {classUser.setUserNotes("No");}else {classUser.setUserNotes("Yes");}
            classUserRepository.saveAndFlush(classUser);
        }

        else {
            PackageEvaluation newPackageEvaluation = new PackageEvaluation();
            newPackageEvaluation.setClassUserId(classUser);
            newPackageEvaluation.setEvaluationCriteria(evaluationCriteria);
            newPackageEvaluation.setSrsGrade(ongoingDataDTO.getSrsGrade());
            newPackageEvaluation.setSdsGrade(ongoingDataDTO.getSdsGrade());
            newPackageEvaluation.setLocGrade(ongoingDataDTO.getLocGrade());
            packageEvaluationRepository.save(newPackageEvaluation);
            if (ongoingDataDTO.getIterationName().equals("Iteration 1")) {
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * newPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * newPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * newPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval1(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 2")) {
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * newPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * newPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * newPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval2(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 3")) {
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * newPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * newPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * newPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval3(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 4")) {
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * newPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * newPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * newPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval4(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 5")) {
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * newPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * newPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * newPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval5(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 6")) {
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * newPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * newPackageEvaluation.getSdsGrade()
                        + evaluationCriteria.getOngoingCodingWeight() * newPackageEvaluation.getLocGrade()) / 100;
                classUser.setOngoingEval6(ogGrade);
                classUserRepository.saveAndFlush(classUser);
            }
            double og1 = (classUser.getOngoingEval1() != null ? classUser.getOngoingEval1() : 0.0);
            double og2 = (classUser.getOngoingEval2() != null ? classUser.getOngoingEval2() : 0.0);
            double og3 = (classUser.getOngoingEval3() != null ? classUser.getOngoingEval3() : 0.0);
            double og4 = (classUser.getOngoingEval4() != null ? classUser.getOngoingEval4() : 0.0);
            double og5 = (classUser.getOngoingEval5() != null ? classUser.getOngoingEval5() : 0.0);
            double og6 = (classUser.getOngoingEval6() != null ? classUser.getOngoingEval6() : 0.0);
            double weightOg1 = Objects.requireNonNullElse(
                    evaluationCriteriaService.getEvaluationCriteriaCalculate(ongoingDataDTO.getSemesterId(), ongoingDataDTO.getClassType(), "Iteration 1").getEvaluationWeight(),
                    0.0
            );
            double weightOg2 = Objects.requireNonNullElse(
                    evaluationCriteriaService.getEvaluationCriteriaCalculate(ongoingDataDTO.getSemesterId(), ongoingDataDTO.getClassType(), "Iteration 2").getEvaluationWeight(),
                    0.0
            );
            double weightOg3 = Objects.requireNonNullElse(
                    evaluationCriteriaService.getEvaluationCriteriaCalculate(ongoingDataDTO.getSemesterId(), ongoingDataDTO.getClassType(), "Iteration 3").getEvaluationWeight(),
                    0.0
            );
            double weightOg4 = Objects.requireNonNullElse(
                    evaluationCriteriaService.getEvaluationCriteriaCalculate(ongoingDataDTO.getSemesterId(), ongoingDataDTO.getClassType(), "Iteration 4").getEvaluationWeight(),
                    0.0
            );
            double weightOg5 = Objects.requireNonNullElse(
                    evaluationCriteriaService.getEvaluationCriteriaCalculate(ongoingDataDTO.getSemesterId(), ongoingDataDTO.getClassType(), "Iteration 5").getEvaluationWeight(),
                    0.0
            );
            double weightOg6 = Objects.requireNonNullElse(
                    evaluationCriteriaService.getEvaluationCriteriaCalculate(ongoingDataDTO.getSemesterId(), ongoingDataDTO.getClassType(), "Iteration 6").getEvaluationWeight(),
                    0.0
            );

            double totalOg = og1 * weightOg1 + og2 * weightOg2 + og3 * weightOg3 + og4 * weightOg4 + og5 * weightOg5 + og6 * weightOg6;
            classUser.setTotalOngoingEval(totalOg/100);
            if(totalOg<5.0) {classUser.setUserNotes("No");}else {classUser.setUserNotes("Yes");}
            classUserRepository.saveAndFlush(classUser);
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
