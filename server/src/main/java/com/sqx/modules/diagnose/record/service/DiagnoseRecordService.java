package com.sqx.modules.diagnose.record.service;

import com.sqx.common.utils.Result;
import com.sqx.modules.diagnose.record.domain.DiagnoseRecordInfoBo;
import com.sqx.modules.diagnose.record.domain.DiagnoseRecordPageBo;
import com.sqx.modules.diagnose.record.domain.DiagnoseRecordSaveBo;
import com.sqx.modules.diagnose.record.domain.DiagnoseRecordUpdateBo;
import com.sqx.modules.diagnose.record.entity.DiagnoseRecord;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author Administrator
* @description 针对表【diagnose_record(用户快速问诊记录)】的数据库操作Service
* @createDate 2025-01-07 17:26:12
*/
public interface DiagnoseRecordService extends IService<DiagnoseRecord> {

    Result saveInfo(DiagnoseRecordSaveBo diagnoseRecordSaveBo);

    Result updateInfo(DiagnoseRecordUpdateBo diagnoseRecordUpdateBo);

    Result pageInfo(DiagnoseRecordPageBo diagnoseRecordPageBo);

    Result info(DiagnoseRecordInfoBo diagnoseRecordInfoBo);

    Result delete(DiagnoseRecordInfoBo diagnoseRecordInfoBo);
}
