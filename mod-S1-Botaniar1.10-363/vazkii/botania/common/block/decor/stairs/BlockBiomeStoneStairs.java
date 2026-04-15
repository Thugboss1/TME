// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.stairs;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;

public class BlockBiomeStoneStairs extends BlockLivingStairs
{
    public BlockBiomeStoneStairs(final IBlockState state) {
        super(state);
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.marimorphosis;
    }
}
