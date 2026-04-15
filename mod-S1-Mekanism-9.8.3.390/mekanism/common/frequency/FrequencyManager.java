// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.frequency;

import net.minecraft.nbt.NBTBase;
import java.lang.reflect.Constructor;
import net.minecraft.nbt.NBTTagList;
import mekanism.common.Mekanism;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Arrays;
import io.netty.buffer.ByteBuf;
import mekanism.api.TileNetworkList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.storage.WorldSavedData;
import mekanism.api.Coord4D;
import java.util.Iterator;
import net.minecraft.world.World;
import java.util.HashSet;
import java.util.UUID;
import java.util.Set;
import java.util.List;

public class FrequencyManager
{
    public static final int MAX_FREQ_LENGTH = 16;
    public static final List<Character> SPECIAL_CHARS;
    public static boolean loaded;
    private static Set<FrequencyManager> managers;
    private Set<Frequency> frequencies;
    private FrequencyDataHandler dataHandler;
    private UUID ownerUUID;
    private String name;
    private Class<? extends Frequency> frequencyClass;
    
    public FrequencyManager(final Class<? extends Frequency> c, final String n) {
        this.frequencies = new HashSet<Frequency>();
        this.frequencyClass = c;
        this.name = n;
        FrequencyManager.managers.add(this);
    }
    
    public FrequencyManager(final Class<? extends Frequency> c, final String n, final UUID uuid) {
        this(c, n);
        this.ownerUUID = uuid;
    }
    
    public static void load(final World world) {
        FrequencyManager.loaded = true;
        for (final FrequencyManager manager : FrequencyManager.managers) {
            manager.createOrLoad(world);
        }
    }
    
    public static void tick(final World world) {
        if (!FrequencyManager.loaded) {
            load(world);
        }
        for (final FrequencyManager manager : FrequencyManager.managers) {
            manager.tickSelf(world);
        }
    }
    
    public static void reset() {
        for (final FrequencyManager manager : FrequencyManager.managers) {
            manager.frequencies.clear();
            manager.dataHandler = null;
        }
        FrequencyManager.loaded = false;
    }
    
    public Frequency update(final Coord4D coord, final Frequency freq) {
        for (final Frequency iterFreq : this.frequencies) {
            if (freq.equals(iterFreq)) {
                iterFreq.activeCoords.add(coord);
                this.dataHandler.func_76185_a();
                return iterFreq;
            }
        }
        this.deactivate(coord);
        return null;
    }
    
    public void remove(final String name, final UUID owner) {
        final Iterator<Frequency> iter = this.getFrequencies().iterator();
        while (iter.hasNext()) {
            final Frequency iterFreq = iter.next();
            if (iterFreq.name.equals(name) && iterFreq.ownerUUID.equals(owner)) {
                iter.remove();
                this.dataHandler.func_76185_a();
            }
        }
    }
    
    public void remove(final String name) {
        final Iterator<Frequency> iter = this.getFrequencies().iterator();
        while (iter.hasNext()) {
            final Frequency iterFreq = iter.next();
            if (iterFreq.name.equals(name)) {
                iter.remove();
                this.dataHandler.func_76185_a();
            }
        }
    }
    
    public void deactivate(final Coord4D coord) {
        for (final Frequency freq : this.frequencies) {
            freq.activeCoords.remove(coord);
            this.dataHandler.func_76185_a();
        }
    }
    
    public Frequency validateFrequency(final UUID uuid, final Coord4D coord, final Frequency freq) {
        for (final Frequency iterFreq : this.frequencies) {
            if (freq.equals(iterFreq)) {
                iterFreq.activeCoords.add(coord);
                this.dataHandler.func_76185_a();
                return iterFreq;
            }
        }
        if (uuid.equals(freq.ownerUUID)) {
            freq.activeCoords.add(coord);
            freq.valid = true;
            this.frequencies.add(freq);
            this.dataHandler.func_76185_a();
            return freq;
        }
        return null;
    }
    
    public void createOrLoad(final World world) {
        final String name = this.getName();
        if (this.dataHandler == null) {
            this.dataHandler = (FrequencyDataHandler)world.getPerWorldStorage().func_75742_a((Class)FrequencyDataHandler.class, name);
            if (this.dataHandler == null) {
                (this.dataHandler = new FrequencyDataHandler(name)).setManager(this);
                world.getPerWorldStorage().func_75745_a(name, (WorldSavedData)this.dataHandler);
            }
            else {
                this.dataHandler.setManager(this);
                this.dataHandler.syncManager();
            }
        }
    }
    
    public Set<Frequency> getFrequencies() {
        return this.frequencies;
    }
    
    public void addFrequency(final Frequency freq) {
        this.frequencies.add(freq);
        this.dataHandler.func_76185_a();
    }
    
    public boolean containsFrequency(final String name) {
        for (final Frequency freq : this.frequencies) {
            if (freq.name.equals(name)) {
                return true;
            }
        }
        return false;
    }
    
    public void tickSelf(final World world) {
        for (final Frequency iterFreq : this.frequencies) {
            final Iterator<Coord4D> iter = iterFreq.activeCoords.iterator();
            while (iter.hasNext()) {
                final Coord4D coord = iter.next();
                if (coord.dimensionId == world.field_73011_w.getDimension()) {
                    if (!coord.exists(world)) {
                        iter.remove();
                    }
                    else {
                        final TileEntity tile = coord.getTileEntity((IBlockAccess)world);
                        if (!(tile instanceof IFrequencyHandler)) {
                            iter.remove();
                        }
                        else {
                            final Frequency freq = ((IFrequencyHandler)tile).getFrequency(this);
                            if (freq != null && freq.equals(iterFreq)) {
                                continue;
                            }
                            iter.remove();
                        }
                    }
                }
            }
        }
    }
    
    public void writeFrequencies(final TileNetworkList data) {
        data.add((Object)this.frequencies.size());
        for (final Frequency freq : this.frequencies) {
            freq.write(data);
        }
    }
    
    public Set<Frequency> readFrequencies(final ByteBuf dataStream) {
        final Set<Frequency> ret = new HashSet<Frequency>();
        final int size = dataStream.readInt();
        try {
            for (int i = 0; i < size; ++i) {
                final Frequency freq = (Frequency)this.frequencyClass.getConstructor(ByteBuf.class).newInstance(dataStream);
                freq.read(dataStream);
                ret.add(freq);
            }
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
        return ret;
    }
    
    public String getName() {
        return (this.ownerUUID != null) ? (this.ownerUUID.toString() + "_" + this.name + "FrequencyHandler") : (this.name + "FrequencyHandler");
    }
    
    static {
        SPECIAL_CHARS = Arrays.asList('-', ' ', '|', '\'', '\"', '_', '+', ':', '(', ')', '?', '!', '/', '@', '$', '`', '~', ',', '.', '#');
        FrequencyManager.managers = new HashSet<FrequencyManager>();
    }
    
    public static class FrequencyDataHandler extends WorldSavedData
    {
        public FrequencyManager manager;
        public Set<Frequency> loadedFrequencies;
        public UUID loadedOwner;
        
        public FrequencyDataHandler(final String tagName) {
            super(tagName);
        }
        
        public void setManager(final FrequencyManager m) {
            this.manager = m;
        }
        
        public void syncManager() {
            if (this.loadedFrequencies != null) {
                this.manager.frequencies = this.loadedFrequencies;
                this.manager.ownerUUID = this.loadedOwner;
            }
        }
        
        public void func_76184_a(@Nonnull final NBTTagCompound nbtTags) {
            try {
                final String frequencyClass = nbtTags.func_74779_i("frequencyClass");
                if (nbtTags.func_74764_b("ownerUUID")) {
                    this.loadedOwner = UUID.fromString(nbtTags.func_74779_i("ownerUUID"));
                }
                final NBTTagList list = nbtTags.func_150295_c("freqList", 10);
                this.loadedFrequencies = new HashSet<Frequency>();
                for (int i = 0; i < list.func_74745_c(); ++i) {
                    final NBTTagCompound compound = list.func_150305_b(i);
                    final Constructor<?> c = Class.forName(frequencyClass).getConstructor(NBTTagCompound.class);
                    final Frequency freq = (Frequency)c.newInstance(compound);
                    this.loadedFrequencies.add(freq);
                }
            }
            catch (final ReflectiveOperationException e) {
                Mekanism.logger.error("Couldn't load frequency data", (Throwable)e);
            }
        }
        
        @Nonnull
        public NBTTagCompound func_189551_b(@Nonnull final NBTTagCompound nbtTags) {
            nbtTags.func_74778_a("frequencyClass", this.manager.frequencyClass.getName());
            if (this.manager.ownerUUID != null) {
                nbtTags.func_74778_a("ownerUUID", this.manager.ownerUUID.toString());
            }
            final NBTTagList list = new NBTTagList();
            for (final Frequency freq : this.manager.getFrequencies()) {
                final NBTTagCompound compound = new NBTTagCompound();
                freq.write(compound);
                list.func_74742_a((NBTBase)compound);
            }
            nbtTags.func_74782_a("freqList", (NBTBase)list);
            return nbtTags;
        }
    }
}
