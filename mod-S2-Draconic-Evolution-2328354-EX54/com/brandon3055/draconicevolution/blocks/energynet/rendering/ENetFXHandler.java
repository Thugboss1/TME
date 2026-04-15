// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.energynet.rendering;

import net.minecraft.nbt.NBTTagCompound;
import com.brandon3055.draconicevolution.network.CrystalUpdateBatcher;
import com.brandon3055.draconicevolution.api.IENetEffectTile;

public abstract class ENetFXHandler<T extends IENetEffectTile>
{
    protected final T tile;
    public int renderCooldown;
    
    public ENetFXHandler(final T tile) {
        this.tile = tile;
    }
    
    public abstract void update();
    
    public void detectAndSendChanges() {
    }
    
    public void tileUnload() {
    }
    
    public void updateReceived(final CrystalUpdateBatcher.BatchedCrystalUpdate update) {
    }
    
    public abstract void reloadConnections();
    
    public void writeToNBT(final NBTTagCompound compound) {
    }
    
    public void readFromNBT(final NBTTagCompound compound) {
    }
}
