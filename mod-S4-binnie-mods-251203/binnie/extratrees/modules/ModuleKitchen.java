// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.modules;

import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import forestry.api.modules.ForestryModule;
import binnie.core.modules.BlankModule;

@ForestryModule(moduleID = "extratrees.kitchen", containerID = "extratrees", name = "Kitchen", unlocalizedDescription = "extratrees.module.kitchen")
public class ModuleKitchen extends BlankModule
{
    public static Block blockKitchen;
    
    public ModuleKitchen() {
        super("extratrees", "extratrees.core");
    }
    
    public void registerItemsAndBlocks() {
    }
    
    static {
        ModuleKitchen.blockKitchen = Blocks.field_150350_a;
    }
}
