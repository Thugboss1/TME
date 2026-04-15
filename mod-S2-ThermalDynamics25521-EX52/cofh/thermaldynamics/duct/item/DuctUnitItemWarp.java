// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.item;

import cofh.thermaldynamics.duct.tiles.DuctUnit;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.network.PacketTileInfo;
import net.minecraft.tileentity.TileEntity;
import cofh.core.network.PacketBase;
import cofh.core.network.PacketHandler;
import java.util.Iterator;
import java.util.Collection;
import cofh.thermaldynamics.duct.energy.GridEnergy;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import cofh.thermaldynamics.duct.energy.DuctUnitEnergy;

public class DuctUnitItemWarp extends DuctUnitItem
{
    final DuctUnitEnergy enderEnergy;
    public boolean powered;
    
    public DuctUnitItemWarp(final TileGrid grid, final Duct duct, final DuctUnitEnergy enderEnergy) {
        super(grid, duct);
        this.powered = false;
        this.enderEnergy = enderEnergy;
    }
    
    @Override
    public void transferItem(final TravelingItem travelingItem) {
        super.transferItem(travelingItem);
    }
    
    @Override
    public int getDuctLength() {
        return this.isPowered() ? 1 : 60;
    }
    
    @Override
    public int getPipeHalfLength() {
        return this.isPowered() ? 1 : 30;
    }
    
    @Override
    public boolean acceptingItems() {
        final GridEnergy grid = ((DuctUnit<T, GridEnergy, C>)this.enderEnergy).getGrid();
        return grid != null && grid.isPowered();
    }
    
    @Override
    public void tickItems() {
        if (this.itemsToAdd.size() > 0) {
            for (final TravelingItem travelingItem : this.itemsToAdd) {
                this.myItems.add(travelingItem);
            }
            this.itemsToAdd.clear();
            this.hasChanged = true;
        }
        if (this.myItems.size() > 0) {
            for (final TravelingItem travelingItem : this.myItems) {
                if (((GridItem)this.grid).repoll) {
                    ((GridItem)this.grid).poll(travelingItem);
                }
                if (travelingItem.reRoute || travelingItem.myPath == null) {
                    travelingItem.bounceItem(this);
                }
                else if (this.enderEnergy.getGrid() != null && ((DuctUnit<T, GridEnergy, C>)this.enderEnergy).getGrid().myStorage.getEnergyStored() >= 50 && ((DuctUnit<T, GridEnergy, C>)this.enderEnergy).getGrid().myStorage.extractEnergy(50, true) >= 50) {
                    ((DuctUnit<T, GridEnergy, C>)this.enderEnergy).getGrid().myStorage.extractEnergy(50, false);
                    this.multiAdvance(travelingItem, false);
                }
                else {
                    travelingItem.tickForward(this);
                }
            }
            if (this.itemsToRemove.size() > 0) {
                this.myItems.removeAll(this.itemsToRemove);
                this.itemsToRemove.clear();
                this.hasChanged = true;
            }
        }
        if (this.hasChanged) {
            ((GridItem)this.grid).shouldRepoll = true;
        }
        this.updateRender();
    }
    
    @Override
    public void insertNewItem(final TravelingItem travelingItem) {
        if (this.enderEnergy.getGrid() != null && ((DuctUnit<T, GridEnergy, C>)this.enderEnergy).getGrid().myStorage.getEnergyStored() >= 50 && ((DuctUnit<T, GridEnergy, C>)this.enderEnergy).getGrid().myStorage.extractEnergy(50, true) >= 50) {
            ((DuctUnit<T, GridEnergy, C>)this.enderEnergy).getGrid().myStorage.extractEnergy(50, false);
            this.multiAdvance(travelingItem, true);
        }
        else {
            super.insertNewItem(travelingItem);
        }
    }
    
    public void multiAdvance(final TravelingItem travelingItem, final boolean newInsert) {
        DuctUnitItem duct = this;
        while (true) {
            duct.pulseLine(travelingItem.direction, (byte)(travelingItem.oldDirection ^ 0x1));
            final DuctUnitItem newHome = ((DuctUnit<DuctUnitItem, G, C>)duct).getConnectedSide((int)travelingItem.direction);
            if (newHome != null) {
                if (newHome.getConnectedSide(travelingItem.direction ^ 0x1) == null) {
                    travelingItem.reRoute = true;
                    this.transferItem(travelingItem, duct, newInsert);
                    return;
                }
                duct = newHome;
                if (!travelingItem.myPath.hasNextDirection()) {
                    travelingItem.reRoute = true;
                    this.transferItem(travelingItem, duct, newInsert);
                    return;
                }
                travelingItem.oldDirection = travelingItem.direction;
                travelingItem.direction = travelingItem.myPath.getNextDirection();
                if (duct.getClass() != DuctUnitItemWarp.class) {
                    this.transferItem(travelingItem, duct, newInsert);
                    return;
                }
                continue;
            }
            else {
                if (duct.isOutput(travelingItem.direction)) {
                    travelingItem.stack.func_190920_e(duct.insertIntoInventory(travelingItem.stack, travelingItem.direction));
                    if (travelingItem.stack.func_190916_E() > 0) {
                        travelingItem.reRoute = true;
                        this.transferItem(travelingItem, duct, newInsert);
                    }
                    else if (!newInsert) {
                        this.itemsToRemove.add(travelingItem);
                    }
                    return;
                }
                travelingItem.reRoute = true;
                this.transferItem(travelingItem, duct, newInsert);
            }
        }
    }
    
    public void transferItem(final TravelingItem travelingItem, final DuctUnitItem duct, final boolean newInsert) {
        if (newInsert) {
            ((GridItem)this.grid).shouldRepoll = true;
            duct.transferItem(travelingItem);
        }
        else if (duct != this) {
            duct.transferItem(travelingItem);
            this.itemsToRemove.add(travelingItem);
        }
    }
    
    public void sendPowerPacket() {
        final PacketTileInfo myPayload = this.newPacketTileInfo();
        myPayload.addByte((byte)6);
        myPayload.addBool(this.powered);
        PacketHandler.sendToAllAround((PacketBase)myPayload, (TileEntity)this.parent);
    }
    
    @Override
    public void handlePacketType(final PacketBase payload, final int b) {
        if (b == 6) {
            this.powered = payload.getBool();
            this.centerLine = 0;
            for (int i = 0; i < this.centerLineSub.length; ++i) {
                this.centerLineSub[i] = 0;
            }
        }
        else {
            super.handlePacketType(payload, b);
        }
    }
    
    @Override
    public boolean shouldRenderInPass(final int pass) {
        return pass == 0 && (this.powered || super.shouldRenderInPass(pass));
    }
    
    @Override
    public void writeToTilePacket(final PacketBase payload) {
        payload.addBool(this.isPowered());
    }
    
    public boolean isPowered() {
        return (this.enderEnergy.getGrid() != null) ? ((DuctUnit<T, GridEnergy, C>)this.enderEnergy).getGrid().isPowered() : this.powered;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleTilePacket(final PacketBase payload) {
        this.powered = payload.getBool();
    }
    
    public void updateRender() {
        if (this.enderEnergy.getGrid() != null && ((DuctUnit<T, GridEnergy, C>)this.enderEnergy).getGrid().isPowered() != this.powered) {
            this.powered = ((DuctUnit<T, GridEnergy, C>)this.enderEnergy).getGrid().isPowered();
            this.sendPowerPacket();
        }
        if (!this.powered && this.hasChanged) {
            this.hasChanged = false;
            this.sendTravelingItemsPacket();
        }
    }
}
