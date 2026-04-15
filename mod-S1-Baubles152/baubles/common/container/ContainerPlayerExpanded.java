// 
// Decompiled by Procyon v0.6.0
// 

package baubles.common.container;

import net.minecraft.entity.EntityLivingBase;
import baubles.api.IBauble;
import net.minecraft.entity.EntityLiving;
import net.minecraft.item.ItemArmor;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.SlotCrafting;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import baubles.api.cap.BaublesCapabilities;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.player.EntityPlayer;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraft.inventory.InventoryCraftResult;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.inventory.Container;

public class ContainerPlayerExpanded extends Container
{
    public final InventoryCrafting craftMatrix;
    public final InventoryCraftResult craftResult;
    public IBaublesItemHandler baubles;
    public boolean isLocalWorld;
    private final EntityPlayer thePlayer;
    private static final EntityEquipmentSlot[] equipmentSlots;
    
    public ContainerPlayerExpanded(final InventoryPlayer playerInv, final boolean par2, final EntityPlayer player) {
        this.craftMatrix = new InventoryCrafting((Container)this, 2, 2);
        this.craftResult = new InventoryCraftResult();
        this.isLocalWorld = par2;
        this.thePlayer = player;
        this.baubles = (IBaublesItemHandler)player.getCapability((Capability)BaublesCapabilities.CAPABILITY_BAUBLES, (EnumFacing)null);
        this.func_75146_a((Slot)new SlotCrafting(playerInv.field_70458_d, this.craftMatrix, (IInventory)this.craftResult, 0, 154, 28));
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 2; ++j) {
                this.func_75146_a(new Slot((IInventory)this.craftMatrix, j + i * 2, 116 + j * 18, 18 + i * 18));
            }
        }
        for (int k = 0; k < 4; ++k) {
            final EntityEquipmentSlot slot = ContainerPlayerExpanded.equipmentSlots[k];
            this.func_75146_a((Slot)new Slot(playerInv, 36 + (3 - k), 8, 8 + k * 18) {
                public int func_75219_a() {
                    return 1;
                }
                
                public boolean func_75214_a(final ItemStack stack) {
                    return stack.func_77973_b().isValidArmor(stack, slot, (Entity)player);
                }
                
                public boolean func_82869_a(final EntityPlayer playerIn) {
                    final ItemStack itemstack = this.func_75211_c();
                    return (itemstack.func_190926_b() || playerIn.func_184812_l_() || !EnchantmentHelper.func_190938_b(itemstack)) && super.func_82869_a(playerIn);
                }
                
                public String func_178171_c() {
                    return ItemArmor.field_94603_a[slot.func_188454_b()];
                }
            });
        }
        this.func_75146_a((Slot)new SlotBauble(player, this.baubles, 0, 77, 8));
        this.func_75146_a((Slot)new SlotBauble(player, this.baubles, 1, 77, 26));
        this.func_75146_a((Slot)new SlotBauble(player, this.baubles, 2, 77, 44));
        this.func_75146_a((Slot)new SlotBauble(player, this.baubles, 3, 77, 62));
        this.func_75146_a((Slot)new SlotBauble(player, this.baubles, 4, 96, 8));
        this.func_75146_a((Slot)new SlotBauble(player, this.baubles, 5, 96, 26));
        this.func_75146_a((Slot)new SlotBauble(player, this.baubles, 6, 96, 44));
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)playerInv, j + (i + 1) * 9, 8 + j * 18, 84 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)playerInv, i, 8 + i * 18, 142));
        }
        this.func_75146_a((Slot)new Slot(playerInv, 40, 96, 62) {
            public boolean func_75214_a(final ItemStack stack) {
                return super.func_75214_a(stack);
            }
            
            public String func_178171_c() {
                return "minecraft:items/empty_armor_slot_shield";
            }
        });
        this.func_75130_a((IInventory)this.craftMatrix);
    }
    
    public void func_75130_a(final IInventory par1IInventory) {
        this.func_192389_a(this.thePlayer.func_130014_f_(), this.thePlayer, this.craftMatrix, this.craftResult);
    }
    
    public void func_75134_a(final EntityPlayer player) {
        super.func_75134_a(player);
        this.craftResult.func_174888_l();
        if (!player.field_70170_p.field_72995_K) {
            this.func_193327_a(player, player.field_70170_p, (IInventory)this.craftMatrix);
        }
    }
    
    public boolean func_75145_c(final EntityPlayer par1EntityPlayer) {
        return true;
    }
    
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(index);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            final EntityEquipmentSlot entityequipmentslot = EntityLiving.func_184640_d(itemstack);
            final int slotShift = this.baubles.getSlots();
            if (index == 0) {
                if (!this.func_75135_a(itemstack2, 9 + slotShift, 45 + slotShift, true)) {
                    return ItemStack.field_190927_a;
                }
                slot.func_75220_a(itemstack2, itemstack);
            }
            else if (index >= 1 && index < 5) {
                if (!this.func_75135_a(itemstack2, 9 + slotShift, 45 + slotShift, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (index >= 5 && index < 9) {
                if (!this.func_75135_a(itemstack2, 9 + slotShift, 45 + slotShift, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (index >= 9 && index < 9 + slotShift) {
                if (!this.func_75135_a(itemstack2, 9 + slotShift, 45 + slotShift, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (entityequipmentslot.func_188453_a() == EntityEquipmentSlot.Type.ARMOR && !this.field_75151_b.get(8 - entityequipmentslot.func_188454_b()).func_75216_d()) {
                final int i = 8 - entityequipmentslot.func_188454_b();
                if (!this.func_75135_a(itemstack2, i, i + 1, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (entityequipmentslot == EntityEquipmentSlot.OFFHAND && !this.field_75151_b.get(45 + slotShift).func_75216_d()) {
                if (!this.func_75135_a(itemstack2, 45 + slotShift, 46 + slotShift, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (itemstack.hasCapability((Capability)BaublesCapabilities.CAPABILITY_ITEM_BAUBLE, (EnumFacing)null)) {
                final IBauble bauble = (IBauble)itemstack.getCapability((Capability)BaublesCapabilities.CAPABILITY_ITEM_BAUBLE, (EnumFacing)null);
                for (final int baubleSlot : bauble.getBaubleType(itemstack).getValidSlots()) {
                    if (bauble.canEquip(itemstack2, (EntityLivingBase)this.thePlayer) && !this.field_75151_b.get(baubleSlot + 9).func_75216_d() && !this.func_75135_a(itemstack2, baubleSlot + 9, baubleSlot + 10, false)) {
                        return ItemStack.field_190927_a;
                    }
                    if (itemstack2.func_190916_E() == 0) {
                        break;
                    }
                }
            }
            else if (index >= 9 + slotShift && index < 36 + slotShift) {
                if (!this.func_75135_a(itemstack2, 36 + slotShift, 45 + slotShift, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (index >= 36 + slotShift && index < 45 + slotShift) {
                if (!this.func_75135_a(itemstack2, 9 + slotShift, 36 + slotShift, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(itemstack2, 9 + slotShift, 45 + slotShift, false)) {
                return ItemStack.field_190927_a;
            }
            if (itemstack2.func_190926_b()) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            if (itemstack2.func_190916_E() == itemstack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            if (itemstack2.func_190926_b() && !this.baubles.isEventBlocked() && slot instanceof SlotBauble && itemstack.hasCapability((Capability)BaublesCapabilities.CAPABILITY_ITEM_BAUBLE, (EnumFacing)null)) {
                ((IBauble)itemstack.getCapability((Capability)BaublesCapabilities.CAPABILITY_ITEM_BAUBLE, (EnumFacing)null)).onUnequipped(itemstack, (EntityLivingBase)playerIn);
            }
            final ItemStack itemstack3 = slot.func_190901_a(playerIn, itemstack2);
            if (index == 0) {
                playerIn.func_71019_a(itemstack3, false);
            }
        }
        return itemstack;
    }
    
    public boolean func_94530_a(final ItemStack stack, final Slot slot) {
        return slot.field_75224_c != this.craftResult && super.func_94530_a(stack, slot);
    }
    
    static {
        equipmentSlots = new EntityEquipmentSlot[] { EntityEquipmentSlot.HEAD, EntityEquipmentSlot.CHEST, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.FEET };
    }
}
