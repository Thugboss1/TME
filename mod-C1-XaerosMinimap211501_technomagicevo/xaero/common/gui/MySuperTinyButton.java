// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import xaero.common.settings.ModOptions;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class MySuperTinyButton extends GuiButton
{
    private final ModOptions modOptions;
    
    public MySuperTinyButton(final int par1, final int par2, final int par3, final String par4Str) {
        this(par1, par2, par3, null, par4Str);
    }
    
    public MySuperTinyButton(final int par1, final int par2, final int par3, final int par4, final int par5, final String par6Str) {
        super(par1, par2, par3, par4, par5, par6Str);
        this.modOptions = null;
    }
    
    public MySuperTinyButton(final int par1, final int par2, final int par3, final ModOptions par4EnumOptions, final String par5Str) {
        super(par1, par2, par3, 50, 20, par5Str);
        this.modOptions = par4EnumOptions;
    }
    
    public ModOptions returnModOptions() {
        return this.modOptions;
    }
}
