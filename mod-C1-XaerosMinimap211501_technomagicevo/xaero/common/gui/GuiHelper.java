// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import xaero.common.settings.ModOptions;
import xaero.common.IXaeroMinimap;

public abstract class GuiHelper
{
    protected IXaeroMinimap modMain;
    
    public GuiHelper(final IXaeroMinimap modMain) {
        this.modMain = modMain;
    }
    
    public void openSettingsGui(final ModOptions returnModOptions) {
        final GuiScreen current = Minecraft.func_71410_x().field_71462_r;
        final GuiScreen currentEscScreen = (current instanceof ScreenBase) ? ((ScreenBase)current).escape : null;
    }
    
    public void openMinimapSettingsFromScreen(final GuiScreen parent, final GuiScreen escScreen) {
        Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiMinimapMain(this.modMain, parent, escScreen));
    }
    
    public abstract void openInterfaceSettings(final int p0);
    
    public abstract void onResetCancel(final GuiScreen p0, final GuiScreen p1);
    
    public abstract MyOptions getMyOptions();
    
    public abstract void openMainSettingsFromScreen(final GuiScreen p0, final GuiScreen p1);
}
