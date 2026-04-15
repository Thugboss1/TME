// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.util;

import net.minecraft.world.gen.structure.template.TemplateManager;
import java.io.File;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.storage.IPlayerFileData;
import net.minecraft.nbt.NBTTagCompound;
import java.io.IOException;
import net.minecraft.world.chunk.storage.IChunkLoader;
import net.minecraft.world.MinecraftException;
import net.minecraft.world.DimensionType;
import net.minecraft.world.WorldType;
import net.minecraft.world.GameType;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.profiler.Profiler;
import net.minecraftforge.common.capabilities.CapabilityDispatcher;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.storage.WorldInfo;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.World;

public class FakeClientWorld extends World
{
    public static final WorldSettings worldSettings;
    public static final WorldInfo worldInfo;
    public static final FakeSaveHandler saveHandler;
    public static final WorldProvider worldProvider;
    private CapabilityDispatcher capabilities;
    
    public FakeClientWorld() {
        super((ISaveHandler)FakeClientWorld.saveHandler, FakeClientWorld.worldInfo, FakeClientWorld.worldProvider, new Profiler(), true);
        this.capabilities = ForgeEventFactory.gatherCapabilities((World)this, (ICapabilityProvider)null);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        return (T)((this.capabilities == null) ? null : this.capabilities.getCapability((Capability)capability, facing));
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return this.capabilities != null && this.capabilities.hasCapability((Capability)capability, facing);
    }
    
    protected IChunkProvider func_72970_h() {
        return (IChunkProvider)new IChunkProvider() {
            @Nullable
            public Chunk func_186026_b(final int x, final int z) {
                return null;
            }
            
            public Chunk func_186025_d(final int x, final int z) {
                return null;
            }
            
            public boolean func_73156_b() {
                return false;
            }
            
            public String func_73148_d() {
                return null;
            }
            
            public boolean func_191062_e(final int p_191062_1_, final int p_191062_2_) {
                return false;
            }
        };
    }
    
    protected boolean func_175680_a(final int x, final int z, final boolean allowEmpty) {
        return false;
    }
    
    static {
        worldSettings = new WorldSettings(0L, GameType.SURVIVAL, true, false, WorldType.field_77137_b);
        worldInfo = new WorldInfo(FakeClientWorld.worldSettings, "just_enough_resources_fake");
        saveHandler = new FakeSaveHandler();
        worldProvider = new WorldProvider() {
            public DimensionType func_186058_p() {
                return DimensionType.OVERWORLD;
            }
            
            public long getWorldTime() {
                return FakeClientWorld.worldInfo.func_76073_f();
            }
        };
    }
    
    private static class FakeSaveHandler implements ISaveHandler
    {
        public WorldInfo func_75757_d() {
            return FakeClientWorld.worldInfo;
        }
        
        public void func_75762_c() throws MinecraftException {
        }
        
        public IChunkLoader func_75763_a(final WorldProvider provider) {
            return (IChunkLoader)new IChunkLoader() {
                @Nullable
                public Chunk func_75815_a(final World worldIn, final int x, final int z) throws IOException {
                    return null;
                }
                
                public void func_75816_a(final World worldIn, final Chunk chunkIn) throws MinecraftException, IOException {
                }
                
                public void func_75819_b(final World worldIn, final Chunk chunkIn) throws IOException {
                }
                
                public void func_75817_a() {
                }
                
                public void func_75818_b() {
                }
                
                public boolean func_191063_a(final int p_191063_1_, final int p_191063_2_) {
                    return false;
                }
            };
        }
        
        public void func_75755_a(final WorldInfo worldInformation, final NBTTagCompound tagCompound) {
        }
        
        public void func_75761_a(final WorldInfo worldInformation) {
        }
        
        public IPlayerFileData func_75756_e() {
            return (IPlayerFileData)new IPlayerFileData() {
                public void func_75753_a(final EntityPlayer player) {
                }
                
                public NBTTagCompound func_75752_b(final EntityPlayer player) {
                    return new NBTTagCompound();
                }
                
                public String[] func_75754_f() {
                    return new String[0];
                }
            };
        }
        
        public void func_75759_a() {
        }
        
        public File func_75765_b() {
            return null;
        }
        
        public File func_75758_b(final String mapName) {
            return null;
        }
        
        public TemplateManager func_186340_h() {
            return null;
        }
    }
}
