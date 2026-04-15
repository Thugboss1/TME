// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container;

import appeng.core.sync.packets.PacketValueConfig;
import appeng.helpers.ICustomNameObject;
import java.io.IOException;
import appeng.core.sync.packets.PacketInventoryAction;
import appeng.api.config.Actionable;
import appeng.util.inv.IInventoryDestination;
import appeng.util.inv.AdaptorItemHandler;
import appeng.util.inv.WrapperCursorItemHandler;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.storage.IMEInventory;
import appeng.util.InventoryAdaptor;
import appeng.container.slot.SlotCraftingTerm;
import appeng.helpers.InventoryAction;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.IInventory;
import java.util.List;
import appeng.client.me.SlotME;
import appeng.container.slot.SlotCraftingMatrix;
import appeng.container.slot.SlotFake;
import java.util.ArrayList;
import appeng.container.slot.SlotInaccessible;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.inventory.IContainerListener;
import appeng.container.slot.AppEngSlot;
import net.minecraftforge.items.IItemHandler;
import appeng.container.slot.SlotPlayerHotBar;
import appeng.container.slot.SlotPlayerInv;
import net.minecraft.inventory.Slot;
import appeng.container.slot.SlotDisabled;
import net.minecraftforge.items.wrapper.PlayerInvWrapper;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.networking.security.ISecurityGrid;
import appeng.api.networking.IGridCache;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.config.SecurityPermissions;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketTargetItemStack;
import appeng.util.item.AEItemStack;
import appeng.core.sync.network.NetworkHandler;
import appeng.util.Platform;
import java.lang.reflect.Field;
import appeng.core.AELog;
import java.lang.annotation.Annotation;
import appeng.container.guisync.GuiSync;
import appeng.api.networking.security.IActionHost;
import appeng.me.helpers.PlayerSource;
import appeng.api.networking.energy.IEnergySource;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEInventoryHandler;
import appeng.container.guisync.SyncData;
import java.util.HashMap;
import appeng.api.implementations.guiobjects.IGuiItemObject;
import appeng.api.parts.IPart;
import net.minecraft.tileentity.TileEntity;
import java.util.HashSet;
import appeng.api.networking.security.IActionSource;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;

public abstract class AEBaseContainer extends Container
{
    private final InventoryPlayer invPlayer;
    private final IActionSource mySrc;
    private final HashSet<Integer> locked;
    private final TileEntity tileEntity;
    private final IPart part;
    private final IGuiItemObject obj;
    private final HashMap<Integer, SyncData> syncData;
    private boolean isContainerValid;
    private String customName;
    private ContainerOpenContext openContext;
    private IMEInventoryHandler<IAEItemStack> cellInv;
    private IEnergySource powerSrc;
    private boolean sentCustomName;
    private int ticksSinceCheck;
    private IAEItemStack clientRequestedTargetItem;
    
    public AEBaseContainer(final InventoryPlayer ip, final TileEntity myTile, final IPart myPart) {
        this(ip, myTile, myPart, null);
    }
    
    public AEBaseContainer(final InventoryPlayer ip, final TileEntity myTile, final IPart myPart, final IGuiItemObject gio) {
        this.locked = new HashSet<Integer>();
        this.syncData = new HashMap<Integer, SyncData>();
        this.isContainerValid = true;
        this.ticksSinceCheck = 900;
        this.clientRequestedTargetItem = null;
        this.invPlayer = ip;
        this.tileEntity = myTile;
        this.part = myPart;
        this.obj = gio;
        this.mySrc = new PlayerSource(ip.field_70458_d, this.getActionHost());
        this.prepareSync();
    }
    
    protected IActionHost getActionHost() {
        if (this.obj instanceof IActionHost) {
            return (IActionHost)this.obj;
        }
        if (this.tileEntity instanceof IActionHost) {
            return (IActionHost)this.tileEntity;
        }
        if (this.part instanceof IActionHost) {
            return (IActionHost)this.part;
        }
        return null;
    }
    
    private void prepareSync() {
        for (final Field f : this.getClass().getFields()) {
            if (f.isAnnotationPresent(GuiSync.class)) {
                final GuiSync annotation = f.getAnnotation(GuiSync.class);
                if (this.syncData.containsKey(annotation.value())) {
                    AELog.warn("Channel already in use: " + annotation.value() + " for " + f.getName(), new Object[0]);
                }
                else {
                    this.syncData.put(annotation.value(), new SyncData(this, f, annotation));
                }
            }
        }
    }
    
    public AEBaseContainer(final InventoryPlayer ip, final Object anchor) {
        this.locked = new HashSet<Integer>();
        this.syncData = new HashMap<Integer, SyncData>();
        this.isContainerValid = true;
        this.ticksSinceCheck = 900;
        this.clientRequestedTargetItem = null;
        this.invPlayer = ip;
        this.tileEntity = ((anchor instanceof TileEntity) ? ((TileEntity)anchor) : null);
        this.part = ((anchor instanceof IPart) ? ((IPart)anchor) : null);
        this.obj = ((anchor instanceof IGuiItemObject) ? ((IGuiItemObject)anchor) : null);
        if (this.tileEntity == null && this.part == null && this.obj == null) {
            throw new IllegalArgumentException("Must have a valid anchor, instead " + anchor + " in " + ip);
        }
        this.mySrc = new PlayerSource(ip.field_70458_d, this.getActionHost());
        this.prepareSync();
    }
    
    public IAEItemStack getTargetStack() {
        return this.clientRequestedTargetItem;
    }
    
    public void setTargetStack(final IAEItemStack stack) {
        if (Platform.isClient()) {
            if (stack == null && this.clientRequestedTargetItem == null) {
                return;
            }
            if (stack != null && stack.isSameType(this.clientRequestedTargetItem)) {
                return;
            }
            NetworkHandler.instance().sendToServer(new PacketTargetItemStack((AEItemStack)stack));
        }
        this.clientRequestedTargetItem = ((stack == null) ? null : stack.copy());
    }
    
    public IActionSource getActionSource() {
        return this.mySrc;
    }
    
    public void verifyPermissions(final SecurityPermissions security, final boolean requirePower) {
        if (Platform.isClient()) {
            return;
        }
        ++this.ticksSinceCheck;
        if (this.ticksSinceCheck < 20) {
            return;
        }
        this.ticksSinceCheck = 0;
        this.setValidContainer(this.isValidContainer() && this.hasAccess(security, requirePower));
    }
    
    protected boolean hasAccess(final SecurityPermissions perm, final boolean requirePower) {
        final IActionHost host = this.getActionHost();
        if (host != null) {
            final IGridNode gn = host.getActionableNode();
            if (gn != null) {
                final IGrid g = gn.getGrid();
                if (g != null) {
                    if (requirePower) {
                        final IEnergyGrid eg = g.getCache(IEnergyGrid.class);
                        if (!eg.isNetworkPowered()) {
                            return false;
                        }
                    }
                    final ISecurityGrid sg = g.getCache(ISecurityGrid.class);
                    if (sg.hasPermission(this.getInventoryPlayer().field_70458_d, perm)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    public void lockPlayerInventorySlot(final int idx) {
        this.locked.add(idx);
    }
    
    public Object getTarget() {
        if (this.tileEntity != null) {
            return this.tileEntity;
        }
        if (this.part != null) {
            return this.part;
        }
        if (this.obj != null) {
            return this.obj;
        }
        return null;
    }
    
    public InventoryPlayer getPlayerInv() {
        return this.getInventoryPlayer();
    }
    
    public TileEntity getTileEntity() {
        return this.tileEntity;
    }
    
    public final void updateFullProgressBar(final int idx, final long value) {
        if (this.syncData.containsKey(idx)) {
            this.syncData.get(idx).update(value);
            return;
        }
        this.func_75137_b(idx, (int)value);
    }
    
    public void stringSync(final int idx, final String value) {
        if (this.syncData.containsKey(idx)) {
            this.syncData.get(idx).update(value);
        }
    }
    
    protected void bindPlayerInventory(final InventoryPlayer inventoryPlayer, final int offsetX, final int offsetY) {
        final IItemHandler ih = (IItemHandler)new PlayerInvWrapper(inventoryPlayer);
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                if (this.locked.contains(j + i * 9 + 9)) {
                    this.func_75146_a(new SlotDisabled(ih, j + i * 9 + 9, 8 + j * 18 + offsetX, offsetY + i * 18));
                }
                else {
                    this.func_75146_a(new SlotPlayerInv(ih, j + i * 9 + 9, 8 + j * 18 + offsetX, offsetY + i * 18));
                }
            }
        }
        for (int i = 0; i < 9; ++i) {
            if (this.locked.contains(i)) {
                this.func_75146_a(new SlotDisabled(ih, i, 8 + i * 18 + offsetX, 58 + offsetY));
            }
            else {
                this.func_75146_a(new SlotPlayerHotBar(ih, i, 8 + i * 18 + offsetX, 58 + offsetY));
            }
        }
    }
    
    protected Slot func_75146_a(final Slot newSlot) {
        if (newSlot instanceof AppEngSlot) {
            final AppEngSlot s = (AppEngSlot)newSlot;
            s.setContainer(this);
            return super.func_75146_a(newSlot);
        }
        throw new IllegalArgumentException("Invalid Slot [" + newSlot + "] for AE Container instead of AppEngSlot.");
    }
    
    public void func_75142_b() {
        this.sendCustomName();
        if (Platform.isServer()) {
            if (this.tileEntity != null && this.tileEntity.func_145831_w().func_175625_s(this.tileEntity.func_174877_v()) != this.tileEntity) {
                this.setValidContainer(false);
            }
            for (final IContainerListener listener : this.field_75149_d) {
                for (final SyncData sd : this.syncData.values()) {
                    sd.tick(listener);
                }
            }
        }
        super.func_75142_b();
    }
    
    public ItemStack func_82846_b(final EntityPlayer p, final int idx) {
        if (Platform.isClient()) {
            return ItemStack.field_190927_a;
        }
        final AppEngSlot clickSlot = this.field_75151_b.get(idx);
        if (clickSlot instanceof SlotDisabled || clickSlot instanceof SlotInaccessible) {
            return ItemStack.field_190927_a;
        }
        if (clickSlot != null && clickSlot.func_75216_d()) {
            ItemStack tis = clickSlot.func_75211_c();
            if (tis.func_190926_b()) {
                return ItemStack.field_190927_a;
            }
            final List<Slot> selectedSlots = new ArrayList<Slot>();
            if (clickSlot.isPlayerSide()) {
                tis = this.transferStackToContainer(tis);
                if (!tis.func_190926_b()) {
                    for (final Object inventorySlot : this.field_75151_b) {
                        final AppEngSlot cs = (AppEngSlot)inventorySlot;
                        if (!cs.isPlayerSide() && !(cs instanceof SlotFake) && !(cs instanceof SlotCraftingMatrix) && cs.func_75214_a(tis)) {
                            selectedSlots.add(cs);
                        }
                    }
                }
            }
            else {
                tis = tis.func_77946_l();
                for (final Object inventorySlot : this.field_75151_b) {
                    final AppEngSlot cs = (AppEngSlot)inventorySlot;
                    if (cs.isPlayerSide() && !(cs instanceof SlotFake) && !(cs instanceof SlotCraftingMatrix) && cs.func_75214_a(tis)) {
                        selectedSlots.add(cs);
                    }
                }
            }
            if (selectedSlots.isEmpty() && clickSlot.isPlayerSide() && !tis.func_190926_b()) {
                for (final Object inventorySlot : this.field_75151_b) {
                    final AppEngSlot cs = (AppEngSlot)inventorySlot;
                    final ItemStack destination = cs.func_75211_c();
                    if (!cs.isPlayerSide() && cs instanceof SlotFake) {
                        if (Platform.itemComparisons().isSameItem(destination, tis)) {
                            break;
                        }
                        if (destination.func_190926_b()) {
                            cs.func_75215_d(tis.func_77946_l());
                            this.updateSlot(cs);
                            break;
                        }
                        continue;
                    }
                }
            }
            if (!tis.func_190926_b()) {
                for (final Slot d : selectedSlots) {
                    if (!(d instanceof SlotDisabled)) {
                        if (d instanceof SlotME) {
                            continue;
                        }
                        if (!d.func_75214_a(tis) || !d.func_75216_d()) {
                            continue;
                        }
                        final ItemStack t = d.func_75211_c().func_77946_l();
                        if (!Platform.itemComparisons().isSameItem(tis, t)) {
                            continue;
                        }
                        int maxSize = t.func_77976_d();
                        if (maxSize > d.func_75219_a()) {
                            maxSize = d.func_75219_a();
                        }
                        int placeAble = maxSize - t.func_190916_E();
                        if (tis.func_190916_E() < placeAble) {
                            placeAble = tis.func_190916_E();
                        }
                        t.func_190920_e(t.func_190916_E() + placeAble);
                        tis.func_190920_e(tis.func_190916_E() - placeAble);
                        d.func_75215_d(t);
                        if (tis.func_190916_E() <= 0) {
                            clickSlot.func_75215_d(ItemStack.field_190927_a);
                            d.func_75218_e();
                            this.updateSlot(clickSlot);
                            this.updateSlot(d);
                            return ItemStack.field_190927_a;
                        }
                        this.updateSlot(d);
                    }
                }
                for (final Slot d : selectedSlots) {
                    if (!(d instanceof SlotDisabled)) {
                        if (d instanceof SlotME) {
                            continue;
                        }
                        if (!d.func_75214_a(tis)) {
                            continue;
                        }
                        if (d.func_75216_d()) {
                            final ItemStack t = d.func_75211_c().func_77946_l();
                            if (!Platform.itemComparisons().isSameItem(t, tis)) {
                                continue;
                            }
                            int maxSize = t.func_77976_d();
                            if (d.func_75219_a() < maxSize) {
                                maxSize = d.func_75219_a();
                            }
                            int placeAble = maxSize - t.func_190916_E();
                            if (tis.func_190916_E() < placeAble) {
                                placeAble = tis.func_190916_E();
                            }
                            t.func_190920_e(t.func_190916_E() + placeAble);
                            tis.func_190920_e(tis.func_190916_E() - placeAble);
                            d.func_75215_d(t);
                            if (tis.func_190916_E() <= 0) {
                                clickSlot.func_75215_d(ItemStack.field_190927_a);
                                d.func_75218_e();
                                this.updateSlot(clickSlot);
                                this.updateSlot(d);
                                return ItemStack.field_190927_a;
                            }
                            this.updateSlot(d);
                        }
                        else {
                            int maxSize2 = tis.func_77976_d();
                            if (maxSize2 > d.func_75219_a()) {
                                maxSize2 = d.func_75219_a();
                            }
                            final ItemStack tmp = tis.func_77946_l();
                            if (tmp.func_190916_E() > maxSize2) {
                                tmp.func_190920_e(maxSize2);
                            }
                            tis.func_190920_e(tis.func_190916_E() - tmp.func_190916_E());
                            d.func_75215_d(tmp);
                            if (tis.func_190916_E() <= 0) {
                                clickSlot.func_75215_d(ItemStack.field_190927_a);
                                d.func_75218_e();
                                this.updateSlot(clickSlot);
                                this.updateSlot(d);
                                return ItemStack.field_190927_a;
                            }
                            this.updateSlot(d);
                        }
                    }
                }
            }
            clickSlot.func_75215_d(tis.func_190926_b() ? ItemStack.field_190927_a : tis);
        }
        this.updateSlot(clickSlot);
        return ItemStack.field_190927_a;
    }
    
    public final void func_75137_b(final int idx, final int value) {
        if (this.syncData.containsKey(idx)) {
            this.syncData.get(idx).update((long)value);
        }
    }
    
    public boolean func_75145_c(final EntityPlayer entityplayer) {
        return this.isValidContainer() && (!(this.tileEntity instanceof IInventory) || ((IInventory)this.tileEntity).func_70300_a(entityplayer));
    }
    
    public boolean func_94531_b(final Slot s) {
        return ((AppEngSlot)s).isDraggable();
    }
    
    public void doAction(final EntityPlayerMP player, final InventoryAction action, final int slot, final long id) {
        if (slot >= 0 && slot < this.field_75151_b.size()) {
            final Slot s = this.func_75139_a(slot);
            if (s instanceof SlotCraftingTerm) {
                switch (action) {
                    case CRAFT_SHIFT:
                    case CRAFT_ITEM:
                    case CRAFT_STACK: {
                        ((SlotCraftingTerm)s).doClick(action, (EntityPlayer)player);
                        this.updateHeld(player);
                        break;
                    }
                }
            }
            if (s instanceof SlotFake) {
                final ItemStack hand = player.field_71071_by.func_70445_o();
                switch (action) {
                    case PICKUP_OR_SET_DOWN: {
                        if (hand.func_190926_b()) {
                            s.func_75215_d(ItemStack.field_190927_a);
                            break;
                        }
                        s.func_75215_d(hand.func_77946_l());
                        break;
                    }
                    case PLACE_SINGLE: {
                        if (!hand.func_190926_b()) {
                            final ItemStack is = hand.func_77946_l();
                            is.func_190920_e(1);
                            s.func_75215_d(is);
                            break;
                        }
                        break;
                    }
                    case SPLIT_OR_PLACE_SINGLE: {
                        ItemStack is = s.func_75211_c();
                        if (!is.func_190926_b()) {
                            if (hand.func_190926_b()) {
                                is.func_190920_e(Math.max(1, is.func_190916_E() - 1));
                            }
                            else if (hand.func_77969_a(is)) {
                                is.func_190920_e(Math.min(is.func_77976_d(), is.func_190916_E() + 1));
                            }
                            else {
                                is = hand.func_77946_l();
                                is.func_190920_e(1);
                            }
                            s.func_75215_d(is);
                            break;
                        }
                        if (!hand.func_190926_b()) {
                            is = hand.func_77946_l();
                            is.func_190920_e(1);
                            s.func_75215_d(is);
                            break;
                        }
                        break;
                    }
                }
            }
            if (action == InventoryAction.MOVE_REGION) {
                final List<Slot> from = new ArrayList<Slot>();
                for (final Object j : this.field_75151_b) {
                    if (j instanceof Slot && j.getClass() == s.getClass() && !(j instanceof SlotCraftingTerm)) {
                        from.add((Slot)j);
                    }
                }
                for (final Slot fr : from) {
                    this.func_82846_b((EntityPlayer)player, fr.field_75222_d);
                }
            }
            return;
        }
        final IAEItemStack slotItem = this.clientRequestedTargetItem;
        switch (action) {
            case SHIFT_CLICK: {
                if (this.getPowerSource() == null || this.getCellInventory() == null) {
                    return;
                }
                if (slotItem != null) {
                    IAEItemStack ais = slotItem.copy();
                    ItemStack myItem = ais.createItemStack();
                    ais.setStackSize(myItem.func_77976_d());
                    final InventoryAdaptor adp = InventoryAdaptor.getAdaptor((EntityPlayer)player);
                    myItem.func_190920_e((int)ais.getStackSize());
                    myItem = adp.simulateAdd(myItem);
                    if (!myItem.func_190926_b()) {
                        ais.setStackSize(ais.getStackSize() - myItem.func_190916_E());
                    }
                    ais = Platform.poweredExtraction(this.getPowerSource(), this.getCellInventory(), ais, this.getActionSource());
                    if (ais != null) {
                        adp.addItems(ais.createItemStack());
                    }
                    break;
                }
                break;
            }
            case ROLL_DOWN: {
                if (this.getPowerSource() == null || this.getCellInventory() == null) {
                    return;
                }
                final int releaseQty = 1;
                final ItemStack isg = player.field_71071_by.func_70445_o();
                if (!isg.func_190926_b()) {
                    IAEItemStack ais2 = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createStack(isg);
                    ais2.setStackSize(1L);
                    final IAEItemStack extracted = ais2.copy();
                    ais2 = Platform.poweredInsert(this.getPowerSource(), this.getCellInventory(), ais2, this.getActionSource());
                    if (ais2 == null) {
                        final InventoryAdaptor ia = new AdaptorItemHandler((IItemHandler)new WrapperCursorItemHandler(player.field_71071_by));
                        final ItemStack fail = ia.removeItems(1, extracted.getDefinition(), null);
                        if (fail.func_190926_b()) {
                            this.getCellInventory().extractItems(extracted, Actionable.MODULATE, this.getActionSource());
                        }
                        this.updateHeld(player);
                    }
                    break;
                }
                break;
            }
            case ROLL_UP:
            case PICKUP_SINGLE: {
                if (this.getPowerSource() == null || this.getCellInventory() == null) {
                    return;
                }
                if (slotItem != null) {
                    int liftQty = 1;
                    final ItemStack item = player.field_71071_by.func_70445_o();
                    if (!item.func_190926_b()) {
                        if (item.func_190916_E() >= item.func_77976_d()) {
                            liftQty = 0;
                        }
                        if (!Platform.itemComparisons().isSameItem(slotItem.getDefinition(), item)) {
                            liftQty = 0;
                        }
                    }
                    if (liftQty > 0) {
                        IAEItemStack ais3 = slotItem.copy();
                        ais3.setStackSize(1L);
                        ais3 = Platform.poweredExtraction(this.getPowerSource(), this.getCellInventory(), ais3, this.getActionSource());
                        if (ais3 != null) {
                            final InventoryAdaptor ia2 = new AdaptorItemHandler((IItemHandler)new WrapperCursorItemHandler(player.field_71071_by));
                            final ItemStack fail2 = ia2.addItems(ais3.createItemStack());
                            if (!fail2.func_190926_b()) {
                                this.getCellInventory().injectItems(ais3, Actionable.MODULATE, this.getActionSource());
                            }
                            this.updateHeld(player);
                        }
                    }
                    break;
                }
                break;
            }
            case PICKUP_OR_SET_DOWN: {
                if (this.getPowerSource() == null || this.getCellInventory() == null) {
                    return;
                }
                if (!player.field_71071_by.func_70445_o().func_190926_b()) {
                    IAEItemStack ais2 = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createStack(player.field_71071_by.func_70445_o());
                    ais2 = Platform.poweredInsert(this.getPowerSource(), this.getCellInventory(), ais2, this.getActionSource());
                    if (ais2 != null) {
                        player.field_71071_by.func_70437_b(ais2.createItemStack());
                    }
                    else {
                        player.field_71071_by.func_70437_b(ItemStack.field_190927_a);
                    }
                    this.updateHeld(player);
                    break;
                }
                if (slotItem != null) {
                    IAEItemStack ais2 = slotItem.copy();
                    ais2.setStackSize(ais2.getDefinition().func_77976_d());
                    ais2 = Platform.poweredExtraction(this.getPowerSource(), this.getCellInventory(), ais2, this.getActionSource());
                    if (ais2 != null) {
                        player.field_71071_by.func_70437_b(ais2.createItemStack());
                    }
                    else {
                        player.field_71071_by.func_70437_b(ItemStack.field_190927_a);
                    }
                    this.updateHeld(player);
                    break;
                }
                break;
            }
            case SPLIT_OR_PLACE_SINGLE: {
                if (this.getPowerSource() == null || this.getCellInventory() == null) {
                    return;
                }
                if (!player.field_71071_by.func_70445_o().func_190926_b()) {
                    IAEItemStack ais2 = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createStack(player.field_71071_by.func_70445_o());
                    ais2.setStackSize(1L);
                    ais2 = Platform.poweredInsert(this.getPowerSource(), this.getCellInventory(), ais2, this.getActionSource());
                    if (ais2 == null) {
                        final ItemStack is2 = player.field_71071_by.func_70445_o();
                        is2.func_190920_e(is2.func_190916_E() - 1);
                        if (is2.func_190916_E() <= 0) {
                            player.field_71071_by.func_70437_b(ItemStack.field_190927_a);
                        }
                        this.updateHeld(player);
                    }
                    break;
                }
                if (slotItem != null) {
                    IAEItemStack ais2 = slotItem.copy();
                    final long maxSize = ais2.getDefinition().func_77976_d();
                    ais2.setStackSize(maxSize);
                    ais2 = this.getCellInventory().extractItems(ais2, Actionable.SIMULATE, this.getActionSource());
                    if (ais2 != null) {
                        final long stackSize = Math.min(maxSize, ais2.getStackSize());
                        ais2.setStackSize(stackSize + 1L >> 1);
                        ais2 = Platform.poweredExtraction(this.getPowerSource(), this.getCellInventory(), ais2, this.getActionSource());
                    }
                    if (ais2 != null) {
                        player.field_71071_by.func_70437_b(ais2.createItemStack());
                    }
                    else {
                        player.field_71071_by.func_70437_b(ItemStack.field_190927_a);
                    }
                    this.updateHeld(player);
                    break;
                }
                break;
            }
            case CREATIVE_DUPLICATE: {
                if (player.field_71075_bZ.field_75098_d && slotItem != null) {
                    final ItemStack is3 = slotItem.createItemStack();
                    is3.func_190920_e(is3.func_77976_d());
                    player.field_71071_by.func_70437_b(is3);
                    this.updateHeld(player);
                    break;
                }
                break;
            }
            case MOVE_REGION: {
                if (this.getPowerSource() == null || this.getCellInventory() == null) {
                    return;
                }
                if (slotItem != null) {
                    final int playerInv = 36;
                    for (int slotNum = 0; slotNum < 36; ++slotNum) {
                        IAEItemStack ais3 = slotItem.copy();
                        ItemStack myItem2 = ais3.createItemStack();
                        ais3.setStackSize(myItem2.func_77976_d());
                        final InventoryAdaptor adp2 = InventoryAdaptor.getAdaptor((EntityPlayer)player);
                        myItem2.func_190920_e((int)ais3.getStackSize());
                        myItem2 = adp2.simulateAdd(myItem2);
                        if (!myItem2.func_190926_b()) {
                            ais3.setStackSize(ais3.getStackSize() - myItem2.func_190916_E());
                        }
                        ais3 = Platform.poweredExtraction(this.getPowerSource(), this.getCellInventory(), ais3, this.getActionSource());
                        if (ais3 == null) {
                            return;
                        }
                        adp2.addItems(ais3.createItemStack());
                    }
                    break;
                }
                break;
            }
        }
    }
    
    protected void updateHeld(final EntityPlayerMP p) {
        if (Platform.isServer()) {
            try {
                NetworkHandler.instance().sendTo(new PacketInventoryAction(InventoryAction.UPDATE_HAND, 0, AEItemStack.fromItemStack(p.field_71071_by.func_70445_o())), p);
            }
            catch (final IOException e) {
                AELog.debug(e);
            }
        }
    }
    
    protected ItemStack transferStackToContainer(final ItemStack input) {
        return this.shiftStoreItem(input);
    }
    
    private ItemStack shiftStoreItem(final ItemStack input) {
        if (this.getPowerSource() == null || this.getCellInventory() == null) {
            return input;
        }
        final IAEItemStack ais = Platform.poweredInsert(this.getPowerSource(), this.getCellInventory(), AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createStack(input), this.getActionSource());
        if (ais == null) {
            return ItemStack.field_190927_a;
        }
        return ais.createItemStack();
    }
    
    private void updateSlot(final Slot clickSlot) {
        this.func_75142_b();
    }
    
    private void sendCustomName() {
        if (!this.sentCustomName) {
            this.sentCustomName = true;
            if (Platform.isServer()) {
                ICustomNameObject name = null;
                if (this.part instanceof ICustomNameObject) {
                    name = (ICustomNameObject)this.part;
                }
                if (this.tileEntity instanceof ICustomNameObject) {
                    name = (ICustomNameObject)this.tileEntity;
                }
                if (this.obj instanceof ICustomNameObject) {
                    name = (ICustomNameObject)this.obj;
                }
                if (this instanceof ICustomNameObject) {
                    name = (ICustomNameObject)this;
                }
                if (name != null) {
                    if (name.hasCustomInventoryName()) {
                        this.setCustomName(name.getCustomInventoryName());
                    }
                    if (this.getCustomName() != null) {
                        try {
                            NetworkHandler.instance().sendTo(new PacketValueConfig("CustomName", this.getCustomName()), (EntityPlayerMP)this.getInventoryPlayer().field_70458_d);
                        }
                        catch (final IOException e) {
                            AELog.debug(e);
                        }
                    }
                }
            }
        }
    }
    
    public void swapSlotContents(final int slotA, final int slotB) {
        final Slot a = this.func_75139_a(slotA);
        final Slot b = this.func_75139_a(slotB);
        if (a == null || b == null) {
            return;
        }
        final ItemStack isA = a.func_75211_c();
        final ItemStack isB = b.func_75211_c();
        if (isA.func_190926_b() && isB.func_190926_b()) {
            return;
        }
        if (!isA.func_190926_b() && !a.func_82869_a(this.getInventoryPlayer().field_70458_d)) {
            return;
        }
        if (!isB.func_190926_b() && !b.func_82869_a(this.getInventoryPlayer().field_70458_d)) {
            return;
        }
        if (!isB.func_190926_b() && !a.func_75214_a(isB)) {
            return;
        }
        if (!isA.func_190926_b() && !b.func_75214_a(isA)) {
            return;
        }
        ItemStack testA = isB.func_190926_b() ? ItemStack.field_190927_a : isB.func_77946_l();
        ItemStack testB = isA.func_190926_b() ? ItemStack.field_190927_a : isA.func_77946_l();
        if (!testA.func_190926_b() && testA.func_190916_E() > a.func_75219_a()) {
            if (!testB.func_190926_b()) {
                return;
            }
            final int totalA = testA.func_190916_E();
            testA.func_190920_e(a.func_75219_a());
            testB = testA.func_77946_l();
            testB.func_190920_e(totalA - testA.func_190916_E());
        }
        if (!testB.func_190926_b() && testB.func_190916_E() > b.func_75219_a()) {
            if (!testA.func_190926_b()) {
                return;
            }
            final int totalB = testB.func_190916_E();
            testB.func_190920_e(b.func_75219_a());
            testA = testB.func_77946_l();
            testA.func_190920_e(totalB - testA.func_190916_E());
        }
        a.func_75215_d(testA);
        b.func_75215_d(testB);
    }
    
    public void onUpdate(final String field, final Object oldValue, final Object newValue) {
    }
    
    public void onSlotChange(final Slot s) {
    }
    
    public boolean isValidForSlot(final Slot s, final ItemStack i) {
        return true;
    }
    
    public IMEInventoryHandler<IAEItemStack> getCellInventory() {
        return this.cellInv;
    }
    
    public void setCellInventory(final IMEInventoryHandler<IAEItemStack> cellInv) {
        this.cellInv = cellInv;
    }
    
    public String getCustomName() {
        return this.customName;
    }
    
    public void setCustomName(final String customName) {
        this.customName = customName;
    }
    
    public InventoryPlayer getInventoryPlayer() {
        return this.invPlayer;
    }
    
    public boolean isValidContainer() {
        return this.isContainerValid;
    }
    
    public void setValidContainer(final boolean isContainerValid) {
        this.isContainerValid = isContainerValid;
    }
    
    public ContainerOpenContext getOpenContext() {
        return this.openContext;
    }
    
    public void setOpenContext(final ContainerOpenContext openContext) {
        this.openContext = openContext;
    }
    
    public IEnergySource getPowerSource() {
        return this.powerSrc;
    }
    
    public void setPowerSource(final IEnergySource powerSrc) {
        this.powerSrc = powerSrc;
    }
}
