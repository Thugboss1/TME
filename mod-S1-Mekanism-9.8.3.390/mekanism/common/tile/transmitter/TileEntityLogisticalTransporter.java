// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.transmitter;

import mekanism.common.transmitters.TransmitterImpl;
import mekanism.api.transmitters.DynamicNetwork;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.property.IUnlistedProperty;
import mekanism.common.block.property.PropertyColor;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.text.ITextComponent;
import mekanism.common.util.TextComponentGroup;
import net.minecraft.util.text.TextFormatting;
import mcmultipart.api.multipart.IMultipart;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Set;
import java.util.Map;
import mekanism.common.integration.multipart.MultipartTileNetworkJoiner;
import mekanism.common.Mekanism;
import mekanism.common.content.transporter.TransporterStack;
import mekanism.api.TileNetworkList;
import mekanism.api.EnumColor;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import java.util.Collection;
import java.util.Iterator;
import mekanism.common.content.transporter.TransitRequest;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.TransporterUtils;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.base.ILogisticalTransporter;
import net.minecraft.util.EnumFacing;
import mekanism.common.content.transporter.PathfinderCache;
import mekanism.api.Coord4D;
import mekanism.api.transmitters.TransmissionType;
import mekanism.common.block.states.BlockStateTransmitter;
import mekanism.common.tier.BaseTier;
import mekanism.common.transmitters.TransporterImpl;
import mekanism.common.tier.TransporterTier;
import mekanism.common.transmitters.grid.InventoryNetwork;
import net.minecraft.tileentity.TileEntity;

public class TileEntityLogisticalTransporter extends TileEntityTransmitter<TileEntity, InventoryNetwork, Void>
{
    private final int SYNC_PACKET = 1;
    private final int BATCH_PACKET = 2;
    public TransporterTier tier;
    private int delay;
    private int delayCount;
    
    public TileEntityLogisticalTransporter() {
        this.tier = TransporterTier.BASIC;
        this.delay = 0;
        this.delayCount = 0;
        this.transmitterDelegate = (TransmitterImpl<A, N, BUFFER>)new TransporterImpl(this);
    }
    
    @Override
    public BaseTier getBaseTier() {
        return this.tier.getBaseTier();
    }
    
    @Override
    public void setBaseTier(final BaseTier baseTier) {
        this.tier = TransporterTier.get(baseTier);
    }
    
    @Override
    public BlockStateTransmitter.TransmitterType getTransmitterType() {
        return BlockStateTransmitter.TransmitterType.LOGISTICAL_TRANSPORTER;
    }
    
    public TransmissionType getTransmissionType() {
        return TransmissionType.ITEM;
    }
    
    @Override
    public void onWorldSeparate() {
        super.onWorldSeparate();
        if (!this.func_145831_w().field_72995_K) {
            PathfinderCache.onChanged(new Coord4D(this.func_174877_v(), this.func_145831_w()));
        }
    }
    
    @Override
    public TileEntity getCachedAcceptor(final EnumFacing side) {
        return this.getCachedTile(side);
    }
    
    @Override
    public boolean isValidTransmitter(final TileEntity tileEntity) {
        final ILogisticalTransporter transporter = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, Capabilities.LOGISTICAL_TRANSPORTER_CAPABILITY, null);
        return (this.getTransmitter().getColor() == null || transporter.getColor() == null || this.getTransmitter().getColor() == transporter.getColor()) && super.isValidTransmitter(tileEntity);
    }
    
    @Override
    public boolean isValidAcceptor(final TileEntity tile, final EnumFacing side) {
        return TransporterUtils.isValidAcceptorOnSide(tile, side);
    }
    
    @Override
    public boolean handlesRedstone() {
        return false;
    }
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        this.getTransmitter().update();
    }
    
    public void pullItems() {
        if (this.delay > 0) {
            --this.delay;
            return;
        }
        this.delay = 3;
        for (final EnumFacing side : this.getConnections(ConnectionType.PULL)) {
            final TileEntity tile = MekanismUtils.getTileEntity(this.field_145850_b, this.func_174877_v().func_177972_a(side));
            if (tile != null) {
                final TransitRequest request = TransitRequest.buildInventoryMap(tile, side, this.tier.getPullAmount());
                if (request.isEmpty()) {
                    continue;
                }
                final TransitRequest.TransitResponse response = TransporterUtils.insert(tile, this.getTransmitter(), request, this.getTransmitter().getColor(), true, 0);
                if (!response.isEmpty()) {
                    response.getInvStack(tile, side.func_176734_d()).use(response.getSendingAmount());
                    this.delay = 10;
                }
                else {
                    ++this.delayCount;
                    this.delay = Math.min(40, (int)Math.exp(this.delayCount));
                }
            }
        }
    }
    
    @Override
    public void onWorldJoin() {
        super.onWorldJoin();
        PathfinderCache.onChanged(new Coord4D(this.func_174877_v(), this.func_145831_w()));
    }
    
    @Override
    public InventoryNetwork createNewNetwork() {
        return new InventoryNetwork();
    }
    
    @Override
    public InventoryNetwork createNetworkByMerging(final Collection<InventoryNetwork> networks) {
        return new InventoryNetwork(networks);
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) throws Exception {
        if (FMLCommonHandler.instance().getSide().isClient()) {
            final int type = dataStream.readInt();
            if (type == 0) {
                super.handlePacketData(dataStream);
                this.tier = TransporterTier.values()[dataStream.readInt()];
                final int c = dataStream.readInt();
                final EnumColor prev = this.getTransmitter().getColor();
                if (c != -1) {
                    this.getTransmitter().setColor(TransporterUtils.colors.get(c));
                }
                else {
                    this.getTransmitter().setColor(null);
                }
                if (prev != this.getTransmitter().getColor()) {
                    MekanismUtils.updateBlock(this.field_145850_b, this.field_174879_c);
                }
                this.getTransmitter().readFromPacket(dataStream);
            }
            else if (type == 1) {
                this.readStack(dataStream);
            }
            else if (type == 2) {
                for (int updates = dataStream.readInt(), i = 0; i < updates; ++i) {
                    this.readStack(dataStream);
                }
                for (int deletes = dataStream.readInt(), j = 0; j < deletes; ++j) {
                    this.getTransmitter().deleteStack(dataStream.readInt());
                }
            }
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        data.add((Object)0);
        super.getNetworkedData(data);
        data.add((Object)this.tier.ordinal());
        if (this.getTransmitter().getColor() != null) {
            data.add((Object)TransporterUtils.colors.indexOf(this.getTransmitter().getColor()));
        }
        else {
            data.add((Object)(-1));
        }
        this.getTransmitter().writeToPacket(data);
        return data;
    }
    
    public TileNetworkList makeSyncPacket(final int stackId, final TransporterStack stack) {
        final TileNetworkList data = new TileNetworkList();
        if (Mekanism.hooks.MCMPLoaded) {
            MultipartTileNetworkJoiner.addMultipartHeader(this, data, null);
        }
        data.add((Object)1);
        data.add((Object)stackId);
        stack.write(this.getTransmitter(), data);
        return data;
    }
    
    public TileNetworkList makeBatchPacket(final Map<Integer, TransporterStack> updates, final Set<Integer> deletes) {
        final TileNetworkList data = new TileNetworkList();
        if (Mekanism.hooks.MCMPLoaded) {
            MultipartTileNetworkJoiner.addMultipartHeader(this, data, null);
        }
        data.add((Object)2);
        data.add((Object)updates.size());
        for (final Map.Entry<Integer, TransporterStack> entry : updates.entrySet()) {
            data.add((Object)entry.getKey());
            entry.getValue().write(this.getTransmitter(), data);
        }
        data.add((Object)deletes.size());
        data.addAll((Collection)deletes);
        return data;
    }
    
    private void readStack(final ByteBuf dataStream) {
        final int id = dataStream.readInt();
        final TransporterStack stack = TransporterStack.readFromPacket(dataStream);
        if (stack.progress == 0) {
            stack.progress = 5;
        }
        this.getTransmitter().addStack(id, stack);
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        if (nbtTags.func_74764_b("tier")) {
            this.tier = TransporterTier.values()[nbtTags.func_74762_e("tier")];
        }
        this.getTransmitter().readFromNBT(nbtTags);
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74768_a("tier", this.tier.ordinal());
        if (this.getTransmitter().getColor() != null) {
            nbtTags.func_74768_a("color", TransporterUtils.colors.indexOf(this.getTransmitter().getColor()));
        }
        final NBTTagList stacks = new NBTTagList();
        for (final TransporterStack stack : this.getTransmitter().getTransit()) {
            final NBTTagCompound tagCompound = new NBTTagCompound();
            stack.write(tagCompound);
            stacks.func_74742_a((NBTBase)tagCompound);
        }
        if (stacks.func_74745_c() != 0) {
            nbtTags.func_74782_a("stacks", (NBTBase)stacks);
        }
        return nbtTags;
    }
    
    @Override
    protected EnumActionResult onConfigure(final EntityPlayer player, final int part, final EnumFacing side) {
        TransporterUtils.incrementColor(this.getTransmitter());
        this.onPartChanged(null);
        PathfinderCache.onChanged(new Coord4D(this.func_174877_v(), this.func_145831_w()));
        Mekanism.packetHandler.sendUpdatePacket(this);
        final TextComponentGroup msg = new TextComponentGroup(TextFormatting.GRAY).string("[Mekanism] ", TextFormatting.DARK_BLUE).translation("tooltip.configurator.toggleColor").string(": ");
        if (this.getTransmitter().getColor() != null) {
            msg.func_150257_a(this.getTransmitter().getColor().getTranslatedColouredComponent());
        }
        else {
            msg.translation("gui.none");
        }
        player.func_145747_a((ITextComponent)msg);
        return EnumActionResult.SUCCESS;
    }
    
    @Override
    public EnumActionResult onRightClick(final EntityPlayer player, final EnumFacing side) {
        super.onRightClick(player, side);
        final TextComponentGroup msg = new TextComponentGroup(TextFormatting.GRAY).string("[Mekanism] ", TextFormatting.DARK_BLUE).translation("tooltip.configurator.viewColor").string(": ");
        if (this.getTransmitter().getColor() != null) {
            msg.func_150257_a(this.getTransmitter().getColor().getTranslatedColouredComponent());
        }
        else {
            msg.translation("gui.none");
        }
        player.func_145747_a((ITextComponent)msg);
        return EnumActionResult.SUCCESS;
    }
    
    @Override
    public EnumColor getRenderColor() {
        return this.getTransmitter().getColor();
    }
    
    @Override
    public void onChunkUnload() {
        super.onChunkUnload();
        if (!this.func_145831_w().field_72995_K) {
            for (final TransporterStack stack : this.getTransmitter().getTransit()) {
                TransporterUtils.drop(this.getTransmitter(), stack);
            }
        }
    }
    
    @Override
    public int getCapacity() {
        return 0;
    }
    
    @Override
    public Void getBuffer() {
        return null;
    }
    
    @Override
    public void takeShare() {
    }
    
    @Override
    public void updateShare() {
    }
    
    @Override
    public TransporterImpl getTransmitter() {
        return (TransporterImpl)this.transmitterDelegate;
    }
    
    public double getCost() {
        return TransporterTier.ULTIMATE.getSpeed() / (double)this.tier.getSpeed();
    }
    
    @Override
    public boolean upgrade(final int tierOrdinal) {
        if (this.tier.ordinal() < BaseTier.ULTIMATE.ordinal() && tierOrdinal == this.tier.ordinal() + 1) {
            this.tier = TransporterTier.values()[this.tier.ordinal() + 1];
            this.markDirtyTransmitters();
            return this.sendDesc = true;
        }
        return false;
    }
    
    @Override
    public IBlockState getExtendedState(final IBlockState state) {
        return (IBlockState)((IExtendedBlockState)super.getExtendedState(state)).withProperty((IUnlistedProperty)PropertyColor.INSTANCE, (Object)new PropertyColor(this.getRenderColor()));
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == Capabilities.LOGISTICAL_TRANSPORTER_CAPABILITY || super.hasCapability(capability, side);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (capability == Capabilities.LOGISTICAL_TRANSPORTER_CAPABILITY) {
            return (T)Capabilities.LOGISTICAL_TRANSPORTER_CAPABILITY.cast((Object)this.getTransmitter());
        }
        return super.getCapability(capability, side);
    }
}
