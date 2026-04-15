// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.world;

import com.creativemd.creativecore.common.utils.math.vec.VecOrigin;
import com.creativemd.creativecore.common.utils.math.vec.ChildVecOrigin;
import net.minecraft.world.IWorldEventListener;
import javax.vecmath.Vector3d;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.profiler.Profiler;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.common.utils.math.vec.IVecOrigin;
import net.minecraft.world.World;

public class SubWorld extends CreativeWorld
{
    public World parentWorld;
    public IVecOrigin origin;
    @SideOnly(Side.CLIENT)
    public boolean shouldRender;
    
    public static SubWorld createFakeWorld(final World world) {
        if (world instanceof WorldServer) {
            return new SubWorldServer((WorldServer)world);
        }
        return new SubWorld(world);
    }
    
    protected SubWorld(final World world) {
        super((ISaveHandler)new SaveHandlerFake(world.func_72912_H()), world.func_72912_H(), world.field_73011_w, new Profiler(), world.field_72995_K);
        this.field_73020_y = this.func_72970_h();
        this.parentWorld = world;
    }
    
    public MinecraftServer func_73046_m() {
        return this.parentWorld.func_73046_m();
    }
    
    protected IChunkProvider func_72970_h() {
        return (IChunkProvider)new ChunkProviderFake(this, this.field_73019_z.func_75763_a(this.field_73011_w), (IChunkGenerator)new ChunkGeneratorFake(this));
    }
    
    protected boolean func_175680_a(final int x, final int z, final boolean allowEmpty) {
        return ((ChunkProviderFake)this.func_72863_F()).chunkExists(x, z);
    }
    
    public void func_175688_a(final EnumParticleTypes particleType, final double xCoord, final double yCoord, final double zCoord, final double xSpeed, final double ySpeed, final double zSpeed, final int... parameters) {
        this.spawnParticle(particleType.func_179348_c(), particleType.func_179344_e(), xCoord, yCoord, zCoord, xSpeed, ySpeed, zSpeed, parameters);
    }
    
    public void func_190523_a(final int p_190523_1_, final double p_190523_2_, final double p_190523_4_, final double p_190523_6_, final double p_190523_8_, final double p_190523_10_, final double p_190523_12_, final int... p_190523_14_) {
        final Vector3d pos = new Vector3d(p_190523_2_, p_190523_4_, p_190523_6_);
        this.origin.transformPointToWorld(pos);
        this.parentWorld.func_190523_a(p_190523_1_, pos.x, pos.y, pos.z, p_190523_8_, p_190523_10_, p_190523_12_, p_190523_14_);
        for (int i = 0; i < this.field_73021_x.size(); ++i) {
            this.field_73021_x.get(i).func_190570_a(p_190523_1_, false, true, pos.x, pos.y, pos.z, p_190523_8_, p_190523_10_, p_190523_12_, p_190523_14_);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_175682_a(final EnumParticleTypes particleType, final boolean ignoreRange, final double xCoord, final double yCoord, final double zCoord, final double xSpeed, final double ySpeed, final double zSpeed, final int... parameters) {
        final Vector3d pos = new Vector3d(xCoord, yCoord, zCoord);
        this.origin.transformPointToWorld(pos);
        this.parentWorld.func_175682_a(particleType, ignoreRange, pos.x, pos.y, pos.z, xSpeed, ySpeed, zSpeed, parameters);
        this.spawnParticle(particleType.func_179348_c(), particleType.func_179344_e() || ignoreRange, xCoord, yCoord, zCoord, xSpeed, ySpeed, zSpeed, parameters);
    }
    
    private void spawnParticle(final int particleID, final boolean ignoreRange, final double xCoord, final double yCoord, final double zCoord, final double xSpeed, final double ySpeed, final double zSpeed, final int... parameters) {
        final Vector3d pos = new Vector3d(xCoord, yCoord, zCoord);
        this.origin.transformPointToWorld(pos);
        for (int i = 0; i < this.field_73021_x.size(); ++i) {
            this.field_73021_x.get(i).func_180442_a(particleID, ignoreRange, pos.x, pos.y, pos.z, xSpeed, ySpeed, zSpeed, parameters);
        }
    }
    
    public IVecOrigin getOrigin() {
        return this.origin;
    }
    
    public void setOrigin(final Vector3d center) {
        if (this.parentWorld instanceof IOrientatedWorld) {
            this.origin = new ChildVecOrigin(((IOrientatedWorld)this.parentWorld).getOrigin(), center);
        }
        else {
            this.origin = new VecOrigin(center);
        }
    }
    
    public boolean hasParent() {
        return true;
    }
    
    public World getParent() {
        return this.parentWorld;
    }
    
    public World getRealWorld() {
        if (this.parentWorld instanceof SubWorld) {
            return ((SubWorld)this.parentWorld).getRealWorld();
        }
        return this.parentWorld;
    }
}
