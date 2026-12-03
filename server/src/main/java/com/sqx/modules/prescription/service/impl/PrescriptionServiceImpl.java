package com.sqx.modules.prescription.service.impl;

import cn.hutool.core.util.IdUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;
import com.sqx.common.exception.SqxException;
import com.sqx.common.utils.Result;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.prescription.domain.bo.PrescriptionListBo;
import com.sqx.modules.prescription.domain.bo.PrescriptionSaveBo;
import com.sqx.modules.prescription.domain.vo.PrescriptionVO;
import com.sqx.modules.prescription.entity.Prescription;
import com.sqx.modules.prescription.entity.PrescriptionMedicine;
import com.sqx.modules.prescription.mapper.PrescriptionMapper;
import com.sqx.modules.prescription.mapper.PrescriptionMedicineMapper;
import com.sqx.modules.prescription.service.PrescriptionService;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;


/**
 * @author Administrator
 * @description 针对表【prescription(处方)】的数据库操作Service实现
 * @createDate 2025-01-23 09:27:28
 */
@Service
public class PrescriptionServiceImpl extends ServiceImpl<PrescriptionMapper, Prescription>
        implements PrescriptionService {
    @Autowired
    private PrescriptionMedicineMapper prescriptionMedicineMapper;
    @Autowired
    private PrescriptionMapper prescriptionMapper;
    @Autowired
    private CommonInfoService commonInfoService;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result saveInfo(PrescriptionSaveBo prescriptionSaveBo) {
        Prescription prescription = new Prescription();
        BeanUtils.copyProperties(prescriptionSaveBo, prescription);
        prescription.setPrescriptionNo(IdUtil.getSnowflakeNextId());
        prescription.setCreateTime(LocalDateTime.now());
        this.save(prescription);

        for (PrescriptionMedicine prescriptionMedicine : prescriptionSaveBo.getPrescriptionMedicineList()) {
            prescriptionMedicine.setPrescriptionId(prescription.getId());
            prescriptionMedicine.setGoodsInfo(JSONObject.toJSONString(prescriptionMedicine.getSelfOrders()));
            prescriptionMedicineMapper.insert(prescriptionMedicine);
        }

        String pdfPath = createPdf(prescription.getId());
        this.update(new Prescription(), new LambdaUpdateWrapper<Prescription>()
                .eq(Prescription::getId, prescription.getId())
                .set(Prescription::getPrescriptionPdf, pdfPath)
        );
        return Result.success();
    }

    @Override
    public Result getInfoByIndentId(Long indentId) {
        PrescriptionVO prescriptionVO = prescriptionMapper.getInfoByIndentId(indentId);
        if (Objects.isNull(prescriptionVO)) {
            return Result.success().put("data", null);
        }

        List<PrescriptionMedicine> prescriptionMedicineList = prescriptionMedicineMapper.selectList(new LambdaQueryWrapper<PrescriptionMedicine>()
                .eq(PrescriptionMedicine::getPrescriptionId, prescriptionVO.getId())
        );
        prescriptionVO.setPrescriptionMedicineList(prescriptionMedicineList);

        return Result.success().put("data", prescriptionVO);
    }

    @Override
    public Result listInfo(PrescriptionListBo prescriptionListBo) {
        int page = 1;
        int limit = 10;
        if (Objects.nonNull(prescriptionListBo.getPage())) {
            page = prescriptionListBo.getPage();
        }
        if (Objects.nonNull(prescriptionListBo.getLimit())) {
            limit = prescriptionListBo.getLimit();
        }
        Page<Prescription> initPage = new Page<>(page, limit);

        IPage<PrescriptionVO> voiPage = prescriptionMapper.listInfo(initPage, prescriptionListBo);
        if (CollectionUtils.isNotEmpty(voiPage.getRecords())) {
            for (PrescriptionVO vo : voiPage.getRecords()) {
                List<PrescriptionMedicine> prescriptionMedicineList = prescriptionMedicineMapper.selectList(new LambdaQueryWrapper<PrescriptionMedicine>()
                        .eq(PrescriptionMedicine::getPrescriptionId, vo.getId())
                );
                vo.setPrescriptionMedicineList(prescriptionMedicineList);
            }
        }

        return Result.success().put("data", voiPage);
    }

    @Override
    public String createPdf(Long id) {
        PrescriptionVO prescriptionVO = prescriptionMapper.getInfoById(id);
        List<PrescriptionMedicine> prescriptionMedicineList = prescriptionMedicineMapper.selectList(new LambdaQueryWrapper<PrescriptionMedicine>()
                .eq(PrescriptionMedicine::getPrescriptionId, prescriptionVO.getId())
        );
        prescriptionVO.setPrescriptionMedicineList(prescriptionMedicineList);

        String path = createPrescriptionPdf(prescriptionVO);
        return path;
    }

    private String createPrescriptionPdf(PrescriptionVO prescriptionVO) {
        String path;
        Document document = new Document();
        try {
            String baseDomain = commonInfoService.findOne(19).getValue();
            URL url = new URL(baseDomain);
            String domain = url.getHost();

            // 上传文件路径
            String fileDir = "/www/wwwroot/" + domain + "/file/uploadPath/prescription";
//            String fileDir = "D:/file/uploadPath/prescription";
            String fileName = prescriptionVO.getPrescriptionNo() + ".pdf";
            Path filePath = Paths.get(fileDir + File.separator + fileName);
            if (!Files.exists(Paths.get(fileDir))) {
                Files.createDirectories(Paths.get(fileDir));
            }
            Files.createFile(filePath);

            PdfWriter.getInstance(document, Files.newOutputStream(filePath));
            document.open();

            // 设置字体
            BaseFont baseFont = BaseFont.createFont("STSongStd-Light", "UniGB-UCS2-H", BaseFont.EMBEDDED);
            Font titleFont = new Font(baseFont, 14, Font.BOLD);
            Font normalFont = new Font(baseFont, 12, Font.NORMAL);
            Font smallFont = new Font(baseFont, 10, Font.NORMAL);

            // 添加标题
            Paragraph title = new Paragraph(prescriptionVO.getHospitalName(), titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            String prescriptionNo = "处方编号：" + prescriptionVO.getPrescriptionNo();
            document.add(new Paragraph(prescriptionNo, normalFont));
            document.add(new Paragraph("科室：" + prescriptionVO.getDepartmentName(), normalFont));

            // 患者信息
            Paragraph sufferInfoParagraph = new Paragraph();
            sufferInfoParagraph.add(new Chunk("姓名: " + prescriptionVO.getSufferName(), normalFont));
            sufferInfoParagraph.add(new Chunk("    "));
            sufferInfoParagraph.add(new Chunk("性别：" + prescriptionVO.getSufferSex(), normalFont));
            sufferInfoParagraph.add(new Chunk("    "));
            sufferInfoParagraph.add(new Chunk("年龄：" + prescriptionVO.getSufferAge(), normalFont));
            document.add(sufferInfoParagraph);

            String diagnosis = StringUtils.isNotBlank(prescriptionVO.getDiagnosis()) ? prescriptionVO.getDiagnosis() : "";
            document.add(new Paragraph("临床诊断：" + diagnosis, normalFont));

            String prescriptionDate = prescriptionVO.getCreateTime().format(DateTimeFormatter.ofPattern("yyyy年MM月dd日"));
            document.add(new Paragraph("开具日期：" + prescriptionDate, normalFont));

            // 横线
            LineSeparator line = new LineSeparator();
            line.setLineWidth(1); // 设置线宽
            document.add(new Chunk(line)); // 将横线添加到文档

            // 添加药品信息
            List<PrescriptionMedicine> prescriptionMedicineList = prescriptionVO.getPrescriptionMedicineList();
            for (int i = 0; i < prescriptionMedicineList.size(); i++) {
                PrescriptionMedicine prescriptionMedicine = prescriptionMedicineList.get(i);

                Paragraph medicineParagraph = new Paragraph();
                medicineParagraph.add(new Chunk((i + 1) + "." + prescriptionMedicine.getName(), smallFont));
                medicineParagraph.add(new Chunk("    "));

                if (StringUtils.isNotBlank(prescriptionMedicine.getSpecification())) {
                    medicineParagraph.add(new Chunk(prescriptionMedicine.getSpecification(), smallFont));
                }

                medicineParagraph.add(new Chunk("    "));

                if (Objects.nonNull(prescriptionMedicine.getNum())) {
                    medicineParagraph.add(new Chunk("X" + prescriptionMedicine.getNum(), smallFont));
                }

                document.add(medicineParagraph);

                document.add(new Paragraph(prescriptionMedicine.getMedicineUsage(), smallFont));
            }

            // 添加备注
            document.add(new Paragraph("处方备注：" + prescriptionVO.getRemark(), smallFont));

            // 添加空白行
            document.add(new Paragraph("（以下空白）", normalFont));

            // 横线
            document.add(new Chunk(line)); // 将横线添加到文档

            // 添加签名和审核信息
            document.add(new Paragraph("医师：" + prescriptionVO.getDoctorName(), normalFont));

            // 添加有效期说明
            document.add(new Paragraph("医师处方仅开具3日内有效（医师注明除外）", smallFont));

            path = baseDomain + File.separator + fileName;
        } catch (DocumentException | IOException e) {
            e.printStackTrace();
            throw new SqxException("生成处方pdf失败");
        } finally {
            document.close();
        }

        return path;
    }
}




