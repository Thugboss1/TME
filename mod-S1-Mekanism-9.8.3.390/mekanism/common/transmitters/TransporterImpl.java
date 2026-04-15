// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.transmitters;

import mekanism.common.tile.TileEntityLogisticalSorter;
import javax.annotation.Nonnull;
import mekanism.common.tile.transmitter.TileEntitySidedPipe;
import net.minecraft.item.ItemStack;
import java.util.Set;
import mekanism.common.util.MekanismUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.Mekanism;
import mekanism.common.network.PacketTileEntity;
import mekanism.common.content.transporter.TransporterManager;
import mekanism.common.util.InventoryUtils;
import mekanism.common.content.transporter.TransitRequest;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.world.IBlockAccess;
import mekanism.api.Coord4D;
import java.util.HashSet;
import net.minecraft.nbt.NBTTagList;
import mekanism.common.util.TransporterUtils;
import net.minecraft.nbt.NBTTagCompound;
import io.netty.buffer.ByteBuf;
import java.util.Iterator;
import mekanism.api.TileNetworkList;
import java.util.Collections;
import java.util.Collection;
import java.util.HashMap;
import mekanism.common.tile.transmitter.TileEntityTransmitter;
import mekanism.common.tile.transmitter.TileEntityLogisticalTransporter;
import mekanism.api.EnumColor;
import mekanism.common.content.transporter.TransporterStack;
import java.util.Map;
import mekanism.common.base.ILogisticalTransporter;
import mekanism.common.transmitters.grid.InventoryNetwork;
import net.minecraft.tileentity.TileEntity;

public class TransporterImpl extends TransmitterImpl<TileEntity, InventoryNetwork, Void> implements ILogisticalTransporter
{
    private Map<Integer, TransporterStack> transit;
    private int nextId;
    private EnumColor color;
    private Map<Integer, TransporterStack> needsSync;
    
    public TransporterImpl(final TileEntityLogisticalTransporter multiPart) {
        super(multiPart);
        this.transit = new HashMap<Integer, TransporterStack>();
        this.nextId = 0;
        this.needsSync = new HashMap<Integer, TransporterStack>();
    }
    
    public Collection<TransporterStack> getTransit() {
        return Collections.unmodifiableCollection((Collection<? extends TransporterStack>)this.transit.values());
    }
    
    public void deleteStack(final int id) {
        this.transit.remove(id);
    }
    
    public void addStack(final int id, final TransporterStack s) {
        this.transit.put(id, s);
    }
    
    public void writeToPacket(final TileNetworkList data) {
        data.add((Object)this.transit.size());
        for (final Map.Entry<Integer, TransporterStack> entry : this.transit.entrySet()) {
            data.add((Object)entry.getKey());
            entry.getValue().write(this, data);
        }
    }
    
    public void readFromPacket(final ByteBuf dataStream) {
        this.transit.clear();
        for (int count = dataStream.readInt(), i = 0; i < count; ++i) {
            final int id = dataStream.readInt();
            final TransporterStack s = TransporterStack.readFromPacket(dataStream);
            this.transit.put(id, s);
        }
    }
    
    public void readFromNBT(final NBTTagCompound nbtTags) {
        if (nbtTags.func_74764_b("color")) {
            this.setColor(TransporterUtils.colors.get(nbtTags.func_74762_e("color")));
        }
        if (nbtTags.func_74764_b("stacks")) {
            final NBTTagList tagList = nbtTags.func_150295_c("stacks", 10);
            for (int i = 0; i < tagList.func_74745_c(); ++i) {
                final TransporterStack stack = TransporterStack.readFromNBT(tagList.func_150305_b(i));
                this.transit.put(this.nextId++, stack);
            }
        }
    }
    
    public void update() {
        if (this.world().field_72995_K) {
            for (final TransporterStack stack : this.transit.values()) {
                stack.progress = Math.min(100, stack.progress + this.getTileEntity().tier.getSpeed());
            }
        }
        else if (this.getTransmitterNetwork() != null) {
            final Set<Integer> deletes = new HashSet<Integer>();
            this.getTileEntity().pullItems();
            final Coord4D coord = this.coord();
            for (final Map.Entry<Integer, TransporterStack> entry : this.transit.entrySet()) {
                final int stackId = entry.getKey();
                final TransporterStack stack2 = entry.getValue();
                if (!stack2.initiatedPath && (stack2.itemStack.func_190926_b() || !this.recalculate(stackId, stack2, null))) {
                    deletes.add(stackId);
                }
                else {
                    final TransporterStack transporterStack = stack2;
                    transporterStack.progress += this.getTileEntity().tier.getSpeed();
                    if (stack2.progress >= 100) {
                        Coord4D prevSet = null;
                        if (stack2.hasPath()) {
                            final int currentIndex = stack2.getPath().indexOf(coord);
                            if (currentIndex == 0) {
                                deletes.add(stackId);
                                continue;
                            }
                            final Coord4D next = stack2.getPath().get(currentIndex - 1);
                            if (!stack2.isFinal(this)) {
                                if (next != null) {
                                    final TileEntity tile = next.getTileEntity((IBlockAccess)this.world());
                                    if (stack2.canInsertToTransporter(tile, stack2.getSide(this))) {
                                        final ILogisticalTransporter nextTile = CapabilityUtils.getCapability((ICapabilityProvider)tile, Capabilities.LOGISTICAL_TRANSPORTER_CAPABILITY, null);
                                        nextTile.entityEntering(stack2, stack2.progress % 100);
                                        deletes.add(stackId);
                                        continue;
                                    }
                                    prevSet = next;
                                }
                            }
                            else if (stack2.getPathType() != TransporterStack.Path.NONE) {
                                final TileEntity tile = next.getTileEntity((IBlockAccess)this.world());
                                if (tile != null) {
                                    final TransitRequest.TransitResponse response = InventoryUtils.putStackInInventory(tile, TransitRequest.getFromTransport(stack2), stack2.getSide(this), stack2.getPathType() == TransporterStack.Path.HOME);
                                    final ItemStack rejected = response.getRejected(stack2.itemStack);
                                    if (rejected.func_190926_b()) {
                                        TransporterManager.remove(stack2);
                                        deletes.add(stackId);
                                        continue;
                                    }
                                    stack2.itemStack = rejected;
                                    prevSet = next;
                                }
                            }
                        }
                        if (!this.recalculate(stackId, stack2, prevSet)) {
                            deletes.add(stackId);
                        }
                        else if (prevSet != null) {
                            stack2.progress = 0;
                        }
                        else {
                            stack2.progress = 50;
                        }
                    }
                    else {
                        if (stack2.progress != 50) {
                            continue;
                        }
                        boolean tryRecalculate;
                        if (stack2.isFinal(this)) {
                            tryRecalculate = (this.checkPath(stack2, TransporterStack.Path.DEST, false) || this.checkPath(stack2, TransporterStack.Path.HOME, true) || stack2.getPathType() == TransporterStack.Path.NONE);
                        }
                        else {
                            tryRecalculate = !stack2.canInsertToTransporter(stack2.getNext(this).getTileEntity((IBlockAccess)this.world()), stack2.getSide(this));
                        }
                        if (!tryRecalculate || this.recalculate(stackId, stack2, null)) {
                            continue;
                        }
                        deletes.add(stackId);
                    }
                }
            }
            if (deletes.size() > 0 || this.needsSync.size() > 0) {
                final PacketTileEntity.TileEntityMessage msg = new PacketTileEntity.TileEntityMessage(coord, this.getTileEntity().makeBatchPacket(this.needsSync, deletes));
                deletes.forEach(id -> {
                    final TransporterStack transporterStack2 = this.transit.remove(id);
                    return;
                });
                this.needsSync.clear();
                Mekanism.packetHandler.sendToAllTracking((IMessage)msg, coord);
                MekanismUtils.saveChunk(this.getTileEntity());
            }
        }
    }
    
    private boolean checkPath(final TransporterStack stack, final TransporterStack.Path dest, final boolean home) {
        return stack.getPathType() == dest && (!this.checkSideForInsert(stack) || !InventoryUtils.canInsert(stack.getDest().getTileEntity((IBlockAccess)this.world()), stack.color, stack.itemStack, stack.getSide(this), home));
    }
    
    private boolean checkSideForInsert(final TransporterStack stack) {
        final EnumFacing side = stack.getSide(this);
        return this.getTileEntity().getConnectionType(side) == TileEntitySidedPipe.ConnectionType.NORMAL || this.getTileEntity().getConnectionType(side) == TileEntitySidedPipe.ConnectionType.PUSH;
    }
    
    private boolean recalculate(final int stackId, final TransporterStack stack, final Coord4D from) {
        boolean noPath = stack.getPathType() == TransporterStack.Path.NONE;
        if (!noPath) {
            noPath = stack.recalculatePath(TransitRequest.getFromTransport(stack), this, 0).isEmpty();
        }
        if (noPath && !stack.calculateIdle(this)) {
            TransporterUtils.drop(this, stack);
            return false;
        }
        this.needsSync.put(stackId, stack);
        if (from != null) {
            stack.originalLocation = from;
        }
        return true;
    }
    
    @Override
    public TransitRequest.TransitResponse insert(final Coord4D original, final TransitRequest request, final EnumColor color, final boolean doEmit, final int min) {
        final EnumFacing from = this.coord().sideDifference(original).func_176734_d();
        final TransporterStack stack = new TransporterStack();
        stack.originalLocation = original;
        stack.homeLocation = original;
        stack.color = color;
        if (!stack.canInsertToTransporter(this, from)) {
            return TransitRequest.TransitResponse.EMPTY;
        }
        final TransitRequest.TransitResponse response = stack.recalculatePath(request, this, min);
        return this.getTransitResponse(doEmit, stack, response);
    }
    
    @Nonnull
    private TransitRequest.TransitResponse getTransitResponse(final boolean doEmit, final TransporterStack stack, final TransitRequest.TransitResponse response) {
        if (!response.isEmpty()) {
            stack.itemStack = response.getStack();
            if (doEmit) {
                final int stackId = this.nextId++;
                this.transit.put(stackId, stack);
                final Coord4D coord = this.coord();
                Mekanism.packetHandler.sendToAllTracking((IMessage)new PacketTileEntity.TileEntityMessage(coord, this.getTileEntity().makeSyncPacket(stackId, stack)), coord);
                MekanismUtils.saveChunk(this.getTileEntity());
            }
            return response;
        }
        return TransitRequest.TransitResponse.EMPTY;
    }
    
    @Override
    public TransitRequest.TransitResponse insertRR(final TileEntityLogisticalSorter outputter, final TransitRequest request, final EnumColor color, final boolean doEmit, final int min) {
        final EnumFacing from = this.coord().sideDifference(Coord4D.get(outputter)).func_176734_d();
        final TransporterStack stack = new TransporterStack();
        stack.originalLocation = Coord4D.get(outputter);
        stack.homeLocation = Coord4D.get(outputter);
        stack.color = color;
        if (!this.canReceiveFrom(outputter, from) || !stack.canInsertToTransporter(this, from)) {
            return TransitRequest.TransitResponse.EMPTY;
        }
        final TransitRequest.TransitResponse response = stack.recalculateRRPath(request, outputter, this, min);
        return this.getTransitResponse(doEmit, stack, response);
    }
    
    @Override
    public void entityEntering(final TransporterStack stack, final int progress) {
        final int stackId = this.nextId++;
        stack.progress = progress;
        this.transit.put(stackId, stack);
        this.needsSync.put(stackId, stack);
    }
    
    @Override
    public EnumColor getColor() {
        return this.color;
    }
    
    @Override
    public void setColor(final EnumColor c) {
        this.color = c;
    }
    
    @Override
    public boolean canEmitTo(final TileEntity tileEntity, final EnumFacing side) {
        return this.getTileEntity().canConnect(side) && (this.getTileEntity().getConnectionType(side) == TileEntitySidedPipe.ConnectionType.NORMAL || this.getTileEntity().getConnectionType(side) == TileEntitySidedPipe.ConnectionType.PUSH);
    }
    
    @Override
    public boolean canReceiveFrom(final TileEntity tileEntity, final EnumFacing side) {
        return this.getTileEntity().canConnect(side) && this.getTileEntity().getConnectionType(side) == TileEntitySidedPipe.ConnectionType.NORMAL;
    }
    
    @Override
    public double getCost() {
        return this.getTileEntity().getCost();
    }
    
    @Override
    public boolean canConnectMutual(final EnumFacing side) {
        return this.getTileEntity().canConnectMutual(side);
    }
    
    @Override
    public boolean canConnect(final EnumFacing side) {
        return this.getTileEntity().canConnect(side);
    }
    
    @Override
    public TileEntityLogisticalTransporter getTileEntity() {
        return (TileEntityLogisticalTransporter)this.containingTile;
    }
}
