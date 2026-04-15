// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTBase;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import com.rwtema.extrautils2.utils.CapGetter;
import net.minecraft.tileentity.TileEntity;
import com.google.common.collect.ImmutableList;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.backend.model.BoxModel;
import javax.annotation.Nullable;
import net.minecraftforge.common.util.INBTSerializable;
import java.util.HashMap;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;

public abstract class Grocket implements ITickable
{
    public TileTransferHolder holder;
    public EnumFacing side;
    @Nullable
    private HashMap<String, INBTSerializable> nbtHandlers;
    
    public void func_73660_a() {
    }
    
    @Nonnull
    public BoxModel getWorldModel(final EnumFacing facing) {
        final GrocketType type = this.getType();
        BoxModel model = type.cache[facing.ordinal()];
        if (model == null) {
            model = type.createBaseModel(facing);
            type.cache[facing.ordinal()] = model;
        }
        return model;
    }
    
    public abstract GrocketType getType();
    
    public boolean onActivated(final EntityPlayer playerIn, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (this instanceof IDynamicHandler) {
            if (!this.holder.func_145831_w().field_72995_K) {
                this.holder.openGui(playerIn, this);
            }
            return true;
        }
        return false;
    }
    
    public void validate() {
    }
    
    public void invalidate() {
    }
    
    public List<ItemStack> getDrops() {
        return (List<ItemStack>)ImmutableList.of((Object)this.getBaseDrop());
    }
    
    public <T> T getInterface(final TileEntity tileEntity, final CapGetter<T> capability) {
        return capability.getInterface((ICapabilityProvider)tileEntity, this.side.func_176734_d());
    }
    
    public <T> boolean hasInterface(final TileEntity tileEntity, final CapGetter<T> capability) {
        return tileEntity != null && capability.hasInterface((ICapabilityProvider)tileEntity, this.side.func_176734_d());
    }
    
    public void writeToNBT(final NBTTagCompound tag) {
        if (this.nbtHandlers != null) {
            for (final Map.Entry<String, INBTSerializable> entry : this.nbtHandlers.entrySet()) {
                tag.func_74782_a((String)entry.getKey(), entry.getValue().serializeNBT());
            }
        }
    }
    
    public void readFromNBT(final NBTTagCompound tag) {
        if (this.nbtHandlers != null) {
            for (final Map.Entry<String, INBTSerializable> entry : this.nbtHandlers.entrySet()) {
                final NBTBase subTag = tag.func_74781_a((String)entry.getKey());
                if (subTag != null) {
                    entry.getValue().deserializeNBT(subTag);
                }
            }
        }
    }
    
    public void onPlaced(final EntityPlayer player) {
    }
    
    protected <T extends INBTSerializable> T registerNBT(final String key, final T t) {
        if (this.nbtHandlers == null) {
            this.nbtHandlers = new HashMap<String, INBTSerializable>();
        }
        this.nbtHandlers.put(key, t);
        return t;
    }
    
    public void markDirty() {
        if (this.holder != null) {
            this.holder.func_70296_d();
        }
    }
    
    public abstract float getPower();
    
    public boolean shouldPipeHaveNozzle(final EnumFacing facing) {
        return false;
    }
    
    public ItemStack getBaseDrop() {
        return new ItemStack((Item)ItemGrocket.instance, 1, this.getType().ordinal());
    }
    
    public boolean shouldBlock(final IBuffer buffer) {
        return false;
    }
    
    public GrocketPipeFilter.Priority getPriority() {
        return GrocketPipeFilter.Priority.NORMAL;
    }
    
    public boolean blockPipeConnection() {
        return true;
    }
    
    public boolean blockTileConnection() {
        return false;
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability) {
        return null;
    }
}
