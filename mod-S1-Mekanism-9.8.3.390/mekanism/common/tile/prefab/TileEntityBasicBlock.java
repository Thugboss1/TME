// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.prefab;

import mekanism.common.security.ISecurityTile;
import mekanism.common.frequency.Frequency;
import mekanism.common.frequency.FrequencyManager;
import net.minecraft.block.Block;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.TileNetworkList;
import mekanism.common.util.MekanismUtils;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayerMP;
import mekanism.common.network.PacketTileEntity;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.config.MekanismConfig;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketDataRequest;
import mekanism.api.Coord4D;
import mekanism.common.Mekanism;
import java.util.ArrayList;
import java.util.HashSet;
import mekanism.common.base.ITileComponent;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Set;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.common.Optional;
import net.minecraft.util.ITickable;
import mekanism.common.frequency.IFrequencyHandler;
import mekanism.common.base.ITileNetwork;
import net.minecraft.tileentity.TileEntity;

@Optional.Interface(iface = "ic2.api.tile.IWrenchable", modid = "ic2")
public abstract class TileEntityBasicBlock extends TileEntity implements ITileNetwork, IFrequencyHandler, ITickable
{
    public EnumFacing facing;
    public EnumFacing clientFacing;
    public Set<EntityPlayer> playersUsing;
    public int ticker;
    public boolean redstone;
    public boolean redstoneLastTick;
    public boolean doAutoSync;
    public List<ITileComponent> components;
    
    public TileEntityBasicBlock() {
        this.facing = EnumFacing.NORTH;
        this.clientFacing = this.facing;
        this.playersUsing = new HashSet<EntityPlayer>();
        this.redstone = false;
        this.redstoneLastTick = false;
        this.doAutoSync = true;
        this.components = new ArrayList<ITileComponent>();
    }
    
    public void onLoad() {
        super.onLoad();
        if (this.field_145850_b.field_72995_K) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketDataRequest.DataRequestMessage(Coord4D.get(this)));
        }
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && MekanismConfig.current().general.destroyDisabledBlocks.val()) {
            final BlockStateMachine.MachineType type = BlockStateMachine.MachineType.get(this.func_145838_q(), this.func_145832_p());
            if (type != null && !type.isEnabled()) {
                Mekanism.logger.info("Destroying machine of type '" + type.getBlockName() + "' at coords " + Coord4D.get(this) + " as according to config.");
                this.field_145850_b.func_175698_g(this.func_174877_v());
                return;
            }
        }
        for (final ITileComponent component : this.components) {
            component.tick();
        }
        this.onUpdate();
        if (!this.field_145850_b.field_72995_K && this.doAutoSync && this.playersUsing.size() > 0) {
            for (final EntityPlayer player : this.playersUsing) {
                Mekanism.packetHandler.sendTo((IMessage)new PacketTileEntity.TileEntityMessage((TILE)this), (EntityPlayerMP)player);
            }
        }
        ++this.ticker;
        this.redstoneLastTick = this.redstone;
    }
    
    public void func_145836_u() {
        super.func_145836_u();
        this.onAdded();
    }
    
    public void open(final EntityPlayer player) {
        this.playersUsing.add(player);
    }
    
    public void close(final EntityPlayer player) {
        this.playersUsing.remove(player);
    }
    
    public void handlePacketData(final ByteBuf dataStream) {
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.facing = EnumFacing.func_82600_a(dataStream.readInt());
            this.redstone = dataStream.readBoolean();
            if (this.clientFacing != this.facing) {
                MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
                this.field_145850_b.func_175685_c(this.func_174877_v(), this.field_145850_b.func_180495_p(this.func_174877_v()).func_177230_c(), true);
                this.clientFacing = this.facing;
            }
            for (final ITileComponent component : this.components) {
                component.read(dataStream);
            }
        }
    }
    
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        data.add((Object)((this.facing == null) ? -1 : this.facing.ordinal()));
        data.add((Object)this.redstone);
        for (final ITileComponent component : this.components) {
            component.write(data);
        }
        return data;
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        for (final ITileComponent component : this.components) {
            component.invalidate();
        }
    }
    
    public void func_145829_t() {
        super.func_145829_t();
        if (this.field_145850_b.field_72995_K) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketDataRequest.DataRequestMessage(Coord4D.get(this)));
        }
    }
    
    public abstract void onUpdate();
    
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        if (nbtTags.func_74764_b("facing")) {
            this.facing = EnumFacing.func_82600_a(nbtTags.func_74762_e("facing"));
        }
        this.redstone = nbtTags.func_74767_n("redstone");
        for (final ITileComponent component : this.components) {
            component.read(nbtTags);
        }
    }
    
    @Nonnull
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        if (this.facing != null) {
            nbtTags.func_74768_a("facing", this.facing.ordinal());
        }
        nbtTags.func_74757_a("redstone", this.redstone);
        for (final ITileComponent component : this.components) {
            component.write(nbtTags);
        }
        return nbtTags;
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
    
    public void setFacing(@Nonnull final EnumFacing direction) {
        if (this.canSetFacing(direction)) {
            this.facing = direction;
        }
        if (this.facing != this.clientFacing && !this.field_145850_b.field_72995_K) {
            Mekanism.packetHandler.sendUpdatePacket(this);
            this.func_70296_d();
            this.clientFacing = this.facing;
        }
    }
    
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return true;
    }
    
    public boolean isPowered() {
        return this.redstone;
    }
    
    public boolean wasPowered() {
        return this.redstoneLastTick;
    }
    
    public void onPowerChange() {
    }
    
    public void onNeighborChange(final Block block) {
        if (!this.field_145850_b.field_72995_K) {
            this.updatePower();
        }
    }
    
    private void updatePower() {
        final boolean power = this.field_145850_b.func_175687_A(this.func_174877_v()) > 0;
        if (this.redstone != power) {
            this.redstone = power;
            Mekanism.packetHandler.sendUpdatePacket(this);
            this.onPowerChange();
        }
    }
    
    public void onAdded() {
        this.updatePower();
    }
    
    public Frequency getFrequency(final FrequencyManager manager) {
        if (manager == Mekanism.securityFrequencies && this instanceof ISecurityTile) {
            return ((ISecurityTile)this).getSecurity().getFrequency();
        }
        return null;
    }
    
    @Nonnull
    public NBTTagCompound func_189517_E_() {
        return super.func_189517_E_();
    }
    
    public void handleUpdateTag(@Nonnull final NBTTagCompound tag) {
        super.func_145839_a(tag);
    }
}
