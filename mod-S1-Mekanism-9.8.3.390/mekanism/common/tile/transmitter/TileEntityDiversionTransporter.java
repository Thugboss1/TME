// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.transmitter;

import mekanism.common.util.MekanismUtils;
import mekanism.api.Coord4D;
import mekanism.common.Mekanism;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import mekanism.api.EnumColor;
import mekanism.common.util.LangUtils;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Set;
import java.util.Map;
import mekanism.common.content.transporter.TransporterStack;
import mekanism.api.TileNetworkList;
import io.netty.buffer.ByteBuf;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.block.states.BlockStateTransmitter;

public class TileEntityDiversionTransporter extends TileEntityLogisticalTransporter
{
    public int[] modes;
    
    public TileEntityDiversionTransporter() {
        this.modes = new int[] { 0, 0, 0, 0, 0, 0 };
    }
    
    @Override
    public BlockStateTransmitter.TransmitterType getTransmitterType() {
        return BlockStateTransmitter.TransmitterType.DIVERSION_TRANSPORTER;
    }
    
    @Override
    public boolean renderCenter() {
        return true;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        if (nbtTags.func_74764_b("modes")) {
            this.modes = nbtTags.func_74759_k("modes");
        }
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74783_a("modes", this.modes);
        return nbtTags;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) throws Exception {
        super.handlePacketData(dataStream);
        if (this.func_145831_w().field_72995_K) {
            this.modes[0] = dataStream.readInt();
            this.modes[1] = dataStream.readInt();
            this.modes[2] = dataStream.readInt();
            this.modes[3] = dataStream.readInt();
            this.modes[4] = dataStream.readInt();
            this.modes[5] = dataStream.readInt();
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(TileNetworkList data) {
        data = super.getNetworkedData(data);
        return this.addModes(data);
    }
    
    @Override
    public TileNetworkList makeSyncPacket(final int stackId, final TransporterStack stack) {
        return this.addModes(super.makeSyncPacket(stackId, stack));
    }
    
    @Override
    public TileNetworkList makeBatchPacket(final Map<Integer, TransporterStack> updates, final Set<Integer> deletes) {
        return this.addModes(super.makeBatchPacket(updates, deletes));
    }
    
    private TileNetworkList addModes(final TileNetworkList data) {
        data.add((Object)this.modes[0]);
        data.add((Object)this.modes[1]);
        data.add((Object)this.modes[2]);
        data.add((Object)this.modes[3]);
        data.add((Object)this.modes[4]);
        data.add((Object)this.modes[5]);
        return data;
    }
    
    @Override
    protected EnumActionResult onConfigure(final EntityPlayer player, final int part, final EnumFacing side) {
        final int newMode = (this.modes[side.ordinal()] + 1) % 3;
        String description = "ERROR";
        switch (this.modes[side.ordinal()] = newMode) {
            case 0: {
                description = LangUtils.localize("control.disabled.desc");
                break;
            }
            case 1: {
                description = LangUtils.localize("control.high.desc");
                break;
            }
            case 2: {
                description = LangUtils.localize("control.low.desc");
                break;
            }
        }
        this.refreshConnections();
        this.notifyTileChange();
        player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_BLUE + "[Mekanism]" + EnumColor.GREY + " " + LangUtils.localize("tooltip.configurator.toggleDiverter") + ": " + EnumColor.RED + description));
        Mekanism.packetHandler.sendUpdatePacket(this);
        return EnumActionResult.SUCCESS;
    }
    
    @Override
    public boolean canConnect(final EnumFacing side) {
        if (!super.canConnect(side)) {
            return false;
        }
        final int mode = this.modes[side.ordinal()];
        final boolean redstone = MekanismUtils.isGettingPowered(this.func_145831_w(), new Coord4D(this.func_174877_v(), this.func_145831_w()));
        return (mode != 2 || !redstone) && (mode != 1 || redstone);
    }
    
    @Override
    public EnumColor getRenderColor() {
        return null;
    }
}
