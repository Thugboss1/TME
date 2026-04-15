// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import java.util.Date;
import java.util.Calendar;

public class HolidayTrigger
{
    public static boolean isAprilFools() {
        final Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        return calendar.get(2) == 3 && calendar.get(5) == 1;
    }
    
    public static boolean isChristmas() {
        final Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        return calendar.get(2) == 11 && calendar.get(5) == 24;
    }
    
    public static boolean isHalloween() {
        final Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        return calendar.get(2) == 10 && (calendar.get(5) == 31 || calendar.get(5) == 30);
    }
    
    public static boolean isNewYear() {
        final Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        return calendar.get(2) == 0 && calendar.get(5) == 1;
    }
}
