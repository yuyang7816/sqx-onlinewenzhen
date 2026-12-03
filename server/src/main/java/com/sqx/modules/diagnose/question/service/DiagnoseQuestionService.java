package com.sqx.modules.diagnose.question.service;

import com.sqx.common.utils.Result;
import com.sqx.modules.diagnose.question.domain.bo.DiagnoseQuestionInfoBo;
import com.sqx.modules.diagnose.question.domain.bo.DiagnoseQuestionPageBo;
import com.sqx.modules.diagnose.question.domain.bo.DiagnoseQuestionSaveBo;
import com.sqx.modules.diagnose.question.domain.bo.DiagnoseQuestionUpdateBo;
import com.sqx.modules.diagnose.question.entity.DiagnoseQuestion;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author Administrator
* @description 针对表【diagnose_question(快速问诊问题表)】的数据库操作Service
* @createDate 2025-01-07 16:59:27
*/
public interface DiagnoseQuestionService extends IService<DiagnoseQuestion> {

    Result saveInfo(DiagnoseQuestionSaveBo diagnoseQuestionSaveBo);

    Result updateInfo(DiagnoseQuestionUpdateBo diagnoseQuestionUpdateBo);

    Result pageInfo(DiagnoseQuestionPageBo diagnoseQuestionPageBo);

    Result info(DiagnoseQuestionInfoBo diagnoseQuestionInfoBo);

    Result delete(DiagnoseQuestionInfoBo diagnoseQuestionInfoBo);

}
