// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.controls;

import java.util.Iterator;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import xaero.common.settings.ModSettings;
import net.minecraft.client.settings.KeyBinding;
import java.util.List;

public class ControlsRegister
{
    public final List<KeyBinding> keybindings;
    public final List<KeyBinding> vanillaKeyBindings;
    
    public ControlsRegister() {
        this.keybindings = Lists.newArrayList((Object[])new KeyBinding[] { ModSettings.keySwitchSet, ModSettings.keyInstantWaypoint, ModSettings.keyToggleSlimes, ModSettings.keyToggleGrid, ModSettings.keyToggleWaypoints, ModSettings.keyToggleMapWaypoints, ModSettings.keyToggleMap, ModSettings.keyLargeMap, ModSettings.keyWaypoints, ModSettings.keyBindZoom, ModSettings.keyBindZoom1, ModSettings.newWaypoint, ModSettings.keyAllSets, ModSettings.keyLightOverlay });
        this.vanillaKeyBindings = new ArrayList<KeyBinding>();
        this.registerKeybindings();
    }
    
    protected void registerKeybindings() {
        for (final KeyBinding kb : this.keybindings) {
            ClientRegistry.registerKeyBinding(kb);
        }
    }
}
