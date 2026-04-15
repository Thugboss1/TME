// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.utils;

import java.util.Calendar;

public class HolidayHelper
{
    private static long lastCheck;
    private static boolean isAprilFools;
    static Calendar curTime;
    static Calendar holidayStart;
    static Calendar holidayEnd;
    
    public static boolean isAprilFools() {
        if (Math.abs(System.currentTimeMillis() - HolidayHelper.lastCheck) > 100000L) {
            setDate(HolidayHelper.holidayStart, 2, 31, false);
            setDate(HolidayHelper.holidayEnd, 3, 2, true);
            HolidayHelper.isAprilFools = dateCheck();
            HolidayHelper.lastCheck = System.currentTimeMillis();
        }
        return HolidayHelper.isAprilFools;
    }
    
    static void setDate(final Calendar cal, final int month, final int date, final boolean endOfDay) {
        cal.clear();
        cal.set(1, Calendar.getInstance().get(1));
        cal.set(2, month);
        cal.set(5, date);
        if (endOfDay) {
            cal.set(11, 23);
            cal.set(12, 59);
            cal.set(13, 59);
            cal.set(14, 999);
        }
        else {
            cal.set(11, 0);
            cal.set(12, 0);
            cal.set(13, 0);
            cal.set(14, 0);
        }
    }
    
    static boolean dateCheck() {
        HolidayHelper.curTime = Calendar.getInstance();
        return HolidayHelper.curTime.after(HolidayHelper.holidayStart) && HolidayHelper.curTime.before(HolidayHelper.holidayEnd);
    }
    
    static {
        HolidayHelper.lastCheck = -1L;
        HolidayHelper.isAprilFools = false;
        HolidayHelper.curTime = Calendar.getInstance();
        HolidayHelper.holidayStart = Calendar.getInstance();
        HolidayHelper.holidayEnd = Calendar.getInstance();
    }
}
