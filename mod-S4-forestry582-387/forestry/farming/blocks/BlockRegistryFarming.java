// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.blocks;

import net.minecraft.block.Block;
import forestry.farming.items.ItemBlockFarm;
import net.minecraft.item.ItemBlock;
import forestry.core.items.ItemBlockForestry;
import forestry.core.blocks.BlockRegistry;

public class BlockRegistryFarming extends BlockRegistry
{
    public final BlockMushroom mushroom;
    public final BlockFarm farm;
    
    public BlockRegistryFarming() {
        this.registerBlock(this.mushroom = new BlockMushroom(), new ItemBlockForestry<Object>(this.mushroom), "mushroom");
        this.registerBlock(this.farm = new BlockFarm(), new ItemBlockFarm(this.farm), "ffarm");
    }
}
