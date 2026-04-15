// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.modules;

import binnie.extrabees.ExtraBees;
import binnie.extrabees.items.types.EnumHiveFrame;
import forestry.api.modules.ForestryModule;
import binnie.core.modules.BlankModule;

@ForestryModule(moduleID = "extrabees.frames", containerID = "extrabees", name = "Frames", unlocalizedDescription = "extrabees.module.frames")
public class ModuleFrames extends BlankModule
{
    public ModuleFrames() {
        super("extrabees", "extrabees.core");
    }
    
    public void preInit() {
        for (final EnumHiveFrame frame : EnumHiveFrame.values()) {
            ExtraBees.proxy.registerItem(frame.getItem());
        }
    }
    
    public void registerRecipes() {
        EnumHiveFrame.init();
    }
}
