// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.dispenser;

import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.api.wand.IWandable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDispenser;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;

public class BehaviourWand extends BehaviorDefaultDispenseItem
{
    @Nonnull
    protected ItemStack func_82487_b(final IBlockSource source, final ItemStack par2ItemStack) {
        final World world = source.func_82618_k();
        final EnumFacing facing = (EnumFacing)world.func_180495_p(source.func_180699_d()).func_177229_b((IProperty)BlockDispenser.field_176441_a);
        final BlockPos pos = source.func_180699_d().func_177972_a(facing);
        final Block block = world.func_180495_p(pos).func_177230_c();
        if (block instanceof IWandable) {
            ((IWandable)block).onUsedByWand(null, par2ItemStack, world, pos, facing.func_176734_d());
            return par2ItemStack;
        }
        return super.func_82487_b(source, par2ItemStack);
    }
}
