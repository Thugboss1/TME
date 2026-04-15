// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.capabilities.Capabilities;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.api.TileNetworkList;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import io.netty.buffer.ByteBuf;
import mekanism.common.network.PacketTileEntity;
import mekanism.common.tile.prefab.TileEntityBasicBlock;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketDataRequest;
import mekanism.api.Coord4D;
import mekanism.common.Mekanism;
import net.minecraft.util.math.BlockPos;
import mekanism.common.base.ITileNetwork;
import net.minecraft.tileentity.TileEntity;

public class TileEntityBoundingBlock extends TileEntity implements ITileNetwork
{
    private BlockPos mainPos;
    public boolean receivedCoords;
    public int prevPower;
    
    public TileEntityBoundingBlock() {
        this.mainPos = BlockPos.field_177992_a;
    }
    
    public void setMainLocation(final BlockPos pos) {
        this.receivedCoords = (pos != null);
        if (!this.field_145850_b.field_72995_K) {
            this.mainPos = pos;
            Mekanism.packetHandler.sendUpdatePacket(this);
        }
    }
    
    public BlockPos getMainPos() {
        if (this.mainPos == null) {
            this.mainPos = BlockPos.field_177992_a;
        }
        return this.mainPos;
    }
    
    public void func_145829_t() {
        super.func_145829_t();
        if (this.field_145850_b.field_72995_K) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketDataRequest.DataRequestMessage(Coord4D.get(this)));
        }
    }
    
    public TileEntity getMainTile() {
        if (this.receivedCoords && this.field_145850_b.func_175667_e(this.getMainPos())) {
            return this.field_145850_b.func_175625_s(this.getMainPos());
        }
        return null;
    }
    
    public void onNeighborChange(final Block block) {
        final TileEntity tile = this.getMainTile();
        if (tile instanceof TileEntityBasicBlock) {
            final TileEntityBasicBlock tileEntity = (TileEntityBasicBlock)tile;
            final int power = this.field_145850_b.func_175687_A(this.func_174877_v());
            if (this.prevPower != power) {
                if (power > 0) {
                    this.onPower();
                }
                else {
                    this.onNoPower();
                }
                this.prevPower = power;
                Mekanism.packetHandler.sendToAllTracking((IMessage)new PacketTileEntity.TileEntityMessage((TILE)tileEntity), this);
            }
        }
    }
    
    public void onPower() {
    }
    
    public void onNoPower() {
    }
    
    public void handlePacketData(final ByteBuf dataStream) {
        if (this.field_145850_b.field_72995_K) {
            this.mainPos = new BlockPos(dataStream.readInt(), dataStream.readInt(), dataStream.readInt());
            this.prevPower = dataStream.readInt();
            this.receivedCoords = dataStream.readBoolean();
        }
    }
    
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.mainPos = new BlockPos(nbtTags.func_74762_e("mainX"), nbtTags.func_74762_e("mainY"), nbtTags.func_74762_e("mainZ"));
        this.prevPower = nbtTags.func_74762_e("prevPower");
        this.receivedCoords = nbtTags.func_74767_n("receivedCoords");
    }
    
    @Nonnull
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74768_a("mainX", this.getMainPos().func_177958_n());
        nbtTags.func_74768_a("mainY", this.getMainPos().func_177956_o());
        nbtTags.func_74768_a("mainZ", this.getMainPos().func_177952_p());
        nbtTags.func_74768_a("prevPower", this.prevPower);
        nbtTags.func_74757_a("receivedCoords", this.receivedCoords);
        return nbtTags;
    }
    
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        data.add((Object)this.getMainPos().func_177958_n());
        data.add((Object)this.getMainPos().func_177956_o());
        data.add((Object)this.getMainPos().func_177952_p());
        data.add((Object)this.prevPower);
        data.add((Object)this.receivedCoords);
        return data;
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
