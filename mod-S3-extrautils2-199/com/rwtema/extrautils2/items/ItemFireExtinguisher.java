// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import javax.annotation.Nonnull;
import java.util.Iterator;
import net.minecraft.util.math.RayTraceResult;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import java.util.LinkedHashSet;
import com.rwtema.extrautils2.utils.PositionPool;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.backend.model.Textures;
import com.rwtema.extrautils2.backend.XUItemFlat;

public class ItemFireExtinguisher extends XUItemFlat
{
    @Override
    public void registerTextures() {
        Textures.register("fire_extinguisher");
    }
    
    @Override
    public int getMaxMetadata() {
        return 0;
    }
    
    @Override
    public String getTexture(@Nullable final ItemStack itemStack, final int renderPass) {
        return "fire_extinguisher";
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase entityIn, final int count) {
        if (!(entityIn instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer playerIn = (EntityPlayer)entityIn;
        final World worldIn = playerIn.field_70170_p;
        if ((count & 0x3) != 0x0 && !worldIn.field_72995_K) {
            return;
        }
        final float pitch = playerIn.field_70125_A;
        final float yaw = playerIn.field_70177_z;
        final double x0 = playerIn.field_70165_t;
        final double y0 = playerIn.field_70163_u + playerIn.func_70047_e();
        final double z0 = playerIn.field_70161_v;
        final Vec3d startPos = new Vec3d(x0, y0, z0);
        final float f2 = MathHelper.func_76134_b(-yaw * 0.017453292f - 3.1415927f);
        final float f3 = MathHelper.func_76126_a(-yaw * 0.017453292f - 3.1415927f);
        final float f4 = -MathHelper.func_76134_b(-pitch * 0.017453292f);
        final float dy = MathHelper.func_76126_a(-pitch * 0.017453292f);
        final float dx = f3 * f4;
        final float dz = f2 * f4;
        if (worldIn.field_72995_K) {
            final Random r = worldIn.field_73012_v;
            for (int i = 0; i < 10; ++i) {
                worldIn.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, x0, (playerIn.field_70163_u + 2.0 * y0) / 3.0, z0, dx + r.nextGaussian() * 0.2, dy + r.nextGaussian() * 0.2, dz + r.nextGaussian() * 0.2, new int[0]);
            }
            return;
        }
        double reach = 8.0;
        Vec3d finalPos = startPos.func_72441_c(dx * reach, dy * reach, dz * reach);
        final RayTraceResult rayTraceResult = worldIn.func_147447_a(startPos, finalPos, false, true, true);
        if (rayTraceResult != null) {
            finalPos = rayTraceResult.field_72307_f;
            reach = finalPos.func_72438_d(startPos);
        }
        final PositionPool pool = new PositionPool();
        final LinkedHashSet<BlockPos> positions = new LinkedHashSet<BlockPos>();
        BlockPos prevPos = null;
        for (double t = 0.0; t <= reach; t += 0.5) {
            final BlockPos p = pool.getPos((int)Math.round(startPos.field_72450_a + t * dx), (int)Math.round(startPos.field_72448_b + t * dy), (int)Math.round(startPos.field_72449_c + t * dz));
            if (prevPos != p) {
                prevPos = p;
                for (int x2 = -2; x2 <= 2; ++x2) {
                    for (int y2 = -2; y2 <= 2; ++y2) {
                        for (int z2 = -2; z2 <= 2; ++z2) {
                            final BlockPos add = pool.add(p, x2, y2, z2);
                            positions.add(add);
                        }
                    }
                }
            }
        }
        for (final BlockPos position : positions) {
            if (worldIn.func_180495_p(position).func_177230_c() == Blocks.field_150480_ab) {
                worldIn.func_180498_a(playerIn, 1009, position, 0);
                worldIn.func_175698_g(position);
            }
        }
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 32767;
    }
    
    @Override
    public ActionResult<ItemStack> onItemRightClickBase(@Nonnull final ItemStack itemStackIn, final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        playerIn.func_184598_c(hand);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
    }
}
