// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.helpers;

import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkPowerIdleChange;
import java.util.Collection;
import java.util.Collections;
import appeng.api.networking.IGridHost;
import appeng.parts.networking.PartCable;
import appeng.api.networking.GridNotification;
import appeng.api.util.DimensionalCoord;
import appeng.api.networking.crafting.ICraftingGrid;
import appeng.api.networking.security.ISecurityGrid;
import appeng.me.cache.P2PCache;
import appeng.api.networking.storage.IStorageGrid;
import appeng.api.networking.ticking.ITickManager;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridCache;
import appeng.me.GridAccessException;
import appeng.api.networking.pathing.IPathingGrid;
import com.mojang.authlib.GameProfile;
import appeng.core.worlddata.WorldData;
import appeng.api.AEApi;
import appeng.util.Platform;
import appeng.api.util.IOrientable;
import appeng.hooks.TickHandler;
import appeng.tile.AEBaseTile;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.networking.GridFlags;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;
import appeng.api.networking.IGridNode;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.util.AEColor;
import appeng.api.networking.IGridBlock;

public class AENetworkProxy implements IGridBlock
{
    private final IGridProxyable gp;
    private final boolean worldNode;
    private final String nbtName;
    private AEColor myColor;
    private NBTTagCompound data;
    private ItemStack myRepInstance;
    private boolean isReady;
    private IGridNode node;
    private EnumSet<EnumFacing> validSides;
    private EnumSet<GridFlags> flags;
    private double idleDraw;
    private EntityPlayer owner;
    
    public AENetworkProxy(final IGridProxyable te, final String nbtName, final ItemStack visual, final boolean inWorld) {
        this.myColor = AEColor.TRANSPARENT;
        this.data = null;
        this.myRepInstance = ItemStack.field_190927_a;
        this.isReady = false;
        this.node = null;
        this.flags = EnumSet.noneOf(GridFlags.class);
        this.idleDraw = 1.0;
        this.gp = te;
        this.nbtName = nbtName;
        this.worldNode = inWorld;
        this.myRepInstance = visual;
        this.validSides = EnumSet.allOf(EnumFacing.class);
    }
    
    public void setVisualRepresentation(final ItemStack is) {
        this.myRepInstance = is;
    }
    
    public void writeToNBT(final NBTTagCompound tag) {
        if (this.node != null) {
            this.node.saveToNBT(this.nbtName, tag);
        }
    }
    
    public void setValidSides(final EnumSet<EnumFacing> validSides) {
        this.validSides = validSides;
        if (this.node != null) {
            this.node.updateState();
        }
    }
    
    public void validate() {
        if (this.gp instanceof AEBaseTile) {
            TickHandler.INSTANCE.addInit((AEBaseTile)this.gp);
        }
    }
    
    public void onChunkUnload() {
        this.isReady = false;
        this.invalidate();
    }
    
    public void invalidate() {
        this.isReady = false;
        if (this.node != null) {
            this.node.destroy();
            this.node = null;
        }
    }
    
    public void onReady() {
        this.isReady = true;
        if (this.gp instanceof IOrientable) {
            final IOrientable ori = (IOrientable)this.gp;
            if (ori.canBeRotated()) {
                ori.setOrientation(ori.getForward(), ori.getUp());
            }
        }
        this.getNode();
    }
    
    public IGridNode getNode() {
        if (this.node == null && Platform.isServer() && this.isReady) {
            this.node = AEApi.instance().grid().createGridNode(this);
            this.readFromNBT(this.data);
            this.node.updateState();
        }
        return this.node;
    }
    
    public void readFromNBT(final NBTTagCompound tag) {
        this.data = tag;
        if (this.node != null && this.data != null) {
            this.node.loadFromNBT(this.nbtName, this.data);
            this.data = null;
        }
        else if (this.node != null && this.owner != null) {
            final GameProfile profile = this.owner.func_146103_bH();
            final int playerID = WorldData.instance().playerData().getPlayerID(profile);
            this.node.setPlayerID(playerID);
            this.owner = null;
        }
    }
    
    public IPathingGrid getPath() throws GridAccessException {
        final IGrid grid = this.getGrid();
        if (grid == null) {
            throw new GridAccessException();
        }
        final IPathingGrid pg = grid.getCache(IPathingGrid.class);
        if (pg == null) {
            throw new GridAccessException();
        }
        return pg;
    }
    
    public IGrid getGrid() throws GridAccessException {
        if (this.node == null) {
            throw new GridAccessException();
        }
        final IGrid grid = this.node.getGrid();
        if (grid == null) {
            throw new GridAccessException();
        }
        return grid;
    }
    
    public ITickManager getTick() throws GridAccessException {
        final IGrid grid = this.getGrid();
        if (grid == null) {
            throw new GridAccessException();
        }
        final ITickManager pg = grid.getCache(ITickManager.class);
        if (pg == null) {
            throw new GridAccessException();
        }
        return pg;
    }
    
    public IStorageGrid getStorage() throws GridAccessException {
        final IGrid grid = this.getGrid();
        if (grid == null) {
            throw new GridAccessException();
        }
        final IStorageGrid pg = grid.getCache(IStorageGrid.class);
        if (pg == null) {
            throw new GridAccessException();
        }
        return pg;
    }
    
    public P2PCache getP2P() throws GridAccessException {
        final IGrid grid = this.getGrid();
        if (grid == null) {
            throw new GridAccessException();
        }
        final P2PCache pg = grid.getCache(P2PCache.class);
        if (pg == null) {
            throw new GridAccessException();
        }
        return pg;
    }
    
    public ISecurityGrid getSecurity() throws GridAccessException {
        final IGrid grid = this.getGrid();
        if (grid == null) {
            throw new GridAccessException();
        }
        final ISecurityGrid sg = grid.getCache(ISecurityGrid.class);
        if (sg == null) {
            throw new GridAccessException();
        }
        return sg;
    }
    
    public ICraftingGrid getCrafting() throws GridAccessException {
        final IGrid grid = this.getGrid();
        if (grid == null) {
            throw new GridAccessException();
        }
        final ICraftingGrid sg = grid.getCache(ICraftingGrid.class);
        if (sg == null) {
            throw new GridAccessException();
        }
        return sg;
    }
    
    @Override
    public double getIdlePowerUsage() {
        return this.idleDraw;
    }
    
    @Override
    public EnumSet<GridFlags> getFlags() {
        return this.flags;
    }
    
    @Override
    public boolean isWorldAccessible() {
        return this.worldNode;
    }
    
    @Override
    public DimensionalCoord getLocation() {
        return this.gp.getLocation();
    }
    
    @Override
    public AEColor getGridColor() {
        return this.getColor();
    }
    
    @Override
    public void onGridNotification(final GridNotification notification) {
        if (this.gp instanceof PartCable) {
            ((PartCable)this.gp).markForUpdate();
        }
    }
    
    @Override
    public void setNetworkStatus(final IGrid grid, final int channelsInUse) {
    }
    
    @Override
    public EnumSet<EnumFacing> getConnectableSides() {
        return this.validSides;
    }
    
    @Override
    public IGridHost getMachine() {
        return this.gp;
    }
    
    @Override
    public void gridChanged() {
        this.gp.gridChanged();
    }
    
    @Override
    public ItemStack getMachineRepresentation() {
        return this.myRepInstance;
    }
    
    public void setFlags(final GridFlags... requireChannel) {
        final EnumSet<GridFlags> flags = EnumSet.noneOf(GridFlags.class);
        Collections.addAll(flags, requireChannel);
        this.flags = flags;
    }
    
    public void setIdlePowerUsage(final double idle) {
        this.idleDraw = idle;
        if (this.node != null) {
            try {
                final IGrid g = this.getGrid();
                g.postEvent(new MENetworkPowerIdleChange(this.node));
            }
            catch (final GridAccessException ex) {}
        }
    }
    
    public boolean isReady() {
        return this.isReady;
    }
    
    public boolean isActive() {
        return this.node != null && this.node.isActive();
    }
    
    public boolean isPowered() {
        try {
            return this.getEnergy().isNetworkPowered();
        }
        catch (final GridAccessException e) {
            return false;
        }
    }
    
    public IEnergyGrid getEnergy() throws GridAccessException {
        final IGrid grid = this.getGrid();
        if (grid == null) {
            throw new GridAccessException();
        }
        final IEnergyGrid eg = grid.getCache(IEnergyGrid.class);
        if (eg == null) {
            throw new GridAccessException();
        }
        return eg;
    }
    
    public void setOwner(final EntityPlayer player) {
        this.owner = player;
    }
    
    public AEColor getColor() {
        return this.myColor;
    }
    
    public void setColor(final AEColor myColor) {
        this.myColor = myColor;
    }
}
