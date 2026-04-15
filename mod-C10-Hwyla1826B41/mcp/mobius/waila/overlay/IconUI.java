// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.overlay;

import mcp.mobius.waila.api.SpecialChars;
import java.util.HashMap;

public enum IconUI
{
    HEART(52, 0, 9, 9, 52, 9, 9, 9, "a"), 
    HHEART(61, 0, 9, 9, 52, 9, 9, 9, "b"), 
    EHEART(52, 9, 9, 9, "c"), 
    BUBBLEEXP(25, 18, 9, 9, "x");
    
    private static final HashMap<String, IconUI> lk;
    public final int u;
    public final int v;
    public final int su;
    public final int sv;
    public final int bu;
    public final int bv;
    public final int bsu;
    public final int bsv;
    public final String symbol;
    
    private IconUI(final int u, final int v, final int su, final int sv, final String symbol) {
        this(u, v, su, sv, -1, -1, -1, -1, symbol);
    }
    
    private IconUI(final int u, final int v, final int su, final int sv, final int bu, final int bv, final int bsu, final int bsv, final String symbol) {
        this.u = u;
        this.v = v;
        this.su = su;
        this.sv = sv;
        this.bu = bu;
        this.bv = bv;
        this.bsu = bsu;
        this.bsv = bsv;
        this.symbol = SpecialChars.WailaStyle + SpecialChars.WailaIcon + symbol;
    }
    
    public static IconUI bySymbol(final String s) {
        final IconUI iconUI = IconUI.lk.get(s);
        if (iconUI == null) {
            return IconUI.lk.get("x");
        }
        return IconUI.lk.get(s);
    }
    
    static {
        lk = new HashMap<String, IconUI>();
        for (final IconUI icon : values()) {
            IconUI.lk.put(icon.symbol, icon);
        }
    }
}
