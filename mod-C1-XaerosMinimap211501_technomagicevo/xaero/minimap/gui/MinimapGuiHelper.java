// 
// Decompiled by Procyon v0.6.0
// 

package xaero.minimap.gui;

import xaero.common.gui.GuiSettings;
import xaero.common.gui.MyOptions;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.gui.GuiMinimapMain;
import xaero.common.gui.GuiEditMode;
import xaero.common.gui.ScreenBase;
import net.minecraft.client.Minecraft;
import xaero.common.IXaeroMinimap;
import xaero.common.gui.GuiHelper;

public class MinimapGuiHelper extends GuiHelper
{
    public MinimapGuiHelper(final IXaeroMinimap modMain) {
        super(modMain);
    }
    
    @Override
    public void openInterfaceSettings(final int i) {
        final GuiScreen current = Minecraft.func_71410_x().field_71462_r;
        final GuiScreen currentEscScreen = (current instanceof ScreenBase) ? ((ScreenBase)current).escape : null;
        switch (i) {
            case 4: {
                if (current instanceof GuiEditMode) {
                    final GuiEditMode currentGuiSettings = (GuiEditMode)current;
                    final GuiScreen parent = currentGuiSettings.parent;
                    Minecraft.func_71410_x().func_147108_a((parent instanceof GuiMinimapMain) ? parent : new GuiMinimapMain(this.modMain, current, currentEscScreen));
                    break;
                }
                break;
            }
        }
    }
    
    @Override
    public void onResetCancel(final GuiScreen parent, final GuiScreen escScreen) {
        Minecraft.func_71410_x().func_147108_a(parent);
    }
    
    @Override
    public MyOptions getMyOptions() {
        return new MyOptions("gui.xaero_minimap_settings", new GuiMinimapMain(this.modMain, Minecraft.func_71410_x().field_71462_r, null), null, Minecraft.func_71410_x().field_71474_y);
    }
    
    @Override
    public void openMainSettingsFromScreen(final GuiScreen parent, final GuiScreen escScreen) {
        this.openMinimapSettingsFromScreen(parent, escScreen);
    }
}
