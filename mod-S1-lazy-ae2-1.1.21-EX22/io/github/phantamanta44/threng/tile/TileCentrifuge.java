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
import io.github.phantamanta44.libnine.util.data.serialization.AutoSerialize;
import io.github.phantamanta44.libnine.capability.impl.L9AspectSlot;
import io.github.phantamanta44.libnine.tile.RegisterTile;
import io.github.phantamanta44.threng.recipe.PurifyRecipe;
import io.github.phantamanta44.libnine.recipe.output.ItemStackOutput;
import io.github.phantamanta44.libnine.recipe.input.ItemStackInput;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.threng.tile.base.TileSimpleProcessor;

@RegisterTile("threng")
public class TileCentrifuge extends TileSimpleProcessor<ItemStack, ItemStack, ItemStackInput, ItemStackOutput, PurifyRecipe>
{
    @AutoSerialize(sync = false)
    private final L9AspectSlot slotInput;
    @AutoSerialize(sync = false)
    private final L9AspectSlot slotOutput;
    @AutoSerialize
    private final SideAlloc<SlotType.BasicIO> sides;
    
    public TileCentrifuge() {
        super(PurifyRecipe.class, ThrEngConfig.processing.centrifugeEnergyBuffer);
        this.slotInput = (L9AspectSlot)new L9AspectSlot.Observable((s, o, n) -> this.markWorkStateDirty());
        this.slotOutput = (L9AspectSlot)new L9AspectSlot.Observable(is -> false, (s, o, n) -> this.markWorkStateDirty());
        this.sides = (SideAlloc<SlotType.BasicIO>)new SideAlloc((Enum)SlotType.BasicIO.NONE, (Supplier)this::getFrontFace);
        this.setInitialized();
    }
    
    protected CapabilityBrokerDirPredicated initCapabilities() {
        final InsertOnlyItemHandler inputs = new InsertOnlyItemHandler((IItemHandler)this.slotInput);
        return super.initCapabilities().with(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (Object)inputs, this.sides.getPredicate((Enum)SlotType.BasicIO.INPUT)).with(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (Object)this.slotOutput, this.sides.getPredicate((Enum)SlotType.BasicIO.OUTPUT)).with(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (Object)new ConjoinedItemHandler(new IItemHandler[] { (IItemHandler)inputs, (IItemHandler)this.slotOutput }), this.sides.getPredicate((Enum)SlotType.BasicIO.OMNI));
    }
    
    public IAllocableSides<SlotType.BasicIO> getSidedIo() {
        return (IAllocableSides<SlotType.BasicIO>)this.sides;
    }
    
    @Override
    protected int getBaseEnergyPerOperation() {
        return ThrEngConfig.processing.centrifugeEnergyCostBase;
    }
    
    @Override
    protected int getUpgradeEnergyCost() {
        return ThrEngConfig.processing.centrifugeEnergyCostUpgrade * this.getUpgradeCount();
    }
    
    @Override
    protected int getBaseMaxWork() {
        return ThrEngConfig.processing.centrifugeWorkTicksBase;
    }
    
    @Override
    protected int getUpgradeReducedWork() {
        return ThrEngConfig.processing.centrifugeWorkTicksUpgrade * this.getUpgradeCount();
    }
    
    @Override
    protected ItemStack getInput() {
        return this.slotInput.getStackInSlot();
    }
    
    @Override
    protected ItemStack getOutputEnvironment() {
        return this.slotOutput.getStackInSlot();
    }
    
    @Override
    protected void acceptOutput(final ItemStack newInputs, final ItemStackOutput output) {
        this.slotInput.setStackInSlot(newInputs);
        if (this.slotOutput.getStackInSlot().func_190926_b()) {
            this.slotOutput.setStackInSlot(output.getOutput().func_77946_l());
        }
        else {
            this.slotOutput.getStackInSlot().func_190917_f(output.getOutput().func_190916_E());
        }
    }
    
    public IItemHandler getInputSlot() {
        return (IItemHandler)this.slotInput;
    }
    
    public IItemHandler getOutputSlot() {
        return (IItemHandler)this.slotOutput;
    }
    
    @Override
    public void collectDrops(final Accrue<ItemStack> drops) {
        super.collectDrops(drops);
        InventoryUtils.accrue((Accrue)drops, new IItemHandler[] { (IItemHandler)this.slotInput, (IItemHandler)this.slotOutput });
    }
}
