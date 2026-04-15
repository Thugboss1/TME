// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting.blocks;

import net.minecraft.item.ItemBlock;
import forestry.core.items.ItemBlockForestry;
import forestry.core.blocks.BlockRegistry;

public class BlockRegistrySorting extends BlockRegistry
{
    public final BlockGeneticFilter filter;
    
    public BlockRegistrySorting() {
        this.registerBlock(this.filter = new BlockGeneticFilter(), new ItemBlockForestry<Object>(this.filter), "genetic_filter");
    }
}
