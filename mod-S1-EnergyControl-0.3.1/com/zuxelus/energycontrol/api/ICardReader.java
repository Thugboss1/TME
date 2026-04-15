// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.api;

import java.util.List;
import java.util.ArrayList;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;

public interface ICardReader
{
    BlockPos getTarget();
    
    void setInt(final String p0, final Integer p1);
    
    Integer getInt(final String p0);
    
    void setLong(final String p0, final Long p1);
    
    Long getLong(final String p0);
    
    void setDouble(final String p0, final Double p1);
    
    Double getDouble(final String p0);
    
    void setString(final String p0, final String p1);
    
    String getString(final String p0);
    
    void setByte(final String p0, final Byte p1);
    
    Byte getByte(final String p0);
    
    void setBoolean(final String p0, final Boolean p1);
    
    Boolean getBoolean(final String p0);
    
    void setTitle(final String p0);
    
    String getTitle();
    
    void setId(final String p0);
    
    String getId();
    
    CardState getState();
    
    void setState(final CardState p0);
    
    boolean hasField(final String p0);
    
    void removeField(final String p0);
    
    void updateClient(final ItemStack p0, final TileEntity p1, final int p2);
    
    void updateServer(final ItemStack p0, final TileEntity p1, final int p2);
    
    void setTag(final String p0, final NBTBase p1);
    
    NBTTagCompound getTag(final String p0);
    
    NBTTagList getTagList(final String p0, final int p1);
    
    ArrayList<ItemStack> getItemStackList(final boolean p0);
    
    void setItemStackList(final ArrayList<ItemStack> p0);
    
    List<PanelString> getTitleList();
    
    int getCardCount();
    
    int getCardType();
    
    void reset();
    
    void copyFrom(final NBTTagCompound p0);
}
