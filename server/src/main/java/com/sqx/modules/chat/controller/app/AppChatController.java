package com.sqx.modules.chat.controller.app;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.chat.entity.ChatConversation;
import com.sqx.modules.chat.service.ChatContentService;
import com.sqx.modules.chat.service.ChatConversationService;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.message.entity.MessageInfo;
import com.sqx.modules.message.service.MessageService;
import com.sqx.modules.utils.TLSSigAPIv2;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@Api(value = "聊天", tags = {"聊天"})
@RequestMapping(value = "/app/chat")
public class AppChatController {

    @Autowired
    private ChatContentService chatContentService;
    @Autowired
    private ChatConversationService chatConversationService;
    @Autowired
    private MessageService messageService;
    @Autowired
    private CommonInfoService commonInfoService;

    @Login
    @GetMapping("/selectChatConversationPage")
    @ApiOperation("获取聊天会话")
    public Result selectChatConversationPage(Integer page,Integer limit,@RequestAttribute("userId") Long userId, String sufferName, String doctorName){
        return Result.success().put("data",chatConversationService.selectChatConversationPage(page, limit, userId,doctorName, sufferName));
    }

    @Login
    @PostMapping("/insertChatConversation")
    @ApiOperation("发起聊天")
    public Result insertChatConversation(@RequestBody ChatConversation chatConversation){
        return chatConversationService.insertChatConversations(chatConversation);
    }

    @Login
    @GetMapping("/selectChatContent")
    @ApiOperation("获取聊天记录")
    public Result selectChatContent(Integer page,Integer limit,Long chatConversationId,@RequestAttribute("userId") Long userId){
        //清空未读消息
        chatContentService.updateChatContentStatusByUserIdAndChatId(userId, chatConversationId);
        return Result.success().put("data",chatContentService.selectChatContentPage(page, limit, chatConversationId,null));
    }

    @Login
    @GetMapping("/selectChatCount")
    @ApiOperation("获取未读消息数量")
    public Result selectChatCount(@RequestAttribute("userId") Long userId){
        int chatCount = chatContentService.selectChatCount(userId);
        int messageCount = messageService.count(new QueryWrapper<MessageInfo>().eq("is_see", 0).eq("user_id", userId));
        Map<String,Object> result=new HashMap<>();
        result.put("chatCount",chatCount);
        result.put("messageCount",messageCount);
        return Result.success().put("data",result);
    }

    @GetMapping("/getChatStatus")
    @ApiOperation("查询聊天状态")
    public Result getChatStatus(Long chatConversationId){
        return chatConversationService.getChatStatus(chatConversationId);
    }

    @GetMapping("/delete")
    @ApiOperation("删除聊天室")
    public Result delete(Long chatConversationId){
        return chatConversationService.delete(chatConversationId);
    }

    @Login
    @ApiOperation("拒绝(通用)")
    @GetMapping("refuseReqs")
    public Result refuseReqs(Long chatContentId){
        return chatContentService.refuseReqs(chatContentId);
    }

    @Login
    @PostMapping("/insertChatConversationByChatVideo")
    @ApiOperation("发起视频或语音")
    public Result insertChatConversationByChatVideo(@RequestAttribute Long userId,@RequestBody ChatConversation chatConversation){
        return chatConversationService.insertChatConversationByChatVideo(userId,chatConversation,chatConversation.getMessageType());
    }

    @Login
    @GetMapping("/selectUserChatVideo")
    @ApiOperation("查询是否有正在进行中的语音通话")
    public Result selectUserChatVideo(@RequestAttribute("userId") Long userId){
        return Result.success().put("data",chatContentService.selectUserChatVideo(userId));
    }

    @Login
    @GetMapping("/selectSign")
    @ApiOperation("生成权限")
    public Result selectSign(@RequestAttribute Long userId){
        String sdkappid = commonInfoService.findOne(814).getValue();
        String key = commonInfoService.findOne(813).getValue();
        String s = TLSSigAPIv2.genUserSig(String.valueOf(userId), 86400, Long.parseLong(sdkappid), key);
        return Result.success().put("data",s);
    }

    @Login
    @PostMapping("/updateChatContent")
    @ApiOperation("关闭房间")
    public Result updateChatContent(Long chatContentId,Integer videoStatus,String voiceLength){
        return chatContentService.updateChatContent(chatContentId, videoStatus, voiceLength);
    }
}