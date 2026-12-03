package com.sqx.modules.diagnose.question.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.diagnose.question.domain.bo.DiagnoseQuestionInfoBo;
import com.sqx.modules.diagnose.question.domain.bo.DiagnoseQuestionPageBo;
import com.sqx.modules.diagnose.question.domain.bo.DiagnoseQuestionSaveBo;
import com.sqx.modules.diagnose.question.domain.bo.DiagnoseQuestionUpdateBo;
import com.sqx.modules.diagnose.question.service.DiagnoseQuestionService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author chengming
 * @since 2025/1/7
 */
@Api(value = "快速问诊问题-用户端", tags = {"快速问诊问题-用户端"})
@RestController
@RequestMapping("/app/diagnose/question")
public class AppDiagnoseQuestionController {
    @Autowired
    private DiagnoseQuestionService diagnoseQuestionService;

    /**
     * 保存
     */
    @ApiOperation("保存")
    @PostMapping("save")
    public Result save(@RequestBody DiagnoseQuestionSaveBo diagnoseQuestionSaveBo) {
        return diagnoseQuestionService.saveInfo(diagnoseQuestionSaveBo);
    }

    /**
     * 更新
     */
    @ApiOperation("更新")
    @PostMapping("update")
    public Result update(@RequestBody DiagnoseQuestionUpdateBo diagnoseQuestionUpdateBo) {
        return diagnoseQuestionService.updateInfo(diagnoseQuestionUpdateBo);
    }

    /**
     * 列表
     */
    @ApiOperation("列表")
    @PostMapping("page")
    public Result page(@RequestBody DiagnoseQuestionPageBo diagnoseQuestionPageBo) {
        return diagnoseQuestionService.pageInfo(diagnoseQuestionPageBo);
    }

    /**
     * 信息
     */
    @ApiOperation("信息")
    @PostMapping("info")
    public Result info(@RequestBody DiagnoseQuestionInfoBo diagnoseQuestionInfoBo) {
        return diagnoseQuestionService.info(diagnoseQuestionInfoBo);
    }

    /**
     * 删除
     */
    @ApiOperation("删除")
    @PostMapping("delete")
    public Result delete(@RequestBody DiagnoseQuestionInfoBo diagnoseQuestionInfoBo) {
        return diagnoseQuestionService.delete(diagnoseQuestionInfoBo);
    }
}
