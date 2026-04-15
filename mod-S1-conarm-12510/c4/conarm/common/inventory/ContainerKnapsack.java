// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.inventory;

import net.minecraft.inventory.EntityEquipmentSlot;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import slimeknights.tconstruct.library.Util;
import c4.conarm.common.ConstructsRegistry;
import net.minecraftforge.items.SlotItemHandler;
import net.minecraft.inventory.Slot;
import c4.conarm.common.armor.modifiers.accessories.ModTravelSack;
import slimeknights.tconstruct.library.utils.ModifierTagHolder;
import c4.conarm.common.armor.modifiers.ArmorModifiers;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.inventory.Container;

public class ContainerKnapsack extends Container
{
    private final IItemHandler knapsack;
    private final int numRows;
    private final int yOffset;
    
    public ContainerKnapsack(final IInventory playerInventory, final ItemStack knapsack) {
        final ModifierTagHolder modtag = ModifierTagHolder.getModifier(knapsack, ArmorModifiers.modTravelSack.getIdentifier());
        final ModTravelSack.KnapsackData data = (ModTravelSack.KnapsackData)modtag.getTagData((Class)ModTravelSack.KnapsackData.class);
        this.knapsack = (IItemHandler)data.knapsack;
        this.numRows = 3;
        this.yOffset = (this.numRows - 4) * 18;
        this.initSlots(playerInventory, this.knapsack);
    }
    
    private void initSlots(final IInventory playerInventory, final IItemHandler knapsack) {
        this.addKnapsackSlots(knapsack);
        this.addPlayerSlots(playerInventory);
    }
    
    private void addPlayerSlots(final IInventory playerInventory) {
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.func_75146_a(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 103 + row * 18 + this.yOffset));
            }
        }
        for (int hotbar = 0; hotbar < 9; ++hotbar) {
            this.func_75146_a(new Slot(playerInventory, hotbar, 8 + hotbar * 18, 161 + this.yOffset));
        }
    }
    
    private void addKnapsackSlots(final IItemHandler knapsack) {
        for (int j = 0; j < this.numRows; ++j) {
            for (int k = 0; k < 9; ++k) {
                this.func_75146_a((Slot)new SlotItemHandler(knapsack, k + j * 9, 8 + k * 18, 18 + j * 18));
            }
        }
    }
    
    public String getUnformattedText() {
        return Util.translate(String.format("%s.name", ConstructsRegistry.travelSack.func_77658_a()), new Object[0]);
    }
    
    public boolean func_75145_c(@Nonnull final EntityPlayer player) {
        return true;
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.func_75139_a(index);
        if (slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            if (index < 27) {
                if (!this.func_75135_a(itemstack2, 27, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(itemstack2, 0, 27, false)) {
                return ItemStack.field_190927_a;
            }
            if (itemstack2.func_190926_b()) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
        }
        return itemstack;
    }
    
    public void func_75134_a(final EntityPlayer playerIn) {
        super.func_75134_a(playerIn);
        final ModifierTagHolder modtag = ModifierTagHolder.getModifier(playerIn.func_184582_a(EntityEquipmentSlot.CHEST), ArmorModifiers.modTravelSack.getIdentifier());
        final ModTravelSack.KnapsackData data = (ModTravelSack.KnapsackData)modtag.getTagData((Class)ModTravelSack.KnapsackData.class);
        for (int i = 0; i < this.knapsack.getSlots(); ++i) {
            data.knapsack.setStackInSlot(i, this.knapsack.getStackInSlot(i).func_77946_l());
        }
        modtag.save();
    }
}
