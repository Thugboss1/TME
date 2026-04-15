// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.inventory;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemArmor;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.inventory.ContainerPlayer;

public class ContainerCosArmor extends ContainerPlayer
{
    private static final EntityEquipmentSlot[] VALID_EQUIPMENT_SLOTS;
    
    public ContainerCosArmor(final InventoryPlayer invPlayer, final InventoryCosArmor invCosArmor, final EntityPlayer player) {
        super(invPlayer, !player.field_70170_p.field_72995_K, player);
        for (int i = 0; i < 4; ++i) {
            final int j = i;
            final EntityPlayer k = player;
            this.func_75146_a((Slot)new Slot(invCosArmor, 3 - i, 98 + i * 18, 62) {
                public int func_75219_a() {
                    return 1;
                }
                
                @SideOnly(Side.CLIENT)
                public String func_178171_c() {
                    return ItemArmor.field_94603_a[ContainerCosArmor.VALID_EQUIPMENT_SLOTS[j].func_188454_b()];
                }
                
                public boolean func_75214_a(final ItemStack stack) {
                    return stack != null && !stack.func_190926_b() && stack.func_77973_b().isValidArmor(stack, ContainerCosArmor.VALID_EQUIPMENT_SLOTS[j], (Entity)k);
                }
            });
        }
    }
    
    public ItemStack func_82846_b(final EntityPlayer player, final int slotNumber) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(slotNumber);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack stack2 = slot.func_75211_c();
            stack = stack2.func_77946_l();
            final EntityEquipmentSlot desiredSlot = EntityLiving.func_184640_d(stack);
            if (slotNumber == 0) {
                if (!this.func_75135_a(stack2, 9, 45, true)) {
                    return ItemStack.field_190927_a;
                }
                slot.func_75220_a(stack2, stack);
            }
            else if (slotNumber >= 1 && slotNumber < 5) {
                if (!this.func_75135_a(stack2, 9, 45, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotNumber >= 5 && slotNumber < 9) {
                if (!this.func_75135_a(stack2, 9, 45, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotNumber >= 46 && slotNumber < 50) {
                if (!this.func_75135_a(stack2, 9, 45, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (desiredSlot.func_188453_a() == EntityEquipmentSlot.Type.ARMOR && !this.field_75151_b.get(8 - desiredSlot.func_188454_b()).func_75216_d()) {
                final int j = 8 - desiredSlot.func_188454_b();
                if (!this.func_75135_a(stack2, j, j + 1, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (desiredSlot.func_188453_a() == EntityEquipmentSlot.Type.ARMOR && !this.field_75151_b.get(49 - desiredSlot.func_188454_b()).func_75216_d()) {
                final int j = 49 - desiredSlot.func_188454_b();
                if (!this.func_75135_a(stack2, j, j + 1, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotNumber >= 9 && slotNumber < 36) {
                if (!this.func_75135_a(stack2, 36, 45, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotNumber >= 36 && slotNumber < 45) {
                if (!this.func_75135_a(stack2, 9, 36, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(stack2, 9, 45, false)) {
                return ItemStack.field_190927_a;
            }
            if (stack2.func_190926_b()) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            if (stack2.func_190916_E() == stack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            final ItemStack stack3 = slot.func_190901_a(player, stack2);
            if (slotNumber == 0) {
                player.func_71019_a(stack3, false);
            }
        }
        return stack;
    }
    
    static {
        VALID_EQUIPMENT_SLOTS = new EntityEquipmentSlot[] { EntityEquipmentSlot.HEAD, EntityEquipmentSlot.CHEST, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.FEET };
    }
}
