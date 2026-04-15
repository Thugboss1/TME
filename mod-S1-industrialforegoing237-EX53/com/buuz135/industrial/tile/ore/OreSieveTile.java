// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.ore;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.ndrei.teslacorelib.gui.BasicRenderedGuiPiece;
import net.minecraft.util.ResourceLocation;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import java.util.Iterator;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import com.buuz135.industrial.api.recipe.ore.OreFluidEntrySieve;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.ndrei.teslacorelib.inventory.FluidTankType;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.fluids.IFluidTank;
import net.ndrei.teslacorelib.inventory.LockableItemHandler;
import com.buuz135.industrial.tile.CustomElectricMachine;

public class OreSieveTile extends CustomElectricMachine
{
    private LockableItemHandler itemInput;
    private IFluidTank input;
    private ItemStackHandler output;
    
    public OreSieveTile() {
        super(OreSieveTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.input = this.addSimpleFluidTank(8000, "input", EnumDyeColor.BLUE, 70, 25, FluidTankType.INPUT, fluidStack -> true, fluidStack -> false);
        this.itemInput = (LockableItemHandler)this.addSimpleInventory(1, "input", EnumDyeColor.GREEN, "input", new BoundingRectangle(98, 26, 18, 18), (stack, integer) -> true, (stack, integer) -> false, true, (Integer)null);
        this.output = (ItemStackHandler)this.addSimpleInventory(1, "output", EnumDyeColor.ORANGE, "output", new BoundingRectangle(126, 44, 18, 18), (stack, integer) -> false, (stack, integer) -> true, false, (Integer)null);
    }
    
    protected float performWork() {
        for (final OreFluidEntrySieve recipe : OreFluidEntrySieve.ORE_FLUID_SIEVE) {
            if (recipe.getInput().isFluidEqual(this.input.getFluid()) && this.input.drain(recipe.getInput().amount, false) != null && this.input.drain(recipe.getInput().amount, false).amount == recipe.getInput().amount && ItemHandlerHelper.insertItem((IItemHandler)this.output, recipe.getOutput().func_77946_l(), true).func_190926_b() && recipe.getSieveItem().func_77969_a(this.itemInput.getStackInSlot(0))) {
                this.itemInput.getStackInSlot(0).func_190918_g(1);
                this.input.drain(recipe.getInput().amount, true);
                ItemHandlerHelper.insertItem((IItemHandler)this.output, recipe.getOutput().func_77946_l(), false);
                return 1.0f;
            }
        }
        return 0.0f;
    }
    
    @NotNull
    @Override
    public List<IGuiContainerPiece> getGuiContainerPieces(@NotNull final BasicTeslaGuiContainer<?> container) {
        final List<IGuiContainerPiece> pieces = super.getGuiContainerPieces(container);
        pieces.add((IGuiContainerPiece)new BasicRenderedGuiPiece(94, 45, 25, 18, new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 24, 5));
        return pieces;
    }
    
    protected boolean shouldAddFluidItemsInventory() {
        return false;
    }
}
