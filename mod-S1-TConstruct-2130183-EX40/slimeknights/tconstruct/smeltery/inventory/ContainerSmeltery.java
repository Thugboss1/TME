// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.smeltery.inventory;

import java.util.Iterator;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Container;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import slimeknights.tconstruct.tools.common.inventory.ContainerSideInventory;
import slimeknights.tconstruct.smeltery.tileentity.TileSmeltery;
import slimeknights.mantle.inventory.ContainerMultiModule;

public class ContainerSmeltery extends ContainerMultiModule<TileSmeltery>
{
    protected ContainerSideInventory<TileSmeltery> sideInventory;
    protected int oldFuel;
    protected int[] oldHeats;
    
    public ContainerSmeltery(final InventoryPlayer inventoryPlayer, final TileSmeltery tile) {
        super((TileEntity)tile);
        this.oldFuel = 0;
        this.addSubContainer((Container)(this.sideInventory = new ContainerSmelterySideInventory(tile, 0, 0, this.calcColumns())), true);
        this.addPlayerInventory(inventoryPlayer, 8, 84);
        this.oldHeats = new int[tile.func_70302_i_()];
    }
    
    public int calcColumns() {
        return 3;
    }
    
    public void func_75132_a(final IContainerListener listener) {
        super.func_75132_a(listener);
        listener.func_71112_a((Container)this, 0, ((TileSmeltery)this.tile).getFuel());
        for (int i = 0; i < this.oldHeats.length; ++i) {
            listener.func_71112_a((Container)this, i + 1, ((TileSmeltery)this.tile).getTemperature(i));
        }
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        final int fuel = ((TileSmeltery)this.tile).getFuel();
        if (fuel > 0 != this.oldFuel > 0) {
            for (final IContainerListener crafter : this.field_75149_d) {
                crafter.func_71112_a((Container)this, 0, fuel);
            }
            this.oldFuel = fuel;
        }
        for (int i = 0; i < this.oldHeats.length; ++i) {
            final int temp = ((TileSmeltery)this.tile).getTemperature(i);
            if (temp != this.oldHeats[i]) {
                this.oldHeats[i] = temp;
                for (final IContainerListener crafter2 : this.field_75149_d) {
                    crafter2.func_71112_a((Container)this, i + 1, temp);
                }
            }
        }
    }
    
    public void func_75137_b(final int id, final int data) {
        if (id == 0) {
            ((TileSmeltery)this.tile).updateFuelFromPacket(0, data);
        }
        else {
            ((TileSmeltery)this.tile).updateTemperatureFromPacket(id - 1, data);
        }
    }
}
