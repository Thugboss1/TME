// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import net.minecraft.util.math.BlockPos;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import com.rwtema.extrautils2.power.IWorldPowerMultiplier;
import com.rwtema.extrautils2.power.IPower;
import net.minecraft.util.ITickable;

public class TilePowerOverload extends XUTile implements ITickable, IPower
{
    public float getPower() {
        return 1.0E9f;
    }
    
    public IWorldPowerMultiplier getMultiplier() {
        return IWorldPowerMultiplier.CONSTANT;
    }
    
    public int frequency() {
        return 0;
    }
    
    public void powerChanged(final boolean powered) {
    }
    
    @Nullable
    public World world() {
        return this.field_145850_b;
    }
    
    @Nonnull
    public String getName() {
        return this.getBlockState().getUnlocalizedName();
    }
    
    @Nullable
    public BlockPos getLocation() {
        return this.func_174877_v();
    }
    
    public void func_73660_a() {
    }
}
