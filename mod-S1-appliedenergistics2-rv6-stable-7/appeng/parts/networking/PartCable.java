// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.networking;

import java.io.IOException;
import appeng.api.util.IReadOnlyCollection;
import io.netty.buffer.ByteBuf;
import appeng.api.networking.IGridConnection;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import appeng.api.parts.IPart;
import appeng.api.parts.IPartHost;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridHost;
import appeng.api.parts.IPartCollisionHelper;
import net.minecraft.util.EnumFacing;
import appeng.api.definitions.IParts;
import net.minecraft.util.EnumHand;
import appeng.util.Platform;
import appeng.me.GridAccessException;
import appeng.api.config.SecurityPermissions;
import appeng.api.AEApi;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.util.AECableType;
import appeng.api.parts.BusSupport;
import appeng.items.parts.ItemPart;
import appeng.api.util.AEColor;
import appeng.api.networking.GridFlags;
import net.minecraft.item.ItemStack;
import java.util.EnumSet;
import appeng.api.util.AEPartLocation;
import com.google.common.collect.ImmutableSet;
import appeng.api.implementations.parts.IPartCable;
import appeng.parts.AEBasePart;

public class PartCable extends AEBasePart implements IPartCable
{
    private static final ImmutableSet<AEPartLocation> STRAIGHT_PART_LOCATIONS;
    private final int[] channelsOnSide;
    private EnumSet<AEPartLocation> connections;
    private boolean powered;
    
    public PartCable(final ItemStack is) {
        super(is);
        this.channelsOnSide = new int[] { 0, 0, 0, 0, 0, 0 };
        this.connections = EnumSet.noneOf(AEPartLocation.class);
        this.powered = false;
        this.getProxy().setFlags(GridFlags.PREFERRED);
        this.getProxy().setIdlePowerUsage(0.0);
        this.getProxy().setColor(AEColor.values()[((ItemPart)is.func_77973_b()).variantOf(is.func_77952_i())]);
    }
    
    @Override
    public BusSupport supportsBuses() {
        return BusSupport.CABLE;
    }
    
    @Override
    public AEColor getCableColor() {
        return this.getProxy().getColor();
    }
    
    @Override
    public AECableType getCableConnectionType() {
        return AECableType.GLASS;
    }
    
    @Override
    public float getCableConnectionLength(final AECableType cable) {
        if (cable == this.getCableConnectionType()) {
            return 4.0f;
        }
        if (cable.ordinal() >= this.getCableConnectionType().ordinal()) {
            return -1.0f;
        }
        return 8.0f;
    }
    
    @Override
    public boolean changeColor(final AEColor newColor, final EntityPlayer who) {
        if (this.getCableColor() != newColor) {
            ItemStack newPart = null;
            final IParts parts = AEApi.instance().definitions().parts();
            if (this.getCableConnectionType() == AECableType.GLASS) {
                newPart = parts.cableGlass().stack(newColor, 1);
            }
            else if (this.getCableConnectionType() == AECableType.COVERED) {
                newPart = parts.cableCovered().stack(newColor, 1);
            }
            else if (this.getCableConnectionType() == AECableType.SMART) {
                newPart = parts.cableSmart().stack(newColor, 1);
            }
            else if (this.getCableConnectionType() == AECableType.DENSE_COVERED) {
                newPart = parts.cableDenseCovered().stack(newColor, 1);
            }
            else if (this.getCableConnectionType() == AECableType.DENSE_SMART) {
                newPart = parts.cableDenseSmart().stack(newColor, 1);
            }
            boolean hasPermission = true;
            try {
                hasPermission = this.getProxy().getSecurity().hasPermission(who, SecurityPermissions.BUILD);
            }
            catch (final GridAccessException ex) {}
            if (newPart != null && hasPermission) {
                if (Platform.isClient()) {
                    return true;
                }
                this.getHost().removePart(AEPartLocation.INTERNAL, true);
                this.getHost().addPart(newPart, AEPartLocation.INTERNAL, who, null);
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void setValidSides(final EnumSet<EnumFacing> sides) {
        this.getProxy().setValidSides(sides);
    }
    
    @Override
    public boolean isConnected(final EnumFacing side) {
        return this.getConnections().contains(AEPartLocation.fromFacing(side));
    }
    
    public void markForUpdate() {
        this.getHost().markForUpdate();
    }
    
    @Override
    public void getBoxes(final IPartCollisionHelper bch) {
        bch.addBox(6.0, 6.0, 6.0, 10.0, 10.0, 10.0);
        if (Platform.isServer()) {
            final IGridNode n = this.getGridNode();
            if (n != null) {
                this.setConnections(n.getConnectedSides());
            }
            else {
                this.getConnections().clear();
            }
        }
        final IPartHost ph = this.getHost();
        if (ph != null) {
            for (final AEPartLocation dir : AEPartLocation.SIDE_LOCATIONS) {
                final IPart p = ph.getPart(dir);
                if (p instanceof IGridHost) {
                    final double dist = p.getCableConnectionLength(this.getCableConnectionType());
                    if (dist <= 8.0) {
                        switch (dir) {
                            case DOWN: {
                                bch.addBox(6.0, dist, 6.0, 10.0, 6.0, 10.0);
                                break;
                            }
                            case EAST: {
                                bch.addBox(10.0, 6.0, 6.0, 16.0 - dist, 10.0, 10.0);
                                break;
                            }
                            case NORTH: {
                                bch.addBox(6.0, 6.0, dist, 10.0, 10.0, 6.0);
                                break;
                            }
                            case SOUTH: {
                                bch.addBox(6.0, 6.0, 10.0, 10.0, 10.0, 16.0 - dist);
                                break;
                            }
                            case UP: {
                                bch.addBox(6.0, 10.0, 6.0, 10.0, 16.0 - dist, 10.0);
                                break;
                            }
                            case WEST: {
                                bch.addBox(dist, 6.0, 6.0, 6.0, 10.0, 10.0);
                                break;
                            }
                        }
                    }
                }
            }
        }
        for (final AEPartLocation of : this.getConnections()) {
            switch (of) {
                case DOWN: {
                    bch.addBox(6.0, 0.0, 6.0, 10.0, 6.0, 10.0);
                    continue;
                }
                case EAST: {
                    bch.addBox(10.0, 6.0, 6.0, 16.0, 10.0, 10.0);
                    continue;
                }
                case NORTH: {
                    bch.addBox(6.0, 6.0, 0.0, 10.0, 10.0, 6.0);
                    continue;
                }
                case SOUTH: {
                    bch.addBox(6.0, 6.0, 10.0, 10.0, 10.0, 16.0);
                    continue;
                }
                case UP: {
                    bch.addBox(6.0, 10.0, 6.0, 10.0, 16.0, 10.0);
                    continue;
                }
                case WEST: {
                    bch.addBox(0.0, 6.0, 6.0, 6.0, 10.0, 10.0);
                    continue;
                }
            }
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound data) {
        super.writeToNBT(data);
        if (Platform.isServer()) {
            final IGridNode node = this.getGridNode();
            if (node != null) {
                int howMany = 0;
                for (final IGridConnection gc : node.getConnections()) {
                    howMany = Math.max(gc.getUsedChannels(), howMany);
                }
                data.func_74774_a("usedChannels", (byte)howMany);
            }
        }
    }
    
    @Override
    public void writeToStream(final ByteBuf data) throws IOException {
        int flags = 0;
        final boolean[] writeSide = new boolean[EnumFacing.values().length];
        final int[] channelsPerSide = new int[EnumFacing.values().length];
        for (final EnumFacing thisSide : EnumFacing.values()) {
            final IPart part = this.getHost().getPart(thisSide);
            if (part != null) {
                writeSide[thisSide.ordinal()] = true;
                int channels = 0;
                if (part.getGridNode() != null) {
                    final IReadOnlyCollection<IGridConnection> set = part.getGridNode().getConnections();
                    for (final IGridConnection gc : set) {
                        channels = Math.max(channels, gc.getUsedChannels());
                    }
                }
                channelsPerSide[thisSide.ordinal()] = channels;
            }
        }
        final IGridNode n = this.getGridNode();
        if (n != null) {
            for (final IGridConnection gc2 : n.getConnections()) {
                final AEPartLocation side = gc2.getDirection(n);
                if (side != AEPartLocation.INTERNAL) {
                    writeSide[side.ordinal()] = true;
                    channelsPerSide[side.ordinal()] = gc2.getUsedChannels();
                    flags |= 1 << side.ordinal();
                }
            }
        }
        try {
            if (this.getProxy().getEnergy().isNetworkPowered()) {
                flags |= 1 << AEPartLocation.INTERNAL.ordinal();
            }
        }
        catch (final GridAccessException ex) {}
        data.writeByte((int)(byte)flags);
        for (int i = 0; i < writeSide.length; ++i) {
            if (writeSide[i]) {
                data.writeByte(channelsPerSide[i]);
            }
        }
    }
    
    @Override
    public boolean readFromStream(final ByteBuf data) throws IOException {
        final int cs = data.readByte();
        final EnumSet<AEPartLocation> myC = this.getConnections().clone();
        final boolean wasPowered = this.powered;
        this.powered = false;
        boolean channelsChanged = false;
        for (final AEPartLocation d : AEPartLocation.values()) {
            if (d == AEPartLocation.INTERNAL) {
                final int id = 1 << d.ordinal();
                if (id == (cs & id)) {
                    this.powered = true;
                }
            }
            else {
                final boolean conOnSide = (cs & 1 << d.ordinal()) != 0x0;
                if (conOnSide) {
                    this.getConnections().add(d);
                }
                else {
                    this.getConnections().remove(d);
                }
                int ch = 0;
                if (conOnSide || this.getHost().getPart(d) != null) {
                    ch = (data.readByte() & 0xFF);
                }
                if (ch != this.getChannelsOnSide(d.ordinal())) {
                    channelsChanged = true;
                    this.setChannelsOnSide(d.ordinal(), ch);
                }
            }
        }
        return !myC.equals(this.getConnections()) || wasPowered != this.powered || channelsChanged;
    }
    
    int getChannelsOnSide(final int i) {
        return this.channelsOnSide[i];
    }
    
    public int getChannelsOnSide(final EnumFacing side) {
        if (!this.powered) {
            return 0;
        }
        return this.channelsOnSide[side.ordinal()];
    }
    
    void setChannelsOnSide(final int i, final int channels) {
        this.channelsOnSide[i] = channels;
    }
    
    EnumSet<AEPartLocation> getConnections() {
        return this.connections;
    }
    
    void setConnections(final EnumSet<AEPartLocation> connections) {
        this.connections = connections;
    }
    
    static {
        STRAIGHT_PART_LOCATIONS = ImmutableSet.of((Object)AEPartLocation.DOWN, (Object)AEPartLocation.NORTH, (Object)AEPartLocation.EAST);
    }
}
