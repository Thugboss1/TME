// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.capability;

import java.util.Collections;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.ilexiconn.llibrary.LLibrary;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class EntityDataCapabilityImplementation implements IEntityDataCapability
{
    private final Map<String, IEntityData> attachedData;
    private final List<IEntityData> attachedDataList;
    
    public EntityDataCapabilityImplementation(final List<IEntityData> data) {
        this.attachedData = new LinkedHashMap<String, IEntityData>(data.size());
        this.attachedDataList = new ArrayList<IEntityData>(data.size());
        for (final IEntityData d : data) {
            this.attachedData.put(d.getID(), d);
            this.attachedDataList.add(d);
        }
    }
    
    public EntityDataCapabilityImplementation() {
        this(new ArrayList<IEntityData>());
    }
    
    @Deprecated
    public static IEntityDataCapability getCapability(final Entity entity) {
        return (IEntityDataCapability)entity.getCapability((Capability)LLibrary.ENTITY_DATA_CAPABILITY, (EnumFacing)null);
    }
    
    @Override
    public void init(final Entity entity, final World world, final boolean init) {
        if (init) {
            for (final IEntityData entityData : this.attachedData.values()) {
                entityData.init(entity, world);
            }
        }
    }
    
    @Override
    public void saveToNBT(final NBTTagCompound compound) {
        for (final IEntityData entityData : this.attachedData.values()) {
            final NBTTagCompound managerTag = new NBTTagCompound();
            entityData.saveNBTData(managerTag);
            compound.func_74782_a(entityData.getID(), (NBTBase)managerTag);
        }
    }
    
    @Override
    public void loadFromNBT(final NBTTagCompound compound) {
        for (final IEntityData entityData : this.attachedData.values()) {
            final NBTTagCompound managerTag = compound.func_74775_l(entityData.getID());
            entityData.loadNBTData(managerTag);
        }
    }
    
    @Override
    public <T extends Entity> void registerData(final IEntityData<T> data) {
        this.attachedData.put(data.getID(), data);
        this.attachedDataList.add(data);
    }
    
    @Nullable
    @Override
    public <T extends Entity> IEntityData<T> getData(final String identifier) {
        final IEntityData retrieved = this.attachedData.get(identifier);
        return retrieved;
    }
    
    @Override
    public <T extends Entity> List<IEntityData<T>> getData() {
        final List data = Collections.unmodifiableList((List<?>)this.attachedDataList);
        return data;
    }
    
    public NBTBase serializeNBT() {
        final Capability<IEntityDataCapability> capability = LLibrary.ENTITY_DATA_CAPABILITY;
        return capability.getStorage().writeNBT((Capability)capability, (Object)this, (EnumFacing)null);
    }
    
    public void deserializeNBT(final NBTBase nbt) {
        final Capability<IEntityDataCapability> capability = LLibrary.ENTITY_DATA_CAPABILITY;
        capability.getStorage().readNBT((Capability)capability, (Object)this, (EnumFacing)null, nbt);
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return LLibrary.ENTITY_DATA_CAPABILITY == capability;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == LLibrary.ENTITY_DATA_CAPABILITY) {
            return (T)LLibrary.ENTITY_DATA_CAPABILITY.cast((Object)this);
        }
        return null;
    }
}
