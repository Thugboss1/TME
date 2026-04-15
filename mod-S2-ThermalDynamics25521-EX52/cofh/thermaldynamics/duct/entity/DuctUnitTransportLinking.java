// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.entity;

import cofh.thermaldynamics.multiblock.MultiBlockGridWithRoutes;
import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import cofh.thermaldynamics.multiblock.IGridTileRoute;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import cofh.thermaldynamics.block.BlockDuct;
import cofh.thermaldynamics.multiblock.RouteCache;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3i;
import cofh.thermaldynamics.multiblock.IGridTile;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.EnumFacing;
import cofh.core.util.helpers.BlockHelper;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.entity.player.EntityPlayer;
import cofh.thermaldynamics.duct.tiles.DuctUnit;
import cofh.thermaldynamics.multiblock.Route;
import net.minecraft.entity.Entity;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import javax.annotation.Nonnull;
import cofh.thermaldynamics.duct.ConnectionType;
import cofh.thermaldynamics.duct.tiles.IDuctHolder;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.tiles.TileGrid;

public class DuctUnitTransportLinking extends DuctUnitTransportBase
{
    static final SidedBlockPos clientValue;
    public static byte CHARGE_TIME;
    final SidedBlockPos[] rangePos;
    
    public DuctUnitTransportLinking(final TileGrid parent, final Duct duct) {
        super(parent, duct);
        this.rangePos = new SidedBlockPos[6];
    }
    
    public void handleTileSideUpdate(@Nullable final TileEntity tile, @Nullable final IDuctHolder holder, final byte side, @Nonnull final ConnectionType type, final byte oppositeSide) {
        final SidedBlockPos sidedBlockPos = this.rangePos[side];
        if (sidedBlockPos != null) {
            if (tile != null) {
                if (this.world().func_175667_e(sidedBlockPos.pos)) {
                    final TileEntity distantTile = this.world().func_175625_s(sidedBlockPos.pos);
                    final DuctUnitTransportBase transportBase = IDuctHolder.getTokenFromTile(distantTile, DuctToken.TRANSPORT);
                    if (transportBase != null && transportBase.isCrossover()) {
                        super.handleTileSideUpdate(distantTile, (IDuctHolder)distantTile, side, type, (byte)sidedBlockPos.side.ordinal());
                        return;
                    }
                    this.rangePos[side] = null;
                }
            }
            else {
                this.rangePos[side] = null;
            }
        }
        super.handleTileSideUpdate(tile, holder, side, type, oppositeSide);
    }
    
    @Override
    public boolean isOutput() {
        return false;
    }
    
    @Override
    public boolean isRoutable() {
        return true;
    }
    
    @Override
    public boolean isCrossover() {
        return true;
    }
    
    @Override
    public Route getRoute(final Entity entityTransport, final int direction, final byte step) {
        return null;
    }
    
    @Override
    public boolean canConnectToOtherDuct(final DuctUnit<DuctUnitTransportBase, GridTransport, TransportDestination> adjDuct, final byte side, final byte oppositeSide) {
        return true;
    }
    
    @Override
    public boolean openGui(final EntityPlayer player) {
        if (ServerHelper.isClientWorld(this.world())) {
            return true;
        }
        for (byte i = 0; i < 6; ++i) {
            this.rangePos[i] = null;
            final TileEntity adjTileEntitySafe = BlockHelper.getAdjacentTileEntity((TileEntity)this.parent, (int)i);
            final DuctUnitTransportBase duct = IDuctHolder.getTokenFromTile(adjTileEntitySafe, DuctToken.TRANSPORT);
            if (duct != null) {
                if (duct.isLongRange()) {
                    player.func_145747_a((ITextComponent)new TextComponentString("Searching on side - " + EnumFacing.field_82609_l[i].toString()));
                    DuctUnitTransportLongRange travel = (DuctUnitTransportLongRange)duct;
                    DuctUnitTransportLinking finalDest = null;
                    int dist = 0;
                    byte d = travel.nextDirection(i);
                    BlockPos pos = travel.pos();
                    while (d != -1) {
                        pos = pos.func_177972_a(EnumFacing.field_82609_l[d]);
                        for (int j = 2; j < 6; ++j) {
                            this.world().func_175726_f(pos.func_177972_a(EnumFacing.field_82609_l[j]));
                        }
                        final DuctUnitTransportBase side = IDuctHolder.getTokenFromTile(this.world().func_175625_s(pos), DuctToken.TRANSPORT);
                        if (side == null) {
                            break;
                        }
                        if (side.isCrossover()) {
                            finalDest = (DuctUnitTransportLinking)side;
                            break;
                        }
                        if (!side.isLongRange()) {
                            break;
                        }
                        travel = (DuctUnitTransportLongRange)side;
                        travel.onNeighborBlockChange();
                        d = travel.nextDirection(d);
                        ++dist;
                    }
                    if (finalDest != null) {
                        player.func_145747_a((ITextComponent)new TextComponentString("Linked to -  (" + finalDest.x() + ", " + finalDest.y() + ", " + finalDest.z() + ")"));
                        finalDest.rangePos[d ^ 0x1] = new SidedBlockPos(this.pos(), EnumFacing.field_82609_l[i].func_176734_d());
                        this.rangePos[i] = new SidedBlockPos(finalDest.pos(), EnumFacing.field_82609_l[d]);
                        if (this.grid != null) {
                            ((GridTransport)this.grid).destroyAndRecreate();
                        }
                        if (finalDest.grid != null && finalDest.grid != this.grid) {
                            ((GridTransport)finalDest.grid).destroyAndRecreate();
                        }
                        finalDest.parent.callBlockUpdate();
                    }
                    else {
                        player.func_145747_a((ITextComponent)new TextComponentString("Failed after " + dist + " blocks - (" + pos.func_177958_n() + ", " + pos.func_177956_o() + ", " + pos.func_177952_p() + ")"));
                    }
                }
            }
        }
        this.parent.callBlockUpdate();
        return true;
    }
    
    @Override
    public IGridTile getPhysicalConnectedSide(final byte direction) {
        if (this.rangePos[direction] != null) {
            final TileEntity adjacentTileEntity = BlockHelper.getAdjacentTileEntity((TileEntity)this.parent, (int)direction);
            final DuctUnitTransportBase ductUnitTransportBase = IDuctHolder.getTokenFromTile(adjacentTileEntity, DuctToken.TRANSPORT);
            if (ductUnitTransportBase instanceof DuctUnitTransportLongRange) {
                return ductUnitTransportBase;
            }
            return null;
        }
        else {
            final IGridTile physicalConnectedSide = super.getPhysicalConnectedSide(direction);
            if (physicalConnectedSide instanceof DuctUnitTransportLongRange) {
                return null;
            }
            return physicalConnectedSide;
        }
    }
    
    @Override
    public void advanceToNextTile(final EntityTransport t) {
        if (this.rangePos[t.direction] == null) {
            t.advanceTile(this);
        }
        else if (((DuctUnitTransportBase[])this.ductCache)[t.direction] != null) {
            final DuctUnitTransportBase newHome = (DuctUnitTransportBase)this.getPhysicalConnectedSide(t.direction);
            if (!(newHome instanceof DuctUnitTransportLongRange)) {
                t.bouncePassenger(this);
                return;
            }
            if (((DuctUnitTransportBase[])((DuctUnitTransportLongRange)newHome).ductCache)[t.direction ^ 0x1] != null) {
                t.pos = new BlockPos((Vec3i)newHome.pos());
                t.oldDirection = t.direction;
                t.direction = ((DuctUnitTransportLongRange)newHome).nextDirection(t.direction);
                if (t.direction == -1) {
                    t.dropPassenger();
                }
            }
            else {
                t.reRoute = true;
            }
        }
        else if (((TransportDestination[])this.tileCache)[t.direction] != null) {
            t.dropPassenger();
        }
        else {
            t.bouncePassenger(this);
        }
    }
    
    @Override
    public void advanceEntity(final EntityTransport t) {
        if (t.progress < 50 && t.progress + t.step >= 50 && ((DuctUnitTransportBase[])this.ductCache)[t.direction] != null && this.rangePos[t.direction] != null) {
            t.progress = 50;
            t.pause = DuctUnitTransportLinking.CHARGE_TIME;
        }
        super.advanceEntity(t);
    }
    
    @Override
    public boolean advanceEntityClient(final EntityTransport t) {
        if (t.progress < 50 && t.progress + t.step >= 50 && ((DuctUnitTransportBase[])this.ductCache)[t.direction] != null && this.rangePos[t.direction] != null) {
            t.progress = 50;
            t.pause = DuctUnitTransportLinking.CHARGE_TIME;
            return true;
        }
        return super.advanceEntityClient(t);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        for (byte i = 0; i < 6; ++i) {
            if (nbt.func_150297_b("crossover" + i, 10)) {
                final NBTTagCompound tag = nbt.func_74775_l("crossover" + i);
                this.rangePos[i] = new SidedBlockPos(tag);
            }
        }
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        super.writeToNBT(nbt);
        for (int i = 0; i < 6; ++i) {
            if (this.rangePos[i] != null) {
                final NBTTagCompound tag = new NBTTagCompound();
                this.rangePos[i].writeToNBT(tag);
                nbt.func_74782_a("crossover" + i, (NBTBase)tag);
            }
        }
        return nbt;
    }
    
    @Override
    public void writeToTilePacket(final PacketBase packet) {
        int rangeMask = 0;
        for (byte i = 0; i < 6; ++i) {
            if (this.rangePos[i] != null) {
                rangeMask |= 1 << i;
            }
        }
        packet.addInt(rangeMask);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleTilePacket(final PacketBase payload) {
        final int rangeMask = payload.getInt();
        for (int i = 0; i < this.rangePos.length; ++i) {
            if ((rangeMask & 1 << i) != 0x0) {
                this.rangePos[i] = DuctUnitTransportLinking.clientValue;
            }
        }
    }
    
    @Override
    public int getWeight() {
        return super.getWeight() * 100;
    }
    
    @Override
    public GridTransport createGrid() {
        return new GridTransport(this.world());
    }
    
    @Nullable
    @Override
    public TransportDestination cacheTile(@Nonnull final TileEntity tile, final byte side) {
        return null;
    }
    
    @Override
    public DuctUnitTransportBase getCachedTile(final byte side) {
        if (((DuctUnitTransportBase[])this.ductCache)[side] != null && ((DuctUnitTransportBase[])this.ductCache)[side].isLongRange()) {
            return null;
        }
        return super.getCachedTile(side);
    }
    
    public RouteCache<DuctUnitTransportBase, GridTransport> getCache() {
        return this.getCache(true);
    }
    
    public RouteCache<DuctUnitTransportBase, GridTransport> getCache(final boolean urgent) {
        assert this.grid != null;
        return (RouteCache<DuctUnitTransportBase, GridTransport>)(urgent ? ((MultiBlockGridWithRoutes<DuctUnitTransportLinking, GridTransport>)this.grid).getRoutesFromOutput(this) : ((MultiBlockGridWithRoutes<DuctUnitTransportLinking, G>)this.grid).getRoutesFromOutputNonUrgent(this));
    }
    
    public EntityTransport findRoute(final Entity entity, final int side, final byte speed) {
        final Route route = this.getRoute(entity, side, speed);
        return (route != null) ? new EntityTransport(this, route, (byte)side, speed) : null;
    }
    
    @Override
    public boolean canStuffItem() {
        return false;
    }
    
    @Override
    public int getMaxRange() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public byte getStuffedSide() {
        for (byte i = 0; i < 6; ++i) {
            if (this.isOutput(i)) {
                return i;
            }
        }
        return 0;
    }
    
    @Nonnull
    @Override
    protected BlockDuct.ConnectionType getConnectionTypeDuct(final DuctUnitTransportBase duct, final int side) {
        if (this.rangePos[side] == null && duct.isLongRange()) {
            return BlockDuct.ConnectionType.TILE_CONNECTION;
        }
        return super.getConnectionTypeDuct(duct, side);
    }
    
    @Nonnull
    @Override
    public Collection<BlockPos> getAdditionalImportantPositions() {
        final ImmutableList.Builder<BlockPos> builder = (ImmutableList.Builder<BlockPos>)ImmutableList.builder();
        for (final SidedBlockPos sidedBlockPos : this.rangePos) {
            builder.add((Object)sidedBlockPos.pos);
        }
        return (Collection<BlockPos>)builder.build();
    }
    
    static {
        clientValue = SidedBlockPos.ORIGIN;
        DuctUnitTransportLinking.CHARGE_TIME = 20;
    }
    
    public static class SidedBlockPos
    {
        public static SidedBlockPos ORIGIN;
        @Nonnull
        final BlockPos pos;
        @Nonnull
        final EnumFacing side;
        
        public SidedBlockPos(@Nonnull final BlockPos pos, @Nonnull final EnumFacing side) {
            this.pos = pos;
            this.side = side;
        }
        
        public SidedBlockPos(final NBTTagCompound tag) {
            this(new BlockPos(tag.func_74762_e("x"), tag.func_74762_e("y"), tag.func_74762_e("z")), EnumFacing.field_82609_l[tag.func_74762_e("s")]);
        }
        
        public void writeToNBT(final NBTTagCompound tag) {
            tag.func_74768_a("x", this.pos.func_177958_n());
            tag.func_74768_a("y", this.pos.func_177956_o());
            tag.func_74768_a("z", this.pos.func_177952_p());
            tag.func_74768_a("s", this.side.ordinal());
        }
        
        static {
            SidedBlockPos.ORIGIN = new SidedBlockPos(BlockPos.field_177992_a, EnumFacing.DOWN);
        }
    }
}
