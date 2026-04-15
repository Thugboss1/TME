// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.prefab;

import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nonnull;
import mekanism.api.transmitters.TransmissionType;
import net.minecraft.util.EnumFacing;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.tile.component.TileComponentConfig;
import mekanism.common.tile.component.TileComponentEjector;
import net.minecraft.util.ResourceLocation;
import mekanism.api.IConfigCardAccess;
import mekanism.common.base.ISideConfiguration;
import mekanism.common.integration.computer.IComputerIntegration;
import mekanism.common.base.IElectricMachine;
import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.outputs.MachineOutput;
import mekanism.common.recipe.inputs.MachineInput;

public abstract class TileEntityBasicMachine<INPUT extends MachineInput<INPUT>, OUTPUT extends MachineOutput<OUTPUT>, RECIPE extends MachineRecipe<INPUT, OUTPUT, RECIPE>> extends TileEntityOperationalMachine implements IElectricMachine<INPUT, OUTPUT, RECIPE>, IComputerIntegration, ISideConfiguration, IConfigCardAccess
{
    public ResourceLocation guiLocation;
    public RECIPE cachedRecipe;
    public TileComponentEjector ejectorComponent;
    public TileComponentConfig configComponent;
    
    public TileEntityBasicMachine(final String soundPath, final BlockStateMachine.MachineType type, final int upgradeSlot, final int baseTicksRequired, final ResourceLocation location) {
        super("machine." + soundPath, type, upgradeSlot, baseTicksRequired);
        this.cachedRecipe = null;
        this.guiLocation = location;
    }
    
    public boolean sideIsConsumer(final EnumFacing side) {
        return this.configComponent.hasSideForData(TransmissionType.ENERGY, this.facing, 1, side);
    }
    
    @Nonnull
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return this.configComponent.getOutput(TransmissionType.ITEM, side, this.facing).availableSlots;
    }
    
    @Override
    public TileComponentConfig getConfig() {
        return this.configComponent;
    }
    
    @Override
    public EnumFacing getOrientation() {
        return this.facing;
    }
    
    @Override
    public TileComponentEjector getEjector() {
        return this.ejectorComponent;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return !this.isCapabilityDisabled(capability, side) && (capability == Capabilities.CONFIG_CARD_CAPABILITY || super.hasCapability(capability, side));
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (this.isCapabilityDisabled(capability, side)) {
            return null;
        }
        if (capability == Capabilities.CONFIG_CARD_CAPABILITY) {
            return (T)Capabilities.CONFIG_CARD_CAPABILITY.cast((Object)this);
        }
        return super.getCapability(capability, side);
    }
    
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return this.configComponent.isCapabilityDisabled(capability, side, this.facing) || super.isCapabilityDisabled(capability, side);
    }
}
