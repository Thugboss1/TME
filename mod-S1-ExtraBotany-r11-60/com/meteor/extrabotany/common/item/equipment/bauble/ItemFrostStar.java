// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.bauble;

import baubles.api.BaubleType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLiquid;
import net.minecraft.init.Blocks;
import net.minecraft.block.material.Material;
import net.minecraft.world.World;
import java.util.Iterator;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.enchantment.EnchantmentFrostWalker;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;

public class ItemFrostStar extends ItemBauble
{
    private static final int RANGE = 6;
    
    public ItemFrostStar() {
        super("froststar");
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase entity) {
        super.onWornTick(stack, entity);
        if (!entity.field_70170_p.field_72995_K) {
            final boolean lastOnGround = entity.field_70122_E;
            entity.field_70122_E = true;
            EnchantmentFrostWalker.func_185266_a(entity, entity.field_70170_p, new BlockPos((Entity)entity), 4);
            freezeLava(entity, entity.field_70170_p, new BlockPos((Entity)entity), 4);
            entity.field_70122_E = lastOnGround;
            for (final EntityLivingBase living : entity.func_130014_f_().func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(entity.func_180425_c().func_177982_a(-6, -6, -6), entity.func_180425_c().func_177982_a(7, 7, 7)))) {
                if (living.func_174827_a((EntityPlayerMP)entity) && living != entity) {
                    living.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 60, 4));
                }
            }
        }
    }
    
    public static void freezeLava(final EntityLivingBase living, final World worldIn, final BlockPos pos, final int level) {
        if (living.field_70122_E) {
            final float f = (float)Math.min(16, 2 + level);
            final BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos(0, 0, 0);
            for (final BlockPos.MutableBlockPos blockpos$mutableblockpos2 : BlockPos.func_177975_b(pos.func_177963_a((double)(-f), -1.0, (double)(-f)), pos.func_177963_a((double)f, -1.0, (double)f))) {
                if (blockpos$mutableblockpos2.func_177957_d(living.field_70165_t, living.field_70163_u, living.field_70161_v) <= f * f) {
                    blockpos$mutableblockpos.func_181079_c(blockpos$mutableblockpos2.func_177958_n(), blockpos$mutableblockpos2.func_177956_o() + 1, blockpos$mutableblockpos2.func_177952_p());
                    final IBlockState iblockstate = worldIn.func_180495_p((BlockPos)blockpos$mutableblockpos);
                    if (iblockstate.func_185904_a() != Material.field_151579_a) {
                        continue;
                    }
                    final IBlockState iblockstate2 = worldIn.func_180495_p((BlockPos)blockpos$mutableblockpos2);
                    if (iblockstate2.func_185904_a() != Material.field_151587_i || (iblockstate2.func_177230_c() != Blocks.field_150353_l && iblockstate2.func_177230_c() != Blocks.field_150356_k) || (int)iblockstate2.func_177229_b((IProperty)BlockLiquid.field_176367_b) != 0 || !worldIn.func_190527_a(Blocks.field_150343_Z, (BlockPos)blockpos$mutableblockpos2, false, EnumFacing.DOWN, (Entity)null)) {
                        continue;
                    }
                    worldIn.func_175656_a((BlockPos)blockpos$mutableblockpos2, Blocks.field_150343_Z.func_176223_P());
                    worldIn.func_175684_a(blockpos$mutableblockpos2.func_185334_h(), Blocks.field_150343_Z, MathHelper.func_76136_a(living.func_70681_au(), 60, 120));
                }
            }
        }
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.RING;
    }
}
