// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.slabs.living;

import vazkii.botania.common.block.ModFluffBlocks;
import net.minecraft.block.BlockSlab;
import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.common.block.decor.slabs.BlockLivingSlab;

public class BlockLivingwoodSlab extends BlockLivingSlab
{
    public BlockLivingwoodSlab(final boolean full) {
        super(full, ModBlocks.livingwood.func_176223_P());
        this.func_149711_c(2.0f);
    }
    
    @Override
    public BlockSlab getFullBlock() {
        return (BlockSlab)ModFluffBlocks.livingwoodSlabFull;
    }
    
    @Override
    public BlockSlab getSingleBlock() {
        return (BlockSlab)ModFluffBlocks.livingwoodSlab;
    }
}
