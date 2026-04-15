// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity.gaia;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;

public class EntityDomain extends Entity
{
    public EntityDomain(final World worldIn) {
        super(worldIn);
    }
    
    protected void func_70088_a() {
    }
    
    public void func_70071_h_() {
        if (this.getHostAround().isEmpty()) {
            this.func_70106_y();
        }
    }
    
    private List<EntitySwordDomain> getHostAround() {
        final BlockPos source = this.func_180425_c();
        final float range = 15.0f;
        return this.field_70170_p.func_72872_a((Class)EntitySwordDomain.class, new AxisAlignedBB(source.func_177958_n() + 0.5 - range, source.func_177956_o() + 0.5 - range, source.func_177952_p() + 0.5 - range, source.func_177958_n() + 0.5 + range, source.func_177956_o() + 0.5 + range, source.func_177952_p() + 0.5 + range));
    }
    
    protected void func_70037_a(final NBTTagCompound compound) {
    }
    
    protected void func_70014_b(final NBTTagCompound compound) {
    }
}
