// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.world;

import com.creativemd.creativecore.common.utils.math.vec.VecOrigin;
import net.minecraft.world.IWorldEventListener;
import javax.vecmath.Vector3d;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.World;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.profiler.Profiler;
import net.minecraftforge.fml.server.FMLServerHandler;
import net.minecraft.world.DimensionType;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.storage.WorldInfo;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;
import net.minecraft.world.GameType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.common.utils.math.vec.IVecOrigin;
import net.minecraft.server.MinecraftServer;

public class FakeWorld extends CreativeWorld
{
    public MinecraftServer server;
    public IVecOrigin origin;
    @SideOnly(Side.CLIENT)
    public boolean shouldRender;
    
    public static FakeWorld createFakeWorld(final String name, final boolean isRemote) {
        final WorldInfo info = new WorldInfo(new WorldSettings(-1L, GameType.NOT_SET, false, false, WorldType.field_180271_f), name);
        final SaveHandlerFake saveHandler = new SaveHandlerFake(info);
        final WorldProvider provider = new WorldProvider() {
            public DimensionType func_186058_p() {
                return DimensionType.OVERWORLD;
            }
            
            public boolean func_186056_c(final int x, final int z) {
                return !this.field_76579_a.func_72916_c(x, z) || !this.field_76579_a.field_73011_w.func_186058_p().shouldLoadSpawn();
            }
        };
        if (!isRemote) {
            return new FakeWorldServer(FMLServerHandler.instance().getServer(), info, provider, isRemote);
        }
        return new FakeWorld(null, info, provider, isRemote);
    }
    
    protected FakeWorld(final MinecraftServer server, final WorldInfo info, final WorldProvider provider, final boolean isRemote) {
        super((ISaveHandler)new SaveHandlerFake(info), info, provider, new Profiler(), isRemote);
        provider.func_76558_a((World)this);
        this.field_73020_y = this.func_72970_h();
        this.server = server;
    }
    
    public MinecraftServer func_73046_m() {
        return this.server;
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
        for (int i = 0; i < this.field_73021_x.size(); ++i) {
            this.field_73021_x.get(i).func_190570_a(p_190523_1_, false, true, pos.x, pos.y, pos.z, p_190523_8_, p_190523_10_, p_190523_12_, p_190523_14_);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_175682_a(final EnumParticleTypes particleType, final boolean ignoreRange, final double xCoord, final double yCoord, final double zCoord, final double xSpeed, final double ySpeed, final double zSpeed, final int... parameters) {
        final Vector3d pos = new Vector3d(xCoord, yCoord, zCoord);
        this.origin.transformPointToWorld(pos);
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
    
    public void setOrigin(final Vector3d vec) {
        this.origin = new VecOrigin(vec);
    }
    
    public boolean hasParent() {
        return false;
    }
    
    public World getParent() {
        return null;
    }
    
    public World getRealWorld() {
        return null;
    }
}
