// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.tiles;

import forestry.core.capabilities.HasWorkWrapper;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import forestry.core.render.TankRenderInfo;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.core.IErrorLogic;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import forestry.energy.EnergyHelper;
import forestry.energy.EnergyTransferMode;
import forestry.energy.EnergyManager;
import forestry.core.network.IStreamableGui;
import forestry.core.circuits.ISpeedUpgradable;

public abstract class TilePowered extends TileBase implements IRenderableTile, ISpeedUpgradable, IStreamableGui
{
    private static final int WORK_TICK_INTERVAL = 5;
    private final EnergyManager energyManager;
    private int workCounter;
    private int ticksPerWorkCycle;
    private int energyPerWorkCycle;
    protected float speedMultiplier;
    protected float powerMultiplier;
    private int noPowerTime;
    
    protected TilePowered(final int maxTransfer, final int capacity) {
        this.speedMultiplier = 1.0f;
        this.powerMultiplier = 1.0f;
        this.noPowerTime = 0;
        (this.energyManager = new EnergyManager(maxTransfer, capacity)).setExternalMode(EnergyTransferMode.RECEIVE);
        this.ticksPerWorkCycle = 4;
    }
    
    public EnergyManager getEnergyManager() {
        return this.energyManager;
    }
    
    public int getWorkCounter() {
        return this.workCounter;
    }
    
    public void setTicksPerWorkCycle(final int ticksPerWorkCycle) {
        this.ticksPerWorkCycle = ticksPerWorkCycle;
        this.workCounter = 0;
    }
    
    public int getTicksPerWorkCycle() {
        if (this.field_145850_b.field_72995_K) {
            return this.ticksPerWorkCycle;
        }
        return Math.round(this.ticksPerWorkCycle / this.speedMultiplier);
    }
    
    public void setEnergyPerWorkCycle(final int energyPerWorkCycle) {
        this.energyPerWorkCycle = EnergyHelper.scaleForDifficulty(energyPerWorkCycle);
    }
    
    public int getEnergyPerWorkCycle() {
        return Math.round(this.energyPerWorkCycle * this.powerMultiplier);
    }
    
    public boolean hasResourcesMin(final float percentage) {
        return false;
    }
    
    public boolean hasFuelMin(final float percentage) {
        return false;
    }
    
    public abstract boolean hasWork();
    
    @Override
    protected void updateServerSide() {
        super.updateServerSide();
        if (!this.updateOnInterval(5)) {
            return;
        }
        final IErrorLogic errorLogic = this.getErrorLogic();
        final boolean disabled = this.isRedstoneActivated();
        errorLogic.setCondition(disabled, EnumErrorCode.DISABLED_BY_REDSTONE);
        if (disabled) {
            return;
        }
        if (!this.hasWork()) {
            return;
        }
        final int ticksPerWorkCycle = this.getTicksPerWorkCycle();
        if (this.workCounter < ticksPerWorkCycle) {
            final int energyPerWorkCycle = this.getEnergyPerWorkCycle();
            final boolean consumedEnergy = EnergyHelper.consumeEnergyToDoWork(this.energyManager, ticksPerWorkCycle, energyPerWorkCycle);
            if (consumedEnergy) {
                errorLogic.setCondition(false, EnumErrorCode.NO_POWER);
                ++this.workCounter;
                this.noPowerTime = 0;
            }
            else {
                ++this.noPowerTime;
                if (this.noPowerTime > 4) {
                    errorLogic.setCondition(true, EnumErrorCode.NO_POWER);
                }
            }
        }
        if (this.workCounter >= ticksPerWorkCycle && this.workCycle()) {
            this.workCounter = 0;
        }
    }
    
    protected abstract boolean workCycle();
    
    public int getProgressScaled(final int i) {
        final int ticksPerWorkCycle = this.getTicksPerWorkCycle();
        if (ticksPerWorkCycle == 0) {
            return 0;
        }
        return this.workCounter * i / ticksPerWorkCycle;
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbt) {
        nbt = super.func_189515_b(nbt);
        this.energyManager.writeToNBT(nbt);
        return nbt;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.energyManager.readFromNBT(nbt);
    }
    
    @Override
    public void writeGuiData(final PacketBufferForestry data) {
        this.energyManager.writeData(data);
        data.func_150787_b(this.workCounter);
        data.func_150787_b(this.getTicksPerWorkCycle());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void readGuiData(final PacketBufferForestry data) throws IOException {
        this.energyManager.readData(data);
        this.workCounter = data.func_150792_a();
        this.ticksPerWorkCycle = data.func_150792_a();
    }
    
    @Override
    public void applySpeedUpgrade(final double speedChange, final double powerChange) {
        this.speedMultiplier += (float)speedChange;
        this.powerMultiplier += (float)powerChange;
        this.workCounter = 0;
    }
    
    @Override
    public TankRenderInfo getResourceTankInfo() {
        return TankRenderInfo.EMPTY;
    }
    
    @Override
    public TankRenderInfo getProductTankInfo() {
        return TankRenderInfo.EMPTY;
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == HasWorkWrapper.CAPABILITY_HAS_WORK || this.energyManager.hasCapability(capability) || super.hasCapability(capability, facing);
    }
    
    @Nullable
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == HasWorkWrapper.CAPABILITY_HAS_WORK) {
            return (T)HasWorkWrapper.CAPABILITY_HAS_WORK.cast((Object)new HasWorkWrapper(this));
        }
        final T energyCapability = this.energyManager.getCapability(capability);
        if (energyCapability != null) {
            return energyCapability;
        }
        return super.getCapability(capability, facing);
    }
}
