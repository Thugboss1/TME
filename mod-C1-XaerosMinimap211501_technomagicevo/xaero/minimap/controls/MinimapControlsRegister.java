// 
// Decompiled by Procyon v0.6.0
// 

package xaero.minimap.controls;

import net.minecraft.client.settings.KeyBinding;
import xaero.common.controls.ControlsRegister;

public class MinimapControlsRegister extends ControlsRegister
{
    public static KeyBinding keyBindSettings;
    
    @Override
    protected void registerKeybindings() {
        this.keybindings.add(MinimapControlsRegister.keyBindSettings);
        super.registerKeybindings();
    }
    
    static {
        MinimapControlsRegister.keyBindSettings = new KeyBinding("gui.xaero_minimap_settings", 21, "Xaero's Minimap");
    }
}
