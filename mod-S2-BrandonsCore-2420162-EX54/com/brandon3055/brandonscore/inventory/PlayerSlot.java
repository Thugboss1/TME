// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.inventory;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import io.netty.buffer.ByteBuf;

public class PlayerSlot
{
    private int slot;
    private EnumInvCategory category;
    
    public PlayerSlot(final int slot, final EnumInvCategory category) {
        this.slot = slot;
        this.category = category;
    }
    
    public void toBuff(final ByteBuf buf) {
        buf.writeByte(this.category.getIndex());
        buf.writeByte(this.slot);
    }
    
    public static PlayerSlot fromBuff(final ByteBuf buf) {
        final EnumInvCategory category = EnumInvCategory.fromIndex(buf.readByte());
        final int slot = buf.readByte();
        return new PlayerSlot(slot, category);
    }
    
    public int getSlotIndex() {
        return this.slot;
    }
    
    public int getCatIndex() {
        return this.category.getIndex();
    }
    
    public static PlayerSlot fromIndexes(final int slotIndex, final int catIndex) {
        final EnumInvCategory category = EnumInvCategory.fromIndex(catIndex);
        return new PlayerSlot(slotIndex, category);
    }
    
    @Override
    public String toString() {
        return this.category.getIndex() + ":" + this.slot;
    }
    
    public static PlayerSlot fromString(final String slot) {
        try {
            return new PlayerSlot(Integer.parseInt(slot.substring(slot.indexOf(":") + 1)), EnumInvCategory.fromIndex(Integer.parseInt(slot.substring(0, slot.indexOf(":")))));
        }
        catch (final Exception e) {
            LogHelperBC.error((Object)("Error loading slot reference from string! - " + slot));
            LogHelperBC.error((Object)"Required format \"inventory:slot\" Where inventory ether 0 (main), 1 (Armor) or 2 (Off Hand) and slot is the index in that inventory.");
            e.printStackTrace();
            return new PlayerSlot(0, EnumInvCategory.MAIN);
        }
    }
    
    public void setStackInSlot(final EntityPlayer player, final ItemStack stack) {
        if (this.category == EnumInvCategory.ARMOR) {
            if (this.slot < 0 || this.slot >= player.field_71071_by.field_70460_b.size()) {
                LogHelperBC.error((Object)("PlayerSlot: Could not insert into the specified slot because the specified slot does not exist! Slot: " + this.slot + ", Inventory: " + this.category + ", Stack: " + stack));
                return;
            }
            player.field_71071_by.field_70460_b.set(this.slot, (Object)stack);
        }
        else if (this.category == EnumInvCategory.MAIN) {
            if (this.slot < 0 || this.slot >= player.field_71071_by.field_70462_a.size()) {
                LogHelperBC.error((Object)("PlayerSlot: Could not insert into the specified slot because the specified slot does not exist! Slot: " + this.slot + ", Inventory: " + this.category + ", Stack: " + stack));
                return;
            }
            player.field_71071_by.field_70462_a.set(this.slot, (Object)stack);
        }
        else if (this.category == EnumInvCategory.OFF_HAND) {
            if (this.slot < 0 || this.slot >= player.field_71071_by.field_184439_c.size()) {
                LogHelperBC.error((Object)("PlayerSlot: Could not insert into the specified slot because the specified slot does not exist! Slot: " + this.slot + ", Inventory: " + this.category + ", Stack: " + stack));
                return;
            }
            player.field_71071_by.field_184439_c.set(this.slot, (Object)stack);
        }
    }
    
    public ItemStack getStackInSlot(final EntityPlayer player) {
        if (this.category == EnumInvCategory.ARMOR) {
            return (ItemStack)player.field_71071_by.field_70460_b.get(this.slot);
        }
        if (this.category == EnumInvCategory.MAIN) {
            return (ItemStack)player.field_71071_by.field_70462_a.get(this.slot);
        }
        if (this.category == EnumInvCategory.OFF_HAND) {
            return (ItemStack)player.field_71071_by.field_184439_c.get(this.slot);
        }
        LogHelperBC.bigError("PlayerSlot#getStackInSlot Invalid or null category! This should not be possible! [%s]... Fix your Shit!", this.category);
        return ItemStack.field_190927_a;
    }
    
    public enum EnumInvCategory
    {
        MAIN(0), 
        ARMOR(1), 
        OFF_HAND(2);
        
        private int index;
        private static EnumInvCategory[] indexMap;
        
        private EnumInvCategory(final int index) {
            this.index = index;
        }
        
        public int getIndex() {
            return this.index;
        }
        
        public static EnumInvCategory fromIndex(final int index) {
            if (index > 2 || index < 0) {
                LogHelperBC.bigError("PlayerSlot.EnumInvCategory#fromIndex Attempt to read invalid index! [%s]", index);
                return EnumInvCategory.indexMap[0];
            }
            return EnumInvCategory.indexMap[index];
        }
        
        static {
            (EnumInvCategory.indexMap = new EnumInvCategory[3])[0] = EnumInvCategory.MAIN;
            EnumInvCategory.indexMap[1] = EnumInvCategory.ARMOR;
            EnumInvCategory.indexMap[2] = EnumInvCategory.OFF_HAND;
        }
    }
}
