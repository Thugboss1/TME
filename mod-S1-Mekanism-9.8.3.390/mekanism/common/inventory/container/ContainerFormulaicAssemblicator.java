// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container;

import mekanism.common.inventory.slot.SlotOutput;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import mekanism.common.inventory.slot.SlotSpecific;
import net.minecraft.inventory.IInventory;
import mekanism.common.inventory.slot.SlotEnergy;
import javax.annotation.Nonnull;
import mekanism.common.item.ItemCraftingFormula;
import mekanism.common.util.ChargeUtils;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.common.tile.TileEntityFormulaicAssemblicator;

public class ContainerFormulaicAssemblicator extends ContainerMekanism<TileEntityFormulaicAssemblicator>
{
    public ContainerFormulaicAssemblicator(final InventoryPlayer inventory, final TileEntityFormulaicAssemblicator tile) {
        super(tile, inventory);
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotID) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot currentSlot = this.field_75151_b.get(slotID);
        if (currentSlot != null && currentSlot.func_75216_d()) {
            final ItemStack slotStack = currentSlot.func_75211_c();
            stack = slotStack.func_77946_l();
            if (ChargeUtils.canBeDischarged(slotStack)) {
                if (slotID != 0) {
                    if (!this.func_75135_a(slotStack, 0, 1, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, 34, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotStack.func_77973_b() instanceof ItemCraftingFormula) {
                if (slotID != 1) {
                    if (!this.func_75135_a(slotStack, 1, 2, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, 34, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID >= 2 && slotID <= 19) {
                if (!this.func_75135_a(slotStack, 34, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (((TileEntityFormulaicAssemblicator)this.tileEntity).formula == null || ((TileEntityFormulaicAssemblicator)this.tileEntity).formula.isIngredient(((TileEntityFormulaicAssemblicator)this.tileEntity).func_145831_w(), slotStack)) {
                if (!this.func_75135_a(slotStack, 2, 20, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID >= 34 && slotID <= 60) {
                if (!this.func_75135_a(slotStack, 61, this.field_75151_b.size(), false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID > 60) {
                if (!this.func_75135_a(slotStack, 34, 60, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(slotStack, 34, this.field_75151_b.size(), true)) {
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
    
    @Override
    protected void addSlots() {
        this.func_75146_a((Slot)new SlotEnergy.SlotDischarge((IInventory)this.tileEntity, 1, 152, 76));
        this.func_75146_a((Slot)new SlotSpecific((IInventory)this.tileEntity, 2, 6, 26, ItemCraftingFormula.class));
        for (int slotY = 0; slotY < 2; ++slotY) {
            for (int slotX = 0; slotX < 9; ++slotX) {
                this.func_75146_a(new Slot((IInventory)this.tileEntity, slotX + slotY * 9 + 3, 8 + slotX * 18, 98 + slotY * 18));
            }
        }
        for (int slotY = 0; slotY < 3; ++slotY) {
            for (int slotX = 0; slotX < 3; ++slotX) {
                this.func_75146_a((Slot)new Slot(this.tileEntity, slotX + slotY * 3 + 27, 26 + slotX * 18, 17 + slotY * 18) {
                    public boolean func_75214_a(final ItemStack stack) {
                        return !((TileEntityFormulaicAssemblicator)ContainerFormulaicAssemblicator.this.tileEntity).autoMode;
                    }
                    
                    public boolean func_82869_a(final EntityPlayer player) {
                        return !((TileEntityFormulaicAssemblicator)ContainerFormulaicAssemblicator.this.tileEntity).autoMode;
                    }
                    
                    @SideOnly(Side.CLIENT)
                    public boolean func_111238_b() {
                        return !((TileEntityFormulaicAssemblicator)ContainerFormulaicAssemblicator.this.tileEntity).autoMode;
                    }
                });
            }
        }
        for (int slotY = 0; slotY < 3; ++slotY) {
            for (int slotX = 0; slotX < 2; ++slotX) {
                this.func_75146_a((Slot)new SlotOutput((IInventory)this.tileEntity, slotX + slotY * 2 + 21, 116 + slotX * 18, 17 + slotY * 18));
            }
        }
    }
    
    @Override
    protected int getInventoryOffset() {
        return 148;
    }
}
