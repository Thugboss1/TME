// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.entity;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;

public class EntitySit extends Entity
{
    public EntitySit(final World world, final double x, final double y, final double z) {
        super(world);
        this.field_70145_X = true;
        this.field_70156_m = true;
        this.field_70130_N = 0.0f;
        this.field_70131_O = 0.0f;
        this.func_70107_b(x, y, z);
    }
    
    public EntitySit(final World world) {
        super(world);
        this.field_70145_X = true;
        this.field_70156_m = true;
        this.field_70130_N = 0.0f;
        this.field_70131_O = 0.0f;
    }
    
    public boolean func_70104_M() {
        return false;
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (!this.field_70170_p.field_72995_K && !this.func_184207_aI()) {
            this.func_70106_y();
        }
    }
    
    public double func_70042_X() {
        return 0.0;
    }
    
    protected boolean isAIEnabled() {
        return false;
    }
    
    protected void func_70088_a() {
    }
    
    protected void func_70037_a(final NBTTagCompound nbt) {
    }
    
    protected void func_70014_b(final NBTTagCompound nbt) {
    }
}
