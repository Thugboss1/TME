// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.block.Block;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public class ItemOvergrowthSeed extends ItemMod
{
    public ItemOvergrowthSeed() {
        super("overgrowthSeed");
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float xs, final float ys, final float zs) {
        final IBlockState state = world.func_180495_p(pos);
        if (Item.func_150898_a(state.func_177230_c()) == Items.field_190931_a) {
            return EnumActionResult.PASS;
        }
        final ItemStack blockStack = new ItemStack(state.func_177230_c());
        final int[] oreIDs;
        final int[] ids = oreIDs = OreDictionary.getOreIDs(blockStack);
        for (final int i : oreIDs) {
            final String name = OreDictionary.getOreName(i);
            if (name.equals("grass")) {
                world.func_175718_b(2001, pos, Block.func_176210_f(state));
                world.func_175656_a(pos, ModBlocks.enchantedSoil.func_176223_P());
                player.func_184586_b(hand).func_190918_g(1);
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }
}
