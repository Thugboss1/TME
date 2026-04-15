// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.Teleporter;

public class DummyTeleporter extends Teleporter
{
    private final double x;
    private final double y;
    private final double z;
    private final float pitch;
    private final float yaw;
    
    public DummyTeleporter(final WorldServer world, final double x, final double y, final double z, final float pitch, final float yaw) {
        super(world);
        this.x = x;
        this.y = y;
        this.z = z;
        this.pitch = pitch;
        this.yaw = yaw;
    }
    
    public void placeEntity(final World world, final Entity entity, final float suggestedYaw) {
        if (entity instanceof EntityPlayerMP) {
            ((EntityPlayerMP)entity).field_71135_a.func_147364_a(this.x, this.y, this.z, this.yaw, this.pitch);
        }
        else {
            entity.func_70012_b(this.x, this.y, this.z, this.yaw, this.pitch);
        }
        entity.func_70034_d(this.yaw);
    }
}
