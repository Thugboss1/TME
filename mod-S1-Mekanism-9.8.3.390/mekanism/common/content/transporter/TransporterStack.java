// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.transporter;

import mekanism.api.transmitters.IBlockableConnection;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.tileentity.TileEntity;
import org.apache.commons.lang3.tuple.Pair;
import mekanism.common.tile.TileEntityLogisticalSorter;
import net.minecraft.nbt.NBTBase;
import mekanism.common.PacketHandler;
import mekanism.common.util.TransporterUtils;
import mekanism.api.TileNetworkList;
import mekanism.common.base.ILogisticalTransporter;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import java.util.List;
import mekanism.api.Coord4D;
import net.minecraft.util.EnumFacing;
import mekanism.api.EnumColor;
import net.minecraft.item.ItemStack;

public class TransporterStack
{
    public ItemStack itemStack;
    public int progress;
    public EnumColor color;
    public boolean initiatedPath;
    public EnumFacing idleDir;
    public Coord4D originalLocation;
    public Coord4D homeLocation;
    private Coord4D clientNext;
    private Coord4D clientPrev;
    private Path pathType;
    private List<Coord4D> pathToTarget;
    
    public TransporterStack() {
        this.itemStack = ItemStack.field_190927_a;
        this.color = null;
        this.initiatedPath = false;
        this.idleDir = null;
        this.pathToTarget = new ArrayList<Coord4D>();
    }
    
    public static TransporterStack readFromNBT(final NBTTagCompound nbtTags) {
        final TransporterStack stack = new TransporterStack();
        stack.read(nbtTags);
        return stack;
    }
    
    public static TransporterStack readFromPacket(final ByteBuf dataStream) {
        final TransporterStack stack = new TransporterStack();
        stack.read(dataStream);
        return stack;
    }
    
    public void write(final ILogisticalTransporter transporter, final TileNetworkList data) {
        if (this.color != null) {
            data.add((Object)TransporterUtils.colors.indexOf(this.color));
        }
        else {
            data.add((Object)(-1));
        }
        data.add((Object)this.progress);
        this.originalLocation.write(data);
        data.add((Object)this.pathType.ordinal());
        if (this.pathToTarget.indexOf(transporter.coord()) > 0) {
            data.add((Object)true);
            this.getNext(transporter).write(data);
        }
        else {
            data.add((Object)false);
        }
        this.getPrev(transporter).write(data);
        data.add((Object)this.itemStack);
    }
    
    public void read(final ByteBuf dataStream) {
        final int c = dataStream.readInt();
        if (c != -1) {
            this.color = TransporterUtils.colors.get(c);
        }
        else {
            this.color = null;
        }
        this.progress = dataStream.readInt();
        this.originalLocation = Coord4D.read(dataStream);
        this.pathType = Path.values()[dataStream.readInt()];
        if (dataStream.readBoolean()) {
            this.clientNext = Coord4D.read(dataStream);
        }
        this.clientPrev = Coord4D.read(dataStream);
        this.itemStack = PacketHandler.readStack(dataStream);
    }
    
    public void write(final NBTTagCompound nbtTags) {
        if (this.color != null) {
            nbtTags.func_74768_a("color", TransporterUtils.colors.indexOf(this.color));
        }
        nbtTags.func_74768_a("progress", this.progress);
        nbtTags.func_74782_a("originalLocation", (NBTBase)this.originalLocation.write(new NBTTagCompound()));
        if (this.idleDir != null) {
            nbtTags.func_74768_a("idleDir", this.idleDir.ordinal());
        }
        if (this.homeLocation != null) {
            nbtTags.func_74782_a("homeLocation", (NBTBase)this.homeLocation.write(new NBTTagCompound()));
        }
        nbtTags.func_74768_a("pathType", this.pathType.ordinal());
        this.itemStack.func_77955_b(nbtTags);
    }
    
    public void read(final NBTTagCompound nbtTags) {
        if (nbtTags.func_74764_b("color")) {
            this.color = TransporterUtils.colors.get(nbtTags.func_74762_e("color"));
        }
        this.progress = nbtTags.func_74762_e("progress");
        this.originalLocation = Coord4D.read(nbtTags.func_74775_l("originalLocation"));
        if (nbtTags.func_74764_b("idleDir")) {
            this.idleDir = EnumFacing.field_82609_l[nbtTags.func_74762_e("idleDir")];
        }
        if (nbtTags.func_74764_b("homeLocation")) {
            this.homeLocation = Coord4D.read(nbtTags.func_74775_l("homeLocation"));
        }
        this.pathType = Path.values()[nbtTags.func_74762_e("pathType")];
        this.itemStack = new ItemStack(nbtTags);
    }
    
    public void setPath(final List<Coord4D> path, final Path type) {
        if (this.pathType != Path.NONE) {
            TransporterManager.remove(this);
        }
        this.pathToTarget = path;
        this.pathType = type;
        if (this.pathType != Path.NONE) {
            TransporterManager.add(this);
        }
    }
    
    public boolean hasPath() {
        return this.pathToTarget != null && this.pathToTarget.size() >= 2;
    }
    
    public List<Coord4D> getPath() {
        return this.pathToTarget;
    }
    
    public Path getPathType() {
        return this.pathType;
    }
    
    public TransitRequest.TransitResponse recalculatePath(final TransitRequest request, final ILogisticalTransporter transporter, final int min) {
        final TransporterPathfinder.Destination newPath = TransporterPathfinder.getNewBasePath(transporter, this, request, min);
        if (newPath == null) {
            return TransitRequest.TransitResponse.EMPTY;
        }
        this.idleDir = null;
        this.setPath(newPath.getPath(), Path.DEST);
        this.initiatedPath = true;
        return newPath.getResponse();
    }
    
    public TransitRequest.TransitResponse recalculateRRPath(final TransitRequest request, final TileEntityLogisticalSorter outputter, final ILogisticalTransporter transporter, final int min) {
        final TransporterPathfinder.Destination newPath = TransporterPathfinder.getNewRRPath(transporter, this, request, outputter, min);
        if (newPath == null) {
            return TransitRequest.TransitResponse.EMPTY;
        }
        this.idleDir = null;
        this.setPath(newPath.getPath(), Path.DEST);
        this.initiatedPath = true;
        return newPath.getResponse();
    }
    
    public boolean calculateIdle(final ILogisticalTransporter transporter) {
        final Pair<List<Coord4D>, Path> newPath = TransporterPathfinder.getIdlePath(transporter, this);
        if (newPath == null) {
            return false;
        }
        if (newPath.getRight() == Path.HOME) {
            this.idleDir = null;
        }
        this.setPath((List<Coord4D>)newPath.getLeft(), (Path)newPath.getRight());
        this.originalLocation = transporter.coord();
        return this.initiatedPath = true;
    }
    
    public boolean isFinal(final ILogisticalTransporter transporter) {
        return this.pathToTarget.indexOf(transporter.coord()) == ((this.pathType != Path.NONE) ? 1 : 0);
    }
    
    public Coord4D getNext(final ILogisticalTransporter transporter) {
        if (transporter.world().field_72995_K) {
            return this.clientNext;
        }
        final int index = this.pathToTarget.indexOf(transporter.coord()) - 1;
        if (index < 0) {
            return null;
        }
        return this.pathToTarget.get(index);
    }
    
    public Coord4D getPrev(final ILogisticalTransporter transporter) {
        if (transporter.world().field_72995_K) {
            return this.clientPrev;
        }
        final int index = this.pathToTarget.indexOf(transporter.coord()) + 1;
        if (index < this.pathToTarget.size()) {
            return this.pathToTarget.get(index);
        }
        return this.originalLocation;
    }
    
    public EnumFacing getSide(final ILogisticalTransporter transporter) {
        EnumFacing side = null;
        if (this.progress < 50) {
            final Coord4D prev = this.getPrev(transporter);
            if (prev != null) {
                side = transporter.coord().sideDifference(prev);
            }
        }
        else {
            final Coord4D next = this.getNext(transporter);
            if (next != null) {
                side = next.sideDifference(transporter.coord());
            }
        }
        return (side == null) ? EnumFacing.DOWN : side;
    }
    
    public boolean canInsertToTransporter(final TileEntity tileEntity, final EnumFacing from) {
        final EnumFacing opposite = from.func_176734_d();
        final ILogisticalTransporter transporter = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, Capabilities.LOGISTICAL_TRANSPORTER_CAPABILITY, opposite);
        return transporter != null && CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, Capabilities.BLOCKABLE_CONNECTION_CAPABILITY, opposite).canConnectMutual(opposite) && (transporter.getColor() == this.color || transporter.getColor() == null);
    }
    
    public boolean canInsertToTransporter(final ILogisticalTransporter transporter, final EnumFacing side) {
        return transporter.canConnectMutual(side) && (transporter.getColor() == this.color || transporter.getColor() == null);
    }
    
    public Coord4D getDest() {
        return this.pathToTarget.get(0);
    }
    
    public enum Path
    {
        DEST, 
        HOME, 
        NONE;
    }
}
