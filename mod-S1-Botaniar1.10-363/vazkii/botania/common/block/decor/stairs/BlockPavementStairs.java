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
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.common.block.ModFluffBlocks;
import net.minecraft.item.EnumDyeColor;

public class BlockPavementStairs extends BlockLivingStairs
{
    public BlockPavementStairs(final EnumDyeColor color) {
        super(ModFluffBlocks.pavement.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.PAVEMENT_COLOR, (Comparable)color));
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.pavement;
    }
}
