// 
// Decompiled by Procyon v0.6.0
// 

package forestry.climatology.tiles;

import forestry.api.climate.ClimateCapabilities;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import forestry.api.climate.IClimateTransformer;
import net.minecraft.world.biome.Biome;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import forestry.climatology.gui.ContainerHabitatFormer;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.climatology.gui.GuiHabitatFormer;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.recipes.IHygroregulatorRecipe;
import net.minecraft.util.math.MathHelper;
import forestry.energy.EnergyManager;
import forestry.api.climate.IClimateManipulator;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import forestry.api.climate.ClimateType;
import forestry.api.climate.IClimateState;
import forestry.api.core.IErrorLogic;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.fluids.capability.IFluidHandler;
import forestry.core.fluids.FluidHelper;
import forestry.core.fluids.ITankManager;
import forestry.core.fluids.StandardTank;
import net.minecraftforge.fluids.Fluid;
import java.util.Collection;
import forestry.core.recipes.HygroregulatorManager;
import forestry.core.inventory.IInventoryAdapter;
import forestry.climatology.inventory.InventoryHabitatFormer;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import forestry.core.fluids.TankManager;
import forestry.core.fluids.FilteredTank;
import forestry.core.climate.ClimateTransformer;
import forestry.core.tiles.ILiquidTankTile;
import forestry.core.tiles.IClimatised;
import forestry.api.climate.IClimateHousing;
import forestry.core.tiles.TilePowered;

public class TileHabitatFormer extends TilePowered implements IClimateHousing, IClimatised, ILiquidTankTile
{
    private static final String TRANSFORMER_KEY = "Transformer";
    private final ClimateTransformer transformer;
    private final FilteredTank resourceTank;
    private final TankManager tankManager;
    @Nullable
    private FluidStack cachedStack;
    
    public TileHabitatFormer() {
        super(1200, 10000);
        this.cachedStack = null;
        this.transformer = new ClimateTransformer(this);
        this.setInternalInventory(new InventoryHabitatFormer(this));
        this.resourceTank = new FilteredTank(10000).setFilters(HygroregulatorManager.getRecipeFluids());
        this.tankManager = new TankManager(this, new StandardTank[] { this.resourceTank });
        this.setTicksPerWorkCycle(10);
        this.setEnergyPerWorkCycle(0);
    }
    
    @Override
    public ITankManager getTankManager() {
        return this.tankManager;
    }
    
    @Override
    public void onRemoval() {
        this.transformer.removeTransformer();
    }
    
    @Override
    protected void updateServerSide() {
        super.updateServerSide();
        this.transformer.update();
        if (this.updateOnInterval(20)) {
            FluidHelper.drainContainers((IFluidHandler)this.tankManager, (IInventory)this, 0);
        }
    }
    
    @Override
    public boolean hasWork() {
        return true;
    }
    
    @Override
    protected boolean workCycle() {
        final IErrorLogic errorLogic = this.getErrorLogic();
        final IClimateState currentState = this.transformer.getCurrent();
        final IClimateState changedState = this.transformer.getTarget().subtract(currentState);
        final IClimateState difference = this.getClimateDifference();
        this.cachedStack = null;
        if (difference.getHumidity() != 0.0f) {
            this.updateHumidity(errorLogic, changedState);
        }
        if (difference.getTemperature() != 0.0f) {
            this.updateTemperature(errorLogic, changedState);
        }
        return true;
    }
    
    private void updateHumidity(final IErrorLogic errorLogic, final IClimateState changedState) {
        final IClimateManipulator manipulator = this.transformer.createManipulator(ClimateType.HUMIDITY).build();
        if (manipulator.canAdd()) {
            errorLogic.setCondition(false, EnumErrorCode.WRONG_RESOURCE);
            final int currentCost = this.getFluidCost(changedState);
            if (this.resourceTank.drain(currentCost, false) != null) {
                final IClimateState simulatedState = changedState.toImmutable().add(manipulator.addChange(true));
                final int fluidCost = this.getFluidCost(simulatedState);
                if (this.resourceTank.drain(fluidCost, false) != null) {
                    this.cachedStack = this.resourceTank.drain(fluidCost, true);
                    manipulator.addChange(false);
                }
                else {
                    this.cachedStack = this.resourceTank.drain(currentCost, true);
                }
                errorLogic.setCondition(false, EnumErrorCode.NO_RESOURCE_LIQUID);
            }
            else {
                manipulator.removeChange(false);
                errorLogic.setCondition(true, EnumErrorCode.NO_RESOURCE_LIQUID);
            }
        }
        else if (this.resourceTank.isEmpty()) {
            errorLogic.setCondition(true, EnumErrorCode.NO_RESOURCE_LIQUID);
        }
        else {
            errorLogic.setCondition(true, EnumErrorCode.WRONG_RESOURCE);
            errorLogic.setCondition(false, EnumErrorCode.NO_RESOURCE_LIQUID);
        }
        manipulator.finish();
    }
    
    private void updateTemperature(final IErrorLogic errorLogic, final IClimateState changedState) {
        final IClimateManipulator manipulator = this.transformer.createManipulator(ClimateType.TEMPERATURE).setAllowBackwards().build();
        final EnergyManager energyManager = this.getEnergyManager();
        final int currentCost = this.getEnergyCost(changedState);
        if (energyManager.extractEnergy(currentCost, true) > 0) {
            final IClimateState simulatedState = manipulator.addChange(true);
            final int energyCost = this.getEnergyCost(simulatedState);
            if (energyManager.extractEnergy(energyCost, true) > 0) {
                energyManager.extractEnergy(energyCost, false);
                manipulator.addChange(false);
            }
            else {
                energyManager.extractEnergy(currentCost, false);
            }
            errorLogic.setCondition(false, EnumErrorCode.NO_POWER);
        }
        else {
            manipulator.removeChange(false);
            errorLogic.setCondition(true, EnumErrorCode.NO_POWER);
        }
        manipulator.finish();
    }
    
    private int getFluidCost(final IClimateState state) {
        final FluidStack fluid = this.resourceTank.getFluid();
        if (fluid == null) {
            return 0;
        }
        final IHygroregulatorRecipe recipe = HygroregulatorManager.findMatchingRecipe(fluid);
        if (recipe == null) {
            return 0;
        }
        return Math.round((1.0f + MathHelper.func_76135_e(state.getHumidity())) * this.transformer.getCostModifier() * recipe.getResource().amount);
    }
    
    private int getEnergyCost(final IClimateState state) {
        return Math.round((1.0f + MathHelper.func_76135_e(state.getTemperature())) * this.transformer.getCostModifier());
    }
    
    @Override
    public float getChangeForState(final ClimateType type, final IClimateManipulator manipulator) {
        if (type == ClimateType.HUMIDITY) {
            final FluidStack fluid = this.resourceTank.getFluid();
            if (fluid != null) {
                final IHygroregulatorRecipe recipe = HygroregulatorManager.findMatchingRecipe(fluid);
                if (recipe != null) {
                    return recipe.getHumidChange() / this.transformer.getSpeedModifier();
                }
            }
        }
        float fluidChange = 0.0f;
        if (this.cachedStack != null) {
            final IHygroregulatorRecipe recipe = HygroregulatorManager.findMatchingRecipe(this.cachedStack);
            if (recipe != null) {
                fluidChange = Math.abs(recipe.getTempChange());
            }
        }
        return (0.05f + fluidChange) * 0.5f / this.transformer.getSpeedModifier();
    }
    
    private IClimateState getClimateDifference() {
        final IClimateState defaultState = this.transformer.getDefault();
        final IClimateState targetedState = this.transformer.getTarget();
        return targetedState.subtract(defaultState);
    }
    
    @Override
    public void markNetworkUpdate() {
        this.setNeedsNetworkUpdate();
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiHabitatFormer(player, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerHabitatFormer(player.field_71071_by, this);
    }
    
    @Override
    public EnumTemperature getTemperature() {
        return EnumTemperature.getFromValue(this.getExactTemperature());
    }
    
    @Override
    public EnumHumidity getHumidity() {
        return EnumHumidity.getFromValue(this.getExactHumidity());
    }
    
    @Override
    public Biome getBiome() {
        return this.field_145850_b.func_180494_b(this.func_174877_v());
    }
    
    @Override
    public float getExactTemperature() {
        return this.transformer.getCurrent().getTemperature();
    }
    
    @Override
    public float getExactHumidity() {
        return this.transformer.getCurrent().getHumidity();
    }
    
    @Override
    public IClimateTransformer getTransformer() {
        return this.transformer;
    }
    
    @Override
    public void writeGuiData(final PacketBufferForestry data) {
        super.writeGuiData(data);
        this.transformer.writeData(data);
    }
    
    @Override
    public void readGuiData(final PacketBufferForestry data) throws IOException {
        super.readGuiData(data);
        this.transformer.readData(data);
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        this.tankManager.writeToNBT(data);
        data.func_74782_a("Transformer", (NBTBase)this.transformer.writeToNBT(new NBTTagCompound()));
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        this.tankManager.readFromNBT(data);
        if (data.func_74764_b("Transformer")) {
            final NBTTagCompound nbtTag = data.func_74775_l("Transformer");
            this.transformer.readFromNBT(nbtTag);
        }
    }
    
    @Override
    public void writeData(final PacketBufferForestry data) {
        super.writeData(data);
        this.tankManager.writeData(data);
        this.transformer.writeData(data);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void readData(final PacketBufferForestry data) throws IOException {
        super.readData(data);
        this.tankManager.readData(data);
        this.transformer.readData(data);
    }
    
    @Nullable
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)this.tankManager);
        }
        if (capability == ClimateCapabilities.CLIMATE_TRANSFORMER) {
            return (T)ClimateCapabilities.CLIMATE_TRANSFORMER.cast((Object)this.transformer);
        }
        return super.getCapability(capability, facing);
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || capability == ClimateCapabilities.CLIMATE_TRANSFORMER || super.hasCapability(capability, facing);
    }
}
