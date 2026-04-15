// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.entity;

import cofh.thermaldynamics.multiblock.MultiBlockGridWithRoutes;
import net.minecraft.nbt.NBTBase;
import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import cofh.thermaldynamics.multiblock.RouteCache;
import cofh.thermaldynamics.duct.tiles.DuctUnit;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import cofh.thermaldynamics.gui.client.GuiTransportConfig;
import cofh.thermaldynamics.gui.container.ContainerTransportConfig;
import cofh.thermaldynamics.gui.client.GuiTransport;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermaldynamics.multiblock.IGridTileRoute;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import java.util.LinkedList;
import cofh.thermaldynamics.multiblock.Route;
import cofh.core.network.PacketTileInfo;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Container;
import java.util.ArrayList;
import cofh.thermaldynamics.gui.client.DirectoryEntry;
import cofh.thermaldynamics.gui.container.ContainerTransport;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermaldynamics.ThermalDynamics;
import cofh.core.network.PacketHandler;
import cofh.core.util.helpers.ServerHelper;
import cofh.thermaldynamics.block.BlockDuct;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import cofh.thermaldynamics.duct.ConnectionType;
import cofh.thermaldynamics.duct.tiles.IDuctHolder;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import cofh.api.block.IConfigGui;

public class DuctUnitTransport extends DuctUnitTransportBase implements IConfigGui
{
    private static final OutputData BLANK_NAME;
    public OutputData data;
    public static final int NETWORK_REQUEST = 0;
    public static final int NETWORK_SETOUTPUTDATA = 1;
    public static final int NETWORK_LIST = 2;
    public static final int NETWORK_CONFIG = 3;
    
    public DuctUnitTransport(final TileGrid parent, final Duct duct) {
        super(parent, duct);
        this.data = DuctUnitTransport.BLANK_NAME;
    }
    
    protected void handleTileSideUpdate(@Nullable final TileEntity tile, @Nullable final IDuctHolder holder, final byte side, @Nonnull final ConnectionType type, final byte oppositeSide) {
        super.handleTileSideUpdate(tile, holder, side, type, oppositeSide);
        if (type == ConnectionType.FORCED) {
            ((DuctUnitTransportBase[])this.ductCache)[side] = null;
            this.nodeMask |= (byte)(1 << side);
        }
    }
    
    public boolean onWrench(final EntityPlayer player, final int side, final RayTraceResult rayTrace) {
        if (((DuctUnitTransportBase[])this.ductCache)[side] == null) {
            if (this.parent.getConnectionType(side) == ConnectionType.FORCED) {
                this.parent.setConnectionType(side, ConnectionType.NORMAL);
            }
            else {
                this.parent.setConnectionType(side, ConnectionType.FORCED);
                for (int j = 0; j < 6; ++j) {
                    if (side != j && this.parent.getConnectionType(j) == ConnectionType.FORCED) {
                        this.parent.setConnectionType(j, ConnectionType.NORMAL);
                    }
                }
            }
            this.onNeighborBlockChange();
            return true;
        }
        return false;
    }
    
    @Nonnull
    public BlockDuct.ConnectionType getRenderConnectionType(final int side) {
        if (this.parent.getConnectionType(side) == ConnectionType.FORCED) {
            return BlockDuct.ConnectionType.TILE_CONNECTION;
        }
        return super.getRenderConnectionType(side);
    }
    
    public boolean openGui(final EntityPlayer player) {
        if (this.grid == null) {
            return false;
        }
        if (ServerHelper.isClientWorld(this.world())) {
            return true;
        }
        this.onNeighborBlockChange();
        for (int i = 0; i < 6; ++i) {
            if (this.parent.getConnectionType(i) == ConnectionType.FORCED && ((DuctUnitTransportBase[])this.ductCache)[i] == null) {
                PacketHandler.sendTo(this.parent.getTilePacket(), player);
                player.openGui((Object)ThermalDynamics.instance, 0, this.world(), this.pos().func_177958_n(), this.pos().func_177956_o(), this.pos().func_177952_p());
                return true;
            }
        }
        return false;
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        super.writeToNBT(nbt);
        if (this.data != DuctUnitTransport.BLANK_NAME) {
            this.data.write(nbt, this);
        }
        return nbt;
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        this.data = OutputData.read(nbt);
    }
    
    public void writeToTilePacket(final PacketBase packet) {
        if (this.data != DuctUnitTransport.BLANK_NAME) {
            packet.addBool(true);
            this.data.addToPacket(packet);
        }
        else {
            packet.addBool(false);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        if (payload.getBool()) {
            if (this.data == DuctUnitTransport.BLANK_NAME) {
                this.data = new OutputData();
            }
            this.data.readPacket(payload);
        }
        else {
            this.data = DuctUnitTransport.BLANK_NAME;
        }
    }
    
    public void handleInfoPacket(final PacketBase payload, final boolean isServer, final EntityPlayer thePlayer) {
        final byte type = payload.getByte();
        if (type == 0 && isServer) {
            this.sendPlayerToDest(thePlayer, payload.getInt(), payload.getInt(), payload.getInt());
        }
        else if (type == 1 && isServer) {
            if (this.data == DuctUnitTransport.BLANK_NAME) {
                this.data = new OutputData();
            }
            this.data.loadConfigData(payload);
            if (this.grid != null) {
                ((GridTransport)this.grid).onMajorGridChange();
            }
        }
        else if (type == 2 && !isServer) {
            final Container openContainer = thePlayer.field_71070_bA;
            if (!(openContainer instanceof ContainerTransport)) {
                return;
            }
            final ContainerTransport transport = (ContainerTransport)openContainer;
            transport.setEntry(new DirectoryEntry(payload));
            final ArrayList<DirectoryEntry> entries = new ArrayList<DirectoryEntry>();
            for (int size = payload.getShort(), i = 0; i < size; ++i) {
                entries.add(new DirectoryEntry(payload));
            }
            transport.setDirectory(entries);
        }
        else if (type == 3 && isServer) {
            PacketHandler.sendTo(this.parent.getTilePacket(), thePlayer);
            thePlayer.openGui((Object)ThermalDynamics.instance, 1, this.world(), this.pos().func_177958_n(), this.pos().func_177956_o(), this.pos().func_177952_p());
        }
    }
    
    public void setName(final String name) {
        if (!name.equals(this.data.name)) {
            if (this.data == DuctUnitTransport.BLANK_NAME) {
                this.data = new OutputData();
            }
            this.data.name = name;
            this.sendOutputDataConfigPacket();
        }
    }
    
    public void setIcon(final ItemStack stack) {
        if (this.data == DuctUnitTransport.BLANK_NAME) {
            this.data = new OutputData();
        }
        this.data.item = stack;
        this.sendOutputDataConfigPacket();
    }
    
    public void sendOutputDataConfigPacket() {
        if (this.world().field_72995_K) {
            final PacketTileInfo myPayload = this.newPacketTileInfo();
            myPayload.addByte(1);
            this.data.saveConfigData(myPayload);
            PacketHandler.sendToServer((PacketBase)myPayload);
        }
    }
    
    public void sendRequest(final int x, final int y, final int z) {
        final PacketTileInfo myPayload = this.newPacketTileInfo();
        myPayload.addByte(0);
        myPayload.addInt(x);
        myPayload.addInt(y);
        myPayload.addInt(z);
        PacketHandler.sendToServer((PacketBase)myPayload);
    }
    
    public PacketBase getDirectoryPacket() {
        final PacketTileInfo myPayload = this.newPacketTileInfo();
        myPayload.addByte(2);
        final LinkedList<Route<DuctUnitTransportBase, GridTransport>> outputRoutes = this.getCache().outputRoutes;
        final ArrayList<DuctUnitTransport> ducts = new ArrayList<DuctUnitTransport>(outputRoutes.size());
        for (final Route<DuctUnitTransportBase, GridTransport> outputRoute : outputRoutes) {
            if (outputRoute.endPoint.isOutput() && outputRoute.endPoint != this && outputRoute.endPoint instanceof DuctUnitTransport) {
                ducts.add((DuctUnitTransport)outputRoute.endPoint);
            }
        }
        DirectoryEntry.addDirectoryEntry(myPayload, this);
        myPayload.addShort(ducts.size());
        for (final DuctUnitTransport endPoint : ducts) {
            DirectoryEntry.addDirectoryEntry(myPayload, endPoint);
        }
        return (PacketBase)myPayload;
    }
    
    public boolean sendPlayerToDest(final EntityPlayer player, final int x, final int y, final int z) {
        for (final Route outputRoute : this.getCache().outputRoutes) {
            final IGridTileRoute endPoint = outputRoute.endPoint;
            if (endPoint.x() == x && endPoint.y() == y && endPoint.z() == z) {
                final Route route = outputRoute.copy();
                route.pathDirections.add(endPoint.getStuffedSide());
                final EntityTransport entityTransport = new EntityTransport(this, route, (byte)(this.getStuffedSide() ^ 0x1), (byte)50);
                entityTransport.start((Entity)player);
                if (player.field_71070_bA instanceof ContainerTransport) {
                    player.func_71053_j();
                }
                return true;
            }
        }
        return false;
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerTransport(this);
    }
    
    @SideOnly(Side.CLIENT)
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiTransport(this);
    }
    
    public Object getConfigGuiServer(final InventoryPlayer inventory) {
        return new ContainerTransportConfig(inventory, this);
    }
    
    public Object getConfigGuiClient(final InventoryPlayer inventory) {
        return new GuiTransportConfig(inventory, this);
    }
    
    public boolean openConfigGui(final World world, final BlockPos pos, final EnumFacing side, final EntityPlayer player) {
        if (ServerHelper.isClientWorld(world)) {
            return true;
        }
        PacketHandler.sendTo(this.parent.getTilePacket(), player);
        player.openGui((Object)ThermalDynamics.instance, 1, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        return true;
    }
    
    @Override
    public boolean isRoutable() {
        return true;
    }
    
    @Override
    public boolean isCrossover() {
        return false;
    }
    
    public GridTransport createGrid() {
        return new GridTransport(this.world());
    }
    
    public boolean canConnectToOtherDuct(final DuctUnit<DuctUnitTransportBase, GridTransport, TransportDestination> adjDuct, final byte side, final byte oppositeSide) {
        return this.parent.getConnectionType(side) != ConnectionType.FORCED && adjDuct.cast().isRoutable();
    }
    
    @Nullable
    public TransportDestination cacheTile(@Nonnull final TileEntity tile, final byte side) {
        return null;
    }
    
    public RouteCache<DuctUnitTransportBase, GridTransport> getCache() {
        return this.getCache(true);
    }
    
    public RouteCache<DuctUnitTransportBase, GridTransport> getCache(final boolean urgent) {
        assert this.grid != null;
        return (RouteCache<DuctUnitTransportBase, GridTransport>)(urgent ? ((MultiBlockGridWithRoutes<DuctUnitTransport, GridTransport>)this.grid).getRoutesFromOutput(this) : ((MultiBlockGridWithRoutes<DuctUnitTransport, G>)this.grid).getRoutesFromOutputNonUrgent(this));
    }
    
    @Override
    public Route getRoute(final Entity entity, final int side, final byte speed) {
        if (entity == null || entity.field_70128_L) {
            return null;
        }
        for (final Route outputRoute : this.getCache().outputRoutes) {
            if (outputRoute.endPoint != this) {
                if (!outputRoute.endPoint.isOutput()) {
                    continue;
                }
                final Route route = outputRoute.copy();
                final byte outSide = outputRoute.endPoint.getStuffedSide();
                route.pathDirections.add(outSide);
                return route;
            }
        }
        return null;
    }
    
    public EntityTransport findRoute(final Entity entity, final int side, final byte speed) {
        final Route route = this.getRoute(entity, side, speed);
        return (route != null) ? new EntityTransport(this, route, (byte)side, speed) : null;
    }
    
    @Override
    public int getWeight() {
        return 1;
    }
    
    @Override
    public boolean canStuffItem() {
        return false;
    }
    
    @Override
    public boolean isOutput() {
        return this.nodeMask != 0;
    }
    
    @Override
    public int getMaxRange() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public byte getStuffedSide() {
        for (byte i = 0; i < 6; ++i) {
            if (this.parent.getConnectionType(i) == ConnectionType.FORCED) {
                return i;
            }
        }
        return 0;
    }
    
    @Override
    public boolean acceptingStuff() {
        return false;
    }
    
    @Override
    public void advanceToNextTile(final EntityTransport t) {
        t.advanceTile(this);
    }
    
    static {
        BLANK_NAME = new OutputData();
    }
    
    public static class OutputData
    {
        public String name;
        public ItemStack item;
        
        public OutputData() {
            this.name = "";
            this.item = ItemStack.field_190927_a;
        }
        
        public void write(final NBTTagCompound nbt, final DuctUnitTransport transportDuct) {
            if (!"".equals(this.name)) {
                nbt.func_74778_a("DestinationName", this.name);
            }
            if (!this.item.func_190926_b()) {
                nbt.func_74782_a("DestinationIcon", (NBTBase)this.item.func_77955_b(new NBTTagCompound()));
            }
        }
        
        public static OutputData read(final NBTTagCompound nbt) {
            if (!nbt.func_74764_b("DestinationName") && !nbt.func_74764_b("DestinationIcon")) {
                return DuctUnitTransport.BLANK_NAME;
            }
            final OutputData outputData = new OutputData();
            outputData.name = nbt.func_74779_i("DestinationName");
            outputData.item = new ItemStack(nbt.func_74775_l("DestinationIcon"));
            return outputData;
        }
        
        public void addToPacket(final PacketBase packet) {
            packet.addString(this.name);
            packet.addItemStack(this.item);
        }
        
        public void readPacket(final PacketBase payload) {
            this.name = payload.getString();
            this.item = payload.getItemStack();
        }
        
        public void loadConfigData(final PacketBase payload) {
            final String prevName = this.name;
            final ItemStack prevItem = this.item.func_77946_l();
            try {
                this.name = payload.getString();
                this.item = payload.getItemStack();
            }
            catch (final RuntimeException error) {
                this.name = prevName;
                this.item = prevItem;
            }
        }
        
        public void saveConfigData(final PacketTileInfo payload) {
            payload.addString(this.name);
            payload.addItemStack(this.item);
        }
    }
}
