// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.component;

import mekanism.api.TileNetworkList;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import mekanism.common.content.transporter.TransitRequest;
import mekanism.common.util.TransporterUtils;
import mekanism.common.util.InventoryUtils;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.base.ILogisticalTransporter;
import java.util.List;
import mekanism.common.util.MekanismUtils;
import mekanism.common.base.ISideConfiguration;
import java.util.EnumSet;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.util.PipeUtils;
import mekanism.api.gas.GasStack;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.GasUtils;
import net.minecraft.util.EnumFacing;
import java.util.Set;
import net.minecraftforge.fluids.FluidTank;
import mekanism.api.gas.GasTank;
import mekanism.common.base.ITankManager;
import java.util.EnumMap;
import mekanism.common.SideData;
import mekanism.api.transmitters.TransmissionType;
import java.util.Map;
import mekanism.api.EnumColor;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.base.ITileComponent;

public class TileComponentEjector implements ITileComponent
{
    private static final int GAS_OUTPUT = 256;
    private static final int FLUID_OUTPUT = 256;
    private TileEntityContainerBlock tileEntity;
    private boolean strictInput;
    private EnumColor outputColor;
    private EnumColor[] inputColors;
    private int tickDelay;
    private Map<TransmissionType, SideData> sideData;
    
    public TileComponentEjector(final TileEntityContainerBlock tile) {
        this.inputColors = new EnumColor[] { null, null, null, null, null, null };
        this.tickDelay = 0;
        this.sideData = new EnumMap<TransmissionType, SideData>(TransmissionType.class);
        this.tileEntity = tile;
        tile.components.add(this);
    }
    
    public TileComponentEjector setOutputData(final TransmissionType type, final SideData data) {
        this.sideData.put(type, data);
        return this;
    }
    
    public void readFrom(final TileComponentEjector ejector) {
        this.strictInput = ejector.strictInput;
        this.outputColor = ejector.outputColor;
        this.inputColors = ejector.inputColors;
        this.tickDelay = ejector.tickDelay;
        this.sideData = ejector.sideData;
    }
    
    @Override
    public void tick() {
        if (!this.tileEntity.func_145831_w().field_72995_K) {
            if (this.tickDelay == 0) {
                this.outputItems();
            }
            else {
                --this.tickDelay;
            }
            this.eject(TransmissionType.GAS);
            this.eject(TransmissionType.FLUID);
        }
    }
    
    private void eject(final TransmissionType type) {
        final SideData data = this.sideData.get(type);
        if (data != null && this.getEjecting(type)) {
            final ITankManager tankManager = (ITankManager)this.tileEntity;
            if (tankManager.getTanks() != null) {
                final Set<EnumFacing> outputSides = this.getOutputSides(type, data);
                if (type == TransmissionType.GAS) {
                    this.ejectGas(outputSides, (GasTank)tankManager.getTanks()[data.availableSlots[0]]);
                }
                else if (type == TransmissionType.FLUID) {
                    this.ejectFluid(outputSides, (FluidTank)tankManager.getTanks()[data.availableSlots[0]]);
                }
            }
        }
    }
    
    private void ejectGas(final Set<EnumFacing> outputSides, final GasTank tank) {
        if (tank.getGas() != null && tank.getStored() > 0) {
            final GasStack toEmit = tank.getGas().copy().withAmount(Math.min(256, tank.getStored()));
            final int emit = GasUtils.emit(toEmit, this.tileEntity, outputSides);
            tank.draw(emit, true);
        }
    }
    
    private void ejectFluid(final Set<EnumFacing> outputSides, final FluidTank tank) {
        if (tank.getFluid() != null && tank.getFluidAmount() > 0) {
            final FluidStack toEmit = PipeUtils.copy(tank.getFluid(), Math.min(256, tank.getFluidAmount()));
            final int emit = PipeUtils.emit(outputSides, toEmit, this.tileEntity);
            tank.drain(emit, true);
        }
    }
    
    public Set<EnumFacing> getOutputSides(final TransmissionType type, final SideData data) {
        final Set<EnumFacing> outputSides = EnumSet.noneOf(EnumFacing.class);
        final TileComponentConfig config = ((ISideConfiguration)this.tileEntity).getConfig();
        final SideConfig sideConfig = config.getConfig(type);
        final List<SideData> outputs = config.getOutputs(type);
        final EnumFacing[] facings = MekanismUtils.getBaseOrientations(this.tileEntity.facing);
        for (int i = 0; i < EnumFacing.field_82609_l.length; ++i) {
            final EnumFacing side = facings[i];
            if (sideConfig.get(side) == outputs.indexOf(data)) {
                outputSides.add(EnumFacing.field_82609_l[i]);
            }
        }
        return outputSides;
    }
    
    private void outputItems() {
        final SideData data = this.sideData.get(TransmissionType.ITEM);
        if (data == null || !this.getEjecting(TransmissionType.ITEM)) {
            return;
        }
        final Set<EnumFacing> outputs = this.getOutputSides(TransmissionType.ITEM, data);
        TransitRequest ejectMap = null;
        for (final EnumFacing side : outputs) {
            if (ejectMap == null) {
                ejectMap = this.getEjectItemMap(data);
                if (ejectMap.isEmpty()) {
                    break;
                }
            }
            final TileEntity tile = MekanismUtils.getTileEntity(this.tileEntity.func_145831_w(), this.tileEntity.func_174877_v().func_177972_a(side));
            if (tile == null) {
                continue;
            }
            final ILogisticalTransporter capability = CapabilityUtils.getCapability((ICapabilityProvider)tile, Capabilities.LOGISTICAL_TRANSPORTER_CAPABILITY, side.func_176734_d());
            TransitRequest.TransitResponse response;
            if (capability == null) {
                response = InventoryUtils.putStackInInventory(tile, ejectMap, side, false);
            }
            else {
                response = TransporterUtils.insert(this.tileEntity, capability, ejectMap, this.outputColor, true, 0);
            }
            if (response.isEmpty()) {
                continue;
            }
            response.getInvStack(this.tileEntity, side).use();
            ejectMap = null;
        }
        this.tickDelay = 10;
    }
    
    private TransitRequest getEjectItemMap(final SideData data) {
        final TransitRequest request = new TransitRequest();
        for (int index = 0; index < data.availableSlots.length; ++index) {
            final int slotID = data.availableSlots[index];
            final ItemStack stack = this.tileEntity.func_70301_a(slotID);
            if (!stack.func_190926_b()) {
                request.addItem(stack, index);
            }
        }
        return request;
    }
    
    public boolean hasStrictInput() {
        return this.strictInput;
    }
    
    public void setStrictInput(final boolean strict) {
        this.strictInput = strict;
        MekanismUtils.saveChunk(this.tileEntity);
    }
    
    public EnumColor getOutputColor() {
        return this.outputColor;
    }
    
    public void setOutputColor(final EnumColor color) {
        this.outputColor = color;
        MekanismUtils.saveChunk(this.tileEntity);
    }
    
    public void setInputColor(final EnumFacing side, final EnumColor color) {
        this.inputColors[side.ordinal()] = color;
        MekanismUtils.saveChunk(this.tileEntity);
    }
    
    public EnumColor getInputColor(final EnumFacing side) {
        return this.inputColors[side.ordinal()];
    }
    
    @Override
    public void read(final NBTTagCompound nbtTags) {
        this.strictInput = nbtTags.func_74767_n("strictInput");
        if (nbtTags.func_74764_b("ejectColor")) {
            this.outputColor = this.readColor(nbtTags.func_74762_e("ejectColor"));
        }
        for (int i = 0; i < 6; ++i) {
            if (nbtTags.func_74764_b("inputColors" + i)) {
                this.inputColors[i] = this.readColor(nbtTags.func_74762_e("inputColors" + i));
            }
        }
    }
    
    @Override
    public void read(final ByteBuf dataStream) {
        this.strictInput = dataStream.readBoolean();
        this.outputColor = this.readColor(dataStream.readInt());
        for (int i = 0; i < 6; ++i) {
            this.inputColors[i] = this.readColor(dataStream.readInt());
        }
    }
    
    @Override
    public void write(final NBTTagCompound nbtTags) {
        nbtTags.func_74757_a("strictInput", this.strictInput);
        if (this.outputColor != null) {
            nbtTags.func_74768_a("ejectColor", this.getColorIndex(this.outputColor));
        }
        for (int i = 0; i < 6; ++i) {
            nbtTags.func_74768_a("inputColors" + i, this.getColorIndex(this.inputColors[i]));
        }
    }
    
    @Override
    public void write(final TileNetworkList data) {
        data.add((Object)this.strictInput);
        data.add((Object)this.getColorIndex(this.outputColor));
        for (int i = 0; i < 6; ++i) {
            data.add((Object)this.getColorIndex(this.inputColors[i]));
        }
    }
    
    private EnumColor readColor(final int inputColor) {
        if (inputColor == -1) {
            return null;
        }
        return TransporterUtils.colors.get(inputColor);
    }
    
    private int getColorIndex(final EnumColor color) {
        if (color == null) {
            return -1;
        }
        return TransporterUtils.colors.indexOf(color);
    }
    
    @Override
    public void invalidate() {
    }
    
    private boolean getEjecting(final TransmissionType type) {
        return ((ISideConfiguration)this.tileEntity).getConfig().isEjecting(type);
    }
}
