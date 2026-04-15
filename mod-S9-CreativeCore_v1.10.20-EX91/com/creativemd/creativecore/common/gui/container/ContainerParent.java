// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.container;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import com.creativemd.creativecore.common.gui.controls.container.SlotControl;
import net.minecraft.inventory.Slot;
import net.minecraft.nbt.NBTTagCompound;
import com.creativemd.creativecore.common.gui.CoreControl;
import java.util.List;
import java.util.ArrayList;
import com.creativemd.creativecore.common.gui.ContainerControl;

public abstract class ContainerParent extends ContainerControl implements IControlParent
{
    public ArrayList<ContainerControl> controls;
    
    public ContainerParent(final String name) {
        super(name);
        this.controls = new ArrayList<ContainerControl>();
    }
    
    @Override
    public List getControls() {
        return this.controls;
    }
    
    @Override
    public CoreControl get(final String name) {
        for (int i = 0; i < this.controls.size(); ++i) {
            if (this.controls.get(i).name.equalsIgnoreCase(name)) {
                return this.controls.get(i);
            }
        }
        return null;
    }
    
    @Override
    public boolean has(final String name) {
        for (int i = 0; i < this.controls.size(); ++i) {
            if (this.controls.get(i).name.equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void onOpened() {
        for (int i = 0; i < this.controls.size(); ++i) {
            this.controls.get(i).parent = this;
            this.controls.get(i).onOpened();
        }
        this.refreshControls();
    }
    
    @Override
    public void onClosed() {
        for (int i = 0; i < this.controls.size(); ++i) {
            this.controls.get(i).onClosed();
        }
    }
    
    public void updateEqualContainers() {
        if (this.parent != null) {
            this.getParent().updateEqualContainers();
        }
    }
    
    @Override
    public void refreshControls() {
        for (int i = 0; i < this.controls.size(); ++i) {
            this.controls.get(i).parent = this;
            this.controls.get(i).setID(i);
        }
    }
    
    public void sendNBTUpdate(final ContainerControl control, final NBTTagCompound nbt) {
        if (this.parent != null) {
            this.getParent().sendNBTUpdate(control, nbt);
        }
    }
    
    @Override
    public void onTick() {
        for (int i = 0; i < this.controls.size(); ++i) {
            this.controls.get(i).onTick();
        }
    }
    
    public ArrayList<Slot> getSlots() {
        final ArrayList<Slot> slots = new ArrayList<Slot>();
        for (int i = 0; i < this.controls.size(); ++i) {
            if (this.controls.get(i) instanceof SlotControl) {
                slots.add(this.controls.get(i).slot);
            }
        }
        return slots;
    }
    
    public void addSlotToContainerUninteractable(final Slot slot) {
        this.controls.add((ContainerControl)new SlotControl(slot).setEnabled(false));
    }
    
    public void addSlotToContainer(final Slot slot) {
        this.controls.add(new SlotControl(slot));
    }
    
    public void addPlayerSlotsToContainer(final EntityPlayer player) {
        this.addPlayerSlotsToContainer(player, -1);
    }
    
    public void addPlayerSlotsToContainer(final EntityPlayer player, final int indexUninteractable) {
        this.addPlayerSlotsToContainer(player, 8, 84, indexUninteractable);
    }
    
    public void addPlayerSlotsToContainer(final EntityPlayer player, final int x, final int y) {
        this.addPlayerSlotsToContainer(player, x, y, -1);
    }
    
    public void addPlayerSlotsToContainer(final EntityPlayer player, final int x, final int y, final int indexUninteractable) {
        for (int l = 0; l < 3; ++l) {
            for (int i1 = 0; i1 < 9; ++i1) {
                final int index = i1 + l * 9 + 9;
                if (index == indexUninteractable) {
                    this.addSlotToContainer(new Slot(player.field_71071_by, index, i1 * 18 + x, l * 18 + y) {
                        public boolean func_82869_a(final EntityPlayer playerIn) {
                            return false;
                        }
                        
                        public boolean func_75214_a(final ItemStack stack) {
                            return false;
                        }
                    });
                }
                else {
                    this.addSlotToContainer(new Slot((IInventory)player.field_71071_by, index, i1 * 18 + x, l * 18 + y));
                }
            }
        }
        for (int l = 0; l < 9; ++l) {
            if (l == indexUninteractable) {
                this.addSlotToContainerUninteractable(new Slot(player.field_71071_by, l, l * 18 + x, 58 + y) {
                    public boolean func_82869_a(final EntityPlayer playerIn) {
                        return false;
                    }
                    
                    public boolean func_75214_a(final ItemStack stack) {
                        return false;
                    }
                });
            }
            else {
                this.addSlotToContainer(new Slot((IInventory)player.field_71071_by, l, l * 18 + x, 58 + y));
            }
        }
    }
}
