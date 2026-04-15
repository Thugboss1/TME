// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.common;

import net.minecraft.nbt.NBTTagList;
import gnu.trove.map.hash.TObjectIntHashMap;
import gnu.trove.set.hash.TIntHashSet;
import net.minecraft.util.ResourceLocation;
import gnu.trove.map.TObjectIntMap;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.nbt.NBTTagCompound;
import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.FileInputStream;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import java.io.File;

public class WorldIDCleanup
{
    private final TinyRegistry BLOCKS;
    
    public WorldIDCleanup(final File worldDirectory) throws Exception {
        this.BLOCKS = new TinyRegistry(ForgeRegistries.BLOCKS, "minecraft:blocks");
        final File levelFile = new File(worldDirectory, "level.dat");
        if (!levelFile.exists()) {
            throw new Exception("Invalid world directory!");
        }
        final NBTTagCompound levelData = CompressedStreamTools.func_74796_a((InputStream)new FileInputStream(levelFile));
        if (!levelData.func_74764_b("FML")) {
            throw new Exception("Non-Forge level.dat!");
        }
        final NBTTagCompound levelData2 = levelData.func_74775_l("FML");
        if (!levelData2.func_74764_b("Registries")) {
            throw new Exception("Corrupt level.dat!");
        }
        final NBTTagCompound registriesCompound = levelData2.func_74775_l("Registries");
        if (registriesCompound.func_74764_b(this.BLOCKS.name)) {
            this.BLOCKS.add(registriesCompound.func_74775_l(this.BLOCKS.name));
        }
    }
    
    public void cleanup() {
    }
    
    public static class TinyRegistry
    {
        private final IForgeRegistry parent;
        private final TObjectIntMap<ResourceLocation> map;
        private final TIntHashSet idsInUse;
        private final String name;
        
        public TinyRegistry(final IForgeRegistry parent, final String name) {
            this.map = (TObjectIntMap<ResourceLocation>)new TObjectIntHashMap();
            this.idsInUse = new TIntHashSet();
            this.parent = parent;
            this.name = name;
        }
        
        public String getName() {
            return this.name;
        }
        
        private void add(final NBTTagCompound compound) {
            final NBTTagList list = compound.func_150295_c("ids", 10);
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final NBTTagCompound c = list.func_150305_b(i);
                if (c.func_74764_b("K") && c.func_74764_b("V")) {
                    this.add(new ResourceLocation(c.func_74779_i("K")), c.func_74762_e("V"));
                }
            }
        }
        
        private void add(final ResourceLocation location, final int id) {
            this.map.put((Object)location, id);
            if (this.parent.containsKey(location)) {
                this.idsInUse.add(id);
            }
        }
        
        public boolean shouldRemove(final int id) {
            return !this.idsInUse.contains(id);
        }
    }
}
