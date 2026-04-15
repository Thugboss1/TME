// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraft.entity.Entity;
import net.minecraft.world.WorldServer;
import net.minecraft.world.Teleporter;

public class BlankTeleporter extends Teleporter
{
    public BlankTeleporter(final WorldServer worldIn) {
        super(worldIn);
    }
    
    public void func_180266_a(final Entity entityIn, final float rotationYaw) {
        entityIn.field_70159_w = 0.0;
        entityIn.field_70181_x = 0.0;
        entityIn.field_70179_y = 0.0;
    }
    
    public boolean func_85188_a(final Entity entityIn) {
        return true;
    }
}
