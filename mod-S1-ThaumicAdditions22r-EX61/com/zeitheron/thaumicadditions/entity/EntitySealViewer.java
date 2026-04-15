// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.entity;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;

public class EntitySealViewer extends Entity
{
    private Minecraft mc;
    private int facing;
    public boolean rendering;
    
    public EntitySealViewer(final World worldIn) {
        super(worldIn);
        this.mc = Minecraft.func_71410_x();
    }
    
    public EntitySealViewer(final World worldIn, final double x, final double y, final double z, EnumFacing facing) {
        super(worldIn);
        this.mc = Minecraft.func_71410_x();
        facing = facing.func_176734_d();
        this.facing = facing.ordinal();
        this.field_70145_X = true;
        this.field_70131_O = 0.001f;
        this.field_70130_N = 0.001f;
        this.setPositionConsideringRotation(x, y, z, facing.ordinal());
    }
    
    protected void func_70088_a() {
    }
    
    @SideOnly(Side.CLIENT)
    public void func_70071_h_() {
        this.setPositionConsideringRotation(this.field_70165_t - 0.5, this.field_70163_u - 0.5, this.field_70161_v - 0.5, this.facing);
    }
    
    protected void func_70037_a(final NBTTagCompound tagCompund) {
    }
    
    public void setPositionConsideringRotation(final double x, final double y, final double z, final int rotation) {
        float yaw = 0.0f;
        float pitch = 0.0f;
        switch (rotation) {
            case 0: {
                pitch = -90.0f;
                break;
            }
            case 1: {
                pitch = 90.0f;
                break;
            }
            case 2: {
                yaw = 0.0f;
                break;
            }
            case 3: {
                yaw = 180.0f;
                break;
            }
            case 4: {
                yaw = 90.0f;
                break;
            }
            case 5: {
                yaw = 270.0f;
                break;
            }
        }
        this.func_70107_b(x + 0.5, y + 0.5, z + 0.5);
        this.field_70177_z = 360.0f - yaw;
        this.field_70125_A = pitch;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean shouldRenderInPass(final int pass) {
        return false;
    }
    
    protected void func_70014_b(final NBTTagCompound tagCompound) {
    }
}
