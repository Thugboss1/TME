// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.container;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.inventory.Container;

public class ContainerCreativeInv extends Container
{
    public static final EntityEquipmentSlot[] VALID_EQUIPMENT_SLOTS;
    public static final String[] SLOT_TEXTURES;
    public EntityPlayer player;
    
    public ContainerCreativeInv(final EntityPlayer player, final ExtendedCreativeInv extraInv) {
        this.player = player;
        final InventoryPlayer invPlayer = player.field_71071_by;
        for (int row = 0; row < 6; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.func_75146_a(new Slot((IInventory)extraInv, col + row * 9, 8 + col * 18, 5 + row * 18));
            }
        }
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.func_75146_a(new Slot((IInventory)invPlayer, col + row * 9 + 9, 8 + col * 18, 118 + row * 18));
            }
        }
        for (int col2 = 0; col2 < 9; ++col2) {
            this.func_75146_a(new Slot((IInventory)invPlayer, col2, 8 + col2 * 18, 176));
        }
        for (int i = 0; i < 4; ++i) {
            final EntityEquipmentSlot entityEquipmentSlot = ContainerCreativeInv.VALID_EQUIPMENT_SLOTS[i];
            this.func_75146_a((Slot)new SlotArmor((IInventory)invPlayer, 36 + (3 - i), -15, 23 + i * 18, entityEquipmentSlot));
        }
        this.func_75146_a((Slot)new SlotArmor((IInventory)invPlayer, 40, -15, 95, ContainerCreativeInv.VALID_EQUIPMENT_SLOTS[4], 64));
    }
    
    public ItemStack func_82846_b(final EntityPlayer par1EntityPlayer, final int slotIndex) {
        ItemStack transferredStack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(slotIndex);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack stack = slot.func_75211_c();
            transferredStack = stack.func_77946_l();
            if (stack.func_77973_b() instanceof ItemArmor) {
                final ItemArmor armor = (ItemArmor)stack.func_77973_b();
                if (!this.func_75139_a(90 + armor.field_77881_a.func_188454_b()).func_75216_d()) {
                    this.func_75139_a(90 + armor.field_77881_a.func_188454_b()).func_75215_d(transferredStack);
                    slot.func_75215_d(ItemStack.field_190927_a);
                    return transferredStack;
                }
            }
            if (slotIndex < 54) {
                if (!this.func_75135_a(stack, 54, 90, true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(stack, 0, 54, false)) {
                return ItemStack.field_190927_a;
            }
            if (stack.func_190916_E() == 0) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
        }
        return transferredStack;
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return true;
    }
    
    static {
        VALID_EQUIPMENT_SLOTS = new EntityEquipmentSlot[] { EntityEquipmentSlot.HEAD, EntityEquipmentSlot.CHEST, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.FEET, EntityEquipmentSlot.OFFHAND };
        SLOT_TEXTURES = new String[] { "", "minecraft:items/empty_armor_slot_boots", "minecraft:items/empty_armor_slot_leggings", "minecraft:items/empty_armor_slot_chestplate", "minecraft:items/empty_armor_slot_helmet", "minecraft:items/empty_armor_slot_shield" };
    }
    
    private class SlotArmor extends Slot
    {
        EntityEquipmentSlot equipmentSlot;
        int stackLimit;
        
        public SlotArmor(final IInventory inv, final int slot, final int x, final int y, final EntityEquipmentSlot armor, final int stackLimit) {
            super(inv, slot, x, y);
            this.equipmentSlot = armor;
            this.stackLimit = stackLimit;
        }
        
        public SlotArmor(final IInventory inv, final int slot, final int x, final int y, final EntityEquipmentSlot armor) {
            super(inv, slot, x, y);
            this.equipmentSlot = armor;
            this.stackLimit = 1;
        }
        
        public int func_75219_a() {
            return this.stackLimit;
        }
        
        public boolean func_75214_a(final ItemStack stack) {
            return this.equipmentSlot.equals((Object)EntityEquipmentSlot.OFFHAND) || (!stack.func_190926_b() && stack.func_77973_b().isValidArmor(stack, this.equipmentSlot, (Entity)ContainerCreativeInv.this.player));
        }
        
        @SideOnly(Side.CLIENT)
        public String func_178171_c() {
            return ContainerCreativeInv.SLOT_TEXTURES[this.equipmentSlot.func_188452_c()];
        }
    }
}
