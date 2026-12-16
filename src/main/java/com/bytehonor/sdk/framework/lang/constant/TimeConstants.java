package com.bytehonor.sdk.framework.lang.constant;

/**
 * 以毫秒为单位的时间跨度常量（秒、分、时、日等）。
 *
 * @author lijianqiang
 *
 */
public class TimeConstants {

    public static final long SECOND = 1000L;

    public static final long MINUTE = SECOND * 60;
    
    public static final long QUARTER = MINUTE * 15;

    public static final long HOUR = MINUTE * 60;

    public static final long HOUR_HALF = MINUTE * 30;

    public static final long DAY = HOUR * 24;

    public static final long DAY_HALF = HOUR * 12;

    public static final long WEEK = DAY * 7;

    public static final long MONTH = DAY * 30;

    public static final long MONTH_HALF = DAY * 15;

    public static final long YEAR_HALF = DAY * 180;
}
