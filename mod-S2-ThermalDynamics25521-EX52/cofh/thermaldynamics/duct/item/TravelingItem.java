// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.item;

import cofh.thermaldynamics.duct.tiles.DuctUnit;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTBase;
import cofh.thermaldynamics.util.TickHandlerClient;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import cofh.thermaldynamics.duct.tiles.IDuctHolder;
import net.minecraft.tileentity.TileEntity;
import cofh.core.util.helpers.BlockHelper;
import java.util.Iterator;
import cofh.core.util.CoreUtils;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import cofh.thermaldynamics.multiblock.RouteCache;
import cofh.thermaldynamics.block.BlockDuct;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermaldynamics.multiblock.IGridTile;
import cofh.thermaldynamics.multiblock.Route;
import net.minecraft.item.ItemStack;

public class TravelingItem
{
    public ItemStack stack;
    public byte progress;
    public byte direction;
    public byte oldDirection;
    public Route myPath;
    public boolean goingToStuff;
    public int startX;
    public int startY;
    public int startZ;
    public int destX;
    public int destY;
    public int destZ;
    public boolean mustGoToDest;
    public boolean hasDest;
    public boolean reRoute;
    public StackMap.ItemEntry stackItemEntry;
    public boolean shouldDie;
    public int step;
    
    public TravelingItem(final ItemStack theItem, final IGridTile<DuctUnitItem, GridItem> start, final Route itemPath, final byte oldDirection, final byte speed) {
        this(theItem, start.x(), start.y(), start.z(), itemPath, oldDirection, speed);
    }
    
    public TravelingItem(final ItemStack theItem, final int xCoord, final int yCoord, final int zCoord, final Route itemPath, final byte oldDirection, final byte speed) {
        this.goingToStuff = false;
        this.mustGoToDest = false;
        this.hasDest = false;
        this.reRoute = false;
        this.shouldDie = false;
        this.progress = 0;
        this.direction = itemPath.getNextDirection();
        this.myPath = itemPath;
        this.startX = xCoord;
        this.startY = yCoord;
        this.startZ = zCoord;
        this.stack = theItem;
        this.oldDirection = oldDirection;
        this.step = speed;
        if (this.myPath != null && this.myPath.endPoint != null) {
            this.destX = this.myPath.endPoint.x();
            this.destY = this.myPath.endPoint.y();
            this.destZ = this.myPath.endPoint.z();
            this.hasDest = true;
        }
    }
    
    public TravelingItem(final byte progress, final byte direction, final byte oldDirection, final ItemStack theItem, final DuctUnitItem homeTile, final byte step) {
        this.goingToStuff = false;
        this.mustGoToDest = false;
        this.hasDest = false;
        this.reRoute = false;
        this.shouldDie = false;
        this.progress = progress;
        this.direction = direction;
        this.oldDirection = oldDirection;
        this.stack = theItem;
        this.step = step;
    }
    
    public TravelingItem(final NBTTagCompound theNBT) {
        this.goingToStuff = false;
        this.mustGoToDest = false;
        this.hasDest = false;
        this.reRoute = false;
        this.shouldDie = false;
        this.stack = new ItemStack(theNBT.func_74775_l("stack"));
        this.progress = theNBT.func_74771_c("progress");
        this.direction = theNBT.func_74771_c("direction");
        this.oldDirection = theNBT.func_74771_c("oldDir");
        this.goingToStuff = theNBT.func_74767_n("goingToStuff");
        if (theNBT.func_74764_b("destX")) {
            this.hasDest = true;
            this.destX = theNBT.func_74762_e("destX");
            this.destY = theNBT.func_74762_e("destY");
            this.destZ = theNBT.func_74762_e("destZ");
            this.mustGoToDest = theNBT.func_74767_n("mustGo");
        }
        this.step = theNBT.func_74771_c("step");
        this.startX = theNBT.func_74762_e("startX");
        this.startY = theNBT.func_74762_e("startY");
        this.startZ = theNBT.func_74762_e("startZ");
        if (theNBT.func_150297_b("route", 7)) {
            this.myPath = new Route(theNBT.func_74770_j("route"));
        }
    }
    
    public static TravelingItem fromPacket(final PacketBase payload, final DuctUnitItem homeTile) {
        return new TravelingItem(payload.getByte(), payload.getByte(), payload.getByte(), payload.getItemStack(), homeTile, payload.getByte());
    }
    
    public void tickForward(final DuctUnitItem homeTile) {
        this.progress += (byte)this.step;
        if (this.myPath == null) {
            this.bounceItem(homeTile);
        }
        else if (this.progress >= homeTile.getDuctLength()) {
            this.progress %= (byte)homeTile.getDuctLength();
            this.advanceTile(homeTile);
        }
        else if (this.progress >= homeTile.getPipeHalfLength() && this.progress - this.step < homeTile.getPipeHalfLength() && (this.reRoute || homeTile.getRenderConnectionType(this.direction) == BlockDuct.ConnectionType.NONE)) {
            this.bounceItem(homeTile);
        }
    }
    
    public void advanceTile(final DuctUnitItem homeTile) {
        final DuctUnitItem newHome = ((DuctUnit<DuctUnitItem, G, C>)homeTile).getConnectedSide((int)this.direction);
        if (newHome != null) {
            if (((DuctUnitItem[])newHome.ductCache)[this.direction ^ 0x1] != null) {
                homeTile.removeItem(this, false);
                newHome.transferItem(this);
                if (this.myPath.hasNextDirection()) {
                    this.oldDirection = this.direction;
                    this.direction = this.myPath.getNextDirection();
                }
                else {
                    this.reRoute = true;
                }
            }
        }
        else if (homeTile.isOutput(this.direction) && homeTile.parent.getConnectionType(this.direction).allowTransfer) {
            this.stack.func_190920_e(homeTile.insertIntoInventory(this.stack.func_77946_l(), this.direction));
            if (this.stack.func_190916_E() > 0) {
                this.bounceItem(homeTile);
                return;
            }
            homeTile.removeItem(this, true);
        }
        else if (homeTile.isInput(this.direction) && this.goingToStuff) {
            if (homeTile.canStuffItem()) {
                this.goingToStuff = false;
                homeTile.stuffItem(this);
                homeTile.removeItem(this, true);
            }
            else {
                this.goingToStuff = false;
                this.bounceItem(homeTile);
            }
        }
        else {
            this.bounceItem(homeTile);
        }
    }
    
    public void bounceItem(final DuctUnitItem homeTile) {
        final RouteCache<DuctUnitItem, GridItem> routes = homeTile.getCache();
        this.reRoute = false;
        if (this.hasDest) {
            for (final Route<DuctUnitItem, GridItem> aRoute : routes.outputRoutes) {
                if (aRoute.endPoint.isNode() && aRoute.endPoint.x() == this.destX && aRoute.endPoint.y() == this.destY && aRoute.endPoint.z() == this.destZ) {
                    for (byte side = 0; side < 6; ++side) {
                        if (aRoute.endPoint.canRouteItem(this.stack, side) != -1) {
                            this.myPath = aRoute.copy();
                            this.myPath.pathDirections.add(side);
                            this.oldDirection = (byte)(this.direction ^ 0x1);
                            this.direction = this.myPath.getNextDirection();
                            homeTile.hasChanged = true;
                            return;
                        }
                    }
                }
            }
            if (homeTile.ticksExisted < 2) {
                return;
            }
        }
        if (!this.hasDest || (!this.mustGoToDest && this.hasDest)) {
            for (final Route<DuctUnitItem, GridItem> aRoute : routes.outputRoutes) {
                if (aRoute.endPoint.isNode()) {
                    for (byte side = 0; side < 6; ++side) {
                        if (aRoute.endPoint.canRouteItem(this.stack, side) != -1) {
                            this.myPath = aRoute.copy();
                            this.myPath.pathDirections.add(side);
                            this.oldDirection = (byte)(this.direction ^ 0x1);
                            this.direction = this.myPath.getNextDirection();
                            homeTile.hasChanged = true;
                            this.hasDest = true;
                            this.destX = this.myPath.endPoint.x();
                            this.destY = this.myPath.endPoint.y();
                            this.destZ = this.myPath.endPoint.z();
                            return;
                        }
                    }
                }
            }
        }
        if (homeTile.ticksExisted <= 6) {
            return;
        }
        if (homeTile.acceptingStuff()) {
            final byte d = homeTile.getStuffedSide();
            if (d == this.direction) {
                homeTile.stuffItem(this);
                homeTile.removeItem(this, true);
            }
            else {
                this.myPath = new Route((T)homeTile);
                this.myPath.pathDirections.add(this.myPath.endPoint.getStuffedSide());
                this.oldDirection = (byte)(this.direction ^ 0x1);
                this.direction = this.myPath.getNextDirection();
                homeTile.hasChanged = true;
            }
        }
        else {
            final Route stuffedRoute = this.getStuffedRoute(routes);
            if (stuffedRoute != null) {
                this.goingToStuff = true;
                this.myPath = stuffedRoute;
                this.myPath.pathDirections.add(this.myPath.endPoint.getStuffedSide());
                this.oldDirection = (byte)(this.direction ^ 0x1);
                this.direction = this.myPath.getNextDirection();
                homeTile.hasChanged = true;
            }
            else if (homeTile.ticksExisted == 10) {
                CoreUtils.dropItemStackIntoWorld(this.stack, homeTile.world(), new Vec3d((Vec3i)homeTile.pos()));
                homeTile.removeItem(this, true);
            }
        }
    }
    
    public Route getStuffedRoute(final RouteCache<?, ?> homeTile) {
        if (homeTile.stuffableRoutes.isEmpty()) {
            return null;
        }
        Route backup = null;
        for (final Route aRoute : homeTile.stuffableRoutes) {
            if (aRoute.endPoint.acceptingStuff()) {
                if (backup == null) {
                    backup = aRoute.copy();
                }
                if (aRoute.endPoint.x() == this.startX && aRoute.endPoint.y() == this.startY && aRoute.endPoint.z() == this.startZ) {
                    return aRoute.copy();
                }
                continue;
            }
        }
        return backup;
    }
    
    public void tickClientForward(final DuctUnitItem homeTile) {
        this.progress += (byte)this.step;
        if (this.progress >= homeTile.getDuctLength()) {
            this.progress %= (byte)homeTile.getDuctLength();
            if (this.shouldDie) {
                homeTile.removeItem(this, true);
            }
            else {
                homeTile.removeItem(this, false);
                this.shouldDie = true;
                final TileEntity newTile = BlockHelper.getAdjacentTileEntity((TileEntity)homeTile.parent, (int)this.direction);
                if (newTile instanceof IDuctHolder) {
                    final DuctUnitItem itemDuct = ((IDuctHolder)newTile).getDuct(DuctToken.ITEMS);
                    if (itemDuct != null) {
                        this.oldDirection = this.direction;
                        itemDuct.myItems.add(this);
                        if (!TickHandlerClient.tickBlocks.contains(itemDuct) && !TickHandlerClient.tickBlocksToAdd.contains(itemDuct)) {
                            TickHandlerClient.tickBlocksToAdd.add(itemDuct);
                        }
                    }
                }
            }
        }
    }
    
    public void writePacket(final PacketBase myPayload) {
        myPayload.addByte(this.progress);
        myPayload.addByte(this.direction);
        myPayload.addByte(this.oldDirection);
        myPayload.addItemStack(this.stack);
        myPayload.addByte(this.step);
    }
    
    public void toNBT(final NBTTagCompound theNBT) {
        theNBT.func_74782_a("stack", (NBTBase)new NBTTagCompound());
        this.stack.func_77955_b(theNBT.func_74775_l("stack"));
        theNBT.func_74774_a("progress", this.progress);
        theNBT.func_74774_a("direction", this.direction);
        theNBT.func_74774_a("oldDir", this.oldDirection);
        theNBT.func_74757_a("gts", this.goingToStuff);
        theNBT.func_74768_a("step", this.step);
        if (this.hasDest) {
            theNBT.func_74768_a("destX", this.destX);
            theNBT.func_74768_a("destY", this.destY);
            theNBT.func_74768_a("destZ", this.destZ);
            theNBT.func_74757_a("mustGo", this.mustGoToDest);
        }
        theNBT.func_74768_a("startX", this.startX);
        theNBT.func_74768_a("startY", this.startY);
        theNBT.func_74768_a("startZ", this.startZ);
        if (this.myPath != null) {
            theNBT.func_74773_a("route", this.myPath.toByteArray());
        }
    }
    
    public BlockPos getDest() {
        if (this.myPath == null) {
            return null;
        }
        if (this.myPath.dest == null) {
            if (this.myPath.endPoint == null) {
                if (!this.hasDest) {
                    return null;
                }
                this.myPath.dest = new BlockPos(this.destX, this.destY, this.destZ).func_177972_a(EnumFacing.field_82609_l[this.getLastSide()]);
            }
            else {
                this.myPath.dest = new BlockPos(this.myPath.endPoint.x(), this.myPath.endPoint.y(), this.myPath.endPoint.z()).func_177972_a(EnumFacing.field_82609_l[this.getLastSide()]);
            }
        }
        return this.myPath.dest;
    }
    
    public StackMap.ItemEntry getStackEntry() {
        if (this.stack.func_190926_b()) {
            return null;
        }
        if (this.stackItemEntry == null || this.stackItemEntry.side != this.getLastSide()) {
            this.stackItemEntry = new StackMap.ItemEntry(this.stack, this.getLastSide());
        }
        return this.stackItemEntry;
    }
    
    public int getLastSide() {
        return this.myPath.pathDirections.isEmpty() ? this.direction : this.myPath.getLastSide();
    }
}
