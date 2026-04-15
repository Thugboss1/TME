// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util.misc;

import com.feed_the_beast.ftblib.lib.tile.EnumSaveType;
import net.minecraft.nbt.NBTTagCompound;

public abstract class DataStorage
{
    public static final DataStorage EMPTY;
    
    public abstract void serializeNBT(final NBTTagCompound p0, final EnumSaveType p1);
    
    public abstract void deserializeNBT(final NBTTagCompound p0, final EnumSaveType p1);
    
    public boolean isEmpty() {
        return false;
    }
    
    static {
        EMPTY = new DataStorage() {
            @Override
            public void serializeNBT(final NBTTagCompound nbt, final EnumSaveType type) {
            }
            
            @Override
            public void deserializeNBT(final NBTTagCompound nbt, final EnumSaveType type) {
            }
            
            @Override
            public boolean isEmpty() {
                return true;
            }
        };
    }
}
