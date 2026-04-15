// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.utils;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;

public class BlockHelper
{
    @SideOnly(Side.CLIENT)
    public static String getBlockName(final BlockPos pos, final World world) {
        final IBlockState state = world.func_180495_p(pos);
        ItemStack stack;
        try {
            final RayTraceResult result = new RayTraceResult(RayTraceResult.Type.BLOCK, Vec3d.field_186680_a, EnumFacing.UP, pos);
            stack = state.func_177230_c().getPickBlock(state, result, world, pos, (EntityPlayer)Minecraft.func_71410_x().field_71439_g);
        }
        catch (final Throwable ignored) {
            stack = state.func_177230_c().func_185473_a(world, pos, state);
        }
        final String name = "Unknown";
        if (!stack.func_190926_b()) {
            return I18n.func_135052_a(stack.func_77977_a() + ".name", new Object[0]);
        }
        return name;
    }
}
