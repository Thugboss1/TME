// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.gui;

public enum GuiId
{
    SCANNER;
    
    public final int id;
    public static final GuiId[] VALUES;
    
    private GuiId() {
        this.id = this.ordinal();
    }
    
    static {
        VALUES = values();
    }
}
