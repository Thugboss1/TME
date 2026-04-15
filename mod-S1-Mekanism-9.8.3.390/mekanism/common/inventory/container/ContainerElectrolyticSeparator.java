// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container;

import mekanism.common.inventory.slot.SlotEnergy;
import mekanism.common.inventory.slot.SlotStorageTank;
import net.minecraft.inventory.IInventory;
import mekanism.common.recipe.RecipeHandler;
import javax.annotation.Nonnull;
import mekanism.common.util.ChargeUtils;
import mekanism.common.MekanismFluids;
import mekanism.api.gas.IGasItem;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.common.tile.TileEntityElectrolyticSeparator;

public class ContainerElectrolyticSeparator extends ContainerMekanism<TileEntityElectrolyticSeparator>
{
    public ContainerElectrolyticSeparator(final InventoryPlayer inventory, final TileEntityElectrolyticSeparator tile) {
        super(tile, inventory);
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotID) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot currentSlot = this.field_75151_b.get(slotID);
        if (currentSlot != null && currentSlot.func_75216_d()) {
            final ItemStack slotStack = currentSlot.func_75211_c();
            stack = slotStack.func_77946_l();
            if (slotID != 0 && slotID != 1 && slotID != 2 && slotID != 3) {
                if (this.isCorrectFluid(slotStack)) {
                    if (!this.func_75135_a(slotStack, 0, 1, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (slotStack.func_77973_b() instanceof IGasItem) {
                    if (((IGasItem)slotStack.func_77973_b()).getGas(slotStack) != null) {
                        if (((IGasItem)slotStack.func_77973_b()).getGas(slotStack).getGas() == MekanismFluids.Hydrogen) {
                            if (!this.func_75135_a(slotStack, 1, 2, false)) {
                                return ItemStack.field_190927_a;
                            }
                        }
                        else if (((IGasItem)slotStack.func_77973_b()).getGas(slotStack).getGas() == MekanismFluids.Oxygen && !this.func_75135_a(slotStack, 2, 3, false)) {
                            return ItemStack.field_190927_a;
                        }
                    }
                    else if (((IGasItem)slotStack.func_77973_b()).getGas(slotStack) == null && !this.func_75135_a(slotStack, 1, 2, false) && !this.func_75135_a(slotStack, 2, 3, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (ChargeUtils.canBeDischarged(slotStack)) {
                    if (!this.func_75135_a(slotStack, 3, 4, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (slotID <= 30) {
                    if (!this.func_75135_a(slotStack, 31, this.field_75151_b.size(), false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, 4, 30, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(slotStack, 4, this.field_75151_b.size(), true)) {
                return ItemStack.field_190927_a;
            }
            if (slotStack.func_190916_E() == 0) {
                currentSlot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                currentSlot.func_75218_e();
            }
            if (slotStack.func_190916_E() == stack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            currentSlot.func_190901_a(player, slotStack);
        }
        return stack;
    }
    
    public boolean isCorrectFluid(final ItemStack itemStack) {
        return RecipeHandler.Recipe.ELECTROLYTIC_SEPARATOR.containsRecipe(itemStack);
    }
    
    @Override
    protected void addSlots() {
        this.func_75146_a(new Slot((IInventory)this.tileEntity, 0, 26, 35));
        this.func_75146_a((Slot)new SlotStorageTank((IInventory)this.tileEntity, 1, 59, 52));
        this.func_75146_a((Slot)new SlotStorageTank((IInventory)this.tileEntity, 2, 101, 52));
        this.func_75146_a((Slot)new SlotEnergy.SlotDischarge((IInventory)this.tileEntity, 3, 143, 35));
    }
}
