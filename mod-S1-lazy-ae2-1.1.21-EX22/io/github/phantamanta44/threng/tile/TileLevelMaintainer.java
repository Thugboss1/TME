// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.tile;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import java.util.Objects;
import io.github.phantamanta44.libnine.util.math.MathUtils;
import net.minecraftforge.items.IItemHandlerModifiable;
import io.github.phantamanta44.libnine.util.data.ISerializable;
import appeng.api.networking.IGrid;
import net.minecraft.client.gui.GuiScreen;
import io.github.phantamanta44.threng.client.gui.GuiLevelMaintainer;
import net.minecraft.client.Minecraft;
import io.github.phantamanta44.libnine.util.data.ByteUtils;
import appeng.api.storage.IMEInventory;
import appeng.util.Platform;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.networking.energy.IEnergySource;
import appeng.api.config.Actionable;
import appeng.api.networking.crafting.ICraftingLink;
import com.google.common.collect.ImmutableSet;
import appeng.api.storage.IStorageChannel;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.data.IItemList;
import appeng.api.storage.data.IAEStack;
import appeng.util.item.AEItemStack;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.api.networking.storage.IStorageGrid;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.networking.crafting.ICraftingGrid;
import appeng.api.networking.GridFlags;
import io.github.phantamanta44.threng.ThrEngConfig;
import appeng.me.helpers.AENetworkProxy;
import io.github.phantamanta44.threng.block.BlockMachine;
import net.minecraft.item.ItemStack;
import java.util.Arrays;
import javax.annotation.Nullable;
import appeng.api.networking.storage.IStackWatcher;
import io.github.phantamanta44.threng.util.ThrEngCraftingTracker;
import io.github.phantamanta44.libnine.util.data.serialization.AutoSerialize;
import io.github.phantamanta44.libnine.tile.RegisterTile;
import appeng.api.networking.crafting.ICraftingRequester;
import appeng.api.networking.storage.IStackWatcherHost;
import io.github.phantamanta44.threng.tile.base.TileNetworkDevice;

@RegisterTile("threng")
public class TileLevelMaintainer extends TileNetworkDevice implements IStackWatcherHost, ICraftingRequester
{
    public static final int REQ_COUNT = 5;
    @AutoSerialize
    private final InventoryRequest requests;
    @AutoSerialize
    private final ThrEngCraftingTracker crafter;
    @Nullable
    private IStackWatcher watcher;
    private final long[] knownCounts;
    private int sleepTicks;
    
    public TileLevelMaintainer() {
        this.requests = new InventoryRequest(this);
        this.crafter = new ThrEngCraftingTracker((ICraftingRequester)this, 5);
        this.knownCounts = new long[5];
        this.sleepTicks = 0;
        this.markRequiresSync();
        Arrays.fill(this.knownCounts, -1L);
    }
    
    public InventoryRequest getRequestInventory() {
        return this.requests;
    }
    
    @Nullable
    protected ItemStack getNetworkRepresentation() {
        return BlockMachine.Type.LEVEL_MAINTAINER.newStack(1);
    }
    
    protected void initProxy(final AENetworkProxy proxy) {
        if (ThrEngConfig.networkDevices.levelMaintainerIdlePower > 0.0) {
            proxy.setIdlePowerUsage(ThrEngConfig.networkDevices.levelMaintainerIdlePower);
        }
        proxy.setFlags(new GridFlags[] { GridFlags.REQUIRE_CHANNEL });
    }
    
    protected void tick() {
        if (!this.field_145850_b.field_72995_K) {
            this.aeGrid().ifPresent(grid -> {
                if (this.sleepTicks <= 0) {
                    boolean workDone = false;
                    final ICraftingGrid crafting = (ICraftingGrid)grid.getCache((Class)ICraftingGrid.class);
                    for (int i = 0; i < 5; ++i) {
                        if (this.requests.isRequesting(i)) {
                            if (this.knownCounts[i] == -1L) {
                                final IAEItemStack stack = (IAEItemStack)((IStorageGrid)grid.getCache((Class)IStorageGrid.class)).getInventory(AEApi.instance().storage().getStorageChannel((Class)IItemStorageChannel.class)).getStorageList().findPrecise((IAEStack)AEItemStack.fromItemStack(this.requests.getStackInSlot(i)));
                                this.knownCounts[i] = ((stack == null) ? 0L : stack.getStackSize());
                                workDone = true;
                            }
                            if (this.crafter.isSlotOpen(i)) {
                                final long toCraft = this.requests.computeDelta(i, this.knownCounts[i]);
                                if (toCraft > 0L && this.crafter.requestCrafting(i, this.requests.request(i, toCraft), this.func_145831_w(), grid, crafting, this.actionSource)) {
                                    workDone = true;
                                }
                            }
                        }
                    }
                    if (workDone) {
                        this.setDirty();
                        this.sleepTicks = ThrEngConfig.networkDevices.levelMaintainerSleepActive;
                    }
                    else {
                        this.sleepTicks = ThrEngConfig.networkDevices.levelMaintainerSleepPassive;
                    }
                }
                else {
                    --this.sleepTicks;
                }
            });
        }
    }
    
    public void updateWatcher(final IStackWatcher watcher) {
        this.watcher = watcher;
        this.resetWatcher();
    }
    
    private void resetWatcher() {
        if (this.watcher != null) {
            this.watcher.reset();
            this.requests.populateWatcher(this.watcher);
        }
    }
    
    private void clearIndex(final int index) {
        this.knownCounts[index] = -1L;
        this.resetWatcher();
    }
    
    public void onStackChange(final IItemList<?> items, final IAEStack<?> stack, final IAEStack<?> delta, final IActionSource actionSource, final IStorageChannel<?> channel) {
        for (int i = 0; i < 5; ++i) {
            if (this.requests.matches(i, (IAEItemStack)delta)) {
                this.knownCounts[i] = ((stack == null) ? 0L : stack.getStackSize());
            }
        }
    }
    
    public ImmutableSet<ICraftingLink> getRequestedJobs() {
        return this.crafter.getRequestedJobs();
    }
    
    public IAEItemStack injectCraftedItems(final ICraftingLink link, final IAEItemStack stack, final Actionable mode) {
        return this.aeGrid().map(grid -> (IAEItemStack)Platform.poweredInsert((IEnergySource)grid.getCache((Class)IEnergyGrid.class), (IMEInventory)((IStorageGrid)grid.getCache((Class)IStorageGrid.class)).getInventory(AEApi.instance().storage().getStorageChannel((Class)IItemStorageChannel.class)), (IAEStack)stack, this.actionSource)).orElse(stack);
    }
    
    public void jobStateChange(final ICraftingLink link) {
        if (this.crafter.onJobStateChange(link)) {
            this.setDirty();
        }
    }
    
    public void onTileSyncPacket(final ByteUtils.Reader data) {
        super.onTileSyncPacket(data);
        final GuiScreen gui = Minecraft.func_71410_x().field_71462_r;
        if (gui instanceof GuiLevelMaintainer) {
            ((GuiLevelMaintainer)gui).updateTextBoxes(this.requests);
        }
    }
    
    static /* synthetic */ void access$000(final TileLevelMaintainer x0) {
        x0.setDirty();
    }
    
    static /* synthetic */ void access$200(final TileLevelMaintainer x0) {
        x0.setDirty();
    }
    
    static /* synthetic */ void access$300(final TileLevelMaintainer x0) {
        x0.setDirty();
    }
    
    static /* synthetic */ void access$400(final TileLevelMaintainer x0) {
        x0.setDirty();
    }
    
    public static class InventoryRequest implements ISerializable, IItemHandlerModifiable
    {
        private final TileLevelMaintainer owner;
        private final ItemStack[] requestStacks;
        private final long[] requestQtys;
        private final long[] requestBatches;
        
        InventoryRequest(final TileLevelMaintainer owner) {
            this.requestStacks = new ItemStack[5];
            this.requestQtys = new long[5];
            this.requestBatches = new long[5];
            this.owner = owner;
            Arrays.fill(this.requestStacks, ItemStack.field_190927_a);
            Arrays.fill(this.requestBatches, 1L);
        }
        
        public long getQuantity(final int index) {
            return this.requestQtys[index];
        }
        
        public void updateQuantity(final int index, final long quantity) {
            if (index >= 0 && index < 5) {
                if (quantity > 0L) {
                    if (!this.requestStacks[index].func_190926_b()) {
                        this.requestQtys[index] = quantity;
                        TileLevelMaintainer.access$000(this.owner);
                    }
                }
                else if (!this.requestStacks[index].func_190926_b()) {
                    this.requestStacks[index] = ItemStack.field_190927_a;
                    this.requestQtys[index] = 0L;
                    this.owner.clearIndex(index);
                    TileLevelMaintainer.access$200(this.owner);
                }
            }
        }
        
        public long getBatchSize(final int index) {
            return this.requestBatches[index];
        }
        
        public void updateBatchSize(final int index, final long quantity) {
            if (index >= 0 && index < 5 && quantity >= 0L) {
                this.requestBatches[index] = quantity;
                TileLevelMaintainer.access$300(this.owner);
            }
        }
        
        public boolean isRequesting(final int index) {
            return !this.requestStacks[index].func_190926_b();
        }
        
        boolean matches(final int index, final IAEItemStack stack) {
            return stack.isSameType(this.requestStacks[index]);
        }
        
        long computeDelta(final int index, final long existing) {
            return this.requestStacks[index].func_190926_b() ? 0L : MathUtils.clamp(this.requestQtys[index] - existing, 0L, this.requestBatches[index]);
        }
        
        IAEItemStack request(final int index, final long count) {
            final AEItemStack stack = Objects.requireNonNull(AEItemStack.fromItemStack(this.requestStacks[index]));
            stack.setStackSize(count);
            return (IAEItemStack)stack;
        }
        
        void populateWatcher(final IStackWatcher watcher) {
            for (int i = 0; i < 5; ++i) {
                if (!this.requestStacks[i].func_190926_b()) {
                    watcher.add((IAEStack)AEItemStack.fromItemStack(this.requestStacks[i]));
                }
            }
        }
        
        public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
            if (!this.owner.func_145831_w().field_72995_K) {
                this.requestStacks[slot] = stack;
                if (stack.func_190926_b()) {
                    this.requestQtys[slot] = 0L;
                }
                else {
                    this.requestQtys[slot] = stack.func_190916_E();
                    stack.func_190920_e(1);
                }
                this.owner.clearIndex(slot);
                TileLevelMaintainer.access$400(this.owner);
            }
        }
        
        public int getSlots() {
            return 5;
        }
        
        @Nonnull
        public ItemStack getStackInSlot(final int slot) {
            return this.requestStacks[slot];
        }
        
        @Nonnull
        public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
            throw new UnsupportedOperationException();
        }
        
        @Nonnull
        public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
            throw new UnsupportedOperationException();
        }
        
        public int getSlotLimit(final int slot) {
            return 1;
        }
        
        public void serBytes(final ByteUtils.Writer data) {
            for (int i = 0; i < 5; ++i) {
                data.writeItemStack(this.requestStacks[i]);
                if (!this.requestStacks[i].func_190926_b()) {
                    data.writeLong(this.requestQtys[i]);
                }
                data.writeLong(this.requestBatches[i]);
            }
        }
        
        public void deserBytes(final ByteUtils.Reader data) {
            for (int i = 0; i < 5; ++i) {
                this.requestStacks[i] = data.readItemStack();
                this.requestQtys[i] = (this.requestStacks[i].func_190926_b() ? 0L : data.readLong());
                this.requestBatches[i] = data.readLong();
            }
        }
        
        public void serNBT(final NBTTagCompound tag) {
            final NBTTagList dtoList = new NBTTagList();
            for (int i = 0; i < 5; ++i) {
                final NBTTagCompound dto = new NBTTagCompound();
                if (!this.requestStacks[i].func_190926_b()) {
                    dto.func_74782_a("Stack", (NBTBase)this.requestStacks[i].serializeNBT());
                    dto.func_74772_a("Count", this.requestQtys[i]);
                }
                dto.func_74772_a("Batch", this.requestBatches[i]);
                dtoList.func_74742_a((NBTBase)dto);
            }
            tag.func_74782_a("Requests", (NBTBase)dtoList);
        }
        
        public void deserNBT(final NBTTagCompound tag) {
            final NBTTagList dtoList = tag.func_150295_c("Requests", 10);
            for (int i = 0; i < 5; ++i) {
                final NBTTagCompound dto = dtoList.func_150305_b(i);
                if (dto.func_74764_b("Stack")) {
                    this.requestStacks[i] = new ItemStack(dto.func_74775_l("Stack"));
                    this.requestQtys[i] = dto.func_74763_f("Count");
                }
                else {
                    this.requestStacks[i] = ItemStack.field_190927_a;
                    this.requestQtys[i] = 0L;
                }
                this.requestBatches[i] = dto.func_74763_f("Batch");
            }
        }
    }
}
