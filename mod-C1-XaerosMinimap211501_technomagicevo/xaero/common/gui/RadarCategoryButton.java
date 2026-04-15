// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import xaero.common.settings.ModOptions;
import xaero.common.graphics.CursorBox;

public class RadarCategoryButton extends MyTinyButton
{
    private GuiEntityRadarCategories.RadarCategory category;
    
    public RadarCategoryButton(final GuiEntityRadarCategories.RadarCategory category, final CursorBox tooltip, final int par1, final int par2, final int par3, final ModOptions par4EnumOptions, final String par5Str) {
        super(tooltip, par1, par2, par3, par4EnumOptions, par5Str);
        this.category = category;
    }
    
    public RadarCategoryButton(final GuiEntityRadarCategories.RadarCategory category, final CursorBox tooltip, final int par1, final int par2, final int par3, final String par5Str) {
        this(category, tooltip, par1, par2, par3, null, par5Str);
    }
    
    public GuiEntityRadarCategories.RadarCategory getCategory() {
        return this.category;
    }
}
