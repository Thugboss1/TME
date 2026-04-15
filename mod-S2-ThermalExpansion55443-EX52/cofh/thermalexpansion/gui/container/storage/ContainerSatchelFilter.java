// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.storage;

import com.mojang.authlib.GameProfile;
import cofh.core.util.helpers.SecurityHelper;
import cofh.core.network.PacketCore;
import cofh.core.util.CoreUtils;
import cofh.core.util.helpers.StringHelper;
import cofh.core.gui.slot.SlotLocked;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.thermalexpansion.gui.slot.SlotSatchelFilter;
import cofh.core.util.helpers.MathHelper;
import cofh.thermalexpansion.item.ItemSatchel;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.filter.ItemFilterWrapper;
import cofh.api.core.ISecurable;
import cofh.api.core.IFilterable;
import cofh.core.gui.container.ContainerCore;

public class ContainerSatchelFilter extends ContainerCore implements IFilterable, ISecurable
{
    protected final ItemFilterWrapper filterWrapper;
    protected final EntityPlayer player;
    protected final int containerIndex;
    protected final int filterIndex;
    protected boolean valid;
    
    public ContainerSatchelFilter(final ItemStack stack, final InventoryPlayer inventory) {
        this.valid = true;
        this.player = inventory.field_70458_d;
        this.containerIndex = inventory.field_70461_c;
        this.filterWrapper = new ItemFilterWrapper(stack, ItemSatchel.getFilterSize(stack));
        this.filterIndex = ItemSatchel.getLevel(stack);
        final int rows = MathHelper.clamp(this.filterIndex + 1, 1, 3);
        final int slots = ItemSatchel.getFilterSize(stack);
        final int rowSize = slots / rows;
        final int xOffset = 62 - 9 * rowSize;
        final int yOffset = 44 - 9 * rows;
        this.bindPlayerInventory(inventory);
        for (int i = 0; i < slots; ++i) {
            this.func_75146_a((Slot)new SlotSatchelFilter((IInventory)this.filterWrapper, i, xOffset + i % rowSize * 18, yOffset + i / rowSize * 18));
        }
    }
    
    protected void bindPlayerInventory(final InventoryPlayer inventoryPlayer) {
        final int xOffset = this.getPlayerInventoryHorizontalOffset();
        final int yOffset = this.getPlayerInventoryVerticalOffset();
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, xOffset + j * 18, yOffset + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            if (i == inventoryPlayer.field_70461_c) {
                this.func_75146_a((Slot)new SlotLocked((IInventory)inventoryPlayer, i, xOffset + i * 18, yOffset + 58));
            }
            else {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, xOffset + i * 18, yOffset + 58));
            }
        }
    }
    
    protected int getPlayerInventoryVerticalOffset() {
        return 84;
    }
    
    protected int getSizeInventory() {
        return 0;
    }
    
    public void func_75142_b() {
        final ItemStack item = (ItemStack)this.player.field_71071_by.field_70462_a.get(this.containerIndex);
        if (item.func_190926_b() || item.func_77973_b() != this.filterWrapper.getFilterItem()) {
            this.valid = false;
            return;
        }
        super.func_75142_b();
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        this.onSlotChanged();
        if (this.filterWrapper.getDirty() && !this.valid) {
            player.field_71071_by.func_70437_b(ItemStack.field_190927_a);
        }
        return this.valid;
    }
    
    public void onSlotChanged() {
        final ItemStack item = (ItemStack)this.player.field_71071_by.field_70462_a.get(this.containerIndex);
        if (this.valid && !item.func_190926_b() && item.func_77973_b() == this.filterWrapper.getFilterItem()) {
            this.player.field_71071_by.field_70462_a.set(this.containerIndex, (Object)this.filterWrapper.getFilterStack());
        }
    }
    
    public boolean getFlag(final int flag) {
        return this.filterWrapper.getFilter().getFlag(flag);
    }
    
    public String getInventoryName() {
        return this.filterWrapper.func_145818_k_() ? this.filterWrapper.func_70005_c_() : StringHelper.localize("item.thermalexpansion.satchel.name");
    }
    
    public ItemStack getFilterStack() {
        return this.filterWrapper.getFilterStack();
    }
    
    public void setFlag(final int flag, final boolean value) {
        this.filterWrapper.getFilter().setFlag(flag, value);
        if (CoreUtils.isClient()) {
            PacketCore.sendFilterPacketToServer(flag, value);
        }
        this.filterWrapper.func_70296_d();
    }
    
    public boolean setAccess(final ISecurable.AccessMode access) {
        if (SecurityHelper.setAccess(this.getFilterStack(), access)) {
            this.onSlotChanged();
            if (CoreUtils.isClient()) {
                PacketCore.sendSecurityPacketToServer((ISecurable)this);
            }
            return true;
        }
        return false;
    }
    
    public ISecurable.AccessMode getAccess() {
        return SecurityHelper.getAccess(this.getFilterStack());
    }
    
    public String getOwnerName() {
        return SecurityHelper.getOwnerName(this.getFilterStack());
    }
    
    public GameProfile getOwner() {
        return SecurityHelper.getOwner(this.getFilterStack());
    }
    
    public boolean canPlayerAccess(final EntityPlayer player) {
        throw new UnsupportedOperationException();
    }
    
    public boolean setOwnerName(final String name) {
        throw new UnsupportedOperationException();
    }
    
    public boolean setOwner(final GameProfile name) {
        throw new UnsupportedOperationException();
    }
}
