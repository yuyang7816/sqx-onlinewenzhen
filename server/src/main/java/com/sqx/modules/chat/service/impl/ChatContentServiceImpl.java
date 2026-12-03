package com.sqx.modules.chat.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.chat.dao.ChatContentDao;
import com.sqx.modules.chat.entity.ChatContent;
import com.sqx.modules.chat.service.ChatContentService;
import com.sqx.modules.common.dao.CommonInfoDao;
import com.sqx.modules.common.entity.CommonInfo;
import com.sqx.modules.common.service.CommonInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;


@Service
public class ChatContentServiceImpl extends ServiceImpl<ChatContentDao, ChatContent> implements ChatContentService {


    @Override
    public PageUtils selectChatContentPage(Integer page, Integer limit, Long chatConversationId,String content) {
        return new PageUtils(baseMapper.selectChatContentPage(new Page<>(page,limit),chatConversationId,content));
    }

    @Override
    public int updateChatContentStatusByUserIdAndChatId(Long userId,Long chatConversationId){
        return baseMapper.updateChatContentStatusByUserIdAndChatId(userId, chatConversationId);
    }

    @Override
    public int selectChatCount(Long userId) {
        return baseMapper.selectChatCount(userId);
    }

    @Override
    public Result refuseReqs(Long chatContentId) {

        ChatContent chatContent = baseMapper.selectById(chatContentId);

        chatContent.setMessageType("12");

        return Result.upStatus(baseMapper.updateById(chatContent));

    }

    @Override
    public ChatContent selectUserChatVideo(Long userId){
        return baseMapper.selectUserChatVideo(userId);
    }

    @Override
    public Result updateChatContent(Long chatContentId,Integer videoStatus,String voiceLength){
        ChatContent chatContent = baseMapper.selectById(chatContentId);
        chatContent.setVideoStatus(videoStatus);
        chatContent.setVoiceLength(voiceLength);
        baseMapper.updateById(chatContent);
        return Result.success();
    }
}