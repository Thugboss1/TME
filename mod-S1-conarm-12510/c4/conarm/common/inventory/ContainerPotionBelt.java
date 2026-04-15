// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.inventory;

import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.inventory.ClickType;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import slimeknights.tconstruct.library.Util;
import c4.conarm.common.ConstructsRegistry;
import net.minecraft.inventory.Slot;
import c4.conarm.common.armor.modifiers.accessories.ModTravelPotion;
import slimeknights.tconstruct.library.utils.ModifierTagHolder;
import c4.conarm.common.armor.modifiers.ArmorModifiers;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.inventory.Container;

public class ContainerPotionBelt extends Container
{
    private final IItemHandler potions;
    private final int defaultMaxSize;
    
    public ContainerPotionBelt(final IInventory playerInventory, final ItemStack belt) {
        this.defaultMaxSize = Items.field_151068_bn.getItemStackLimit(ItemStack.field_190927_a);
        final ModifierTagHolder modtag = ModifierTagHolder.getModifier(belt, ArmorModifiers.modTravelPotion.getIdentifier());
        final ModTravelPotion.PotionsData data = (ModTravelPotion.PotionsData)modtag.getTagData((Class)ModTravelPotion.PotionsData.class);
        this.potions = (IItemHandler)data.potions;
        for (int j = 0; j < this.potions.getSlots(); ++j) {
            this.func_75146_a((Slot)new SlotPotion(this.potions, j, 26 + j * 18, 20));
        }
        for (int l = 0; l < 3; ++l) {
            for (int k = 0; k < 9; ++k) {
                this.func_75146_a(new Slot(playerInventory, k + l * 9 + 9, 8 + k * 18, l * 18 + 51));
            }
        }
        for (int i1 = 0; i1 < 9; ++i1) {
            this.func_75146_a(new Slot(playerInventory, i1, 8 + i1 * 18, 109));
        }
    }
    
    public String getUnformattedText() {
        return Util.translate(String.format("%s.name", ConstructsRegistry.travelPotion.func_77658_a()), new Object[0]);
    }
    
    public boolean func_75145_c(@Nonnull final EntityPlayer player) {
        return true;
    }
    
    @Nonnull
    public ItemStack func_184996_a(final int slotId, final int dragType, final ClickType clickTypeIn, final EntityPlayer player) {
        if ((slotId < this.potions.getSlots() && clickTypeIn == ClickType.PICKUP) || (slotId >= this.potions.getSlots() && clickTypeIn == ClickType.QUICK_MOVE)) {
            setPotionStackSize(4);
        }
        final ItemStack stack = super.func_184996_a(slotId, dragType, clickTypeIn, player);
        setPotionStackSize(this.defaultMaxSize);
        return stack;
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.func_75139_a(index);
        if (slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            if (index < this.potions.getSlots()) {
                if (!this.mergePotionStack(itemstack2, this.potions.getSlots(), this.field_75151_b.size())) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(itemstack2, 0, this.potions.getSlots(), false)) {
                return ItemStack.field_190927_a;
            }
            if (itemstack2.func_190926_b()) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
        }
        return ItemStack.field_190927_a;
    }
    
    protected boolean mergePotionStack(final ItemStack stack, final int startIndex, final int endIndex) {
        boolean flag = false;
        int i = endIndex - 1;
        if (!stack.func_190926_b()) {
            while (i >= startIndex) {
                final Slot slot1 = this.field_75151_b.get(i);
                final ItemStack itemstack1 = slot1.func_75211_c();
                if (itemstack1.func_190926_b() && slot1.func_75214_a(stack)) {
                    slot1.func_75215_d(stack.func_77979_a(1));
                    slot1.func_75218_e();
                    flag = true;
                    break;
                }
                --i;
            }
        }
        return flag;
    }
    
    public void func_75134_a(final EntityPlayer playerIn) {
        super.func_75134_a(playerIn);
        final ModifierTagHolder modtag = ModifierTagHolder.getModifier(playerIn.func_184582_a(EntityEquipmentSlot.LEGS), ArmorModifiers.modTravelPotion.getIdentifier());
        final ModTravelPotion.PotionsData data = (ModTravelPotion.PotionsData)modtag.getTagData((Class)ModTravelPotion.PotionsData.class);
        for (int i = 0; i < this.potions.getSlots(); ++i) {
            data.potions.setStackInSlot(i, this.potions.getStackInSlot(i).func_77946_l());
        }
        modtag.save();
    }
    
    protected static void setPotionStackSize(final int amount) {
        Items.field_151068_bn.func_77625_d(amount);
        Items.field_185155_bH.func_77625_d(amount);
        Items.field_185156_bI.func_77625_d(amount);
    }
}
