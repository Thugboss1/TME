// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.climate;

import net.minecraft.util.math.MathHelper;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import forestry.api.climate.IClimateManipulatorBuilder;
import forestry.api.climate.ClimateType;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.climate.IWorldClimateHolder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.climate.ClimateManager;
import forestry.core.config.Config;
import forestry.api.climate.IClimateState;
import forestry.api.climate.IClimateHousing;
import forestry.api.core.INbtWritable;
import forestry.api.core.INbtReadable;
import forestry.core.network.IStreamable;
import forestry.api.climate.IClimateTransformer;

public class ClimateTransformer implements IClimateTransformer, IStreamable, INbtReadable, INbtWritable
{
    private static final String CURRENT_STATE_KEY = "Current";
    private static final String STATE_KEY = "State";
    private static final String TARGETED_STATE_KEY = "Target";
    private static final String CIRCULAR_KEY = "Circular";
    private static final String RANGE_KEY = "Range";
    protected final IClimateHousing housing;
    private IClimateState targetedState;
    private IClimateState currentState;
    private IClimateState defaultState;
    private int range;
    private int area;
    private boolean addedToWorld;
    private boolean circular;
    
    public ClimateTransformer(final IClimateHousing housing) {
        this.housing = housing;
        this.currentState = ClimateStateHelper.INSTANCE.absent();
        this.defaultState = AbsentClimateState.INSTANCE;
        this.targetedState = AbsentClimateState.INSTANCE;
        this.setRange(Config.habitatformerRange);
        this.circular = true;
        this.addedToWorld = false;
    }
    
    @Override
    public IClimateHousing getHousing() {
        return this.housing;
    }
    
    @Override
    public void update() {
        if (!this.addedToWorld) {
            final World world = this.housing.getWorldObj();
            final BlockPos pos = this.housing.getCoordinates();
            this.defaultState = ClimateRoot.getInstance().getBiomeState(world, pos);
            if (!this.targetedState.isPresent()) {
                this.setCurrent(this.defaultState.copy());
                this.setTarget(this.defaultState);
            }
            final IWorldClimateHolder worldClimate = ClimateManager.climateRoot.getWorldClimate(world);
            worldClimate.updateTransformer(this);
            this.addedToWorld = true;
        }
    }
    
    @Override
    public void removeTransformer() {
        this.addedToWorld = false;
        final IWorldClimateHolder worldClimate = ClimateManager.climateRoot.getWorldClimate(this.housing.getWorldObj());
        worldClimate.removeTransformer(this);
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74782_a("Current", (NBTBase)ClimateStateHelper.INSTANCE.writeToNBT(new NBTTagCompound(), this.currentState));
        nbt.func_74782_a("Target", (NBTBase)ClimateStateHelper.INSTANCE.writeToNBT(new NBTTagCompound(), this.targetedState));
        nbt.func_74757_a("Circular", this.circular);
        nbt.func_74768_a("Range", this.range);
        return nbt;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.currentState = ClimateManager.stateHelper.create(nbt.func_74775_l("Current"));
        this.targetedState = ClimateManager.stateHelper.create(nbt.func_74775_l("Target"));
        this.circular = nbt.func_74767_n("Circular");
        this.onAreaChange(this.range = nbt.func_74762_e("Range"), this.circular);
    }
    
    @Override
    public IClimateManipulatorBuilder createManipulator(final ClimateType type) {
        return new ClimateManipulator.Builder().setDefault(this.defaultState).setCurrent(this.currentState).setTarget(this.targetedState).setChangeSupplier(this.housing::getChangeForState).setType(type).setOnFinish(this::setCurrent);
    }
    
    @Override
    public void writeData(final PacketBufferForestry data) {
        data.writeClimateState(this.currentState);
        data.writeClimateState(this.targetedState);
        data.writeClimateState(this.defaultState);
        data.writeBoolean(this.circular);
        data.func_150787_b(this.range);
        this.onAreaChange(this.range, this.circular);
    }
    
    @Override
    public void readData(final PacketBufferForestry data) throws IOException {
        this.currentState = data.readClimateState();
        this.targetedState = data.readClimateState();
        this.defaultState = data.readClimateState();
        this.circular = data.readBoolean();
        this.range = data.func_150792_a();
    }
    
    @Override
    public IClimateState getCurrent() {
        return this.currentState;
    }
    
    @Override
    public void setCurrent(IClimateState state) {
        state = ClimateStateHelper.INSTANCE.clamp(state.toImmutable());
        if (!state.equals(this.currentState)) {
            this.currentState = state;
            this.housing.markNetworkUpdate();
            if (this.addedToWorld) {
                final IWorldClimateHolder worldClimate = ClimateManager.climateRoot.getWorldClimate(this.getWorldObj());
                worldClimate.updateTransformer(this);
            }
        }
    }
    
    @Override
    public IClimateState getTarget() {
        return this.targetedState;
    }
    
    @Override
    public void setTarget(final IClimateState target) {
        this.targetedState = ClimateStateHelper.INSTANCE.clamp(target.toImmutable());
        this.housing.markNetworkUpdate();
    }
    
    @Override
    public IClimateState getDefault() {
        return this.defaultState;
    }
    
    @Override
    public void setCircular(final boolean value) {
        if (this.circular != value) {
            this.circular = value;
            this.onAreaChange(this.range, !value);
            this.housing.markNetworkUpdate();
            if (this.addedToWorld) {
                final IWorldClimateHolder worldClimate = ClimateManager.climateRoot.getWorldClimate(this.getWorldObj());
                worldClimate.updateTransformer(this);
            }
        }
    }
    
    @Override
    public boolean isCircular() {
        return this.circular;
    }
    
    @Override
    public void setRange(final int value) {
        if (value != this.range) {
            final int oldRange = this.range;
            this.range = MathHelper.func_76125_a(value, 1, 16);
            this.onAreaChange(oldRange, this.circular);
            this.housing.markNetworkUpdate();
            if (this.addedToWorld) {
                final IWorldClimateHolder worldClimate = ClimateManager.climateRoot.getWorldClimate(this.getWorldObj());
                worldClimate.updateTransformer(this);
            }
        }
    }
    
    private void onAreaChange(final int range, final boolean circular) {
        final int prevArea = this.area;
        this.area = computeArea(range, circular);
        if (this.addedToWorld && this.area != prevArea) {
            final int areaDelta = Math.abs(this.area - prevArea);
            final float speedDelta = calculateSpeedModifier((float)areaDelta);
            final IClimateState deltaState = this.currentState.subtract(this.defaultState);
            final IClimateState scaledDelta = deltaState.multiply((this.area > prevArea) ? (1.0f / speedDelta) : ((double)speedDelta));
            this.setCurrent(scaledDelta.add(this.defaultState));
        }
    }
    
    private static int computeArea(final int range, final boolean circular) {
        return circular ? Math.round((range + 0.5f) * (range + 0.5f) * 2.0f * 3.1415927f) : ((range * 2 + 1) * (range * 2 + 1));
    }
    
    @Override
    public float getAreaModifier() {
        return calculateAreaModifier((float)this.area);
    }
    
    @Override
    public float getCostModifier() {
        return 1.0f + this.getAreaModifier() * Config.habitatformerAreaCostModifier;
    }
    
    @Override
    public float getSpeedModifier() {
        return calculateSpeedModifier((float)this.area);
    }
    
    private static float calculateSpeedModifier(final float area) {
        return 1.0f + calculateAreaModifier(area) * Config.habitatformerAreaSpeedModifier;
    }
    
    private static float calculateAreaModifier(final float area) {
        return area / 36.0f;
    }
    
    @Override
    public int getArea() {
        return this.area;
    }
    
    @Override
    public int getRange() {
        return this.range;
    }
    
    @Override
    public BlockPos getCoordinates() {
        return this.housing.getCoordinates();
    }
    
    @Override
    public World getWorldObj() {
        return this.housing.getWorldObj();
    }
}
