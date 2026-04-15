// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import java.io.IOException;
import xaero.common.XaeroMinimapSession;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;
import net.minecraft.client.gui.GuiYesNo;

public class GuiReset extends GuiYesNo
{
    private IXaeroMinimap modMain;
    private GuiScreen parent;
    private GuiScreen escScreen;
    
    public GuiReset(final IXaeroMinimap modMain, final GuiScreen parent, final GuiScreen escScreen) {
        super((GuiYesNoCallback)null, I18n.func_135052_a("gui.xaero_reset_message", new Object[0]), I18n.func_135052_a("gui.xaero_reset_message2", new Object[0]), 0);
        this.modMain = modMain;
        this.parent = parent;
        this.escScreen = escScreen;
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        switch (button.field_146127_k) {
            case 0: {
                final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
                if (minimapSession != null) {
                    minimapSession.getMinimapProcessor().setToResetImage(true);
                }
                this.modMain.resetSettings();
                this.modMain.getSettings().saveSettings();
                this.modMain.getInterfaces().getMinimapInterface().getMinimapFBORenderer().resetEntityIcons();
            }
            case 1: {
                this.modMain.getGuiHelper().onResetCancel(this.parent, this.escScreen);
                break;
            }
        }
    }
}
