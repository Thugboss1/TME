// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import net.minecraft.nbt.NBTBase;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTTagString;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class NBTSerializableRegisteredValue<V extends IForgeRegistryEntry<V>> implements INBTSerializable<NBTTagString>
{
    private static final ResourceLocation emptyNeverToBeFound;
    final IForgeRegistry<V> registry;
    public V value;
    
    public NBTSerializableRegisteredValue(final IForgeRegistry<V> registry) {
        this.registry = registry;
        this.value = (V)registry.getValue(NBTSerializableRegisteredValue.emptyNeverToBeFound);
    }
    
    public NBTTagString serializeNBT() {
        return NBTSerializable.NBTResourceLocationSerializable.serialize(this.registry.getKey((IForgeRegistryEntry)this.value));
    }
    
    public void deserializeNBT(final NBTTagString nbt) {
        final ResourceLocation location = NBTSerializable.NBTResourceLocationSerializable.deserialize(nbt);
        if (location == null) {
            this.value = (V)this.registry.getValue(NBTSerializableRegisteredValue.emptyNeverToBeFound);
        }
        else {
            this.value = (V)this.registry.getValue(location);
        }
    }
    
    static {
        emptyNeverToBeFound = new ResourceLocation("EmptyNeverToBeFound");
    }
}
