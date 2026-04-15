// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.component;

import mekanism.common.util.InventoryUtils;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.TileNetworkList;
import io.netty.buffer.ByteBuf;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.EnumColor;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.items.CapabilityItemHandler;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.util.MekanismUtils;
import java.util.EnumSet;
import java.util.Set;
import net.minecraft.util.EnumFacing;
import java.util.EnumMap;
import java.util.ArrayList;
import java.util.Map;
import mekanism.api.transmitters.TransmissionType;
import java.util.List;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.SideData;
import mekanism.common.base.ITileComponent;

public class TileComponentConfig implements ITileComponent
{
    public static SideData EMPTY;
    public TileEntityContainerBlock tileEntity;
    private List<TransmissionType> transmissions;
    private Map<TransmissionType, SideConfig> sideConfigs;
    private Map<TransmissionType, ArrayList<SideData>> sideOutputs;
    private Map<TransmissionType, Boolean> ejecting;
    private Map<TransmissionType, Boolean> canEject;
    
    public TileComponentConfig(final TileEntityContainerBlock tile, final TransmissionType... types) {
        this.transmissions = new ArrayList<TransmissionType>();
        this.sideConfigs = new EnumMap<TransmissionType, SideConfig>(TransmissionType.class);
        this.sideOutputs = new EnumMap<TransmissionType, ArrayList<SideData>>(TransmissionType.class);
        this.ejecting = new EnumMap<TransmissionType, Boolean>(TransmissionType.class);
        this.canEject = new EnumMap<TransmissionType, Boolean>(TransmissionType.class);
        this.tileEntity = tile;
        for (final TransmissionType type : types) {
            this.addSupported(type);
        }
        tile.components.add(this);
    }
    
    public List<TransmissionType> getTransmissions() {
        return this.transmissions;
    }
    
    public void readFrom(final TileComponentConfig config) {
        this.sideConfigs = config.sideConfigs;
        this.ejecting = config.ejecting;
        this.canEject = config.canEject;
        this.transmissions = config.transmissions;
    }
    
    public void addSupported(final TransmissionType type) {
        if (!this.transmissions.contains(type)) {
            this.transmissions.add(type);
        }
        this.sideOutputs.put(type, new ArrayList<SideData>());
        this.ejecting.put(type, false);
        this.canEject.put(type, true);
    }
    
    public Set<EnumFacing> getSidesForData(final TransmissionType type, final EnumFacing facing, final int dataIndex) {
        final Set<EnumFacing> ret = EnumSet.noneOf(EnumFacing.class);
        final SideConfig config = this.getConfig(type);
        final EnumFacing[] translatedFacings = MekanismUtils.getBaseOrientations(facing);
        for (final EnumFacing sideToCheck : EnumFacing.field_82609_l) {
            if (config.get(translatedFacings[sideToCheck.ordinal()]) == dataIndex) {
                ret.add(sideToCheck);
            }
        }
        return ret;
    }
    
    public boolean hasSideForData(final TransmissionType type, final EnumFacing facing, final int dataIndex, final EnumFacing sideToTest) {
        if (sideToTest == null) {
            return false;
        }
        final EnumFacing[] translatedFacings = MekanismUtils.getBaseOrientations(facing);
        return this.getConfig(type).get(translatedFacings[sideToTest.ordinal()]) == dataIndex;
    }
    
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side, final EnumFacing tileDirection) {
        TransmissionType type = null;
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            type = TransmissionType.ITEM;
        }
        else if (capability == Capabilities.GAS_HANDLER_CAPABILITY) {
            type = TransmissionType.GAS;
        }
        else if (capability == Capabilities.HEAT_TRANSFER_CAPABILITY) {
            type = TransmissionType.HEAT;
        }
        else if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            type = TransmissionType.FLUID;
        }
        return type != null && this.supports(type) && this.hasSideForData(type, tileDirection, 0, side);
    }
    
    public void setCanEject(final TransmissionType type, final boolean eject) {
        this.canEject.put(type, eject);
    }
    
    public boolean canEject(final TransmissionType type) {
        return this.canEject.get(type);
    }
    
    public void fillConfig(final TransmissionType type, final int data) {
        final byte sideData = (byte)data;
        this.setConfig(type, sideData, sideData, sideData, sideData, sideData, sideData);
    }
    
    public void setIOConfig(final TransmissionType type) {
        this.addOutput(type, new SideData("None", EnumColor.GREY, SideData.IOState.OFF));
        this.addOutput(type, new SideData("Input", EnumColor.DARK_GREEN, SideData.IOState.INPUT));
        this.addOutput(type, new SideData("Output", EnumColor.DARK_RED, SideData.IOState.OUTPUT));
        this.setConfig(type, new byte[] { 1, 1, 2, 1, 1, 1 });
    }
    
    public void setInputConfig(final TransmissionType type) {
        this.addOutput(type, new SideData("None", EnumColor.GREY, SideData.IOState.OFF));
        this.addOutput(type, new SideData("Input", EnumColor.DARK_GREEN, SideData.IOState.INPUT));
        this.fillConfig(type, 1);
        this.setCanEject(type, false);
    }
    
    public void setConfig(final TransmissionType type, final byte[] config) {
        assert config.length == EnumFacing.field_82609_l.length;
        this.setConfig(type, config[0], config[1], config[2], config[3], config[4], config[5]);
    }
    
    public void setConfig(final TransmissionType type, final byte d, final byte u, final byte n, final byte s, final byte w, final byte e) {
        this.sideConfigs.put(type, new SideConfig(d, u, n, s, w, e));
    }
    
    public void addOutput(final TransmissionType type, final SideData data) {
        this.sideOutputs.get(type).add(data);
    }
    
    public ArrayList<SideData> getOutputs(final TransmissionType type) {
        return this.sideOutputs.get(type);
    }
    
    public SideConfig getConfig(final TransmissionType type) {
        return this.sideConfigs.get(type);
    }
    
    public SideData getOutput(final TransmissionType type, final EnumFacing side, final EnumFacing facing) {
        if (side == null) {
            return TileComponentConfig.EMPTY;
        }
        return this.getOutput(type, MekanismUtils.getBaseOrientation(side, facing));
    }
    
    public SideData getOutput(final TransmissionType type, final EnumFacing side) {
        if (side == null) {
            return TileComponentConfig.EMPTY;
        }
        final SideConfig sideConfig = this.getConfig(type);
        int index = sideConfig.get(side);
        if (index == -1) {
            return TileComponentConfig.EMPTY;
        }
        if (index > this.getOutputs(type).size() - 1) {
            sideConfig.set(side, (byte)0);
            index = 0;
        }
        return this.getOutputs(type).get(index);
    }
    
    public boolean supports(final TransmissionType type) {
        return this.transmissions.contains(type);
    }
    
    @Override
    public void tick() {
    }
    
    @Override
    public void read(final NBTTagCompound nbtTags) {
        if (nbtTags.func_74767_n("sideDataStored")) {
            for (final TransmissionType type : this.transmissions) {
                if (nbtTags.func_74770_j("config" + type.ordinal()).length > 0) {
                    this.sideConfigs.put(type, new SideConfig(nbtTags.func_74770_j("config" + type.ordinal())));
                    this.ejecting.put(type, nbtTags.func_74767_n("ejecting" + type.ordinal()));
                }
            }
        }
    }
    
    @Override
    public void read(final ByteBuf dataStream) {
        this.transmissions.clear();
        for (int amount = dataStream.readInt(), i = 0; i < amount; ++i) {
            this.transmissions.add(TransmissionType.values()[dataStream.readInt()]);
        }
        for (final TransmissionType type : this.transmissions) {
            final byte[] array = new byte[6];
            dataStream.readBytes(array);
            this.sideConfigs.put(type, new SideConfig(array));
            this.ejecting.put(type, dataStream.readBoolean());
        }
    }
    
    @Override
    public void write(final NBTTagCompound nbtTags) {
        for (final TransmissionType type : this.transmissions) {
            nbtTags.func_74773_a("config" + type.ordinal(), this.sideConfigs.get(type).asByteArray());
            nbtTags.func_74757_a("ejecting" + type.ordinal(), (boolean)this.ejecting.get(type));
        }
        nbtTags.func_74757_a("sideDataStored", true);
    }
    
    @Override
    public void write(final TileNetworkList data) {
        data.add((Object)this.transmissions.size());
        for (final TransmissionType type : this.transmissions) {
            data.add((Object)type.ordinal());
        }
        for (final TransmissionType type : this.transmissions) {
            data.add((Object)this.sideConfigs.get(type).asByteArray());
            data.add((Object)this.ejecting.get(type));
        }
    }
    
    @Override
    public void invalidate() {
    }
    
    public boolean isEjecting(final TransmissionType type) {
        return this.ejecting.get(type);
    }
    
    public void setEjecting(final TransmissionType type, final boolean eject) {
        this.ejecting.put(type, eject);
        MekanismUtils.saveChunk(this.tileEntity);
    }
    
    static {
        TileComponentConfig.EMPTY = new SideData("Empty", EnumColor.BLACK, InventoryUtils.EMPTY);
    }
}
