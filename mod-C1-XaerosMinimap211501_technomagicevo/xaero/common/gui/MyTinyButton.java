// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import xaero.common.graphics.CursorBox;
import xaero.common.settings.ModOptions;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class MyTinyButton extends GuiButton
{
    private final ModOptions modOptions;
    private CursorBox tooltip;
    
    public MyTinyButton(final int par1, final int par2, final int par3, final String par4Str) {
        this(null, par1, par2, par3, par4Str);
    }
    
    public MyTinyButton(final CursorBox tooltip, final int par1, final int par2, final int par3, final String par4Str) {
        this(tooltip, par1, par2, par3, null, par4Str);
    }
    
    public MyTinyButton(final int par1, final int par2, final int par3, final int par4, final int par5, final String par6Str) {
        super(par1, par2, par3, par4, par5, par6Str);
        this.modOptions = null;
    }
    
    public MyTinyButton(final int par1, final int par2, final int par3, final ModOptions par4EnumOptions, final String par5Str) {
        this(null, par1, par2, par3, par4EnumOptions, par5Str);
    }
    
    public MyTinyButton(final CursorBox tooltip, final int par1, final int par2, final int par3, final ModOptions par4EnumOptions, final String par5Str) {
        super(par1, par2, par3, 75, 20, par5Str);
        this.modOptions = par4EnumOptions;
        this.tooltip = tooltip;
    }
    
    public ModOptions returnModOptions() {
        return this.modOptions;
    }
    
    public CursorBox getTooltip() {
        return this.tooltip;
    }
}
