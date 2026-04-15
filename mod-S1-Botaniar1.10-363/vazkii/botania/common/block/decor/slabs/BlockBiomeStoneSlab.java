// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.slabs;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import vazkii.botania.common.block.ModFluffBlocks;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.state.IBlockState;

public class BlockBiomeStoneSlab extends BlockLivingSlab
{
    final int index;
    
    public BlockBiomeStoneSlab(final boolean full, final IBlockState state, final int index) {
        super(full, state);
        this.index = index;
        this.func_149711_c(1.5f);
        this.func_149752_b(10.0f);
    }
    
    @Override
    public BlockSlab getFullBlock() {
        return (BlockSlab)ModFluffBlocks.biomeStoneFullSlabs[this.index];
    }
    
    @Override
    public BlockSlab getSingleBlock() {
        return (BlockSlab)ModFluffBlocks.biomeStoneSlabs[this.index];
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.marimorphosis;
    }
}
