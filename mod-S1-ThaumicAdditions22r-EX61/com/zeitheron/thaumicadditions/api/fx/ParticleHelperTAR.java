// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.api.fx;

import com.zeitheron.hammercore.net.HCNet;
import com.zeitheron.hammercore.utils.NBTUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ParticleHelperTAR
{
    public static void spawnItemCrack(final World world, final double x, final double y, final double z, final double motionX, final double motionY, final double motionZ, final ItemStack stack) {
        HCNet.spawnParticle(world, TARParticleTypes.ITEMSTACK_CRACK, x, y, z, motionX, motionY, motionZ, NBTUtils.toIA(stack.serializeNBT()));
    }
    
    public static void spawnPollution(final World world, final double x, final double y, final double z) {
        HCNet.spawnParticle(world, TARParticleTypes.POLLUTION, x, y, z, 0.0, 0.0, 0.0, new int[0]);
    }
}
