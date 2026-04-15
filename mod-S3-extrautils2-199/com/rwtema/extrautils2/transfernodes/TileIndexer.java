// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import net.minecraft.client.Minecraft;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.rwtema.extrautils2.compatibility.CompatClientHelper;
import net.minecraft.client.renderer.Tessellator;
import com.rwtema.extrautils2.utils.client.GLStateAttributes;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import net.minecraft.client.renderer.texture.TextureManager;
import javax.annotation.Nullable;
import net.minecraft.client.gui.inventory.GuiContainer;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.rwtema.extrautils2.compatibility.CompatHelper112;
import com.rwtema.extrautils2.gui.backend.IWidgetCustomJEIIngredient;
import com.rwtema.extrautils2.gui.backend.IWidgetClientNetwork;
import com.rwtema.extrautils2.gui.backend.WidgetClickBase;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import com.rwtema.extrautils2.gui.backend.WidgetCraftingMatrix;
import com.rwtema.extrautils2.gui.backend.DynamicWindow;
import com.google.common.collect.Lists;
import java.util.Comparator;
import java.util.TreeSet;
import com.rwtema.extrautils2.utils.datastructures.ItemRefComparator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.gui.backend.IWidgetClientTick;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import com.rwtema.extrautils2.gui.backend.WidgetRawData;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.gui.backend.WidgetScrollBar;
import com.rwtema.extrautils2.gui.backend.WidgetTextInput;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import java.util.Set;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import com.rwtema.extrautils2.itemhandler.InventoryHelper;
import gnu.trove.iterator.TObjectIntIterator;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import com.google.common.collect.Interner;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.google.common.collect.Interners;
import com.google.common.util.concurrent.Futures;
import com.google.common.base.Throwables;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.common.FMLCommonHandler;
import com.google.common.util.concurrent.FutureCallback;
import com.rwtema.extrautils2.utils.CapGetter;
import java.util.concurrent.Callable;
import net.minecraft.util.HttpUtil;
import com.rwtema.extrautils2.utils.blockaccess.ThreadSafeBlockAccess;
import net.minecraft.world.WorldServer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import java.util.LinkedList;
import net.minecraft.util.math.BlockPos;
import java.util.HashSet;
import com.rwtema.extrautils2.utils.PositionPool;
import net.minecraftforge.items.IItemHandlerModifiable;
import com.rwtema.extrautils2.itemhandler.PublicWrapper;
import java.util.ArrayList;
import net.minecraftforge.items.IItemHandler;
import com.google.common.util.concurrent.ListenableFuture;
import net.minecraftforge.items.ItemStackHandler;
import java.util.List;
import com.google.common.collect.HashMultimap;
import com.rwtema.extrautils2.utils.datastructures.ItemRef;
import gnu.trove.map.hash.TObjectIntHashMap;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import net.minecraft.util.ITickable;
import com.rwtema.extrautils2.tile.TilePower;

public class TileIndexer extends TilePower implements ITickable, IDynamicHandler, IPipeConnect
{
    public static final int COUNTDOWN_SINGLE = 10;
    public TObjectIntHashMap<ItemRef> countDownTotal;
    public HashMultimap<ItemRef, SidedPos> itemRefPosEntryHashMultimap;
    public List<SidedPos> positions;
    public TObjectIntHashMap<ItemRef> counts;
    public TObjectIntHashMap<ItemRef> countDown;
    public TObjectIntHashMap<ItemRef> orders;
    public ItemStackHandler stacks;
    public long positionsHash;
    public long itemsHash;
    public ListenableFuture<Runnable> submit;
    public boolean dirty;
    public ItemStackHandler returnStacks;
    private IItemHandler publicHandler;
    
    public TileIndexer() {
        this.countDownTotal = (TObjectIntHashMap<ItemRef>)new TObjectIntHashMap();
        this.itemRefPosEntryHashMultimap = (HashMultimap<ItemRef, SidedPos>)HashMultimap.create();
        this.positions = new ArrayList<SidedPos>();
        this.counts = (TObjectIntHashMap<ItemRef>)new TObjectIntHashMap();
        this.countDown = (TObjectIntHashMap<ItemRef>)new TObjectIntHashMap();
        this.orders = (TObjectIntHashMap<ItemRef>)new TObjectIntHashMap();
        this.stacks = this.registerNBT("stacks", new ItemStackHandler(9));
        this.returnStacks = this.registerNBT("return", new ItemStackHandler(9) {
            protected void onContentsChanged(final int slot) {
                TileIndexer.this.func_70296_d();
                TileIndexer.this.dirty = true;
            }
        });
        this.publicHandler = (IItemHandler)new PublicWrapper.Extract((IItemHandlerModifiable)this.returnStacks);
    }
    
    public void reload() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (!this.active || this.submit != null) {
            return;
        }
        final PositionPool pool = new PositionPool();
        final HashSet<BlockPos> alreadyChecking = new HashSet<BlockPos>();
        final LinkedList<BlockPos> toCheck = new LinkedList<BlockPos>();
        final BlockPos intern = pool.intern(this.field_174879_c);
        boolean adjacentPipe = false;
        final ArrayList<SidedPos> sides = new ArrayList<SidedPos>();
        alreadyChecking.add(intern);
        for (final EnumFacing facing : EnumFacing.values()) {
            final BlockPos offset = pool.offset(intern, facing);
            adjacentPipe = (adjacentPipe || TransferHelper.getPipe((IBlockAccess)this.field_145850_b, offset) != null);
            alreadyChecking.add(offset);
            toCheck.add(offset);
        }
        if (!adjacentPipe) {
            return;
        }
        final IBlockAccess world = (IBlockAccess)new ThreadSafeBlockAccess((WorldServer)this.field_145850_b);
        Futures.addCallback((ListenableFuture)(this.submit = (ListenableFuture<Runnable>)HttpUtil.field_180193_a.submit((Callable)new Callable<Runnable>() {
            @Override
            public Runnable call() throws Exception {
                long hash = alreadyChecking.hashCode() * 31 + toCheck.hashCode();
                BlockPos pos1;
                while ((pos1 = toCheck.poll()) != null) {
                    if (!TileIndexer.this.active || TileIndexer.this.func_145837_r()) {
                        return null;
                    }
                    hash = hash * 31L + pos1.hashCode() + 1L;
                    final IPipe pipe = TransferHelper.getPipe(world, pos1);
                    if (pipe == null) {
                        continue;
                    }
                    hash = hash * 31L + pipe.hashCode();
                    for (final EnumFacing facing : EnumFacing.values()) {
                        if (pipe.hasCapability(world, pos1, facing, CapGetter.ItemHandler)) {
                            sides.add(new SidedPos(pos1, facing));
                            hash = (hash * 31L + pos1.hashCode()) * 31L + facing.ordinal();
                        }
                        final BlockPos offset = pool.offset(pos1, facing);
                        if (!alreadyChecking.contains(offset)) {
                            hash = hash * 31L + facing.ordinal();
                            final IPipe otherPipe = TransferHelper.getPipe(world, offset);
                            if (otherPipe != null && ((pipe.canOutput(world, pos1, facing, null) && otherPipe.canInput(world, offset, facing.func_176734_d())) || (pipe.canInput(world, pos1, facing) && otherPipe.canOutput(world, offset, facing.func_176734_d(), null)))) {
                                hash = hash * 31L + offset.hashCode();
                                alreadyChecking.add(offset);
                                toCheck.add(offset);
                            }
                        }
                    }
                }
                final long finalHash = hash;
                return () -> {
                    final Object val$sides = sides;
                    TileIndexer.this.process(sides, finalHash);
                };
            }
        })), (FutureCallback)new FutureCallback<Runnable>() {
            public void onSuccess(final Runnable result) {
                if (result != null) {
                    FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(result);
                }
                TileIndexer.this.submit = null;
            }
            
            public void onFailure(@Nonnull final Throwable t) {
                FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                    throw Throwables.propagate(t);
                });
                TileIndexer.this.submit = null;
            }
        });
    }
    
    private void process(final List<SidedPos> sidedPositions, final long finalHash) {
        if (this.positionsHash == finalHash) {
            return;
        }
        this.positionsHash = finalHash;
        this.process(sidedPositions);
    }
    
    private void process(final List<SidedPos> sidedPositions) {
        long h = 0L;
        if (!this.isLoaded() || this.field_145850_b.field_72995_K) {
            return;
        }
        final HashMultimap<ItemRef, SidedPos> itemRefPosEntryHashMultimap = (HashMultimap<ItemRef, SidedPos>)HashMultimap.create();
        final TObjectIntHashMap<ItemRef> counts = (TObjectIntHashMap<ItemRef>)new TObjectIntHashMap();
        final Interner<ItemRef> interner = (Interner<ItemRef>)Interners.newStrongInterner();
        for (final ItemRef itemRef : this.counts.keySet()) {
            interner.intern((Object)itemRef);
        }
        final HashSet<IItemHandler> processedHandlers = new HashSet<IItemHandler>();
        for (final SidedPos sidedPos : sidedPositions) {
            final IPipe pipe = TransferHelper.getPipe((IBlockAccess)this.field_145850_b, sidedPos.pos);
            if (pipe == null) {
                continue;
            }
            final IItemHandler handler = pipe.getCapability((IBlockAccess)this.field_145850_b, sidedPos.pos, sidedPos.side, CapGetter.ItemHandler);
            if (handler == null) {
                continue;
            }
            if (processedHandlers.contains(handler)) {
                continue;
            }
            processedHandlers.add(handler);
            h = h * 31L + sidedPos.hashCode();
            h = h * 31L + handler.getSlots();
            for (int i = 0; i < handler.getSlots(); ++i) {
                final ItemStack stack = handler.extractItem(i, 64, true);
                if (!StackHelper.isNull(stack)) {
                    final ItemRef itemRef2 = (ItemRef)interner.intern((Object)ItemRef.wrap(stack));
                    if (itemRef2 != ItemRef.NULL) {
                        itemRefPosEntryHashMultimap.put((Object)itemRef2, (Object)sidedPos);
                        counts.adjustOrPutValue((Object)itemRef2, StackHelper.getStacksize(stack), StackHelper.getStacksize(stack));
                        h = h * 31L + i;
                        h = h * 31L + itemRef2.hashCode();
                        h = h * 31L + StackHelper.getStacksize(stack);
                    }
                }
            }
        }
        this.positions = sidedPositions;
        this.itemRefPosEntryHashMultimap = itemRefPosEntryHashMultimap;
        this.counts = counts;
        this.itemsHash = h;
    }
    
    @Override
    public void onPowerChanged() {
        if (!this.active && this.submit != null) {
            this.submit.cancel(true);
        }
    }
    
    public IItemHandler getItemHandler(final EnumFacing facing) {
        return this.publicHandler;
    }
    
    public float getPower() {
        return 8.0f;
    }
    
    public void func_73660_a() {
        if (this.itemRefPosEntryHashMultimap == null || this.field_145850_b.func_82737_E() % 200L == 0L) {
            this.reload();
        }
        if (!this.countDown.isEmpty()) {
            final TObjectIntIterator<ItemRef> iterator = (TObjectIntIterator<ItemRef>)this.countDown.iterator();
            while (iterator.hasNext()) {
                iterator.advance();
                int value = iterator.value();
                if (--value == 0) {
                    final ItemRef key = (ItemRef)iterator.key();
                    final int i = this.orders.get((Object)key);
                    if (i <= 0) {
                        iterator.remove();
                        this.orders.remove((Object)key);
                    }
                    else if (i == 1) {
                        iterator.remove();
                        this.orders.remove((Object)key);
                        this.retrieve(key, 1);
                        this.dirty = true;
                    }
                    else {
                        if (i <= 1) {
                            continue;
                        }
                        if (this.retrieve(key, 1)) {
                            iterator.setValue(Math.max(10, this.countDownTotal.get((Object)key)));
                            this.orders.put((Object)key, i - 1);
                        }
                        else {
                            iterator.remove();
                            this.countDownTotal.remove((Object)key);
                            this.orders.remove((Object)key);
                        }
                        this.dirty = true;
                    }
                }
                else {
                    iterator.setValue(value);
                }
            }
        }
        if (this.dirty) {
            this.process();
            this.reload();
        }
    }
    
    public void process() {
        this.process(this.positions);
    }
    
    private boolean retrieve(final ItemRef key, int order) {
        final HashMultimap<ItemRef, SidedPos> itemRefPosEntryHashMultimap = this.itemRefPosEntryHashMultimap;
        final Set<SidedPos> sidedPositions = itemRefPosEntryHashMultimap.get((Object)key);
        order = InventoryHelper.getMaxInsert((IItemHandler)this.stacks, key.createItemStack(order));
        if (order <= 0) {
            return false;
        }
        boolean inserted = false;
        final HashSet<IItemHandler> processedHandlers = new HashSet<IItemHandler>();
        for (final SidedPos sidedPos : sidedPositions) {
            IItemHandler handler;
            if (sidedPos.pos.equals((Object)this.field_174879_c)) {
                final TileEntity tileEntity = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(sidedPos.side));
                if (tileEntity == null) {
                    continue;
                }
                handler = CapGetter.ItemHandler.getInterface((ICapabilityProvider)tileEntity, sidedPos.side.func_176734_d());
            }
            else {
                final IPipe pipe = TransferHelper.getPipe((IBlockAccess)this.field_145850_b, sidedPos.pos);
                if (pipe == null) {
                    continue;
                }
                handler = pipe.getCapability((IBlockAccess)this.field_145850_b, sidedPos.pos, sidedPos.side, CapGetter.ItemHandler);
            }
            if (handler != null) {
                if (!processedHandlers.add(handler)) {
                    continue;
                }
                for (int i = 0; i < handler.getSlots(); ++i) {
                    final ItemStack stack = handler.extractItem(i, order, true);
                    if (!StackHelper.isNull(stack)) {
                        if (key.equalsItemStack(stack)) {
                            final int toOrder = InventoryHelper.getMaxInsert((IItemHandler)this.stacks, stack);
                            if (toOrder == 0) {
                                return inserted;
                            }
                            inserted = true;
                            final ItemStack extracted = handler.extractItem(i, toOrder, false);
                            InventoryHelper.insert((IItemHandler)this.stacks, extracted, false);
                            order -= toOrder;
                            if (order <= 0) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return inserted;
    }
    
    public void order(final ItemRef ref, final boolean b, final int speed) {
        int order;
        if (b) {
            order = ref.getMaxStackSize();
        }
        else {
            order = 1;
        }
        if (this.orders.containsKey((Object)ref)) {
            final int i = this.orders.get((Object)ref);
            order = Math.min(order + i, ref.getMaxStackSize());
        }
        this.orders.put((Object)ref, order);
        int countdownSingle = 10 * speed;
        if (this.countDownTotal.containsKey((Object)ref)) {
            countdownSingle = Math.min(countdownSingle, this.countDownTotal.get((Object)ref));
        }
        if (this.countDown.get((Object)ref) <= 0) {
            this.countDown.put((Object)ref, countdownSingle);
        }
        this.countDownTotal.put((Object)ref, countdownSingle);
    }
    
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        this.positionsHash = 0L;
        this.process();
        this.reload();
        return new ContainerIndexer(this, player, 1);
    }
    
    public boolean forceConnect(final EnumFacing side) {
        return true;
    }
    
    public static class SidedPos
    {
        @Nonnull
        public final EnumFacing side;
        @Nonnull
        public final BlockPos pos;
        
        public SidedPos(@Nonnull final BlockPos pos, @Nonnull final EnumFacing side) {
            this.pos = pos;
            this.side = side;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final SidedPos sidedPos = (SidedPos)o;
            return this.side == sidedPos.side && this.pos.equals((Object)sidedPos.pos);
        }
        
        @Override
        public int hashCode() {
            return 31 * this.side.hashCode() + this.pos.hashCode();
        }
    }
    
    public static class ContainerIndexer extends DynamicContainerTile
    {
        static final int HORIZONTAL_SLOTS = 9;
        static final int VERTICAL_SLOTS = 4;
        public static JeiTextInterface textInterface;
        public final EntityPlayer player;
        private final int speed;
        private final WidgetTextInput widgetTextInput;
        public ArrayList<ItemRef> list;
        public WidgetItemRefButton mainButton;
        List<ItemRef> filteredList;
        String prevFilter;
        WidgetScrollBar scrollBar;
        private TileIndexer tileIndexer;
        
        protected ContainerIndexer() {
            super(new TileIndexer());
            this.list = new ArrayList<ItemRef>();
            this.filteredList = null;
            this.prevFilter = "";
            this.player = null;
            this.speed = 0;
            this.widgetTextInput = null;
        }
        
        public ContainerIndexer(final TileIndexer tileIndexer, final EntityPlayer player, final int speed) {
            super(tileIndexer);
            this.list = new ArrayList<ItemRef>();
            this.filteredList = null;
            this.prevFilter = "";
            this.player = player;
            this.speed = speed;
            this.addWidget(this.scrollBar = new WidgetScrollBar(170, 17, 72, 0, 0));
            this.addWidget(new WidgetRawData() {
                @Override
                public void addToDescription(final XUPacketBuffer packet) {
                    packet.writeBoolean(tileIndexer.active);
                }
                
                @Override
                public void handleDescriptionPacket(final XUPacketBuffer packet) {
                    tileIndexer.active = packet.readBoolean();
                }
            });
            this.crop();
            this.addTitle(Lang.translate("Indexer"));
            this.addWidget(this.widgetTextInput = new WidgetTextInput(this.width - 90 - 4, 4, 90, ContainerIndexer.textInterface.getFilterText()) {
                @Override
                protected void onValueChanged() {
                }
            });
            this.addWidgetClientTick(new IWidgetClientTick() {
                String prevValue = ContainerIndexer.textInterface.getFilterText();
                
                @SideOnly(Side.CLIENT)
                @Override
                public void updateClient() {
                    final String filterText = ContainerIndexer.textInterface.getFilterText();
                    if (this.prevValue.equals(filterText)) {
                        final String widgetTextInputText = ContainerIndexer.this.widgetTextInput.getText();
                        if (!widgetTextInputText.equals(filterText)) {
                            ContainerIndexer.textInterface.setFilterText(widgetTextInputText);
                            this.prevValue = filterText;
                            ContainerIndexer.this.filteredList = null;
                        }
                    }
                    else {
                        ContainerIndexer.this.widgetTextInput.setText(filterText);
                        this.prevValue = filterText;
                        ContainerIndexer.this.filteredList = null;
                    }
                }
            });
            this.addWidget(new WidgetRawData() {
                @Override
                public void addToDescription(final XUPacketBuffer packet) {
                    final TObjectIntHashMap<ItemRef> countDown = tileIndexer.countDown;
                    packet.writeInt(countDown.size());
                    countDown.forEachEntry((a, b) -> {
                        a.write(packet);
                        packet.writeInt(b);
                        packet.writeInt(Math.max(10, tileIndexer.countDownTotal.get((Object)a)));
                        return true;
                    });
                }
                
                @Override
                public void handleDescriptionPacket(final XUPacketBuffer packet) {
                    final int n = packet.readInt();
                    if (n == 0) {
                        if (!tileIndexer.countDown.isEmpty()) {
                            tileIndexer.countDown.clear();
                        }
                        return;
                    }
                    final TObjectIntHashMap<ItemRef> countDown = (TObjectIntHashMap<ItemRef>)new TObjectIntHashMap(n);
                    final TObjectIntHashMap<ItemRef> countDownTotal = (TObjectIntHashMap<ItemRef>)new TObjectIntHashMap(n);
                    for (int i = 0; i < n; ++i) {
                        final ItemRef ref = ItemRef.read(packet);
                        countDown.put((Object)ref, packet.readInt());
                        countDownTotal.put((Object)ref, packet.readInt());
                    }
                    tileIndexer.countDown = countDown;
                    tileIndexer.countDownTotal = countDownTotal;
                }
            });
            this.addWidget(new WidgetRawData() {
                long lastSentHash = 0L;
                
                @Override
                public void addToDescription(final XUPacketBuffer packet) {
                    if (tileIndexer.itemsHash == this.lastSentHash) {
                        packet.writeBoolean(true);
                        return;
                    }
                    tileIndexer.itemsHash = this.lastSentHash;
                    packet.writeBoolean(false);
                    final TObjectIntHashMap<ItemRef> counts = tileIndexer.counts;
                    packet.writeInt(counts.size());
                    final TObjectIntIterator<ItemRef> iterator = (TObjectIntIterator<ItemRef>)counts.iterator();
                    while (iterator.hasNext()) {
                        iterator.advance();
                        ((ItemRef)iterator.key()).write(packet);
                        packet.writeInt(iterator.value());
                    }
                }
                
                @Override
                public void handleDescriptionPacket(final XUPacketBuffer packet) {
                    if (packet.readBoolean()) {
                        return;
                    }
                    final TObjectIntHashMap<ItemRef> items = (TObjectIntHashMap<ItemRef>)new TObjectIntHashMap();
                    final TreeSet<ItemRef> refTreeSet = new TreeSet<ItemRef>(ItemRefComparator.names);
                    for (int n = packet.readInt(), i = 0; i < n; ++i) {
                        final ItemRef itemRef = ItemRef.read(packet);
                        refTreeSet.add(itemRef);
                        final int count = packet.readInt();
                        items.put((Object)itemRef, count);
                    }
                    tileIndexer.counts = items;
                    ContainerIndexer.this.list = Lists.newArrayList((Iterable)refTreeSet);
                    ContainerIndexer.this.filteredList = null;
                }
            });
            for (int yi = 0; yi < 4; ++yi) {
                for (int xi = 0; xi < 9; ++xi) {
                    final int i = yi * 9 + xi;
                    final WidgetItemRefButton w = new WidgetItemRefButton(i, 4 + xi * 18, 17 + yi * 18);
                    if (i == 0) {
                        this.mainButton = w;
                    }
                    this.addWidget(w);
                }
            }
            this.crop();
            final int left = (this.width - 162) / 2;
            final DynamicWindow sideWindow = new DynamicWindow(DynamicWindow.WindowSide.LEFT);
            final WidgetCraftingMatrix matrix = new WidgetCraftingMatrix(player, 4, 4, 3, 3);
            for (final IWidget widget : matrix.widgets) {
                this.addWidget(widget, sideWindow);
            }
            for (int xi2 = 0; xi2 < 9; ++xi2) {
                this.addWidget(new WidgetSlotItemHandler(tileIndexer.stacks, xi2, left + xi2 * 18, this.height) {
                    public boolean func_75214_a(final ItemStack stack) {
                        return false;
                    }
                });
            }
            for (int xi2 = 0; xi2 < 9; ++xi2) {
                this.addWidget(new WidgetSlotItemHandler((IItemHandler)tileIndexer.returnStacks, xi2, left + xi2 * 18, this.height + 27));
            }
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
            this.tileIndexer = tileIndexer;
        }
        
        static {
            ContainerIndexer.textInterface = new JeiTextInterface();
        }
        
        public static class JeiTextInterface
        {
            @Nonnull
            public String getFilterText() {
                return "";
            }
            
            public void setFilterText(@Nonnull final String text) {
            }
        }
        
        public class WidgetItemRefButton extends WidgetClickBase implements IWidgetClientNetwork, IWidgetCustomJEIIngredient
        {
            private final int i;
            
            public WidgetItemRefButton(final int i, final int x, final int y) {
                super(x, y, 18, 18);
                this.i = i;
            }
            
            @SideOnly(Side.CLIENT)
            public ItemRef getRef() {
                if (!ContainerIndexer.this.tileIndexer.active) {
                    return ItemRef.NULL;
                }
                final int j = this.i + ContainerIndexer.this.scrollBar.scrollValue * 9;
                if (j < 0) {
                    return ItemRef.NULL;
                }
                final List<ItemRef> list = ContainerIndexer.this.list;
                final String filterText = ContainerIndexer.this.widgetTextInput.getText().toLowerCase();
                if (!ContainerIndexer.this.prevFilter.equals(filterText) || ContainerIndexer.this.filteredList == null) {
                    ContainerIndexer.this.prevFilter = filterText;
                    if (filterText.equals("")) {
                        ContainerIndexer.this.filteredList = list;
                    }
                    else {
                        final String[] split = filterText.split(" ");
                        ContainerIndexer.this.filteredList = list.stream().filter(s -> {
                            final ItemStack itemStack = s.createItemStack(1);
                            if (StackHelper.isNull(itemStack)) {
                                return false;
                            }
                            else {
                                final List<String> tooltip = CompatHelper112.getTooltip(itemStack, ContainerIndexer.this.player, false);
                                final int length = split.length;
                                int i = 0;
                            Label_0040_1:
                                while (i < length) {
                                    final String s2 = split[i];
                                    tooltip.iterator();
                                    final Iterator iterator;
                                    while (iterator.hasNext()) {
                                        final String s3 = iterator.next();
                                        if (s3.toLowerCase().contains(s2)) {
                                            ++i;
                                            continue Label_0040_1;
                                        }
                                    }
                                    return false;
                                }
                                return true;
                            }
                        }).collect((Collector<? super Object, ?, List<ItemRef>>)Collectors.toList());
                    }
                    ContainerIndexer.this.scrollBar.setValues(0, Math.max(0, ContainerIndexer.this.filteredList.size() / 9 - 4 + 1));
                }
                if (j < ContainerIndexer.this.filteredList.size()) {
                    return ContainerIndexer.this.filteredList.get(j);
                }
                return ItemRef.NULL;
            }
            
            @Override
            public void receiveClientPacket(final XUPacketBuffer buffer) {
                final ItemRef read = ItemRef.read(buffer);
                if (read == ItemRef.NULL) {
                    return;
                }
                final boolean b = buffer.readBoolean();
                ContainerIndexer.this.tileIndexer.order(read, b, ContainerIndexer.this.speed);
            }
            
            @Nullable
            @SideOnly(Side.CLIENT)
            @Override
            public XUPacketBuffer getPacketToSend(final int mouseButton) {
                final XUPacketBuffer pkt = new XUPacketBuffer();
                final ItemRef ref = this.getRef();
                if (ref == ItemRef.NULL) {
                    return null;
                }
                ref.write(pkt);
                pkt.writeBoolean(GuiContainer.func_146272_n());
                return pkt;
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                final ItemRef ref = this.getRef();
                if (ref != ItemRef.NULL) {
                    final int i = ContainerIndexer.this.tileIndexer.counts.get((Object)ref);
                    final String s = (i <= 0) ? "0" : ("" + i);
                    GlStateManager.func_179145_e();
                    RenderHelper.func_74520_c();
                    gui.renderSmallStackText(ref.createItemStack(1), s, guiLeft + this.getX() + 1, guiTop + this.getY() + 1);
                    RenderHelper.func_74518_a();
                    GlStateManager.func_179140_f();
                }
                float t;
                if (ContainerIndexer.this.tileIndexer.active) {
                    final int i2 = ContainerIndexer.this.tileIndexer.countDown.get((Object)ref);
                    if (i2 <= 0) {
                        return;
                    }
                    final float j = (float)Math.max(10, ContainerIndexer.this.tileIndexer.countDownTotal.get((Object)ref));
                    t = i2 / j % 1.0f;
                }
                else {
                    t = 1.0f;
                }
                if (t <= 0.0f) {
                    return;
                }
                final GLStateAttributes states = GLStateAttributes.loadStates();
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b((float)(guiLeft + this.getX()), (float)(guiTop + this.getY()), 300.0f);
                GlStateManager.func_179147_l();
                GlStateManager.func_179097_i();
                GlStateManager.func_179118_c();
                GlStateManager.func_179090_x();
                GlStateManager.func_179120_a(770, 771, 1, 0);
                GlStateManager.func_179131_c(0.0f, 0.0f, 0.0f, 0.5f);
                final Tessellator instance = Tessellator.func_178181_a();
                final IVertexBuffer tess = CompatClientHelper.wrap(instance.func_178180_c());
                tess.begin(7, DefaultVertexFormats.field_181705_e);
                final double angle = 1.5707963267948966 + t * 3.141592653589793 * 2.0;
                float dx = (float)Math.cos(angle);
                float dy = (float)Math.sin(angle);
                final float adx = Math.abs(dx);
                final float ady = Math.abs(dy);
                if (adx < ady) {
                    dx /= ady;
                    dy = Math.signum(dy);
                }
                else {
                    dy /= adx;
                    dx = Math.signum(dx);
                }
                dx = (1.0f + dx) / 2.0f * 18.0f;
                dy = 18.0f - (1.0f + dy) / 2.0f * 18.0f;
                if (t <= 0.125) {
                    tess.pos(9.0, 0.0, 0.0).endVertex();
                    tess.pos(dx, dy, 0.0).endVertex();
                    tess.pos(dx, dy, 0.0).endVertex();
                    tess.pos(9.0, 9.0, 0.0).endVertex();
                }
                else if (t <= 0.375) {
                    tess.pos(dx, dy, 0.0).endVertex();
                    tess.pos(9.0, 9.0, 0.0).endVertex();
                    tess.pos(9.0, 0.0, 0.0).endVertex();
                    tess.pos(0.0, 0.0, 0.0).endVertex();
                }
                else if (t <= 0.625) {
                    tess.pos(0.0, 18.0, 0.0).endVertex();
                    tess.pos(9.0, 9.0, 0.0).endVertex();
                    tess.pos(9.0, 0.0, 0.0).endVertex();
                    tess.pos(0.0, 0.0, 0.0).endVertex();
                    tess.pos(dx, dy, 0.0).endVertex();
                    tess.pos(9.0, 9.0, 0.0).endVertex();
                    tess.pos(9.0, 9.0, 0.0).endVertex();
                    tess.pos(0.0, 18.0, 0.0).endVertex();
                }
                else if (t <= 0.875) {
                    tess.pos(0.0, 18.0, 0.0).endVertex();
                    tess.pos(9.0, 9.0, 0.0).endVertex();
                    tess.pos(9.0, 0.0, 0.0).endVertex();
                    tess.pos(0.0, 0.0, 0.0).endVertex();
                    tess.pos(0.0, 18.0, 0.0).endVertex();
                    tess.pos(18.0, 18.0, 0.0).endVertex();
                    tess.pos(dx, dy, 0.0).endVertex();
                    tess.pos(9.0, 9.0, 0.0).endVertex();
                }
                else if (t <= 1.0f) {
                    tess.pos(0.0, 18.0, 0.0).endVertex();
                    tess.pos(9.0, 9.0, 0.0).endVertex();
                    tess.pos(9.0, 0.0, 0.0).endVertex();
                    tess.pos(0.0, 0.0, 0.0).endVertex();
                    tess.pos(0.0, 18.0, 0.0).endVertex();
                    tess.pos(18.0, 18.0, 0.0).endVertex();
                    tess.pos(18.0, 0.0, 0.0).endVertex();
                    tess.pos(9.0, 9.0, 0.0).endVertex();
                    tess.pos(18.0, 0.0, 0.0).endVertex();
                    tess.pos(dx, dy, 0.0).endVertex();
                    tess.pos(dx, dy, 0.0).endVertex();
                    tess.pos(9.0, 9.0, 0.0).endVertex();
                }
                else {
                    tess.pos(0.0, 18.0, 0.0).endVertex();
                    tess.pos(18.0, 18.0, 0.0).endVertex();
                    tess.pos(18.0, 0.0, 0.0).endVertex();
                    tess.pos(0.0, 0.0, 0.0).endVertex();
                }
                instance.func_78381_a();
                GlStateManager.func_179098_w();
                GlStateManager.func_179141_d();
                GlStateManager.func_179084_k();
                GlStateManager.func_179121_F();
                states.restore();
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public List<String> getToolTip() {
                final ItemRef ref = this.getRef();
                if (ref == ItemRef.NULL) {
                    return null;
                }
                final ItemStack itemStack = ref.createItemStack(1);
                if (StackHelper.isNull(itemStack)) {
                    return null;
                }
                return CompatHelper112.getTooltip(itemStack, ContainerIndexer.this.player, Minecraft.func_71410_x().field_71474_y.field_82882_x);
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                gui.drawSlotBackground(guiLeft + this.getX(), guiTop + this.getY());
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public Object getJEIIngredient() {
                final ItemRef ref = this.getRef();
                return ref.createItemStack(1);
            }
        }
    }
}
