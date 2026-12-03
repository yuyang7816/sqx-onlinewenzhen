package com.sqx.modules.timedtask;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.indent.entity.Indent;
import com.sqx.modules.indent.service.IIndentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;


@Component
@Slf4j
public class AutoSendOrder {
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private IIndentService indentService;

    /**
     * 订单超时未支付自动取消
     *
     * @return
     */
    @Scheduled(cron = "0/2 * * * * ?", zone = "Asia/Shanghai")
    public void overOrder() {
        String overTime = commonInfoService.findOne(325).getValue();
        List<Indent> indentList = indentService.list(new QueryWrapper<Indent>().eq("indent_status", 0));
        for (Indent indent : indentList) {
            if (LocalDateTime.now().isAfter(indent.getCreateTime().plusMinutes(Long.parseLong(overTime)))) {
                indent.setIndentStatus(4);
                indentService.updateById(indent);
            }
        }
    }

    /**
     * 订单自动完成或者取消（已支付订单）
     */
    @Scheduled(cron = "0/2 * * * * ?", zone = "Asia/Shanghai")
    public void finishOrder() {
        List<Indent> indentList = indentService.getFinishOrder();
        for (Indent indent : indentList) {
            //1待接单 2问诊中
            if (indent.getIndentStatus() == 1) {
                //超过有效时间未接单取消订单
                indentService.cancelIndent(null, indent.getIndentId());
            } else if (indent.getIndentStatus() == 2) {
                //超过有效时间自动完成订单
                indentService.finishIndent(null, indent.getIndentId(), true);
            }
        }
    }
}
