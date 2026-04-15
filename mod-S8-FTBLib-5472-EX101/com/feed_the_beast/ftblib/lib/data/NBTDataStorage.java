// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.data;

import com.feed_the_beast.ftblib.lib.util.IWithID;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import com.feed_the_beast.ftblib.lib.util.CommonUtils;
import java.util.Objects;
import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class NBTDataStorage implements INBTSerializable<NBTTagCompound>, Consumer<Data>
{
    public static final NBTDataStorage EMPTY;
    private final Map<String, Data> map;
    
    public NBTDataStorage() {
        this.map = new HashMap<String, Data>();
    }
    
    public void add(final Data data) {
        this.map.put(data.getId(), data);
    }
    
    @Nullable
    public Data getRaw(final String id) {
        return this.map.get(id);
    }
    
    public <T extends Data> T get(final String id) {
        return CommonUtils.cast(Objects.requireNonNull(this.getRaw(id)));
    }
    
    public boolean isEmpty() {
        return this.map.isEmpty();
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound nbt = new NBTTagCompound();
        for (final Data data : this.map.values()) {
            final NBTTagCompound nbt2 = data.serializeNBT();
            if (!nbt2.func_82582_d()) {
                nbt.func_74782_a(data.getId(), (NBTBase)nbt2);
            }
        }
        return nbt;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        for (final Data data : this.map.values()) {
            data.deserializeNBT(nbt.func_74775_l(data.getId()));
        }
    }
    
    public void clearCache() {
        for (final Data data : this.map.values()) {
            data.clearCache();
        }
    }
    
    public void accept(final Data data) {
        this.add(data);
    }
    
    static {
        EMPTY = new NBTDataStorage() {
            @Nullable
            @Override
            public Data getRaw(final String id) {
                return null;
            }
            
            @Override
            public boolean isEmpty() {
                return true;
            }
            
            @Override
            public NBTTagCompound serializeNBT() {
                return new NBTTagCompound();
            }
            
            @Override
            public void deserializeNBT(final NBTTagCompound nbt) {
            }
        };
    }
    
    public interface Data extends IWithID, INBTSerializable<NBTTagCompound>
    {
        default NBTTagCompound serializeNBT() {
            return new NBTTagCompound();
        }
        
        default void deserializeNBT(final NBTTagCompound nbt) {
        }
        
        default void clearCache() {
        }
    }
}
