// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import java.util.GregorianCalendar;
import java.util.Calendar;

public class HolidayHelper
{
    static Calendar curTime;
    static Calendar holidayStart;
    static Calendar holidayEnd;
    
    private HolidayHelper() {
    }
    
    public static boolean isNewYear() {
        setDate(HolidayHelper.holidayStart, 11, 31, false);
        setDate(HolidayHelper.holidayEnd, 0, 2, true);
        HolidayHelper.holidayEnd.set(1, 2);
        return dateCheck();
    }
    
    public static boolean isValentinesDay() {
        setDate(HolidayHelper.holidayStart, 1, 13, false);
        setDate(HolidayHelper.holidayEnd, 1, 15, true);
        return dateCheck();
    }
    
    public static boolean isStPatricksDay() {
        setDate(HolidayHelper.holidayStart, 2, 16, false);
        setDate(HolidayHelper.holidayEnd, 2, 18, true);
        return dateCheck();
    }
    
    public static boolean isAprilFools() {
        setDate(HolidayHelper.holidayStart, 2, 31, false);
        setDate(HolidayHelper.holidayEnd, 3, 2, true);
        return dateCheck();
    }
    
    public static boolean isEarthDay() {
        setDate(HolidayHelper.holidayStart, 3, 21, false);
        setDate(HolidayHelper.holidayEnd, 3, 23, true);
        return dateCheck();
    }
    
    public static boolean isEaster() {
        final int year = Calendar.getInstance().get(1);
        if (year <= 1582) {
            return false;
        }
        final int golden = year % 19 + 1;
        final int century = year / 100 + 1;
        final int x = 3 * century / 4 - 12;
        final int z = (8 * century + 5) / 25 - 5;
        final int d = 5 * year / 4 - x - 10;
        int epact = (11 * golden + 20 + z - x) % 30;
        if ((epact == 25 && golden > 11) || epact == 24) {
            ++epact;
        }
        int n = 44 - epact;
        n += 30 * ((n < 21) ? 1 : 0);
        n += 7 - (d + n) % 7;
        Calendar easterSunCal;
        if (n > 31) {
            easterSunCal = new GregorianCalendar(year, 3, n - 31);
        }
        else {
            easterSunCal = new GregorianCalendar(year, 2, n);
        }
        setDate(HolidayHelper.holidayStart, easterSunCal.get(2), easterSunCal.get(5) - 1, false);
        setDate(HolidayHelper.holidayEnd, easterSunCal.get(2), easterSunCal.get(5) + 1, true);
        return dateCheck();
    }
    
    public static boolean isUSIndependenceDay() {
        setDate(HolidayHelper.holidayStart, 6, 3, false);
        setDate(HolidayHelper.holidayEnd, 6, 5, true);
        return dateCheck();
    }
    
    public static boolean isHalloween() {
        setDate(HolidayHelper.holidayStart, 9, 30, false);
        setDate(HolidayHelper.holidayEnd, 10, 1, true);
        return dateCheck();
    }
    
    public static boolean isVeteransDay() {
        setDate(HolidayHelper.holidayStart, 10, 10, false);
        setDate(HolidayHelper.holidayEnd, 10, 12, true);
        return dateCheck();
    }
    
    public static boolean isCAThanksgiving() {
        final Calendar thanksgivingCal = Calendar.getInstance();
        thanksgivingCal.clear();
        thanksgivingCal.set(1, Calendar.getInstance().get(1));
        thanksgivingCal.set(2, 9);
        thanksgivingCal.set(7, 2);
        thanksgivingCal.set(8, 2);
        setDate(HolidayHelper.holidayStart, 9, thanksgivingCal.get(5) - 1, false);
        setDate(HolidayHelper.holidayEnd, 9, thanksgivingCal.get(5) + 1, true);
        return dateCheck();
    }
    
    public static boolean isUSThanksgiving() {
        final Calendar thanksgivingCal = Calendar.getInstance();
        thanksgivingCal.clear();
        thanksgivingCal.set(1, Calendar.getInstance().get(1));
        thanksgivingCal.set(2, 10);
        thanksgivingCal.set(7, 5);
        thanksgivingCal.set(8, 4);
        setDate(HolidayHelper.holidayStart, 10, thanksgivingCal.get(5) - 1, false);
        setDate(HolidayHelper.holidayEnd, 10, thanksgivingCal.get(5) + 1, true);
        return dateCheck();
    }
    
    public static boolean isChristmas(final int pre, final int post) {
        setDate(HolidayHelper.holidayStart, 11, 24 - pre, false);
        setDate(HolidayHelper.holidayEnd, 11, 26 + post, true);
        return dateCheck();
    }
    
    public static boolean isBoxingDay() {
        setDate(HolidayHelper.holidayStart, 11, 25, false);
        setDate(HolidayHelper.holidayEnd, 11, 27, true);
        return dateCheck();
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
        HolidayHelper.curTime = Calendar.getInstance();
        HolidayHelper.holidayStart = Calendar.getInstance();
        HolidayHelper.holidayEnd = Calendar.getInstance();
    }
}
