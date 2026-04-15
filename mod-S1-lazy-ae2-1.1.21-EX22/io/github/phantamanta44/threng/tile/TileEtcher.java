// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.tile;

import net.minecraftforge.common.capabilities.ICapabilityProvider;
import io.github.phantamanta44.libnine.recipe.output.IRcpOut;
import io.github.phantamanta44.libnine.util.helper.InventoryUtils;
import io.github.phantamanta44.libnine.util.collection.Accrue;
import io.github.phantamanta44.libnine.util.world.IAllocableSides;
import io.github.phantamanta44.threng.util.ConjoinedItemHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import io.github.phantamanta44.threng.util.InsertOnlyItemHandler;
import io.github.phantamanta44.libnine.capability.provider.CapabilityBrokerDirPredicated;
import java.util.function.Supplier;
import io.github.phantamanta44.threng.ThrEngConfig;
import io.github.phantamanta44.threng.util.SlotType;
import io.github.phantamanta44.libnine.util.world.SideAlloc;
import io.github.phantamanta44.libnine.capability.impl.L9AspectSlot;
import io.github.phantamanta44.libnine.util.data.serialization.AutoSerialize;
import io.github.phantamanta44.libnine.capability.impl.L9AspectInventory;
import io.github.phantamanta44.libnine.tile.RegisterTile;
import io.github.phantamanta44.threng.recipe.EtchRecipe;
import io.github.phantamanta44.libnine.recipe.output.ItemStackOutput;
import io.github.phantamanta44.threng.recipe.component.TriItemInput;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.util.tuple.ITriple;
import io.github.phantamanta44.threng.tile.base.TileSimpleProcessor;

@RegisterTile("threng")
public class TileEtcher extends TileSimpleProcessor<ITriple<ItemStack, ItemStack, ItemStack>, ItemStack, TriItemInput, ItemStackOutput, EtchRecipe>
{
    @AutoSerialize(sync = false)
    private final L9AspectInventory invInput;
    @AutoSerialize(sync = false)
    private final L9AspectSlot slotOutput;
    @AutoSerialize
    private final SideAlloc<SlotType.BasicIO> sides;
    
    public TileEtcher() {
        super(EtchRecipe.class, ThrEngConfig.processing.etcherEnergyBuffer);
        this.invInput = new L9AspectInventory.Observable(3, (s, o, n) -> this.markWorkStateDirty()).withPredicate(0, s -> EtchRecipe.isInputValidForSlot(s, 0)).withPredicate(1, s -> EtchRecipe.isInputValidForSlot(s, 1)).withPredicate(2, s -> !EtchRecipe.isInputValidForSlot(s, 0) && !EtchRecipe.isInputValidForSlot(s, 1));
        this.slotOutput = (L9AspectSlot)new L9AspectSlot.Observable(is -> false, (s, o, n) -> this.markWorkStateDirty());
        this.sides = (SideAlloc<SlotType.BasicIO>)new SideAlloc((Enum)SlotType.BasicIO.NONE, (Supplier)this::getFrontFace);
        this.setInitialized();
    }
    
    protected CapabilityBrokerDirPredicated initCapabilities() {
        final InsertOnlyItemHandler inputs = new InsertOnlyItemHandler((IItemHandler)this.invInput);
        return super.initCapabilities().with(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (Object)inputs, this.sides.getPredicate((Enum)SlotType.BasicIO.INPUT)).with(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (Object)this.slotOutput, this.sides.getPredicate((Enum)SlotType.BasicIO.OUTPUT)).with(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (Object)new ConjoinedItemHandler(new IItemHandler[] { (IItemHandler)inputs, (IItemHandler)this.slotOutput }), this.sides.getPredicate((Enum)SlotType.BasicIO.OMNI));
    }
    
    public IAllocableSides<SlotType.BasicIO> getSidedIo() {
        return (IAllocableSides<SlotType.BasicIO>)this.sides;
    }
    
    @Override
    protected int getBaseEnergyPerOperation() {
        return ThrEngConfig.processing.etcherEnergyCostBase;
    }
    
    @Override
    protected int getUpgradeEnergyCost() {
        return ThrEngConfig.processing.etcherEnergyCostUpgrade * this.getUpgradeCount();
    }
    
    @Override
    protected int getBaseMaxWork() {
        return ThrEngConfig.processing.etcherWorkTicksBase;
    }
    
    @Override
    protected int getUpgradeReducedWork() {
        return ThrEngConfig.processing.etcherWorkTicksUpgrade * this.getUpgradeCount();
    }
    
    @Override
    protected ITriple<ItemStack, ItemStack, ItemStack> getInput() {
        return (ITriple<ItemStack, ItemStack, ItemStack>)ITriple.of((Object)this.invInput.getStackInSlot(0), (Object)this.invInput.getStackInSlot(1), (Object)this.invInput.getStackInSlot(2));
    }
    
    @Override
    protected ItemStack getOutputEnvironment() {
        return this.slotOutput.getStackInSlot();
    }
    
    @Override
    protected void acceptOutput(final ITriple<ItemStack, ItemStack, ItemStack> newInputs, final ItemStackOutput output) {
        this.invInput.setStackInSlot(0, (ItemStack)newInputs.getA());
        this.invInput.setStackInSlot(1, (ItemStack)newInputs.getB());
        this.invInput.setStackInSlot(2, (ItemStack)newInputs.getC());
        if (this.slotOutput.getStackInSlot().func_190926_b()) {
            this.slotOutput.setStackInSlot(output.getOutput().func_77946_l());
        }
        else {
            this.slotOutput.getStackInSlot().func_190917_f(output.getOutput().func_190916_E());
        }
    }
    
    public IItemHandler getInputSlots() {
        return (IItemHandler)this.invInput;
    }
    
    public IItemHandler getOutputSlot() {
        return (IItemHandler)this.slotOutput;
    }
    
    @Override
    public void collectDrops(final Accrue<ItemStack> drops) {
        super.collectDrops(drops);
        InventoryUtils.accrue((Accrue)drops, new IItemHandler[] { (IItemHandler)this.invInput, (IItemHandler)this.slotOutput });
    }
}
