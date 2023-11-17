package com.fpt.scms.services.Impl;

import com.fpt.scms.model.Enum.Setting;
import com.fpt.scms.model.dto.*;
import com.fpt.scms.model.entity.ClassUser;
import com.fpt.scms.model.entity.EvaluationCriteria;
import com.fpt.scms.model.entity.PackageEvaluation;
import com.fpt.scms.repository.ClassUserRepository;
import com.fpt.scms.repository.PackageEvaluationRepository;
import com.fpt.scms.services.ClassUserService;
import com.fpt.scms.services.PackageEvaluationService;
import com.fpt.scms.services.ProjectBacklogService;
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
    @Autowired
    private ProjectBacklogService projectBacklogService;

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
        ClassUser classUserLoc = classUserRepository.findByClassUserId(ongoingDataDTO.getClassUserId());
        TotalLocProjectBacklogDTO totalLocProjectBacklogDTO = projectBacklogService.getTotalLocIter(classUserLoc.getTeamId().getTeamId(),classUserLoc.getUserId().getUserId());
        if (existingPackageEvaluation != null) {
            if (ongoingDataDTO.getIterationName().equals("Iteration 1")) {
                double locGrade = totalLocProjectBacklogDTO.getSumLocIter1()/evaluationCriteria.getMaxLoc() *10;
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * existingPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * existingPackageEvaluation.getSdsGrade())/ 100
                        + evaluationCriteria.getOngoingCodingWeight()/100 * locGrade;
                classUser.setOngoingEval1(ogGrade);
                classUserRepository.save(classUser);
                existingPackageEvaluation.setSrsGrade(ongoingDataDTO.getSrsGrade());
                existingPackageEvaluation.setSdsGrade(ongoingDataDTO.getSdsGrade());
                existingPackageEvaluation.setLocGrade(locGrade);
                existingPackageEvaluation.setLoc(Double.valueOf(totalLocProjectBacklogDTO.getSumLocIter1()));
                packageEvaluationRepository.save(existingPackageEvaluation);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 2")) {
                double locGrade = totalLocProjectBacklogDTO.getSumLocIter2()/evaluationCriteria.getMaxLoc() *10;
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * existingPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * existingPackageEvaluation.getSdsGrade())/ 100
                        + evaluationCriteria.getOngoingCodingWeight()/100 * locGrade;
                classUser.setOngoingEval2(ogGrade);
                classUserRepository.save(classUser);
                existingPackageEvaluation.setSrsGrade(ongoingDataDTO.getSrsGrade());
                existingPackageEvaluation.setSdsGrade(ongoingDataDTO.getSdsGrade());
                existingPackageEvaluation.setLocGrade(locGrade);
                existingPackageEvaluation.setLoc(Double.valueOf(totalLocProjectBacklogDTO.getSumLocIter2()));
                packageEvaluationRepository.save(existingPackageEvaluation);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 3")) {
                double locGrade = totalLocProjectBacklogDTO.getSumLocIter3()/evaluationCriteria.getMaxLoc()*10;
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * existingPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * existingPackageEvaluation.getSdsGrade())/ 100
                        + evaluationCriteria.getOngoingCodingWeight()/100 * locGrade;
                classUser.setOngoingEval3(ogGrade);
                classUserRepository.save(classUser);
                existingPackageEvaluation.setSrsGrade(ongoingDataDTO.getSrsGrade());
                existingPackageEvaluation.setSdsGrade(ongoingDataDTO.getSdsGrade());
                existingPackageEvaluation.setLocGrade(locGrade);
                existingPackageEvaluation.setLoc(Double.valueOf(totalLocProjectBacklogDTO.getSumLocIter3()));
                packageEvaluationRepository.save(existingPackageEvaluation);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 4")) {
                double locGrade = totalLocProjectBacklogDTO.getSumLocIter4()/evaluationCriteria.getMaxLoc()*10;
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * existingPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * existingPackageEvaluation.getSdsGrade())/ 100
                        + evaluationCriteria.getOngoingCodingWeight()/100 * locGrade;
                classUser.setOngoingEval4(ogGrade);
                classUserRepository.save(classUser);
                existingPackageEvaluation.setSrsGrade(ongoingDataDTO.getSrsGrade());
                existingPackageEvaluation.setSdsGrade(ongoingDataDTO.getSdsGrade());
                existingPackageEvaluation.setLocGrade(locGrade);
                existingPackageEvaluation.setLoc(Double.valueOf(totalLocProjectBacklogDTO.getSumLocIter4()));
                packageEvaluationRepository.save(existingPackageEvaluation);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 5")) {
                double locGrade = totalLocProjectBacklogDTO.getSumLocIter5()/evaluationCriteria.getMaxLoc()*10;
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * existingPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * existingPackageEvaluation.getSdsGrade())/ 100
                        + evaluationCriteria.getOngoingCodingWeight()/100 * locGrade;
                classUser.setOngoingEval5(ogGrade);
                classUserRepository.save(classUser);
                existingPackageEvaluation.setSrsGrade(ongoingDataDTO.getSrsGrade());
                existingPackageEvaluation.setSdsGrade(ongoingDataDTO.getSdsGrade());
                existingPackageEvaluation.setLocGrade(locGrade);
                existingPackageEvaluation.setLoc(Double.valueOf(totalLocProjectBacklogDTO.getSumLocIter5()));
                packageEvaluationRepository.save(existingPackageEvaluation);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 6")) {
                double locGrade = totalLocProjectBacklogDTO.getSumLocIter6()/evaluationCriteria.getMaxLoc()*10;
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * existingPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * existingPackageEvaluation.getSdsGrade())/ 100
                        + evaluationCriteria.getOngoingCodingWeight()/100 * locGrade;
                classUser.setOngoingEval6(ogGrade);
                classUserRepository.save(classUser);
                existingPackageEvaluation.setSrsGrade(ongoingDataDTO.getSrsGrade());
                existingPackageEvaluation.setSdsGrade(ongoingDataDTO.getSdsGrade());
                existingPackageEvaluation.setLocGrade(locGrade);
                existingPackageEvaluation.setLoc(Double.valueOf(totalLocProjectBacklogDTO.getSumLocIter6()));
                packageEvaluationRepository.save(existingPackageEvaluation);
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
        }
        else {
            PackageEvaluation newPackageEvaluation = new PackageEvaluation();
            newPackageEvaluation.setClassUserId(classUser);
            newPackageEvaluation.setEvaluationCriteria(evaluationCriteria);
            newPackageEvaluation.setSrsGrade(ongoingDataDTO.getSrsGrade());
            newPackageEvaluation.setSdsGrade(ongoingDataDTO.getSdsGrade());
            packageEvaluationRepository.save(newPackageEvaluation);
            if (ongoingDataDTO.getIterationName().equals("Iteration 1")) {
                double locGrade = totalLocProjectBacklogDTO.getSumLocIter1()/evaluationCriteria.getMaxLoc()*10;
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * newPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * newPackageEvaluation.getSdsGrade())/100
                        + evaluationCriteria.getOngoingCodingWeight()/ 100 * locGrade ;
                classUser.setOngoingEval1(ogGrade);
                classUserRepository.saveAndFlush(classUser);
                newPackageEvaluation.setLocGrade(locGrade);
                newPackageEvaluation.setLoc(Double.valueOf(totalLocProjectBacklogDTO.getSumLocIter1()));
                packageEvaluationRepository.saveAndFlush(newPackageEvaluation);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 2")) {
                double locGrade = totalLocProjectBacklogDTO.getSumLocIter2()/evaluationCriteria.getMaxLoc()*10;
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * newPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * newPackageEvaluation.getSdsGrade())/100
                        + evaluationCriteria.getOngoingCodingWeight()/ 100 * locGrade ;
                classUser.setOngoingEval2(ogGrade);
                classUserRepository.saveAndFlush(classUser);
                newPackageEvaluation.setLocGrade(locGrade);
                newPackageEvaluation.setLoc(Double.valueOf(totalLocProjectBacklogDTO.getSumLocIter2()));
                packageEvaluationRepository.saveAndFlush(newPackageEvaluation);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 3")) {
                double locGrade = totalLocProjectBacklogDTO.getSumLocIter3()/evaluationCriteria.getMaxLoc()*10;
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * newPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * newPackageEvaluation.getSdsGrade())/100
                        + evaluationCriteria.getOngoingCodingWeight()/ 100 * locGrade ;
                classUser.setOngoingEval3(ogGrade);
                classUserRepository.saveAndFlush(classUser);
                newPackageEvaluation.setLocGrade(locGrade);
                newPackageEvaluation.setLoc(Double.valueOf(totalLocProjectBacklogDTO.getSumLocIter3()));
                packageEvaluationRepository.saveAndFlush(newPackageEvaluation);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 4")) {
                double locGrade = totalLocProjectBacklogDTO.getSumLocIter4()/evaluationCriteria.getMaxLoc()*10;
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * newPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * newPackageEvaluation.getSdsGrade())/100
                        + evaluationCriteria.getOngoingCodingWeight()/ 100 * locGrade ;
                classUser.setOngoingEval4(ogGrade);
                classUserRepository.saveAndFlush(classUser);
                newPackageEvaluation.setLocGrade(locGrade);
                newPackageEvaluation.setLoc(Double.valueOf(totalLocProjectBacklogDTO.getSumLocIter4()));
                packageEvaluationRepository.saveAndFlush(newPackageEvaluation);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 5")) {
                double locGrade = totalLocProjectBacklogDTO.getSumLocIter5()/evaluationCriteria.getMaxLoc()*10;
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * newPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * newPackageEvaluation.getSdsGrade())/100
                        + evaluationCriteria.getOngoingCodingWeight()/ 100 * locGrade ;
                classUser.setOngoingEval5(ogGrade);
                classUserRepository.saveAndFlush(classUser);
                newPackageEvaluation.setLocGrade(locGrade);
                newPackageEvaluation.setLoc(Double.valueOf(totalLocProjectBacklogDTO.getSumLocIter5()));
                packageEvaluationRepository.saveAndFlush(newPackageEvaluation);
            }
            if (ongoingDataDTO.getIterationName().equals("Iteration 6")) {
                double locGrade = totalLocProjectBacklogDTO.getSumLocIter6()/evaluationCriteria.getMaxLoc()*10;
                double ogGrade = (evaluationCriteria.getOngoingSRSWeight() * newPackageEvaluation.getSrsGrade()
                        + evaluationCriteria.getOngoingSDSWeight() * newPackageEvaluation.getSdsGrade())/100
                        + evaluationCriteria.getOngoingCodingWeight()/ 100 * locGrade ;
                classUser.setOngoingEval6(ogGrade);
                classUserRepository.saveAndFlush(classUser);
                newPackageEvaluation.setLocGrade(locGrade);
                newPackageEvaluation.setLoc(Double.valueOf(totalLocProjectBacklogDTO.getSumLocIter6()));
                packageEvaluationRepository.saveAndFlush(newPackageEvaluation);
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

        }
        if(classUser.getTotalOngoingEval()<5.0) {classUser.setUserNotes("No");}else {classUser.setUserNotes("Yes");}
        classUserRepository.saveAndFlush(classUser);
    }


    @Override
    public double getupdateOgGrade(double ogGrade) {
        return ogGrade;
    }
    @Override
    public PackageEvaluation getPackageWeightByClassUser(Long semesterId, String classType, String iterationName, Long classUserId){
        EvaluationCriteria evaluationCriteria = evaluationCriteriaService.getEvaluationCriteriaCalculate(semesterId, classType, iterationName);
        return packageEvaluationRepository.findByClassUserIdAndCriteriaId(classUserId, evaluationCriteria.getCriteriaId());
    }

    @Override
    public List<PackageEvaluation> getPackageEvaluationByClassUserId(Long classUserId) {
        return packageEvaluationRepository.getPackageEvaluationByClassUserId(classUserId);
    }
}
