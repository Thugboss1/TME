// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container;

import mekanism.common.inventory.slot.SlotEnergy;
import mekanism.common.inventory.slot.SlotOutput;
import net.minecraft.inventory.IInventory;
import java.util.Iterator;
import net.minecraftforge.items.ItemHandlerHelper;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.recipe.inputs.InfusionInput;
import javax.annotation.Nonnull;
import mekanism.common.util.ChargeUtils;
import mekanism.api.infuse.InfuseRegistry;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.common.tile.TileEntityMetallurgicInfuser;

public class ContainerMetallurgicInfuser extends ContainerMekanism<TileEntityMetallurgicInfuser>
{
    public ContainerMetallurgicInfuser(final InventoryPlayer inventory, final TileEntityMetallurgicInfuser tile) {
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
                if (InfuseRegistry.getObject(slotStack) != null && (((TileEntityMetallurgicInfuser)this.tileEntity).infuseStored.getType() == null || ((TileEntityMetallurgicInfuser)this.tileEntity).infuseStored.getType() == InfuseRegistry.getObject(slotStack).type)) {
                    if (!this.func_75135_a(slotStack, 0, 1, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (ChargeUtils.canBeDischarged(slotStack)) {
                    if (!this.func_75135_a(slotStack, 3, 4, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (this.isInputItem(slotStack)) {
                    if (!this.func_75135_a(slotStack, 1, 2, false)) {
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
    
    public boolean isInputItem(final ItemStack itemStack) {
        if (((TileEntityMetallurgicInfuser)this.tileEntity).infuseStored.getType() != null) {
            return RecipeHandler.getMetallurgicInfuserRecipe(new InfusionInput(((TileEntityMetallurgicInfuser)this.tileEntity).infuseStored, itemStack)) != null;
        }
        for (final InfusionInput input : RecipeHandler.Recipe.METALLURGIC_INFUSER.get().keySet()) {
            if (ItemHandlerHelper.canItemStacksStack(input.inputStack, itemStack)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    protected void addSlots() {
        this.func_75146_a(new Slot((IInventory)this.tileEntity, 1, 17, 35));
        this.func_75146_a(new Slot((IInventory)this.tileEntity, 2, 51, 43));
        this.func_75146_a((Slot)new SlotOutput((IInventory)this.tileEntity, 3, 109, 43));
        this.func_75146_a((Slot)new SlotEnergy.SlotDischarge((IInventory)this.tileEntity, 4, 143, 35));
    }
}
