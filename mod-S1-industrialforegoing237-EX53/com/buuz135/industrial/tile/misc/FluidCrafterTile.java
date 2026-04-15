// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.misc;

import java.util.ArrayList;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;
import net.ndrei.teslacorelib.gui.LockedInventoryTogglePiece;
import net.ndrei.teslacorelib.gui.BasicRenderedGuiPiece;
import net.minecraft.util.ResourceLocation;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import java.util.List;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import org.jetbrains.annotations.NotNull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.NonNullList;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import com.buuz135.industrial.utils.CraftingUtils;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.ndrei.teslacorelib.inventory.FluidTankType;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.items.ItemStackHandler;
import net.ndrei.teslacorelib.inventory.LockableItemHandler;
import net.minecraftforge.fluids.IFluidTank;
import com.buuz135.industrial.tile.CustomSidedTileEntity;

public class FluidCrafterTile extends CustomSidedTileEntity
{
    private IFluidTank tank;
    private LockableItemHandler crafting;
    private ItemStackHandler output;
    private int tick;
    
    public FluidCrafterTile() {
        super(FluidCrafterTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.tank = this.addSimpleFluidTank(8000, "tank", EnumDyeColor.BLUE, 18, 25, FluidTankType.BOTH, fluidStack -> true, fluidStack -> true);
        this.crafting = (LockableItemHandler)this.addSimpleInventory(9, "crafting", EnumDyeColor.GREEN, "crafting", new BoundingRectangle(58, 25, 54, 54), (stack, integer) -> true, (stack, integer) -> false, true, (Integer)null);
        this.output = (ItemStackHandler)this.addSimpleInventory(1, "output", EnumDyeColor.ORANGE, "output", new BoundingRectangle(148, 43, 18, 18), (stack, integer) -> false, (stack, integer) -> true, false, (Integer)null);
        this.tick = 0;
    }
    
    protected void innerUpdate() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        ++this.tick;
        if (this.tick >= 40) {
            this.tick = 0;
        }
        if (this.crafting.getLocked() && this.tick == 0 && this.hasOnlyOneFluid()) {
            final Fluid fluid = this.getRecipeFluid();
            if (fluid == null) {
                return;
            }
            final int bucketAmount = this.getFluidAmount(fluid);
            final FluidStack stack = this.tank.drain(bucketAmount * 1000, false);
            if (stack != null && stack.getFluid().equals(fluid) && stack.amount == bucketAmount * 1000) {
                final IRecipe recipe = CraftingUtils.findRecipe(this.field_145850_b, this.simulateRecipeEntries(fluid));
                if (recipe == null || recipe.func_77571_b().func_190926_b()) {
                    return;
                }
                if (ItemHandlerHelper.insertItem((IItemHandler)this.output, recipe.func_77571_b().func_77946_l(), true).func_190926_b() && this.areAllSolidsPresent(fluid)) {
                    final NonNullList<ItemStack> remaining = (NonNullList<ItemStack>)recipe.func_179532_b(CraftingUtils.genCraftingInventory(this.field_145850_b, this.simulateRecipeEntries(fluid)));
                    for (int i = 0; i < this.crafting.getSlots(); ++i) {
                        if (!this.isStackCurrentFluid(fluid, this.crafting.getFilterStack(i))) {
                            if (((ItemStack)remaining.get(i)).func_190926_b()) {
                                this.crafting.getStackInSlot(i).func_190918_g(1);
                            }
                            else {
                                this.crafting.setStackInSlot(i, ((ItemStack)remaining.get(i)).func_77946_l());
                            }
                        }
                    }
                    this.tank.drain(bucketAmount * 1000, true);
                    ItemHandlerHelper.insertItem((IItemHandler)this.output, recipe.func_77571_b().func_77946_l(), false);
                }
            }
        }
    }
    
    public void func_145839_a(@NotNull final NBTTagCompound compound) {
        this.tick = compound.func_74762_e("Tick");
        super.func_145839_a(compound);
    }
    
    @NotNull
    public NBTTagCompound func_189515_b(@NotNull final NBTTagCompound compound) {
        final NBTTagCompound compound2 = super.func_189515_b(compound);
        compound2.func_74768_a("Tick", this.tick);
        return compound2;
    }
    
    @NotNull
    public List<IGuiContainerPiece> getGuiContainerPieces(final BasicTeslaGuiContainer<?> container) {
        final List<IGuiContainerPiece> pieces = super.getGuiContainerPieces((BasicTeslaGuiContainer)container);
        pieces.add((IGuiContainerPiece)new BasicRenderedGuiPiece(118, 45, 25, 18, new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 24, 5));
        pieces.add((IGuiContainerPiece)new LockedInventoryTogglePiece(116, 64, (SidedTileEntity)this, EnumDyeColor.GREEN));
        return pieces;
    }
    
    public Fluid getRecipeFluid() {
        if (this.tank.getFluid() != null) {
            return this.tank.getFluid().getFluid();
        }
        for (final ItemStack stack : this.crafting.getFilter()) {
            if (!stack.func_190926_b()) {
                if (stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
                    final IFluidHandlerItem fluidHandlerItem = (IFluidHandlerItem)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
                    if (fluidHandlerItem != null && fluidHandlerItem.drain(Integer.MAX_VALUE, false) != null) {
                        return fluidHandlerItem.drain(Integer.MAX_VALUE, false).getFluid();
                    }
                }
            }
        }
        return null;
    }
    
    public int getFluidAmount(final Fluid fluid) {
        int i = 0;
        for (final ItemStack stack : this.crafting.getFilter()) {
            if (!stack.func_190926_b()) {
                if (this.isStackCurrentFluid(fluid, stack)) {
                    ++i;
                }
            }
        }
        return i;
    }
    
    public boolean areAllSolidsPresent(final Fluid fluid) {
        for (int i = 0; i < this.crafting.getSlots(); ++i) {
            if (!this.isStackCurrentFluid(fluid, this.crafting.getFilter()[i])) {
                if (!this.crafting.getFilter()[i].func_190926_b()) {
                    if (this.crafting.getStackInSlot(i).func_190926_b()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    private boolean isStackCurrentFluid(final Fluid fluid, final ItemStack stack) {
        if (!stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
            return false;
        }
        final IFluidHandlerItem fluidHandlerItem = (IFluidHandlerItem)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
        return fluidHandlerItem != null && fluidHandlerItem.drain(Integer.MAX_VALUE, false) != null && fluidHandlerItem.drain(Integer.MAX_VALUE, false).getFluid().equals(fluid);
    }
    
    protected boolean supportsAddons() {
        return false;
    }
    
    public boolean hasOnlyOneFluid() {
        final Fluid tankFluid = (this.tank.getFluid() != null) ? this.tank.getFluid().getFluid() : null;
        final List<Fluid> fluids = new ArrayList<Fluid>();
        for (final ItemStack stack : this.crafting.getFilter()) {
            if (!stack.func_190926_b()) {
                if (stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
                    final IFluidHandlerItem fluidHandlerItem = (IFluidHandlerItem)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
                    final FluidStack fluid = fluidHandlerItem.drain(Integer.MAX_VALUE, false);
                    if (fluid != null && !fluids.contains(fluid.getFluid())) {
                        fluids.add(fluid.getFluid());
                    }
                }
            }
        }
        if (tankFluid != null) {
            fluids.remove(tankFluid);
        }
        return fluids.size() <= 1;
    }
    
    public ItemStack[] simulateRecipeEntries(final Fluid fluid) {
        final ItemStack[] itemStacks = new ItemStack[9];
        for (int i = 0; i < this.crafting.getSlots(); ++i) {
            if (this.crafting.getFilter()[i].func_190926_b()) {
                itemStacks[i] = ItemStack.field_190927_a;
            }
            else if (this.isStackCurrentFluid(fluid, this.crafting.getFilterStack(i))) {
                itemStacks[i] = this.crafting.getFilter()[i].func_77946_l();
            }
            else {
                itemStacks[i] = this.crafting.getStackInSlot(i);
            }
        }
        return itemStacks;
    }
}
