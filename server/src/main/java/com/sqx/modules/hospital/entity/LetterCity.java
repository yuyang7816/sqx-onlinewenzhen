package com.sqx.modules.hospital.entity;

import lombok.Data;

import java.util.List;

@Data
public class LetterCity {
    //首字母
    String letter;
    //首字母查询城市
    List<String> city;
}
