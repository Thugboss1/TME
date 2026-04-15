// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.util.LangUtils;
import net.minecraftforge.items.CapabilityItemHandler;
import mekanism.common.util.InventoryUtils;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.api.TileNetworkList;
import mekanism.common.util.MekanismUtils;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.RayTraceResult;
import mekanism.common.Mekanism;
import mekanism.common.config.MekanismConfig;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.LaserManager;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.tile.component.TileComponentSecurity;
import mekanism.api.Coord4D;
import mekanism.common.security.ISecurityTile;
import mekanism.common.integration.computer.IComputerIntegration;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.api.energy.IStrictEnergyOutputter;
import mekanism.common.base.IRedstoneControl;
import mekanism.api.lasers.ILaserReceptor;
import mekanism.common.tile.prefab.TileEntityContainerBlock;

public class TileEntityLaserAmplifier extends TileEntityContainerBlock implements ILaserReceptor, IRedstoneControl, IStrictEnergyOutputter, IStrictEnergyStorage, IComputerIntegration, ISecurityTile
{
    public static final double MAX_ENERGY = 5.0E9;
    private static final String[] methods;
    public double collectedEnergy;
    public double lastFired;
    public double minThreshold;
    public double maxThreshold;
    public int ticks;
    public int time;
    public RedstoneControl controlType;
    public boolean on;
    public Coord4D digging;
    public double diggingProgress;
    public boolean emittingRedstone;
    public int currentRedstoneLevel;
    public RedstoneOutput outputMode;
    public TileComponentSecurity securityComponent;
    
    public TileEntityLaserAmplifier() {
        super("LaserAmplifier");
        this.collectedEnergy = 0.0;
        this.lastFired = 0.0;
        this.minThreshold = 0.0;
        this.maxThreshold = 5.0E9;
        this.ticks = 0;
        this.time = 0;
        this.controlType = RedstoneControl.DISABLED;
        this.on = false;
        this.outputMode = RedstoneOutput.OFF;
        this.securityComponent = new TileComponentSecurity(this);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(0, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void receiveLaserEnergy(final double energy, final EnumFacing side) {
        this.setEnergy(this.getEnergy() + energy);
    }
    
    @Override
    public boolean canLasersDig() {
        return false;
    }
    
    @Override
    public void onUpdate() {
        if (this.field_145850_b.field_72995_K) {
            if (this.on) {
                final RayTraceResult mop = LaserManager.fireLaserClient(this, this.facing, this.lastFired, this.field_145850_b);
                final Coord4D hitCoord = (mop == null) ? null : new Coord4D(mop, this.field_145850_b);
                if (hitCoord == null || !hitCoord.equals(this.digging)) {
                    this.digging = hitCoord;
                    this.diggingProgress = 0.0;
                }
                if (hitCoord != null) {
                    final IBlockState blockHit = hitCoord.getBlockState((IBlockAccess)this.field_145850_b);
                    final TileEntity tileHit = hitCoord.getTileEntity((IBlockAccess)this.field_145850_b);
                    final float hardness = blockHit.func_185887_b(this.field_145850_b, hitCoord.getPos());
                    if (hardness >= 0.0f && (!LaserManager.isReceptor(tileHit, mop.field_178784_b) || LaserManager.getReceptor(tileHit, mop.field_178784_b).canLasersDig())) {
                        this.diggingProgress += this.lastFired;
                        if (this.diggingProgress < hardness * MekanismConfig.current().general.laserEnergyNeededPerHardness.val()) {
                            Mekanism.proxy.addHitEffects(hitCoord, mop);
                        }
                    }
                }
            }
        }
        else {
            final boolean prevRedstone = this.emittingRedstone;
            this.emittingRedstone = false;
            if (this.ticks < this.time) {
                ++this.ticks;
            }
            else {
                this.ticks = 0;
            }
            if (this.toFire() > 0.0) {
                final double firing = this.toFire();
                if (!this.on || firing != this.lastFired) {
                    this.on = true;
                    this.lastFired = firing;
                    Mekanism.packetHandler.sendUpdatePacket(this);
                }
                final LaserManager.LaserInfo info = LaserManager.fireLaser(this, this.facing, firing, this.field_145850_b);
                final Coord4D hitCoord2 = (info.movingPos == null) ? null : new Coord4D(info.movingPos, this.field_145850_b);
                if (hitCoord2 == null || !hitCoord2.equals(this.digging)) {
                    this.digging = hitCoord2;
                    this.diggingProgress = 0.0;
                }
                if (hitCoord2 != null) {
                    final IBlockState blockHit2 = hitCoord2.getBlockState((IBlockAccess)this.field_145850_b);
                    final TileEntity tileHit2 = hitCoord2.getTileEntity((IBlockAccess)this.field_145850_b);
                    final float hardness2 = blockHit2.func_185887_b(this.field_145850_b, hitCoord2.getPos());
                    if (hardness2 >= 0.0f && (!LaserManager.isReceptor(tileHit2, info.movingPos.field_178784_b) || LaserManager.getReceptor(tileHit2, info.movingPos.field_178784_b).canLasersDig())) {
                        this.diggingProgress += firing;
                        if (this.diggingProgress >= hardness2 * MekanismConfig.current().general.laserEnergyNeededPerHardness.val()) {
                            LaserManager.breakBlock(hitCoord2, true, this.field_145850_b, this.field_174879_c);
                            this.diggingProgress = 0.0;
                        }
                    }
                }
                this.emittingRedstone = info.foundEntity;
                this.setEnergy(this.getEnergy() - firing);
            }
            else if (this.on) {
                this.on = false;
                this.diggingProgress = 0.0;
                Mekanism.packetHandler.sendUpdatePacket(this);
            }
            if (this.outputMode != RedstoneOutput.ENTITY_DETECTION) {
                this.emittingRedstone = false;
            }
            final int newRedstoneLevel = this.getRedstoneLevel();
            if (newRedstoneLevel != this.currentRedstoneLevel) {
                this.func_70296_d();
                this.currentRedstoneLevel = newRedstoneLevel;
            }
            if (this.emittingRedstone != prevRedstone) {
                this.field_145850_b.func_175685_c(this.func_174877_v(), this.func_145838_q(), true);
            }
        }
    }
    
    @Override
    public double pullEnergy(final EnumFacing side, final double amount, final boolean simulate) {
        final double toGive = Math.min(this.getEnergy(), amount);
        if (toGive < 1.0E-4) {
            return 0.0;
        }
        if (!simulate) {
            this.setEnergy(this.getEnergy() - toGive);
        }
        return toGive;
    }
    
    @Override
    public double getEnergy() {
        return this.collectedEnergy;
    }
    
    @Override
    public void setEnergy(final double energy) {
        this.collectedEnergy = Math.max(0.0, Math.min(energy, 5.0E9));
    }
    
    public boolean shouldFire() {
        return this.collectedEnergy >= this.minThreshold && this.ticks >= this.time && MekanismUtils.canFunction(this);
    }
    
    public double toFire() {
        return this.shouldFire() ? Math.min(this.collectedEnergy, this.maxThreshold) : 0.0;
    }
    
    public int getRedstoneLevel() {
        if (this.outputMode != RedstoneOutput.ENERGY_CONTENTS) {
            return 0;
        }
        return MekanismUtils.redstoneLevelFromContents(this.getEnergy(), this.getMaxEnergy());
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.on);
        data.add((Object)this.minThreshold);
        data.add((Object)this.maxThreshold);
        data.add((Object)this.time);
        data.add((Object)this.collectedEnergy);
        data.add((Object)this.lastFired);
        data.add((Object)this.controlType.ordinal());
        data.add((Object)this.emittingRedstone);
        data.add((Object)this.outputMode.ordinal());
        return data;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            switch (dataStream.readInt()) {
                case 0: {
                    this.minThreshold = Math.min(5.0E9, MekanismUtils.convertToJoules(dataStream.readDouble()));
                    break;
                }
                case 1: {
                    this.maxThreshold = Math.min(5.0E9, MekanismUtils.convertToJoules(dataStream.readDouble()));
                    break;
                }
                case 2: {
                    this.time = dataStream.readInt();
                    break;
                }
                case 3: {
                    this.outputMode = RedstoneOutput.values()[(this.outputMode.ordinal() == RedstoneOutput.values().length - 1) ? 0 : (this.outputMode.ordinal() + 1)];
                    break;
                }
            }
            return;
        }
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.on = dataStream.readBoolean();
            this.minThreshold = dataStream.readDouble();
            this.maxThreshold = dataStream.readDouble();
            this.time = dataStream.readInt();
            this.collectedEnergy = dataStream.readDouble();
            this.lastFired = dataStream.readDouble();
            this.controlType = RedstoneControl.values()[dataStream.readInt()];
            this.emittingRedstone = dataStream.readBoolean();
            this.outputMode = RedstoneOutput.values()[dataStream.readInt()];
        }
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.on = nbtTags.func_74767_n("on");
        this.minThreshold = nbtTags.func_74769_h("minThreshold");
        this.maxThreshold = nbtTags.func_74769_h("maxThreshold");
        this.time = nbtTags.func_74762_e("time");
        this.collectedEnergy = nbtTags.func_74769_h("collectedEnergy");
        this.lastFired = nbtTags.func_74769_h("lastFired");
        this.controlType = RedstoneControl.values()[nbtTags.func_74762_e("controlType")];
        this.outputMode = RedstoneOutput.values()[nbtTags.func_74762_e("outputMode")];
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74757_a("on", this.on);
        nbtTags.func_74780_a("minThreshold", this.minThreshold);
        nbtTags.func_74780_a("maxThreshold", this.maxThreshold);
        nbtTags.func_74768_a("time", this.time);
        nbtTags.func_74780_a("collectedEnergy", this.collectedEnergy);
        nbtTags.func_74780_a("lastFired", this.lastFired);
        nbtTags.func_74768_a("controlType", this.controlType.ordinal());
        nbtTags.func_74768_a("outputMode", this.outputMode.ordinal());
        return nbtTags;
    }
    
    @Override
    public RedstoneControl getControlType() {
        return this.controlType;
    }
    
    @Override
    public void setControlType(final RedstoneControl type) {
        this.controlType = type;
    }
    
    @Override
    public boolean canPulse() {
        return true;
    }
    
    @Override
    public boolean canOutputEnergy(final EnumFacing side) {
        return true;
    }
    
    @Override
    public double getMaxEnergy() {
        return 5.0E9;
    }
    
    @Override
    public String[] getMethods() {
        return TileEntityLaserAmplifier.methods;
    }
    
    @Override
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        switch (method) {
            case 0: {
                return new Object[] { this.getEnergy() };
            }
            case 1: {
                return new Object[] { this.getMaxEnergy() };
            }
            default: {
                throw new NoSuchMethodException();
            }
        }
    }
    
    @Override
    public TileComponentSecurity getSecurity() {
        return this.securityComponent;
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
        return capability == Capabilities.ENERGY_STORAGE_CAPABILITY || capability == Capabilities.ENERGY_OUTPUTTER_CAPABILITY || capability == Capabilities.LASER_RECEPTOR_CAPABILITY || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
        if (capability == Capabilities.ENERGY_STORAGE_CAPABILITY) {
            return (T)Capabilities.ENERGY_STORAGE_CAPABILITY.cast((Object)this);
        }
        if (capability == Capabilities.ENERGY_OUTPUTTER_CAPABILITY) {
            return (T)Capabilities.ENERGY_OUTPUTTER_CAPABILITY.cast((Object)this);
        }
        if (capability == Capabilities.LASER_RECEPTOR_CAPABILITY) {
            return (T)Capabilities.LASER_RECEPTOR_CAPABILITY.cast((Object)this);
        }
        return super.getCapability(capability, facing);
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return InventoryUtils.EMPTY;
    }
    
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.isCapabilityDisabled(capability, side);
    }
    
    static {
        methods = new String[] { "getEnergy", "getMaxEnergy" };
    }
    
    public enum RedstoneOutput
    {
        OFF("off"), 
        ENTITY_DETECTION("entityDetection"), 
        ENERGY_CONTENTS("energyContents");
        
        private String unlocalizedName;
        
        private RedstoneOutput(final String name) {
            this.unlocalizedName = name;
        }
        
        public String getName() {
            return LangUtils.localize("gui." + this.unlocalizedName);
        }
    }
}
