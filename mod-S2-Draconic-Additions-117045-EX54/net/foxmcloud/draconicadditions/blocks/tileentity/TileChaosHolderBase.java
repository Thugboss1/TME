// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.blocks.tileentity;

import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.datamanager.ManagedInt;
import com.brandon3055.brandonscore.blocks.TileEnergyInventoryBase;

public class TileChaosHolderBase extends TileEnergyInventoryBase
{
    private int maxChaos;
    public final ManagedInt chaos;
    
    public TileChaosHolderBase() {
        this.maxChaos = 2000;
        this.chaos = (ManagedInt)this.register("chaos", (IManagedData)new ManagedInt(0)).saveToTile().saveToItem().syncViaTile().trigerUpdate().finish();
    }
    
    public int getMaxChaos() {
        return this.maxChaos;
    }
    
    public void setMaxChaos(final int amount) {
        this.maxChaos = amount;
    }
}
