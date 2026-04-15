// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.dispenser;

import javax.annotation.Nonnull;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import vazkii.botania.common.entity.EntityPoolMinecart;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDispenser;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;

public class BehaviourPoolMinecart extends BehaviorDefaultDispenseItem
{
    @Nonnull
    public ItemStack func_82487_b(final IBlockSource source, final ItemStack stack) {
        final World world = source.func_82618_k();
        final EnumFacing enumfacing = (EnumFacing)world.func_180495_p(source.func_180699_d()).func_177229_b((IProperty)BlockDispenser.field_176441_a);
        final double d0 = source.func_82615_a() + enumfacing.func_82601_c() * 1.125f;
        final double d2 = source.func_82617_b() + enumfacing.func_96559_d() * 1.125f;
        final double d3 = source.func_82616_c() + enumfacing.func_82599_e() * 1.125f;
        final BlockPos pos = source.func_180699_d().func_177972_a(enumfacing);
        final IBlockState state = world.func_180495_p(pos);
        double d4;
        if (BlockRailBase.func_176563_d(state)) {
            d4 = 0.0;
        }
        else {
            if (state.func_185904_a() != Material.field_151579_a || !BlockRailBase.func_176563_d(world.func_180495_p(pos.func_177977_b()))) {
                return super.func_82487_b(source, stack);
            }
            d4 = -1.0;
        }
        final EntityMinecart entityminecart = new EntityPoolMinecart(world, d0, d2 + d4, d3);
        if (stack.func_82837_s()) {
            entityminecart.func_96094_a(stack.func_82833_r());
        }
        world.func_72838_d((Entity)entityminecart);
        stack.func_77979_a(1);
        return stack;
    }
    
    protected void func_82485_a(final IBlockSource source) {
        source.func_82618_k().func_175718_b(1000, source.func_180699_d(), 0);
    }
}
