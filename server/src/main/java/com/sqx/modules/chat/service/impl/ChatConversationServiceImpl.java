package com.sqx.modules.chat.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.exception.SqxException;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.dao.UserDao;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.chat.dao.ChatContentDao;
import com.sqx.modules.chat.dao.ChatConversationDao;
import com.sqx.modules.chat.entity.ChatContent;
import com.sqx.modules.chat.entity.ChatConversation;
import com.sqx.modules.chat.service.ChatContentService;
import com.sqx.modules.chat.service.ChatConversationService;
import com.sqx.modules.evaluate.dao.SysEvaluateDao;
import com.sqx.modules.evaluate.entity.SysEvaluate;
import com.sqx.modules.indent.dao.IndentDao;
import com.sqx.modules.indent.entity.Indent;
import com.sqx.modules.indent.service.IIndentService;
import com.sqx.modules.indent.service.impl.IndentServiceImpl;
import com.sqx.modules.indent.vo.IndentVo;
import com.sqx.modules.userCertification.dao.UserCertificationDao;
import com.sqx.modules.userCertification.entity.UserCertification;
import com.sqx.modules.userCertification.vo.UserCertificationVo;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantReadWriteLock;


@Service
public class ChatConversationServiceImpl extends ServiceImpl<ChatConversationDao, ChatConversation> implements ChatConversationService {

    @Autowired
    private IndentDao indentDao;
    @Autowired
    private SysEvaluateDao sysEvaluateDao;
    @Autowired
    private UserCertificationDao userCertificationDao;
    @Autowired
    private UserDao userDao;
    @Autowired
    private ChatContentDao chatContentDao;
    @Autowired
    private ChatContentService chatContentService;
    private ReentrantReadWriteLock reentrantReadWriteLock=new ReentrantReadWriteLock();



    @Override
    public PageUtils selectChatConversationPage(Integer page, Integer limit, Long userId,String nickName, String sufferName){
        IPage<Map<String, Object>> chatConversationPage = baseMapper.selectChatConversationPage(new Page<>(page, limit), userId, nickName, sufferName);
        if (CollectionUtils.isNotEmpty(chatConversationPage.getRecords())) {
            for (Map<String, Object> record : chatConversationPage.getRecords()) {
                Integer chatConversationId = (Integer) record.get("chatConversationId");
                Indent indent = indentDao.selectById(chatConversationId);
                if (Objects.isNull(indent)) {
                    continue;
                }
                IndentVo indentVo = new IndentVo();
                BeanUtils.copyProperties(indent, indentVo);

                // 医生信息
                UserCertificationVo userCertificationVo = userCertificationDao.getDoctorDetails(indent.getRiderUserId());
                indentVo.setDoctorName(userCertificationVo.getRealName());
                indentVo.setHospitalName(userCertificationVo.getHospitalName());
                indentVo.setHospitalLevel(userCertificationVo.getHospitalLevel());
                indentVo.setDepartmentName(userCertificationVo.getDepartmentName());
                indentVo.setRealAvatar(userCertificationVo.getRealAvatar());

                // 用户信息
                UserEntity userEntity = userDao.selectById(indent.getUserId());
                if (Objects.nonNull(userEntity)) {
                    indentVo.setUserAvatar(userEntity.getAvatar());
                }
                record.put("indent", indentVo);

                // 评价
                SysEvaluate sysEvaluate = sysEvaluateDao.selectOne(new LambdaQueryWrapper<SysEvaluate>()
                        .eq(SysEvaluate::getIndentNumber, indent.getIndentNumber())
                );
                record.put("evaluate", sysEvaluate);
            }
        }

        return new PageUtils(chatConversationPage);
    }


    @Override
    public int insertChatConversation(ChatConversation chatConversation) {
        return baseMapper.insertChatConversation(chatConversation);
    }

    @Override
    public ChatConversation selectChatConversation(Long userId,Long focusedUserId){
        ChatConversation chatConversation = baseMapper.selectOne(new QueryWrapper<ChatConversation>().eq("user_id", userId).eq("focused_user_id", focusedUserId));
        if(chatConversation!=null){
            return chatConversation;
        }
        return baseMapper.selectOne(new QueryWrapper<ChatConversation>().eq("focused_user_id", userId).eq("user_id", focusedUserId));
    }


    @Override
    public Result insertChatConversations(ChatConversation chatConversation){
        reentrantReadWriteLock.writeLock().lock();
        try{
            ChatConversation chatConversation1 = baseMapper.selectById(chatConversation.getChatConversationId());
            //ChatConversation chatConversation1 = selectChatConversation(chatConversation.getUserId(), chatConversation.getFocusedUserId());
            if(chatConversation1==null){
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String format = sdf.format(new Date());
                chatConversation.setChatConversationId(chatConversation.getChatConversationId());
                chatConversation.setCreateTime(format);
                chatConversation.setUpdateTime(format);
                chatConversation.setStatus(1L);
                baseMapper.insert(chatConversation);
                return Result.success().put("data",chatConversation);
            }
            return Result.success().put("data",chatConversation1);
        }catch (Exception e){
            e.printStackTrace();
            log.error("发起聊天出错"+e.getMessage(),e);
        }finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请稍后再试");
    }

    @Override
    public Result getChatStatus(Long chatConversationId) {
        ChatConversation chatConversation = this.getById(chatConversationId);
        if (Objects.isNull(chatConversation)) {
            throw new SqxException("聊天信息不存在");
        }

        return Result.success().put("data", chatConversation.getStatus());
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result delete(Long chatConversationId) {
        // 删除聊天室
        this.removeById(chatConversationId);

        // 删除聊天记录
        chatContentDao.delete(new LambdaQueryWrapper<ChatContent>().eq(ChatContent::getChatConversationId, chatConversationId));

        return Result.success();
    }

    @Override
    public Result insertChatConversationByChatVideo(Long userId,ChatConversation chatConversation,String messageType){
        reentrantReadWriteLock.writeLock().lock();
        try{
            Long byUserId;
            if(chatConversation.getUserId().equals(userId)){
                byUserId=chatConversation.getFocusedUserId();
            }else{
                byUserId=chatConversation.getUserId();
            }
            ChatContent chatContent1 = chatContentService.selectUserChatVideo(userId);
            if(chatContent1!=null){
                return Result.error("您正在通话中！");
            }
            chatContent1 = chatContentService.selectUserChatVideo(byUserId);
            if(chatContent1!=null){
                return Result.error("对方正在通话中！");
            }
            //获取系统配置 开启聊天是否需要赠送礼物或者门票
            Long chatConversationId=null;
            ChatConversation chatConversation1 = selectChatConversation(chatConversation.getUserId(), chatConversation.getFocusedUserId());
            if(chatConversation1==null) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String format = sdf.format(new Date());
                chatConversation.setCreateTime(format);
                chatConversation.setUpdateTime(format);
                baseMapper.insertChatConversation(chatConversation);
                chatConversationId=chatConversation.getChatConversationId();
            }else{
                chatConversationId=chatConversation1.getChatConversationId();
            }
            ChatContent chatContent = new ChatContent();
            chatContent.setStatus(1);
            chatContent.setCreateTime(DateUtils.format(new Date()));
            chatContent.setMessageType(messageType);
            chatContent.setVideoStatus(1);
            chatContent.setUserId(userId);
            chatContent.setByUserId(byUserId);
            chatContent.setChatConversationId(chatConversationId);
            //chatContent.setResumesId(chatConversation.getResumesId());
            //chatContent.setPostPushId(chatConversation.getPostPushId());
            //chatContent.setUserType(chatConversation.getUserType());
            chatContentService.save(chatContent);

            return Result.success().put("data",chatContent);
        }catch (Exception e){
            e.printStackTrace();
            log.error("发起聊天出错"+e.getMessage(),e);
        }finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请稍后再试");
    }



}