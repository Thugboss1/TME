// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.api.utils;

import thaumcraft.api.aura.AuraHelper;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IOcasionalPositionedEvent
{
    public static final IOcasionalPositionedEvent DAWN = (worldIn, pos, state, random) -> {
        final float flux = AuraHelper.getFlux(worldIn, pos);
        final float drainFlux = Math.min(flux, random.nextFloat() * 0.1f);
        if (drainFlux > 0.0f) {
            AuraHelper.drainFlux(worldIn, pos, drainFlux, false);
            if (random.nextInt(64) == 0) {
                AuraHelper.polluteAura(worldIn, pos, 2.0f * random.nextFloat(), true);
            }
        }
        return;
    };
    public static final IOcasionalPositionedEvent TWILIGHT = (worldIn, pos, state, random) -> {
        final float targetFlux = AuraHelper.getAuraBase(worldIn, pos) * 1.25f;
        final float charge = Math.max(0.0f, Math.min(0.1f, targetFlux - AuraHelper.getFlux(worldIn, pos)));
        if (charge > 0.0f) {
            AuraHelper.polluteAura(worldIn, pos, charge, true);
            if (random.nextInt(8) == 0) {
                AuraHelper.polluteAura(worldIn, pos, 4.0f * random.nextFloat(), true);
            }
        }
    };
    
    void updateTick(final World p0, final BlockPos p1, final IBlockState p2, final Random p3);
}
