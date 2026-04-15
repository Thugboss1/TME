// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.quartz;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.common.block.ModFluffBlocks;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import vazkii.botania.common.block.decor.stairs.BlockModStairs;

public class BlockSpecialQuartzStairs extends BlockModStairs
{
    public BlockSpecialQuartzStairs(final Block source) {
        super(source.func_176223_P(), "quartzStairs" + ((BlockSpecialQuartz)source).type);
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return (this == ModFluffBlocks.elfQuartzStairs) ? LexiconData.elvenResources : super.getEntry(world, pos, player, lexicon);
    }
}
