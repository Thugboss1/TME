// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketDataRequest;
import mekanism.api.Coord4D;
import mekanism.common.integration.multipart.MultipartTileNetworkJoiner;
import mekanism.common.Mekanism;
import mekanism.api.TileNetworkList;
import mekanism.common.util.MekanismUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.block.properties.IProperty;
import mekanism.common.block.states.BlockStateFacing;
import net.minecraftforge.common.property.IUnlistedProperty;
import mekanism.common.block.property.PropertyColor;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.EnumFacing;
import mekanism.api.EnumColor;
import mekanism.common.base.ITileNetwork;
import net.minecraft.tileentity.TileEntity;

public class TileEntityGlowPanel extends TileEntity implements ITileNetwork
{
    public EnumColor colour;
    public EnumFacing side;
    
    public TileEntityGlowPanel() {
        this.colour = EnumColor.WHITE;
        this.side = EnumFacing.DOWN;
    }
    
    public static int hash(final IExtendedBlockState state) {
        int hash = 1;
        final PropertyColor propColor = (PropertyColor)state.getValue((IUnlistedProperty)PropertyColor.INSTANCE);
        final EnumColor color = (propColor != null) ? propColor.color : EnumColor.WHITE;
        hash = 31 * hash + color.ordinal();
        hash = 31 * hash + ((EnumFacing)state.func_177229_b((IProperty)BlockStateFacing.facingProperty)).ordinal();
        return hash;
    }
    
    public void setColour(final EnumColor newColour) {
        this.colour = newColour;
    }
    
    public void setOrientation(final EnumFacing newSide) {
        this.side = newSide;
    }
    
    public void handlePacketData(final ByteBuf dataStream) {
        this.side = EnumFacing.func_82600_a(dataStream.readInt());
        this.colour = EnumColor.DYES[dataStream.readInt()];
        MekanismUtils.updateBlock(this.field_145850_b, this.field_174879_c);
    }
    
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        if (Mekanism.hooks.MCMPLoaded) {
            MultipartTileNetworkJoiner.addMultipartHeader(this, data, this.side);
        }
        data.add((Object)this.side.ordinal());
        data.add((Object)this.colour.getMetaValue());
        return data;
    }
    
    public void func_145829_t() {
        super.func_145829_t();
        if (this.field_145850_b.field_72995_K) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketDataRequest.DataRequestMessage(Coord4D.get(this)));
        }
    }
    
    @Nonnull
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("side", this.side.ordinal());
        nbt.func_74768_a("colour", this.colour.getMetaValue());
        return nbt;
    }
    
    @Nonnull
    public NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.side = EnumFacing.func_82600_a(nbt.func_74762_e("side"));
        this.colour = EnumColor.DYES[nbt.func_74762_e("colour")];
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
        return capability == Capabilities.TILE_NETWORK_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
        if (capability == Capabilities.TILE_NETWORK_CAPABILITY) {
            return (T)Capabilities.TILE_NETWORK_CAPABILITY.cast((Object)this);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
}
