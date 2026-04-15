// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import xaero.common.minimap.MinimapInterface;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;

public abstract class GuiMinimapSettings extends GuiSettings
{
    public GuiMinimapSettings(final IXaeroMinimap modMain, final String screenTitle, final GuiScreen par1Screen, final GuiScreen escScreen) {
        super(modMain, screenTitle, par1Screen, escScreen);
    }
    
    @Override
    public void func_73863_a(final int par1, final int par2, final float par3) {
        super.func_73863_a(par1, par2, par3);
        final MinimapInterface minimapInterface = this.modMain.getInterfaces().getMinimapInterface();
        if (!this.modMain.getSettings().mapSafeMode && minimapInterface.getMinimapFBORenderer().isTriedFBO() && !minimapInterface.getMinimapFBORenderer().isLoadedFBO()) {
            this.func_73732_a(this.field_146289_q, "§4You've been forced into safe mode! :(", this.field_146294_l / 2, 11, 16777215);
        }
    }
}
