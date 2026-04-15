// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.items.sheets;

import net.ndrei.teslacorelib.MaterialColors;
import kotlin.Metadata;
import net.ndrei.teslacorelib.annotations.AutoRegisterColoredThingy;

@AutoRegisterSheet(configFlags = {})
@AutoRegisterColoredThingy(configFlags = {})
@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003" }, d2 = { "Lnet/ndrei/teslacorelib/items/sheets/LapisSheet;", "Lnet/ndrei/teslacorelib/items/sheets/ColoredSheetItem;", "()V", "tesla-core-lib" })
public final class LapisSheet extends ColoredSheetItem
{
    public static final LapisSheet INSTANCE;
    
    private LapisSheet() {
        super("lapis", MaterialColors.LAPIS.getColor());
    }
    
    static {
        INSTANCE = new LapisSheet();
    }
}
