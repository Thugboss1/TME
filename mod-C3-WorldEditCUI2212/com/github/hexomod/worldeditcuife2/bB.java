// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;

public class bB extends BlockPos
{
    public bB(final int x, final int y, final int z) {
        super(x, y, z);
    }
    
    public bB(final double x, final double y, final double z) {
        super(x, y, z);
    }
    
    public bB(final Entity source) {
        super(source);
    }
    
    public bB(final Vec3d vec) {
        super(vec);
    }
    
    public bB(final Vec3i source) {
        super(source);
    }
    
    public static bB a(final BlockPos blockPos) {
        return (blockPos == null) ? null : new bB((Vec3i)blockPos);
    }
    
    public static bB a(final Vec3i vec) {
        return (vec == null) ? null : new bB(vec);
    }
    
    public static bB a(final Vec3d vec) {
        return (vec == null) ? null : new bB(vec);
    }
    
    public Vec3i a() {
        return (Vec3i)this;
    }
    
    public Vec3i b() {
        return (Vec3i)this.func_177982_a(1, 1, 1);
    }
    
    public Vec3d c() {
        return new Vec3d((Vec3i)this);
    }
    
    public Vec3d d() {
        return new Vec3d((Vec3i)this).func_72441_c(1.0, 1.0, 1.0);
    }
    
    public Vec3d e() {
        return new Vec3d(this.func_177958_n() + 0.5, this.func_177956_o() + 0.5, this.func_177952_p() + 0.5);
    }
    
    public AxisAlignedBB f() {
        final WorldClient theWorld = Minecraft.func_71410_x().field_71441_e;
        final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        return theWorld.func_180495_p((BlockPos)this).func_185900_c((IBlockAccess)theWorld, (BlockPos)this).func_186670_a((BlockPos)this);
    }
    
    public static AxisAlignedBB a(final int x, final int y, final int z) {
        return new bB(x, y, z).f();
    }
    
    public static AxisAlignedBB b(final BlockPos pos) {
        return a(pos).f();
    }
}
