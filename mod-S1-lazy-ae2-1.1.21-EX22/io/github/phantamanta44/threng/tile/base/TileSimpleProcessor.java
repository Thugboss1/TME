// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.tile.base;

import java.util.function.Predicate;
import io.github.phantamanta44.threng.util.AppEngUtils;
import io.github.phantamanta44.libnine.util.helper.InventoryUtils;
import net.minecraftforge.items.IItemHandler;
import io.github.phantamanta44.libnine.util.collection.Accrue;
import java.util.Objects;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.LibNine;
import io.github.phantamanta44.libnine.util.world.BlockSide;
import javax.annotation.Nullable;
import io.github.phantamanta44.libnine.util.TriBool;
import io.github.phantamanta44.libnine.util.data.serialization.AutoSerialize;
import io.github.phantamanta44.libnine.capability.impl.L9AspectSlot;
import io.github.phantamanta44.threng.util.SlotType;
import io.github.phantamanta44.libnine.util.world.IAllocableSides;
import io.github.phantamanta44.libnine.recipe.IRcp;
import io.github.phantamanta44.libnine.recipe.output.IRcpOut;
import io.github.phantamanta44.libnine.recipe.input.IRcpIn;

public abstract class TileSimpleProcessor<IT, OT, I extends IRcpIn<IT>, O extends IRcpOut<OT>, R extends IRcp<IT, I, O>> extends TileMachine implements IAllocableSides<SlotType.BasicIO>, IDroppableInventory
{
    private final Class<R> recipeType;
    @AutoSerialize(sync = false)
    private final L9AspectSlot slotUpgrade;
    private TriBool canWork;
    @Nullable
    private R activeRecipe;
    @Nullable
    private O activeRecipeOutput;
    private int maxWork;
    private int energyCost;
    
    public TileSimpleProcessor(final Class<R> recipeType, final int energyBuffer) {
        super(energyBuffer);
        this.slotUpgrade = (L9AspectSlot)new UpgradeSlot(this);
        this.canWork = TriBool.NONE;
        this.activeRecipe = null;
        this.activeRecipeOutput = null;
        this.maxWork = -1;
        this.energyCost = -1;
        this.recipeType = recipeType;
    }
    
    @Nullable
    public R getActiveRecipe() {
        return this.activeRecipe;
    }
    
    protected abstract IAllocableSides<SlotType.BasicIO> getSidedIo();
    
    public void setFace(final BlockSide face, final SlotType.BasicIO state) {
        this.getSidedIo().setFace(face, (Enum)state);
        this.setDirty();
    }
    
    public SlotType.BasicIO getFace(final BlockSide face) {
        return (SlotType.BasicIO)this.getSidedIo().getFace(face);
    }
    
    @Override
    protected boolean canWork() {
        if (this.canWork == TriBool.NONE) {
            final IT input = this.getInput();
            final R newRecipe = (R)LibNine.PROXY.getRecipeManager().getRecipeList((Class)this.recipeType).findRecipe((Object)input);
            if (newRecipe != null) {
                if (newRecipe != this.activeRecipe) {
                    this.activeRecipe = newRecipe;
                    this.resetWork();
                }
                this.activeRecipeOutput = (O)this.activeRecipe.mapToOutput((Object)input);
                this.canWork = TriBool.wrap(this.activeRecipeOutput.isAcceptable(this.getOutputEnvironment()));
            }
            else {
                this.activeRecipe = null;
                this.canWork = TriBool.FALSE;
            }
        }
        return this.canWork.value;
    }
    
    @Override
    protected int getDeltaWork() {
        return 1;
    }
    
    @Override
    protected int getMaxWork() {
        if (this.maxWork == -1) {
            this.maxWork = this.getBaseMaxWork() - this.getUpgradeReducedWork();
        }
        return this.maxWork;
    }
    
    @Override
    protected int getEnergyCost() {
        if (this.energyCost == -1) {
            this.energyCost = (this.getBaseEnergyPerOperation() + this.getUpgradeEnergyCost()) / this.getMaxWork();
        }
        return this.energyCost;
    }
    
    protected int getUpgradeCount() {
        final ItemStack stack = this.slotUpgrade.getStackInSlot();
        return stack.func_190926_b() ? 0 : stack.func_190916_E();
    }
    
    @Override
    protected void onWorkFinished() {
        this.acceptOutput(Objects.requireNonNull(this.activeRecipe).input().consume(this.getInput()), Objects.requireNonNull(this.activeRecipeOutput));
    }
    
    protected void markWorkStateDirty() {
        this.canWork = TriBool.NONE;
    }
    
    protected abstract int getBaseEnergyPerOperation();
    
    protected abstract int getUpgradeEnergyCost();
    
    protected abstract int getBaseMaxWork();
    
    protected abstract int getUpgradeReducedWork();
    
    protected abstract IT getInput();
    
    protected abstract OT getOutputEnvironment();
    
    protected abstract void acceptOutput(final IT p0, final O p1);
    
    public L9AspectSlot getUpgradeSlot() {
        return this.slotUpgrade;
    }
    
    public void collectDrops(final Accrue<ItemStack> drops) {
        InventoryUtils.accrue((Accrue)drops, new IItemHandler[] { (IItemHandler)this.slotUpgrade });
    }
    
    private static class UpgradeSlot extends L9AspectSlot.Observable
    {
        UpgradeSlot(final TileSimpleProcessor<?, ?, ?, ?, ?> tile) {
            super((Predicate)AppEngUtils.IS_UPGRADE_ACCEL, (s, o, n) -> tile.maxWork = (tile.energyCost = -1));
        }
        
        public int getSlotLimit() {
            return 8;
        }
    }
}
