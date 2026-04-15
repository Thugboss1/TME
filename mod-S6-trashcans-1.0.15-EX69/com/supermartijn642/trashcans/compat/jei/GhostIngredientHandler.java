// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.compat.jei;

import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import java.util.Iterator;
import com.supermartijn642.trashcans.filter.ItemFilter;
import com.supermartijn642.trashcans.packet.PacketChangeLiquidFilter;
import com.supermartijn642.trashcans.filter.LiquidTrashCanFilters;
import com.supermartijn642.trashcans.compat.Compatibility;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.FluidStack;
import com.supermartijn642.trashcans.TrashCanTile;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.supermartijn642.trashcans.packet.PacketChangeItemFilter;
import com.supermartijn642.trashcans.TrashCans;
import com.supermartijn642.trashcans.screen.TrashCanContainer;
import net.minecraft.item.ItemStack;
import com.supermartijn642.trashcans.screen.LiquidTrashCanScreen;
import com.supermartijn642.trashcans.screen.UltimateTrashCanScreen;
import com.supermartijn642.trashcans.screen.ItemTrashCanScreen;
import java.awt.Rectangle;
import net.minecraft.inventory.Slot;
import java.util.ArrayList;
import java.util.List;
import com.supermartijn642.trashcans.screen.TrashCanScreen;
import mezz.jei.api.gui.IGhostIngredientHandler;

public class GhostIngredientHandler implements IGhostIngredientHandler<TrashCanScreen<?>>
{
    public <I> List<IGhostIngredientHandler.Target<I>> getTargets(final TrashCanScreen<?> screen, final I ingredient, final boolean doStart) {
        final List<IGhostIngredientHandler.Target<I>> targets = new ArrayList<IGhostIngredientHandler.Target<I>>();
        for (final Slot slot : screen.field_147002_h.field_75151_b) {
            final Rectangle bounds = new Rectangle(screen.getGuiLeft() + slot.field_75223_e, screen.getGuiTop() + slot.field_75221_f, 17, 17);
            final boolean isItemFilterSlot = (screen instanceof ItemTrashCanScreen && slot.field_75222_d >= 1 && slot.field_75222_d <= 9) || (screen instanceof UltimateTrashCanScreen && slot.field_75222_d >= 3 && slot.field_75222_d <= 11);
            final boolean isFluidFilterSlot = (screen instanceof LiquidTrashCanScreen && slot.field_75222_d >= 1 && slot.field_75222_d <= 9) || (screen instanceof UltimateTrashCanScreen && slot.field_75222_d >= 12 && slot.field_75222_d <= 20);
            if (isItemFilterSlot && ingredient instanceof ItemStack) {
                final int filterSlotNum = (screen instanceof ItemTrashCanScreen) ? (slot.field_75222_d - 1) : (slot.field_75222_d - 3);
                targets.add((IGhostIngredientHandler.Target<I>)new IGhostIngredientHandler.Target<I>() {
                    public Rectangle getArea() {
                        return bounds;
                    }
                    
                    public void accept(final I ingredient) {
                        final TrashCanTile tile = ((TrashCanContainer)screen.field_147002_h).getObjectOrClose();
                        if (tile != null) {
                            tile.itemFilter.set(filterSlotNum, (ItemStack)ingredient);
                            TrashCans.channel.sendToServer((IMessage)new PacketChangeItemFilter(tile.func_174877_v(), filterSlotNum, (ItemStack)ingredient));
                        }
                    }
                });
            }
            else {
                if (!isFluidFilterSlot) {
                    continue;
                }
                ItemStack repitem = ItemStack.field_190927_a;
                if (ingredient instanceof ItemStack) {
                    repitem = (ItemStack)ingredient;
                }
                else if (ingredient instanceof FluidStack) {
                    repitem = FluidUtil.getFilledBucket((FluidStack)ingredient);
                }
                else if (Compatibility.MEKANISM.isGasStack(ingredient)) {
                    repitem = Compatibility.MEKANISM.getChemicalTankForGasStack(ingredient);
                }
                if (repitem.func_190926_b()) {
                    continue;
                }
                final ItemStack finalrepitem = repitem;
                final int filterSlotNum2 = (screen instanceof LiquidTrashCanScreen) ? (slot.field_75222_d - 1) : (slot.field_75222_d - 12);
                targets.add((IGhostIngredientHandler.Target<I>)new IGhostIngredientHandler.Target<I>() {
                    public Rectangle getArea() {
                        return bounds;
                    }
                    
                    public void accept(final I ingredient) {
                        final ItemFilter filter = LiquidTrashCanFilters.createFilter(finalrepitem);
                        if (filter != null) {
                            final TrashCanTile tile = ((TrashCanContainer)screen.field_147002_h).getObjectOrClose();
                            if (tile != null) {
                                tile.liquidFilter.set(filterSlotNum2, filter);
                                TrashCans.channel.sendToServer((IMessage)new PacketChangeLiquidFilter(tile.func_174877_v(), filterSlotNum2, filter));
                            }
                        }
                    }
                });
            }
        }
        return targets;
    }
    
    public void onComplete() {
    }
    
    private boolean isValidFluidItem(final ItemStack stack) {
        return Compatibility.MEKANISM.doesItemHaveGasStored(stack) || getFluid(stack) != null;
    }
    
    private static FluidStack getFluid(final ItemStack stack) {
        if (!stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
            return null;
        }
        final IFluidHandler fluidHandler = (IFluidHandler)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
        return (fluidHandler == null || fluidHandler.getTankProperties() == null || fluidHandler.getTankProperties().length != 1 || fluidHandler.getTankProperties()[0].getContents() == null || fluidHandler.getTankProperties()[0].getContents().amount == 0) ? null : fluidHandler.getTankProperties()[0].getContents();
    }
}
