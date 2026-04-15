// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib;

import java.text.DecimalFormat;

public final class DecFormat$
{
    public static final DecFormat$ MODULE$;
    private final DecimalFormat thousandsFmt;
    private final DecimalFormat dec2Fmt;
    private final DecimalFormat dec1Fmt;
    
    static {
        new DecFormat$();
    }
    
    public DecimalFormat thousandsFmt() {
        return this.thousandsFmt;
    }
    
    public DecimalFormat dec2Fmt() {
        return this.dec2Fmt;
    }
    
    public DecimalFormat dec1Fmt() {
        return this.dec1Fmt;
    }
    
    public String round(final double x) {
        return this.thousandsFmt().format(x).replace(' ', ' ');
    }
    
    public String round(final float x) {
        return this.thousandsFmt().format(x).replace(' ', ' ');
    }
    
    public String round(final int x) {
        return this.thousandsFmt().format(x).replace(' ', ' ');
    }
    
    public String dec2(final double x) {
        return this.dec2Fmt().format(x).replace(' ', ' ');
    }
    
    public String dec2(final float x) {
        return this.dec2Fmt().format(x).replace(' ', ' ');
    }
    
    public String dec2(final int x) {
        return this.dec2Fmt().format(x).replace(' ', ' ');
    }
    
    public String short(final double x) {
        return ((x > 10) ? this.thousandsFmt().format(x) : ((x > 1) ? this.dec1Fmt().format(x) : this.dec2Fmt().format(x))).replace(' ', ' ');
    }
    
    public String short(final float x) {
        return ((x > 10) ? this.thousandsFmt().format(x) : ((x > 1) ? this.dec1Fmt().format(x) : this.dec2Fmt().format(x))).replace(' ', ' ');
    }
    
    public String short(final int x) {
        return ((x > 10) ? this.thousandsFmt().format(x) : ((x > 1) ? this.dec1Fmt().format(x) : this.dec2Fmt().format(x))).replace(' ', ' ');
    }
    
    private DecFormat$() {
        MODULE$ = this;
        this.thousandsFmt = new DecimalFormat("#,##0");
        this.dec2Fmt = new DecimalFormat("#,##0.00");
        this.dec1Fmt = new DecimalFormat("#,##0.0");
    }
}
