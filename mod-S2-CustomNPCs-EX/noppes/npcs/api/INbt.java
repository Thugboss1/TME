// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api;

import net.minecraft.nbt.NBTTagCompound;

public interface INbt
{
    void remove(final String p0);
    
    boolean has(final String p0);
    
    boolean getBoolean(final String p0);
    
    void setBoolean(final String p0, final boolean p1);
    
    short getShort(final String p0);
    
    void setShort(final String p0, final short p1);
    
    int getInteger(final String p0);
    
    void setInteger(final String p0, final int p1);
    
    byte getByte(final String p0);
    
    void setByte(final String p0, final byte p1);
    
    long getLong(final String p0);
    
    void setLong(final String p0, final long p1);
    
    double getDouble(final String p0);
    
    void setDouble(final String p0, final double p1);
    
    float getFloat(final String p0);
    
    void setFloat(final String p0, final float p1);
    
    String getString(final String p0);
    
    void setString(final String p0, final String p1);
    
    byte[] getByteArray(final String p0);
    
    void setByteArray(final String p0, final byte[] p1);
    
    int[] getIntegerArray(final String p0);
    
    void setIntegerArray(final String p0, final int[] p1);
    
    Object[] getList(final String p0, final int p1);
    
    int getListType(final String p0);
    
    void setList(final String p0, final Object[] p1);
    
    INbt getCompound(final String p0);
    
    void setCompound(final String p0, final INbt p1);
    
    String[] getKeys();
    
    int getType(final String p0);
    
    NBTTagCompound getMCNBT();
    
    String toJsonString();
    
    boolean isEqual(final INbt p0);
    
    void clear();
    
    void merge(final INbt p0);
}
