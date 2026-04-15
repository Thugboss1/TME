// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import noppes.npcs.constants.EnumCompanionTalent;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.roles.RoleCompanion;

public class ContainerNPCCompanion extends ContainerNpcInterface
{
    public InventoryNPC currencyMatrix;
    public RoleCompanion role;
    
    public ContainerNPCCompanion(final EntityNPCInterface npc, final EntityPlayer player) {
        super(player);
        this.role = (RoleCompanion)npc.roleInterface;
        for (int k = 0; k < 3; ++k) {
            for (int j1 = 0; j1 < 9; ++j1) {
                this.func_75146_a(new Slot((IInventory)player.field_71071_by, j1 + k * 9 + 9, 6 + j1 * 18, 87 + k * 18));
            }
        }
        for (int l = 0; l < 9; ++l) {
            this.func_75146_a(new Slot((IInventory)player.field_71071_by, l, 6 + l * 18, 145));
        }
        if (this.role.talents.containsKey(EnumCompanionTalent.INVENTORY)) {
            for (int size = (this.role.getTalentLevel(EnumCompanionTalent.INVENTORY) + 1) * 2, i = 0; i < size; ++i) {
                this.func_75146_a(new Slot((IInventory)this.role.inventory, i, 114 + i % 3 * 18, 8 + i / 3 * 18));
            }
        }
        if (this.role.getTalentLevel(EnumCompanionTalent.ARMOR) > 0) {
            this.func_75146_a((Slot)new SlotCompanionArmor(this.role, (IInventory)npc.inventory, 0, 6, 8, EntityEquipmentSlot.HEAD));
            this.func_75146_a((Slot)new SlotCompanionArmor(this.role, (IInventory)npc.inventory, 1, 6, 26, EntityEquipmentSlot.CHEST));
            this.func_75146_a((Slot)new SlotCompanionArmor(this.role, (IInventory)npc.inventory, 2, 6, 44, EntityEquipmentSlot.LEGS));
            this.func_75146_a((Slot)new SlotCompanionArmor(this.role, (IInventory)npc.inventory, 3, 6, 62, EntityEquipmentSlot.FEET));
        }
        if (this.role.getTalentLevel(EnumCompanionTalent.SWORD) > 0) {
            this.func_75146_a((Slot)new SlotCompanionWeapon(this.role, (IInventory)npc.inventory, 4, 79, 17));
        }
    }
    
    public ItemStack func_82846_b(final EntityPlayer par1EntityPlayer, final int i) {
        return ItemStack.field_190927_a;
    }
    
    public void func_75134_a(final EntityPlayer entityplayer) {
        super.func_75134_a(entityplayer);
        this.role.setStats();
    }
}
