// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.Format;

public enum ReadableNumberConverter implements ISlimReadableNumberConverter, IWideReadableNumberConverter
{
    INSTANCE;
    
    private static final int DIVISION_BASE = 1000;
    private static final char[] ENCODED_POSTFIXES;
    private final Format format;
    
    private ReadableNumberConverter() {
        final DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setDecimalSeparator('.');
        final DecimalFormat format = new DecimalFormat(".#;0.#");
        format.setDecimalFormatSymbols(symbols);
        format.setRoundingMode(RoundingMode.DOWN);
        this.format = format;
    }
    
    @Override
    public String toSlimReadableForm(final long number) {
        return this.toReadableFormRestrictedByWidth(number, 3);
    }
    
    private String toReadableFormRestrictedByWidth(final long number, final int width) {
        assert number >= 0L;
        final String numberString = Long.toString(number);
        int numberSize = numberString.length();
        if (numberSize <= width) {
            return numberString;
        }
        long base = number;
        double last = (double)(base * 1000L);
        int exponent = -1;
        String postFix = "";
        while (numberSize > width) {
            last = (double)base;
            base /= 1000L;
            ++exponent;
            numberSize = Long.toString(base).length() + 1;
            postFix = String.valueOf(ReadableNumberConverter.ENCODED_POSTFIXES[exponent]);
        }
        final String withPrecision = this.format.format(last / 1000.0) + postFix;
        final String withoutPrecision = Long.toString(base) + postFix;
        final String slimResult = (withPrecision.length() <= width) ? withPrecision : withoutPrecision;
        assert slimResult.length() <= width;
        return slimResult;
    }
    
    @Override
    public String toWideReadableForm(final long number) {
        return this.toReadableFormRestrictedByWidth(number, 4);
    }
    
    static {
        ENCODED_POSTFIXES = "KMGTPE".toCharArray();
    }
}
