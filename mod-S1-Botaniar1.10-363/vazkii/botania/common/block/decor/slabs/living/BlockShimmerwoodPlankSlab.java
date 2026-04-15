// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.slabs.living;

import vazkii.botania.common.block.ModFluffBlocks;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.SoundType;
import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.common.block.decor.slabs.BlockLivingSlab;

public class BlockShimmerwoodPlankSlab extends BlockLivingSlab
{
    public BlockShimmerwoodPlankSlab(final boolean full) {
        super(full, ModBlocks.shimmerwoodPlanks.func_176223_P());
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185848_a);
    }
    
    @Override
    public BlockSlab getFullBlock() {
        return (BlockSlab)ModFluffBlocks.shimmerwoodPlankSlabFull;
    }
    
    @Override
    public BlockSlab getSingleBlock() {
        return (BlockSlab)ModFluffBlocks.shimmerwoodPlankSlab;
    }
}
