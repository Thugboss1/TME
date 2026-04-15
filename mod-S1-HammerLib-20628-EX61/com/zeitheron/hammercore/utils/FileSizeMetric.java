// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import com.zeitheron.hammercore.utils.math.BigMath;
import java.text.DecimalFormat;
import java.math.BigDecimal;

public class FileSizeMetric
{
    public static final double KB = 1024.0;
    public static final double MB = 1048576.0;
    public static final double GB = 1.073741824E9;
    public static final double TB = 1.099511627776E12;
    public static final double PB = 1.125899906842624E15;
    public static final BigDecimal B_KB;
    public static final BigDecimal B_MB;
    public static final BigDecimal B_GB;
    public static final BigDecimal B_TB;
    public static final BigDecimal B_PB;
    public static final BigDecimal B_EB;
    public static final BigDecimal B_ZB;
    public static final BigDecimal B_YB;
    public static final DecimalFormat format;
    public static final DecimalFormat formati;
    
    public static String toMaxSize(final long bytes) {
        if (bytes < 1024.0) {
            return FileSizeMetric.formati.format(bytes) + " B";
        }
        if (bytes < 1048576.0) {
            return FileSizeMetric.format.format(bytes / 1024.0) + " KB";
        }
        if (bytes < 1.073741824E9) {
            return FileSizeMetric.format.format(bytes / 1048576.0) + " MB";
        }
        if (bytes < 1.099511627776E12) {
            return FileSizeMetric.format.format(bytes / 1.073741824E9) + " GB";
        }
        if (bytes < 1.125899906842624E15) {
            return FileSizeMetric.format.format(bytes / 1.099511627776E12) + " TB";
        }
        return FileSizeMetric.format.format(bytes / 1.125899906842624E15) + " PB";
    }
    
    public static String toMaxSize(final BigDecimal bytes) {
        if (BigMath.isALesserThenB(bytes, FileSizeMetric.B_KB, true)) {
            return FileSizeMetric.formati.format(bytes) + " B";
        }
        if (BigMath.isALesserThenB(bytes, FileSizeMetric.B_MB, true)) {
            return FileSizeMetric.format.format(bytes.divide(FileSizeMetric.B_KB)) + " KB";
        }
        if (BigMath.isALesserThenB(bytes, FileSizeMetric.B_GB, true)) {
            return FileSizeMetric.format.format(bytes.divide(FileSizeMetric.B_MB)) + " MB";
        }
        if (BigMath.isALesserThenB(bytes, FileSizeMetric.B_TB, true)) {
            return FileSizeMetric.format.format(bytes.divide(FileSizeMetric.B_GB)) + " GB";
        }
        if (BigMath.isALesserThenB(bytes, FileSizeMetric.B_PB, true)) {
            return FileSizeMetric.format.format(bytes.divide(FileSizeMetric.B_TB)) + " TB";
        }
        if (BigMath.isALesserThenB(bytes, FileSizeMetric.B_EB, true)) {
            return FileSizeMetric.format.format(bytes.divide(FileSizeMetric.B_PB)) + " PB";
        }
        if (BigMath.isALesserThenB(bytes, FileSizeMetric.B_ZB, true)) {
            return FileSizeMetric.format.format(bytes.divide(FileSizeMetric.B_EB)) + " EB";
        }
        if (BigMath.isALesserThenB(bytes, FileSizeMetric.B_YB, true)) {
            return FileSizeMetric.format.format(bytes.divide(FileSizeMetric.B_ZB)) + " ZB";
        }
        return FileSizeMetric.format.format(bytes.divide(FileSizeMetric.B_YB)) + " YB";
    }
    
    static {
        B_KB = new BigDecimal(1024.0);
        B_MB = FileSizeMetric.B_KB.multiply(FileSizeMetric.B_KB);
        B_GB = FileSizeMetric.B_MB.multiply(FileSizeMetric.B_KB);
        B_TB = FileSizeMetric.B_GB.multiply(FileSizeMetric.B_KB);
        B_PB = FileSizeMetric.B_TB.multiply(FileSizeMetric.B_KB);
        B_EB = FileSizeMetric.B_PB.multiply(FileSizeMetric.B_KB);
        B_ZB = FileSizeMetric.B_EB.multiply(FileSizeMetric.B_KB);
        B_YB = FileSizeMetric.B_ZB.multiply(FileSizeMetric.B_KB);
        format = new DecimalFormat("#,##0.00");
        formati = new DecimalFormat("#,###");
    }
}
