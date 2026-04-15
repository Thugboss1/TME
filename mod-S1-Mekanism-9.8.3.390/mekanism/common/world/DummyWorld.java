// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.world;

import net.minecraft.world.gen.structure.template.TemplateManager;
import java.io.File;
import net.minecraft.world.storage.IPlayerFileData;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.chunk.storage.IChunkLoader;
import net.minecraft.world.MinecraftException;
import javax.annotation.Nullable;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.storage.WorldInfo;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.profiler.Profiler;
import net.minecraft.world.DimensionType;
import net.minecraft.world.WorldProvider;
import mcp.MethodsReturnNonnullByDefault;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraft.world.World;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class DummyWorld extends World
{
    public DummyWorld() {
        super((ISaveHandler)new DummySaveHandler(), (WorldInfo)new DummyWorldInfo(), (WorldProvider)new WorldProvider() {
            public DimensionType func_186058_p() {
                return DimensionType.OVERWORLD;
            }
        }, new Profiler(), false);
    }
    
    protected IChunkProvider func_72970_h() {
        throw new UnsupportedOperationException();
    }
    
    protected boolean func_175680_a(final int x, final int z, final boolean allowEmpty) {
        return false;
    }
    
    public static class DummyWorldInfo extends WorldInfo
    {
    }
    
    public static class DummySaveHandler implements ISaveHandler
    {
        @Nullable
        public WorldInfo func_75757_d() {
            return null;
        }
        
        public void func_75762_c() throws MinecraftException {
        }
        
        public IChunkLoader func_75763_a(final WorldProvider provider) {
            throw new UnsupportedOperationException();
        }
        
        public void func_75755_a(final WorldInfo worldInformation, final NBTTagCompound tagCompound) {
        }
        
        public void func_75761_a(final WorldInfo worldInformation) {
        }
        
        public IPlayerFileData func_75756_e() {
            throw new UnsupportedOperationException();
        }
        
        public void func_75759_a() {
        }
        
        public File func_75765_b() {
            throw new UnsupportedOperationException();
        }
        
        public File func_75758_b(final String mapName) {
            throw new UnsupportedOperationException();
        }
        
        public TemplateManager func_186340_h() {
            throw new UnsupportedOperationException();
        }
    }
}
