// 
// Decompiled by Procyon v0.6.0
// 

package xaero.minimap.controls;

import net.minecraft.client.gui.GuiScreen;
import xaero.common.gui.GuiMinimapMain;
import xaero.common.gui.ScreenBase;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import xaero.common.XaeroMinimapSession;
import xaero.common.IXaeroMinimap;
import xaero.common.controls.ControlsHandler;

public class MinimapControlsHandler extends ControlsHandler
{
    public MinimapControlsHandler(final IXaeroMinimap modMain, final XaeroMinimapSession minimapSession) {
        super(modMain, minimapSession);
    }
    
    @Override
    public void keyDownPre(final KeyBinding kb) {
        if (kb == MinimapControlsRegister.keyBindSettings) {
            final GuiScreen current = Minecraft.func_71410_x().field_71462_r;
            final GuiScreen currentEscScreen = (current instanceof ScreenBase) ? ((ScreenBase)current).escape : null;
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiMinimapMain(this.modMain, current, currentEscScreen));
        }
    }
}
