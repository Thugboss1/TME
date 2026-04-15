// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import codechicken.lib.data.MCDataOutput;
import net.minecraft.nbt.NBTTagCompound;
import com.brandon3055.brandonscore.blocks.TileBCBase;

public class TileEntityFilter extends EntityFilter
{
    public byte packetID;
    private TileBCBase tile;
    public boolean isListEnabled;
    public boolean isTypeSelectionEnabled;
    public boolean isOtherSelectorEnabled;
    
    public TileEntityFilter(final TileBCBase tile, final byte packetID) {
        this.tile = tile;
        this.packetID = packetID;
    }
    
    public void sendConfigToServer(final NBTTagCompound compound) {
        this.tile.sendPacketToServer(output -> output.writeNBTTagCompound(compound), this.packetID);
    }
    
    @Override
    public void receiveConfigFromClient(final NBTTagCompound compound) {
        super.receiveConfigFromClient(compound);
        this.tile.updateBlock();
        this.tile.func_70296_d();
    }
    
    @Override
    public boolean isListEnabled() {
        return this.isListEnabled;
    }
    
    @Override
    public boolean isTypeSelectionEnabled() {
        return this.isTypeSelectionEnabled;
    }
    
    @Override
    public boolean isOtherSelectorEnabled() {
        return this.isOtherSelectorEnabled;
    }
}
