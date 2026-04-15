// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.attachments.servo;

import javax.annotation.Nonnull;
import cofh.core.util.helpers.InventoryHelper;
import cofh.thermaldynamics.duct.attachments.ConnectionBase;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.attachments.filter.FilterLogic;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.tileentity.TileEntity;
import cofh.core.util.helpers.BlockHelper;
import cofh.thermaldynamics.multiblock.IGridTile;
import cofh.thermaldynamics.duct.item.TravelingItem;
import net.minecraftforge.items.wrapper.EmptyHandler;
import java.util.function.Consumer;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermaldynamics.duct.AttachmentRegistry;
import net.minecraft.util.ResourceLocation;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import java.util.Collection;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import net.minecraft.item.ItemStack;
import java.util.LinkedList;
import cofh.thermaldynamics.multiblock.Route;
import cofh.thermaldynamics.util.ListWrapper;
import cofh.thermaldynamics.duct.item.GridItem;
import cofh.thermaldynamics.duct.item.DuctUnitItem;
import cofh.thermaldynamics.multiblock.RouteCache;
import net.minecraftforge.items.IItemHandler;

public class ServoItem extends ServoBase implements IItemHandler
{
    public static int[] range;
    public static int[] maxSize;
    public static boolean[] multiStack;
    public static int[] tickDelays;
    public static byte[] speedBoost;
    public RouteCache<DuctUnitItem, GridItem> cache;
    public ListWrapper<Route<DuctUnitItem, GridItem>> routesWithInsertSideList;
    public LinkedList<ItemStack> stuffedItems;
    public DuctUnitItem itemDuct;
    boolean searching;
    
    public ServoItem(final TileGrid tile, final byte side, final int type) {
        super(tile, side, type);
        this.cache = null;
        this.routesWithInsertSideList = new ListWrapper<Route<DuctUnitItem, GridItem>>();
        this.stuffedItems = new LinkedList<ItemStack>();
        this.searching = false;
        this.itemDuct = tile.getDuct(DuctToken.ITEMS);
    }
    
    public ServoItem(final TileGrid tile, final byte side) {
        super(tile, side);
        this.cache = null;
        this.routesWithInsertSideList = new ListWrapper<Route<DuctUnitItem, GridItem>>();
        this.stuffedItems = new LinkedList<ItemStack>();
        this.searching = false;
        this.itemDuct = tile.getDuct(DuctToken.ITEMS);
    }
    
    public String getInfo() {
        return "tab.thermaldynamics.servoItem";
    }
    
    public static Stream<Route<DuctUnitItem, GridItem>> getRoutesWithDestinations(final Collection<Route<DuctUnitItem, GridItem>> outputRoutes) {
        return outputRoutes.stream().flatMap(route -> IntStream.range(0, 6).filter(i -> ((DuctUnitItem)route.endPoint).isOutput(i) && ((DuctUnitItem)route.endPoint).getConnectionType((byte)i).allowTransfer && ((DuctUnitItem.Cache[])((DuctUnitItem)route.endPoint).tileCache)[i] != null).mapToObj(i -> {
            final Route<DuctUnitItem, GridItem> ductUnitItemGridItemRoute = new Route<DuctUnitItem, GridItem>(route);
            ductUnitItemGridItemRoute.pathDirections.add((byte)i);
            return ductUnitItemGridItemRoute;
        }));
    }
    
    public ResourceLocation getId() {
        return AttachmentRegistry.SERVO_ITEM;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        super.readFromNBT(tag);
        this.stuffedItems.clear();
        if (tag.func_150297_b("StuffedInv", 9)) {
            final NBTTagList tlist = tag.func_150295_c("StuffedInv", 10);
            for (int j = 0; j < tlist.func_74745_c(); ++j) {
                final ItemStack item = ItemHelper.readItemStackFromNBT(tlist.func_150305_b(j));
                if (!item.func_190926_b()) {
                    this.stuffedItems.add(item);
                }
            }
        }
        this.stuffed = this.isStuffed();
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        super.writeToNBT(tag);
        if (this.isStuffed()) {
            final NBTTagList list = new NBTTagList();
            for (final ItemStack item : this.stuffedItems) {
                final NBTTagCompound newTag = new NBTTagCompound();
                ItemHelper.writeItemStackToNBT(item, newTag);
                list.func_74742_a((NBTBase)newTag);
            }
            tag.func_74782_a("StuffedInv", (NBTBase)list);
        }
    }
    
    public boolean canStuff() {
        return true;
    }
    
    public void stuffItem(final ItemStack item) {
        for (final ItemStack stuffed : this.stuffedItems) {
            if (ItemHelper.itemsEqualWithMetadata(item, stuffed, true)) {
                stuffed.func_190917_f(item.func_190916_E());
                if (stuffed.func_190916_E() < 0) {
                    stuffed.func_190920_e(Integer.MAX_VALUE);
                }
                return;
            }
        }
        this.stuffedItems.add(item.func_77946_l());
        this.onNeighborChange();
    }
    
    public List<ItemStack> getDrops() {
        final List<ItemStack> drops = super.getDrops();
        if (this.isStuffed()) {
            for (final ItemStack stuffedItem : this.stuffedItems) {
                final ItemStack stack = stuffedItem.func_77946_l();
                while (stack.func_190916_E() > 0 && drops.size() <= 30) {
                    if (stack.func_190916_E() <= stuffedItem.func_77976_d()) {
                        drops.add(ItemHelper.cloneStack(stack));
                        break;
                    }
                    drops.add(stack.func_77979_a(stuffedItem.func_77976_d()));
                }
            }
        }
        return drops;
    }
    
    public int tickDelay() {
        return ServoItem.tickDelays[this.type];
    }
    
    public boolean onWrenched() {
        if (this.isStuffed()) {
            for (final ItemStack stack : this.stuffedItems) {
                while (stack.func_190916_E() > 0) {
                    this.dropItemStack(stack.func_77979_a(Math.min(stack.func_190916_E(), stack.func_77976_d())));
                }
            }
            this.stuffedItems.clear();
            this.onNeighborChange();
            return true;
        }
        return super.onWrenched();
    }
    
    public void tick(final int pass) {
        if (pass == 0) {
            if (this.isPowered && (this.isValidInput || this.isStuffed()) && this.itemDuct.world().func_82737_E() % this.tickDelay() == 0L) {
                GridItem.toTick.add(this);
            }
            return;
        }
        if (!this.isPowered || this.itemDuct.world().func_82737_E() % this.tickDelay() != 0L) {
            return;
        }
        if (!this.verifyCache()) {
            return;
        }
        if (this.cache.outputRoutes.isEmpty()) {
            return;
        }
        if (pass == 1) {
            if (this.isStuffed()) {
                this.handleStuffedItems();
            }
            else if (this.stuffed) {
                this.onNeighborChange();
            }
        }
        else if (pass == 2 && !this.stuffed) {
            if (!this.isValidInput) {
                return;
            }
            this.handleItemSending();
        }
    }
    
    public boolean verifyCache() {
        if (this.itemDuct.getGrid() == null) {
            return false;
        }
        final RouteCache<DuctUnitItem, GridItem> cache1 = this.itemDuct.getCache(false);
        if (!cache1.isFinishedGenerating()) {
            return false;
        }
        if (cache1 != this.cache || this.routesWithInsertSideList.type != this.getSortType()) {
            this.cache = cache1;
            final Stream<Route<DuctUnitItem, GridItem>> routesWithDestinations = getRoutesWithDestinations(this.cache.outputRoutes);
            final LinkedList<Route<DuctUnitItem, GridItem>> objects = Lists.newLinkedList();
            routesWithDestinations.forEach(objects::add);
            this.routesWithInsertSideList.setList(objects, this.getSortType());
        }
        return true;
    }
    
    public void handleItemSending() {
        if (this.getCachedInv() != EmptyHandler.INSTANCE) {
            for (int slot = 0; slot < this.getCachedInv().getSlots(); ++slot) {
                ItemStack item = this.getCachedInv().getStackInSlot(slot);
                if (!item.func_190926_b()) {
                    item = this.limitOutput(ItemHelper.cloneStack(item, ServoItem.multiStack[this.type] ? item.func_77976_d() : item.func_190916_E()));
                    if (!item.func_190926_b()) {
                        if (this.filter.matchesFilter(item)) {
                            final TravelingItem travelingItem = this.getRouteForItem(item);
                            if (travelingItem != null) {
                                final int totalSendSize = travelingItem.stack.func_190916_E();
                                travelingItem.stack = this.getCachedInv().extractItem(slot, travelingItem.stack.func_190916_E(), false);
                                if (!travelingItem.stack.func_190926_b()) {
                                    if (ServoItem.multiStack[this.type] && travelingItem.stack.func_190916_E() < totalSendSize) {
                                        ++slot;
                                        while (slot < this.getCachedInv().getSlots() && travelingItem.stack.func_190916_E() < totalSendSize) {
                                            item = this.getCachedInv().getStackInSlot(slot);
                                            if (ItemHelper.itemsEqualWithMetadata(travelingItem.stack, item, true)) {
                                                item = this.getCachedInv().extractItem(slot, totalSendSize - travelingItem.stack.func_190916_E(), false);
                                                if (!item.func_190926_b()) {
                                                    travelingItem.stack.func_190917_f(item.func_190916_E());
                                                }
                                            }
                                            ++slot;
                                        }
                                    }
                                    this.itemDuct.insertNewItem(travelingItem);
                                    this.routesWithInsertSideList.advanceCursor();
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    public void handleStuffedItems() {
        final Iterator<ItemStack> iterator = this.stuffedItems.iterator();
        while (iterator.hasNext()) {
            final ItemStack stuffedItem = iterator.next();
            final ItemStack send = stuffedItem.func_77946_l();
            send.func_190920_e(Math.min(send.func_190916_E(), send.func_77976_d()));
            final TravelingItem travelingItem = this.getRouteForItem(send);
            if (travelingItem == null) {
                continue;
            }
            stuffedItem.func_190918_g(travelingItem.stack.func_190916_E());
            if (stuffedItem.func_190916_E() <= 0) {
                iterator.remove();
            }
            this.itemDuct.insertNewItem(travelingItem);
            this.routesWithInsertSideList.advanceCursor();
        }
    }
    
    public byte getSpeed() {
        return ServoItem.speedBoost[this.type];
    }
    
    public static TravelingItem findRouteForItem(ItemStack item, final Iterator<Route<DuctUnitItem, GridItem>> routes, final DuctUnitItem duct, final int side, final int maxRange, final byte speed) {
        if (item.func_190926_b() || item.func_190916_E() == 0) {
            return null;
        }
        item = item.func_77946_l();
        if (item.func_190916_E() == 0) {
            return null;
        }
        while (routes.hasNext()) {
            final Route<DuctUnitItem, GridItem> outputRoute = routes.next();
            if (outputRoute.pathDirections.size() <= maxRange) {
                final int amountRemaining = outputRoute.endPoint.canRouteItem(item, outputRoute.getLastSide());
                if (amountRemaining == -1) {
                    continue;
                }
                final int stackSize = item.func_190916_E() - amountRemaining;
                if (stackSize <= 0) {
                    continue;
                }
                final Route itemRoute = outputRoute.copy();
                item.func_190920_e(stackSize);
                return new TravelingItem(item, duct, itemRoute, (byte)(side ^ 0x1), speed);
            }
        }
        return null;
    }
    
    public int getMaxRange() {
        return ServoItem.range[this.type];
    }
    
    public int getMaxSend() {
        return this.filter.getLevel(0);
    }
    
    public ItemStack limitOutput(final ItemStack itemStack) {
        itemStack.func_190920_e(Math.min(itemStack.func_190916_E(), this.getMaxSend()));
        return itemStack;
    }
    
    public void onNeighborChange() {
        if (this.stuffed != this.isStuffed()) {
            this.stuffed = this.isStuffed();
            BlockHelper.callBlockUpdate(this.baseTile.func_145831_w(), this.baseTile.func_174877_v());
        }
        super.onNeighborChange();
    }
    
    public DuctToken tickUnit() {
        return DuctToken.ITEMS;
    }
    
    public boolean isStuffed() {
        return !this.stuffedItems.isEmpty();
    }
    
    public boolean isValidTile(final TileEntity tile) {
        return tile != null && tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.field_82609_l[this.side ^ 0x1]);
    }
    
    public void clearCache() {
        this.myTile = null;
    }
    
    public void cacheTile(final TileEntity tile) {
        this.myTile = tile;
    }
    
    public ItemStack insertItem(final ItemStack item, final boolean simulate) {
        if (!this.filter.matchesFilter(item)) {
            return item;
        }
        final ItemStack sending = this.limitOutput(ItemHelper.cloneStack(item));
        final TravelingItem routeForItem = this.getRouteForItem(sending);
        if (routeForItem == null) {
            return item;
        }
        if (!simulate) {
            this.itemDuct.insertNewItem(routeForItem);
            this.routesWithInsertSideList.advanceCursor();
        }
        return ItemHelper.cloneStack(item, item.func_190916_E() - routeForItem.stack.func_190916_E());
    }
    
    public TravelingItem getRouteForItem(final ItemStack item) {
        if (!this.verifyCache()) {
            return null;
        }
        return findRouteForItem(item, this.routesWithInsertSideList.iterator(), this.itemDuct, this.side, this.getMaxRange(), this.getSpeed());
    }
    
    public ListWrapper.SortType getSortType() {
        final int level = this.filter.getLevel(1);
        return ListWrapper.SortType.values()[level];
    }
    
    public FilterLogic createFilterLogic() {
        return new FilterLogic(this.type, Duct.Type.ITEM, this);
    }
    
    public IItemHandler getCachedInv() {
        if (this.myTile == null) {
            return EmptyHandler.INSTANCE;
        }
        final IItemHandler handler = InventoryHelper.getItemHandlerCap(this.myTile, EnumFacing.field_82609_l[this.side ^ 0x1]);
        return (handler == null) ? EmptyHandler.INSTANCE : handler;
    }
    
    public int getSlots() {
        return 1;
    }
    
    @Nonnull
    public ItemStack getStackInSlot(final int slot) {
        return ItemStack.field_190927_a;
    }
    
    @Nonnull
    public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
        if (this.searching) {
            return stack;
        }
        try {
            this.searching = true;
            return this.insertItem(stack, simulate);
        }
        finally {
            this.searching = false;
        }
    }
    
    @Nonnull
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        return ItemStack.field_190927_a;
    }
    
    public int getSlotLimit(final int slot) {
        return 64;
    }
    
    static {
        ServoItem.range = new int[] { Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE };
        ServoItem.maxSize = new int[] { 8, 16, 32, 64, 64 };
        ServoItem.multiStack = new boolean[] { false, false, false, true, true };
        ServoItem.tickDelays = new int[] { 60, 40, 20, 10, 10 };
        ServoItem.speedBoost = new byte[] { 1, 1, 1, 2, 3 };
    }
}
