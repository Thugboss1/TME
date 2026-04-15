// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.tiles;

import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketActiveUpdate;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import forestry.api.core.IErrorLogic;
import forestry.energy.EnergyHelper;
import net.minecraft.block.properties.IProperty;
import forestry.core.blocks.BlockBase;
import net.minecraft.util.EnumFacing;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import forestry.energy.EnergyTransferMode;
import forestry.energy.EnergyManager;
import forestry.core.network.IStreamableGui;

public abstract class TileEngine extends TileBase implements IActivatable, IStreamableGui
{
    private static final int CANT_SEND_ENERGY_TIME = 20;
    private boolean active;
    private int cantSendEnergyCountdown;
    private int stagePiston;
    private float pistonSpeedServer;
    protected int currentOutput;
    protected int heat;
    protected final int maxHeat;
    protected boolean forceCooldown;
    public float progress;
    protected final EnergyManager energyManager;
    private final String hintKey;
    
    protected TileEngine(final String hintKey, final int maxHeat, final int maxEnergy) {
        this.active = false;
        this.cantSendEnergyCountdown = 20;
        this.stagePiston = 0;
        this.pistonSpeedServer = 0.0f;
        this.currentOutput = 0;
        this.forceCooldown = false;
        this.hintKey = hintKey;
        this.maxHeat = maxHeat;
        (this.energyManager = new EnergyManager(2000, maxEnergy)).setExternalMode(EnergyTransferMode.EXTRACT);
    }
    
    public String getHintKey() {
        return this.hintKey;
    }
    
    protected void addHeat(final int i) {
        this.heat += i;
        if (this.heat > this.maxHeat) {
            this.heat = this.maxHeat;
        }
    }
    
    protected abstract int dissipateHeat();
    
    protected abstract int generateHeat();
    
    protected boolean mayBurn() {
        return !this.forceCooldown;
    }
    
    protected abstract void burn();
    
    public void updateClientSide() {
        if (this.stagePiston != 0) {
            this.progress += this.pistonSpeedServer;
            if (this.progress > 1.0f) {
                this.stagePiston = 0;
                this.progress = 0.0f;
            }
        }
        else if (this.active) {
            this.stagePiston = 1;
        }
    }
    
    @Override
    protected void updateServerSide() {
        final TemperatureState energyState = this.getTemperatureState();
        if (energyState == TemperatureState.MELTING && this.heat > 0) {
            this.forceCooldown = true;
        }
        else if (this.forceCooldown && this.heat <= 0) {
            this.forceCooldown = false;
        }
        final IErrorLogic errorLogic = this.getErrorLogic();
        errorLogic.setCondition(this.forceCooldown, EnumErrorCode.FORCED_COOLDOWN);
        final boolean enabledRedstone = this.isRedstoneActivated();
        errorLogic.setCondition(!enabledRedstone, EnumErrorCode.NO_REDSTONE);
        final IBlockState blockState = this.field_145850_b.func_180495_p(this.func_174877_v());
        final EnumFacing facing = (EnumFacing)blockState.func_177229_b((IProperty)BlockBase.FACING);
        final TileEntity tile = this.field_145850_b.func_175625_s(this.func_174877_v().func_177972_a(facing));
        final float newPistonSpeed = this.getPistonSpeed();
        if (newPistonSpeed != this.pistonSpeedServer) {
            this.pistonSpeedServer = newPistonSpeed;
            this.setNeedsNetworkUpdate();
        }
        if (this.stagePiston != 0) {
            this.progress += this.pistonSpeedServer;
            EnergyHelper.sendEnergy(this.energyManager, facing, tile);
            if (this.progress > 0.25 && this.stagePiston == 1) {
                this.stagePiston = 2;
            }
            else if (this.progress >= 0.5) {
                this.progress = 0.0f;
                this.stagePiston = 0;
            }
        }
        else if (enabledRedstone && EnergyHelper.isEnergyReceiverOrEngine(facing.func_176734_d(), tile)) {
            if (EnergyHelper.canSendEnergy(this.energyManager, facing, tile)) {
                this.stagePiston = 1;
                this.setActive(true);
                this.cantSendEnergyCountdown = 20;
            }
            else if (this.isActive()) {
                --this.cantSendEnergyCountdown;
                if (this.cantSendEnergyCountdown <= 0) {
                    this.setActive(false);
                }
            }
        }
        else {
            this.setActive(false);
        }
        this.dissipateHeat();
        this.generateHeat();
        if (this.mayBurn()) {
            this.burn();
        }
        else {
            this.energyManager.drainEnergy(20);
        }
    }
    
    @Override
    public boolean isActive() {
        return this.active;
    }
    
    @Override
    public void setActive(final boolean active) {
        if (this.active == active) {
            return;
        }
        this.active = active;
        if (!this.field_145850_b.field_72995_K) {
            NetworkUtil.sendNetworkPacket(new PacketActiveUpdate(this), this.field_174879_c, this.field_145850_b);
        }
    }
    
    protected double getHeatLevel() {
        return this.heat / (double)this.maxHeat;
    }
    
    protected abstract boolean isBurning();
    
    public int getBurnTimeRemainingScaled(final int i) {
        return 0;
    }
    
    public boolean hasFuelMin(final float percentage) {
        return false;
    }
    
    public int getCurrentOutput() {
        if (this.isBurning() && this.isRedstoneActivated()) {
            return this.currentOutput;
        }
        return 0;
    }
    
    public int getHeat() {
        return this.heat;
    }
    
    public TemperatureState getTemperatureState() {
        return TemperatureState.getState(this.heat, this.maxHeat);
    }
    
    protected float getPistonSpeed() {
        switch (this.getTemperatureState()) {
            case COOL: {
                return 0.03f;
            }
            case WARMED_UP: {
                return 0.04f;
            }
            case OPERATING_TEMPERATURE: {
                return 0.05f;
            }
            case RUNNING_HOT: {
                return 0.06f;
            }
            case OVERHEATING: {
                return 0.07f;
            }
            case MELTING: {
                return 0.08f;
            }
            default: {
                return 0.0f;
            }
        }
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.energyManager.readFromNBT(nbt);
        this.heat = nbt.func_74762_e("EngineHeat");
        this.progress = nbt.func_74760_g("EngineProgress");
        this.forceCooldown = nbt.func_74767_n("ForceCooldown");
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbt) {
        nbt = super.func_189515_b(nbt);
        this.energyManager.writeToNBT(nbt);
        nbt.func_74768_a("EngineHeat", this.heat);
        nbt.func_74776_a("EngineProgress", this.progress);
        nbt.func_74757_a("ForceCooldown", this.forceCooldown);
        return nbt;
    }
    
    @Override
    public void writeData(final PacketBufferForestry data) {
        super.writeData(data);
        data.writeBoolean(this.active);
        data.writeInt(this.heat);
        data.writeFloat(this.pistonSpeedServer);
        this.energyManager.writeData(data);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void readData(final PacketBufferForestry data) throws IOException {
        super.readData(data);
        this.active = data.readBoolean();
        this.heat = data.readInt();
        this.pistonSpeedServer = data.readFloat();
        this.energyManager.readData(data);
    }
    
    @Override
    public void writeGuiData(final PacketBufferForestry data) {
        data.writeInt(this.currentOutput);
        data.writeInt(this.heat);
        data.writeBoolean(this.forceCooldown);
        this.energyManager.writeData(data);
    }
    
    @Override
    public void readGuiData(final PacketBufferForestry data) throws IOException {
        this.currentOutput = data.readInt();
        this.heat = data.readInt();
        this.forceCooldown = data.readBoolean();
        this.energyManager.readData(data);
    }
    
    public EnergyManager getEnergyManager() {
        return this.energyManager;
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return (facing == this.getFacing() && this.energyManager.hasCapability(capability)) || super.hasCapability(capability, facing);
    }
    
    @Nullable
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (facing == this.getFacing()) {
            final T energyCapability = this.energyManager.getCapability(capability);
            if (energyCapability != null) {
                return energyCapability;
            }
        }
        return super.getCapability(capability, facing);
    }
}
