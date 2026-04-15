// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block.modeldata;

import java.util.Arrays;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawer;
import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.LockAttribute;
import net.minecraft.util.EnumFacing;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawers;
import java.util.UUID;
import net.minecraftforge.common.capabilities.CapabilityInject;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributes;
import net.minecraftforge.common.capabilities.Capability;
import com.jaquadro.minecraft.chameleon.model.ModelData;

public final class DrawerStateModelData extends ModelData
{
    @CapabilityInject(IDrawerAttributes.class)
    public static Capability<IDrawerAttributes> DRAWER_ATTRIBUTES_CAPABILITY;
    private final boolean shroudedFlag;
    private final boolean lockedFlag;
    private final boolean voidFlag;
    private final UUID owner;
    private final boolean[] emptyFlags;
    
    public DrawerStateModelData(final TileEntityDrawers tile) {
        IDrawerAttributes attr = null;
        if (tile != null) {
            attr = tile.getCapability(DrawerStateModelData.DRAWER_ATTRIBUTES_CAPABILITY, null);
        }
        if (tile != null && attr != null) {
            this.shroudedFlag = attr.isConcealed();
            this.lockedFlag = attr.isItemLocked(LockAttribute.LOCK_POPULATED);
            this.voidFlag = attr.isVoid();
            this.owner = tile.getOwner();
            this.emptyFlags = new boolean[tile.getDrawerCount()];
            for (int i = 0; i < this.emptyFlags.length; ++i) {
                final IDrawer drawer = tile.getDrawer(i);
                this.emptyFlags[i] = (drawer == null || drawer.isEmpty());
            }
        }
        else {
            this.shroudedFlag = false;
            this.lockedFlag = false;
            this.voidFlag = false;
            this.owner = null;
            this.emptyFlags = new boolean[0];
        }
    }
    
    public boolean isShrouded() {
        return this.shroudedFlag;
    }
    
    public boolean isItemLocked() {
        return this.lockedFlag;
    }
    
    public boolean isVoid() {
        return this.voidFlag;
    }
    
    public UUID getOwner() {
        return this.owner;
    }
    
    public int getDrawerCount() {
        return this.emptyFlags.length;
    }
    
    public boolean isDrawerEmpty(final int slot) {
        return slot < 0 || slot >= this.emptyFlags.length || this.emptyFlags[slot];
    }
    
    public boolean equals(final Object obj) {
        if (obj == null || obj.getClass() != this.getClass()) {
            return false;
        }
        final DrawerStateModelData other = (DrawerStateModelData)obj;
        return this.shroudedFlag == other.shroudedFlag && this.lockedFlag == other.lockedFlag && this.voidFlag == other.voidFlag && (this.owner == null || this.owner.equals(other.owner)) && (this.owner != null || other.owner == null) && Arrays.equals(this.emptyFlags, other.emptyFlags);
    }
    
    public int hashCode() {
        int c = this.shroudedFlag ? 1 : 0;
        c = 37 * c + (this.lockedFlag ? 1 : 0);
        c = 37 * c + (this.voidFlag ? 1 : 0);
        c = 37 * c + ((this.owner != null) ? this.owner.hashCode() : 0);
        for (final boolean emptyFlag : this.emptyFlags) {
            c = 37 * c + (emptyFlag ? 1 : 0);
        }
        return c;
    }
    
    static {
        DrawerStateModelData.DRAWER_ATTRIBUTES_CAPABILITY = null;
    }
}
