// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.device;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTBase;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.nbt.NBTTagCompound;
import cofh.core.gui.container.ContainerTileAugmentable;
import cofh.thermalexpansion.gui.client.device.GuiFluidBuffer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.tileentity.TileEntity;
import cofh.core.util.helpers.FluidHelper;
import net.minecraft.util.EnumFacing;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import cofh.core.fluid.FluidTankCore;
import net.minecraft.util.ITickable;

public class TileFluidBuffer extends TileDeviceBase implements ITickable
{
    private static final int TYPE;
    private int inputTracker;
    private int outputTracker;
    private FluidTankCore[] tanks;
    public boolean[] locks;
    public int amountInput;
    public int amountOutput;
    
    public static void initialize() {
        TileFluidBuffer.SIDE_CONFIGS[TileFluidBuffer.TYPE] = new SideConfig();
        TileFluidBuffer.SIDE_CONFIGS[TileFluidBuffer.TYPE].numConfig = 5;
        TileFluidBuffer.SIDE_CONFIGS[TileFluidBuffer.TYPE].slotGroups = new int[][] { new int[0], new int[0], new int[0], new int[0], new int[0] };
        TileFluidBuffer.SIDE_CONFIGS[TileFluidBuffer.TYPE].sideTypes = new int[] { 0, 1, 4, 7, 8 };
        TileFluidBuffer.SIDE_CONFIGS[TileFluidBuffer.TYPE].defaultSides = new byte[] { 2, 1, 1, 1, 1, 1 };
        TileFluidBuffer.SLOT_CONFIGS[TileFluidBuffer.TYPE] = new SlotConfig();
        TileFluidBuffer.SLOT_CONFIGS[TileFluidBuffer.TYPE].allowInsertionSlot = new boolean[0];
        TileFluidBuffer.SLOT_CONFIGS[TileFluidBuffer.TYPE].allowExtractionSlot = new boolean[0];
        TileFluidBuffer.LIGHT_VALUES[TileFluidBuffer.TYPE] = 5;
        GameRegistry.registerTileEntity((Class)TileFluidBuffer.class, "thermalexpansion:device_fluid_buffer");
        config();
    }
    
    public static void config() {
        final String category = "Device.FluidBuffer";
        BlockDevice.enable[TileFluidBuffer.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
    }
    
    public TileFluidBuffer() {
        this.tanks = new FluidTankCore[3];
        this.locks = new boolean[3];
        this.amountInput = 1000;
        this.amountOutput = 1000;
        for (int i = 0; i < this.tanks.length; ++i) {
            this.tanks[i] = new FluidTankCore(8000);
            this.locks[i] = false;
        }
        this.hasAutoInput = true;
        this.hasAutoOutput = true;
        this.enableAutoInput = true;
        this.enableAutoOutput = true;
    }
    
    public int getType() {
        return TileFluidBuffer.TYPE;
    }
    
    @Override
    protected void setLevelFlags() {
        this.level = 0;
        this.hasRedstoneControl = true;
    }
    
    public void func_73660_a() {
        final boolean curActive = this.isActive;
        if (this.isActive) {
            if (this.field_145850_b.func_82737_E() % 8L == 0L) {
                this.transferOutput();
                this.transferInput();
            }
            if (!this.redstoneControlOrDisable()) {
                this.isActive = false;
            }
        }
        else if (this.redstoneControlOrDisable()) {
            this.isActive = true;
        }
        this.updateIfChanged(curActive);
    }
    
    protected void transferInput() {
        if (!this.getTransferIn() || this.amountInput <= 0) {
            return;
        }
        for (int i = this.inputTracker + 1; i <= this.inputTracker + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryInput(this.sideConfig.sideTypes[this.sideCache[side]]) && FluidHelper.isAdjacentFluidHandler((TileEntity)this, EnumFacing.field_82609_l[side])) {
                final FluidStack input = FluidHelper.extractFluidFromAdjacentFluidHandler((TileEntity)this, EnumFacing.field_82609_l[side], this.amountInput, false);
                if (input != null) {
                    for (int j = 0; j < this.tanks.length; ++j) {
                        if (this.tanks[j].getSpace() > 0) {
                            final int toFill = this.tanks[j].fill(input, true);
                            if (toFill > 0) {
                                FluidHelper.extractFluidFromAdjacentFluidHandler((TileEntity)this, EnumFacing.field_82609_l[side], toFill, true);
                                this.inputTracker = side;
                                break;
                            }
                        }
                    }
                }
            }
        }
    }
    
    protected void transferOutput() {
        if (!this.getTransferOut() || this.amountOutput <= 0) {
            return;
        }
        for (int i = this.outputTracker + 1; i <= this.outputTracker + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryOutput(this.sideConfig.sideTypes[this.sideCache[side]])) {
                for (int j = this.tanks.length - 1; j >= 0; --j) {
                    if (this.tanks[j].getFluidAmount() > 0) {
                        final FluidStack output = new FluidStack(this.tanks[j].getFluid(), Math.min(this.tanks[j].getFluidAmount(), this.amountOutput));
                        final int toDrain = FluidHelper.insertFluidIntoAdjacentFluidHandler((TileEntity)this, EnumFacing.field_82609_l[side], output, true);
                        if (toDrain > 0) {
                            this.tanks[j].drain(toDrain, true);
                            this.outputTracker = side;
                            break;
                        }
                    }
                }
            }
        }
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiFluidBuffer(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerTileAugmentable(inventory, (TileEntity)this);
    }
    
    public FluidTankCore getTank(final int tankIndex) {
        return this.tanks[tankIndex % this.tanks.length];
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.inputTracker = nbt.func_74762_e("TrackIn");
        this.outputTracker = nbt.func_74762_e("TrackOut");
        this.amountInput = MathHelper.clamp(nbt.func_74762_e("AmountIn"), 0, 8000);
        this.amountOutput = MathHelper.clamp(nbt.func_74762_e("AmountOut"), 0, 8000);
        for (int i = 0; i < this.tanks.length; ++i) {
            this.tanks[i].readFromNBT(nbt.func_74775_l("Tank" + i));
            this.locks[i] = this.tanks[i].isLocked();
        }
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("TrackIn", this.inputTracker);
        nbt.func_74768_a("TrackOut", this.outputTracker);
        nbt.func_74768_a("AmountIn", this.amountInput);
        nbt.func_74768_a("AmountOut", this.amountOutput);
        for (int i = 0; i < this.tanks.length; ++i) {
            nbt.func_74782_a("Tank" + i, (NBTBase)this.tanks[i].writeToNBT(new NBTTagCompound()));
        }
        return nbt;
    }
    
    public PacketBase getModePacket() {
        final PacketBase payload = super.getModePacket();
        payload.addInt(MathHelper.clamp(this.amountInput, 0, 8000));
        payload.addInt(MathHelper.clamp(this.amountOutput, 0, 8000));
        for (final boolean lock : this.locks) {
            payload.addBool(lock);
        }
        return payload;
    }
    
    protected void handleModePacket(final PacketBase payload) {
        super.handleModePacket(payload);
        this.amountInput = payload.getInt();
        this.amountOutput = payload.getInt();
        for (int i = 0; i < this.locks.length; ++i) {
            this.locks[i] = payload.getBool();
            if (this.locks[i]) {
                this.tanks[i].setLocked();
            }
            else {
                this.tanks[i].clearLocked();
            }
        }
    }
    
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addInt(this.amountInput);
        payload.addInt(this.amountOutput);
        for (final FluidTankCore tank : this.tanks) {
            payload.addFluidStack(tank.getFluid());
        }
        for (final boolean lock : this.locks) {
            payload.addBool(lock);
        }
        return payload;
    }
    
    public PacketBase getTilePacket() {
        final PacketBase payload = super.getTilePacket();
        payload.addInt(this.amountInput);
        payload.addInt(this.amountOutput);
        return payload;
    }
    
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.amountInput = payload.getInt();
        this.amountOutput = payload.getInt();
        for (final FluidTankCore tank : this.tanks) {
            tank.setFluid(payload.getFluidStack());
        }
        for (int i = 0; i < this.locks.length; ++i) {
            this.locks[i] = payload.getBool();
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        this.amountInput = payload.getInt();
        this.amountOutput = payload.getInt();
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return super.hasCapability((Capability)capability, from) || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing from) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new IFluidHandler() {
                public IFluidTankProperties[] getTankProperties() {
                    final FluidTankProperties[] properties = new FluidTankProperties[TileFluidBuffer.this.tanks.length];
                    for (int i = 0; i < TileFluidBuffer.this.tanks.length; ++i) {
                        final FluidTankInfo info = TileFluidBuffer.this.tanks[i].getInfo();
                        properties[i] = new FluidTankProperties(info.fluid, info.capacity);
                    }
                    return (IFluidTankProperties[])properties;
                }
                
                public int fill(final FluidStack resource, final boolean doFill) {
                    if (from == null || SideConfig.allowInsertion(TileFluidBuffer.this.sideConfig.sideTypes[TileFluidBuffer.this.sideCache[from.ordinal()]])) {
                        if (resource == null) {
                            return 0;
                        }
                        for (int j = 0; j < TileFluidBuffer.this.tanks.length && TileFluidBuffer.this.tanks[j].getSpace() > 0; ++j) {
                            final int toFill = TileFluidBuffer.this.tanks[j].fill(new FluidStack(resource, Math.min(resource.amount, TileFluidBuffer.this.amountInput)), doFill);
                            if (toFill > 0) {
                                return toFill;
                            }
                        }
                    }
                    return 0;
                }
                
                @Nullable
                public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                    if (from == null || SideConfig.allowExtraction(TileFluidBuffer.this.sideConfig.sideTypes[TileFluidBuffer.this.sideCache[from.ordinal()]])) {
                        if (resource == null) {
                            return null;
                        }
                        for (int j = TileFluidBuffer.this.tanks.length - 1; j >= 0; --j) {
                            if (TileFluidBuffer.this.tanks[j].getFluidAmount() > 0) {
                                return TileFluidBuffer.this.tanks[j].drain(new FluidStack(resource, Math.min(resource.amount, TileFluidBuffer.this.amountOutput)), doDrain);
                            }
                        }
                    }
                    return null;
                }
                
                @Nullable
                public FluidStack drain(final int maxDrain, final boolean doDrain) {
                    if (from == null || SideConfig.allowExtraction(TileFluidBuffer.this.sideConfig.sideTypes[TileFluidBuffer.this.sideCache[from.ordinal()]])) {
                        if (maxDrain <= 0) {
                            return null;
                        }
                        for (int j = TileFluidBuffer.this.tanks.length - 1; j >= 0; --j) {
                            if (TileFluidBuffer.this.tanks[j].getFluidAmount() > 0) {
                                return TileFluidBuffer.this.tanks[j].drain(Math.min(maxDrain, TileFluidBuffer.this.amountOutput), doDrain);
                            }
                        }
                    }
                    return null;
                }
            });
        }
        return (T)super.getCapability((Capability)capability, from);
    }
    
    static {
        TYPE = BlockDevice.Type.FLUID_BUFFER.getMetadata();
    }
}
