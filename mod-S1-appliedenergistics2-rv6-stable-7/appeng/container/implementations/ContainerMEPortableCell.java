// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import appeng.api.config.PowerMultiplier;
import appeng.api.config.Actionable;
import net.minecraft.item.ItemStack;
import appeng.container.interfaces.IInventorySlotAware;
import appeng.api.storage.ITerminalHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.api.implementations.guiobjects.IPortableCell;

public class ContainerMEPortableCell extends ContainerMEMonitorable
{
    private double powerMultiplier;
    private final IPortableCell civ;
    private int ticks;
    private final int slot;
    
    public ContainerMEPortableCell(final InventoryPlayer ip, final IPortableCell monitorable) {
        super(ip, monitorable, false);
        this.powerMultiplier = 0.5;
        this.ticks = 0;
        if (monitorable instanceof IInventorySlotAware) {
            final int slotIndex = ((IInventorySlotAware)monitorable).getInventorySlot();
            this.lockPlayerInventorySlot(slotIndex);
            this.slot = slotIndex;
        }
        else {
            this.slot = -1;
            this.lockPlayerInventorySlot(ip.field_70461_c);
        }
        this.civ = monitorable;
        this.bindPlayerInventory(ip, 0, 0);
    }
    
    @Override
    public void func_75142_b() {
        final ItemStack currentItem = (this.slot < 0) ? this.getPlayerInv().func_70448_g() : this.getPlayerInv().func_70301_a(this.slot);
        if (this.civ == null || currentItem.func_190926_b()) {
            this.setValidContainer(false);
        }
        else if (this.civ != null && !this.civ.getItemStack().func_190926_b() && currentItem != this.civ.getItemStack()) {
            if (ItemStack.func_179545_c(this.civ.getItemStack(), currentItem)) {
                this.getPlayerInv().func_70299_a(this.getPlayerInv().field_70461_c, this.civ.getItemStack());
            }
            else {
                this.setValidContainer(false);
            }
        }
        ++this.ticks;
        if (this.ticks > 10) {
            this.civ.extractAEPower(this.getPowerMultiplier() * this.ticks, Actionable.MODULATE, PowerMultiplier.CONFIG);
            this.ticks = 0;
        }
        super.func_75142_b();
    }
    
    private double getPowerMultiplier() {
        return this.powerMultiplier;
    }
    
    void setPowerMultiplier(final double powerMultiplier) {
        this.powerMultiplier = powerMultiplier;
    }
}
