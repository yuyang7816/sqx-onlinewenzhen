package com.sqx.modules.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author chengming
 * @since 2025/1/20
 */
public class DateUtil {

    public static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * 本日第一天 0时0分0秒
     * @return
     */
    public static LocalDateTime startOfToday() {
        return LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
    }


    /**
     * 本月第一天 0时0分0秒
     * @return
     */
    public static LocalDateTime firstDayOfMonth() {
        return LocalDateTime.of(LocalDate.now().withDayOfMonth(1), LocalTime.MIN);
    }

    /**
     * 本年第一天 0时0分0秒
     * @return
     */
    public static LocalDateTime firstDayOfYear() {
        return LocalDateTime.of(LocalDate.now().withDayOfYear(1), LocalTime.MIN);
    }

    /**
     * 格式化字符串时间为 yyyy-MM-dd HH:mm:ss
     * @param dateTime 字符串时间
     * @return
     */
    public static LocalDateTime parse(String dateTime) {
        return LocalDateTime.parse(dateTime, DATE_TIME_FORMATTER);
    }

    /**
     * 获取两个日期之间的所有日期
     * @param startDate 起始日期
     * @param endDate 结束日期
     * @return
     */
    public static List<String> getDatesBetween(LocalDate startDate, LocalDate endDate) {
        // 计算两个日期之间的天数
        long numOfDaysBetween = ChronoUnit.DAYS.between(startDate, endDate);

        // 使用 Stream.iterate 生成日期流，并限制流的大小
        return Stream.iterate(startDate, date -> date.plusDays(1))
                .limit(numOfDaysBetween + 1)
                .map(item -> item.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")))
                .collect(Collectors.toList());
    }

    public static String formatToDate(LocalDateTime dateTime) {
        return dateTime.toLocalDate().format(DATE_FORMATTER);
    }
}
