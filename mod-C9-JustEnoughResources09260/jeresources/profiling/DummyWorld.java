// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.profiling;

import net.minecraft.crash.CrashReportCategory;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.ReportedException;
import net.minecraft.crash.CrashReport;
import net.minecraft.util.math.ChunkPos;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.world.biome.Biome;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.ChunkProviderServer;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import java.util.Collections;
import net.minecraft.world.NextTickListEntry;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.block.Block;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.world.World;
import java.util.ArrayList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.common.capabilities.CapabilityDispatcher;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.world.WorldServer;

public class DummyWorld extends WorldServer
{
    public List<Entity> spawnedEntities;
    private CapabilityDispatcher capabilities;
    
    public DummyWorld(final WorldServer world) {
        super((MinecraftServer)Minecraft.func_71410_x().func_71401_C(), world.func_72860_G(), world.func_72912_H(), world.field_73011_w.getDimension(), world.field_72984_F);
        this.spawnedEntities = new ArrayList<Entity>();
        this.field_73011_w.func_76558_a((World)this);
        this.field_73020_y = (IChunkProvider)new DummyChunkProvider(this, this.func_72863_F());
        this.field_193036_D = world.func_193037_A();
        this.capabilities = ForgeEventFactory.gatherCapabilities((World)world, this.field_73011_w.initCapabilities());
    }
    
    public void clearChunks() {
        ((DummyChunkProvider)this.field_73020_y).unloadAllChunks();
    }
    
    public Entity func_73045_a(final int i) {
        return null;
    }
    
    public boolean func_180501_a(final BlockPos pos, final IBlockState newState, final int flags) {
        if (!this.func_175701_a(pos) || !this.func_175667_e(pos)) {
            return false;
        }
        final Chunk chunk = this.func_175726_f(pos);
        final IBlockState blockState = chunk.func_177436_a(pos, newState);
        return blockState != null;
    }
    
    public boolean func_175656_a(final BlockPos pos, final IBlockState state) {
        return this.func_180501_a(pos, state, 3);
    }
    
    public void func_180497_b(final BlockPos pos, final Block blockIn, final int delay, final int priority) {
    }
    
    public void func_175654_a(final BlockPos pos, final Block blockIn, final int delay, final int priority) {
    }
    
    public boolean func_72955_a(final boolean p_72955_1_) {
        return false;
    }
    
    public List<NextTickListEntry> func_175712_a(final StructureBoundingBox structureBB, final boolean p_175712_2_) {
        return Collections.emptyList();
    }
    
    public boolean func_72838_d(final Entity entity) {
        this.spawnedEntities.add(entity);
        return true;
    }
    
    public void func_72835_b() {
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        return (T)((this.capabilities == null) ? null : this.capabilities.getCapability((Capability)capability, facing));
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return this.capabilities != null && this.capabilities.hasCapability((Capability)capability, facing);
    }
    
    private static class DummyChunkProvider extends ChunkProviderServer implements IChunkProvider, IChunkGenerator
    {
        private final World dummyWorld;
        private final IChunkGenerator realChunkGenerator;
        private final IChunkProvider realChunkProvider;
        private boolean allowLoading;
        
        public DummyChunkProvider(final DummyWorld dummyWorld, final ChunkProviderServer chunkProviderServer) {
            super((WorldServer)dummyWorld, chunkProviderServer.field_73247_e, chunkProviderServer.field_186029_c);
            this.allowLoading = true;
            this.dummyWorld = (World)dummyWorld;
            this.realChunkGenerator = chunkProviderServer.field_186029_c;
            this.realChunkProvider = (IChunkProvider)chunkProviderServer;
        }
        
        public void func_180514_a(final Chunk chunkIn, final int x, final int z) {
        }
        
        public boolean func_193414_a(final World worldIn, final String structureName, final BlockPos pos) {
            return false;
        }
        
        public String func_73148_d() {
            return "Dummy";
        }
        
        public List<Biome.SpawnListEntry> func_177458_a(final EnumCreatureType creatureType, final BlockPos pos) {
            return null;
        }
        
        public void func_185931_b(final int x, final int z) {
            this.allowLoading = false;
            this.realChunkGenerator.func_185931_b(x, z);
            GameRegistry.generateWorld(x, z, this.dummyWorld, (IChunkGenerator)this, (IChunkProvider)this);
            this.allowLoading = true;
        }
        
        public Chunk func_186026_b(final int x, final int z) {
            final long chunkKey = ChunkPos.func_77272_a(x, z);
            return (Chunk)this.field_73244_f.get(chunkKey);
        }
        
        public void unloadAllChunks() {
            this.field_73244_f.clear();
        }
        
        public boolean func_186027_a(final boolean all) {
            return true;
        }
        
        public Chunk func_185932_a(final int x, final int z) {
            final long chunkKey = ChunkPos.func_77272_a(x, z);
            Chunk chunk = (Chunk)this.field_73244_f.get(chunkKey);
            if (chunk != null) {
                return chunk;
            }
            if (!this.allowLoading) {
                return (Chunk)new EmptyChunkJER(this.dummyWorld, x, z);
            }
            try {
                chunk = this.realChunkGenerator.func_185932_a(x, z);
            }
            catch (final Throwable throwable) {
                final CrashReport crashreport = CrashReport.func_85055_a(throwable, "Exception generating new chunk");
                final CrashReportCategory crashreportcategory = crashreport.func_85058_a("Chunk to be generated");
                crashreportcategory.func_71507_a("Location", (Object)String.format("%d,%d", x, z));
                crashreportcategory.func_71507_a("Generator", (Object)this.realChunkProvider.func_73148_d());
                throw new ReportedException(crashreport);
            }
            this.field_73244_f.put(chunkKey, (Object)chunk);
            this.allowLoading = false;
            MinecraftForge.EVENT_BUS.post((Event)new ChunkEvent.Load(chunk));
            chunk.func_186030_a((IChunkProvider)this, (IChunkGenerator)this);
            this.allowLoading = true;
            return chunk;
        }
        
        public boolean func_185933_a(final Chunk chunkIn, final int x, final int z) {
            return false;
        }
        
        public boolean func_73156_b() {
            return false;
        }
    }
}
