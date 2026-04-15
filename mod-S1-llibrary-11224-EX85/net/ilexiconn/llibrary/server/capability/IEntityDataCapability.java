// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.capability;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;

public interface IEntityDataCapability extends ICapabilitySerializable<NBTBase>
{
    void init(final Entity p0, final World p1, final boolean p2);
    
    void saveToNBT(final NBTTagCompound p0);
    
    void loadFromNBT(final NBTTagCompound p0);
    
     <T extends Entity> void registerData(final IEntityData<T> p0);
    
    @Nullable
     <T extends Entity> IEntityData<T> getData(final String p0);
    
     <T extends Entity> List<IEntityData<T>> getData();
}
