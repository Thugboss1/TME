// 
// Decompiled by Procyon v0.6.0
// 

package forestry.climatology.blocks;

import net.minecraft.item.ItemBlock;
import forestry.core.items.ItemBlockForestry;
import forestry.core.blocks.BlockRegistry;

public class BlockRegistryClimatology extends BlockRegistry
{
    public final BlockHabitatFormer habitatformer;
    
    public BlockRegistryClimatology() {
        this.registerBlock(this.habitatformer = new BlockHabitatFormer(), new ItemBlockForestry<Object>(this.habitatformer), "habitat_former");
    }
}
