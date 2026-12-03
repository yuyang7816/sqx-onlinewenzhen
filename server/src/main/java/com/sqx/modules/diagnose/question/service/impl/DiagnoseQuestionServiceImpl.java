package com.sqx.modules.diagnose.question.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.exception.SqxException;
import com.sqx.common.utils.Result;
import com.sqx.modules.diagnose.question.domain.bo.DiagnoseQuestionInfoBo;
import com.sqx.modules.diagnose.question.domain.bo.DiagnoseQuestionPageBo;
import com.sqx.modules.diagnose.question.domain.bo.DiagnoseQuestionSaveBo;
import com.sqx.modules.diagnose.question.domain.bo.DiagnoseQuestionUpdateBo;
import com.sqx.modules.diagnose.question.entity.DiagnoseQuestion;
import com.sqx.modules.diagnose.question.service.DiagnoseQuestionService;
import com.sqx.modules.diagnose.question.mapper.DiagnoseQuestionMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Objects;

/**
* @author Administrator
* @description 针对表【diagnose_question(快速问诊问题表)】的数据库操作Service实现
* @createDate 2025-01-07 16:59:27
*/
@Service
public class DiagnoseQuestionServiceImpl extends ServiceImpl<DiagnoseQuestionMapper, DiagnoseQuestion>
    implements DiagnoseQuestionService{

    @Override
    public Result saveInfo(DiagnoseQuestionSaveBo diagnoseQuestionSaveBo) {
        DiagnoseQuestion diagnoseQuestion = new DiagnoseQuestion();
        diagnoseQuestion.setQuestion(diagnoseQuestionSaveBo.getQuestion());
        diagnoseQuestion.setSort(diagnoseQuestionSaveBo.getSort());
        diagnoseQuestion.setCreateTime(LocalDateTime.now());

        this.save(diagnoseQuestion);
        return Result.success();
    }

    @Override
    public Result updateInfo(DiagnoseQuestionUpdateBo diagnoseQuestionUpdateBo) {
        this.update(new DiagnoseQuestion(), new LambdaUpdateWrapper<DiagnoseQuestion>()
                .eq(DiagnoseQuestion::getId, diagnoseQuestionUpdateBo.getId())
                .set(DiagnoseQuestion::getQuestion, diagnoseQuestionUpdateBo.getQuestion())
                .set(DiagnoseQuestion::getSort, diagnoseQuestionUpdateBo.getSort())
                .set(DiagnoseQuestion::getUpdateTime, LocalDateTime.now())
        );

        return Result.success();
    }

    @Override
    public Result pageInfo(DiagnoseQuestionPageBo diagnoseQuestionPageBo) {
        int page = 1;
        int limit = 10;
        if (Objects.nonNull(diagnoseQuestionPageBo.getPage()) && 0 != diagnoseQuestionPageBo.getPage()) {
            page = diagnoseQuestionPageBo.getPage();
        }
        if (Objects.nonNull(diagnoseQuestionPageBo.getLimit()) && 0 != diagnoseQuestionPageBo.getLimit()) {
            limit = diagnoseQuestionPageBo.getLimit();
        }

        IPage<DiagnoseQuestion> diagnoseQuestionIPage = new Page<>(page, limit);

        QueryWrapper<DiagnoseQuestion> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().orderByAsc(DiagnoseQuestion::getSort);
        IPage<DiagnoseQuestion> questionIPage = this.page(diagnoseQuestionIPage, queryWrapper);

        return Result.success().put("data", questionIPage);
    }

    @Override
    public Result info(DiagnoseQuestionInfoBo diagnoseQuestionInfoBo) {
        DiagnoseQuestion diagnoseQuestion = this.getById(diagnoseQuestionInfoBo.getId());
        if (Objects.isNull(diagnoseQuestion)) {
            throw new SqxException("信息不存在");
        }

        return Result.success().put("data", diagnoseQuestion);
    }

    @Override
    public Result delete(DiagnoseQuestionInfoBo diagnoseQuestionInfoBo) {
        this.removeById(diagnoseQuestionInfoBo.getId());
        return Result.success();
    }
}




