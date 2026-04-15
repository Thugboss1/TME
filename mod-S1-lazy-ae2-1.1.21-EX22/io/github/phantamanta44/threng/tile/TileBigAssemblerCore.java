// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.tile;

import net.minecraft.nbt.NBTBase;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import io.github.phantamanta44.libnine.util.nbt.ChainingTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.stream.IntStream;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.BitSet;
import io.github.phantamanta44.libnine.util.data.ISerializable;
import appeng.api.networking.IGrid;
import io.github.phantamanta44.libnine.util.data.ByteUtils;
import appeng.util.Platform;
import net.minecraft.inventory.InventoryCrafting;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import appeng.api.networking.crafting.ICraftingMedium;
import appeng.api.networking.crafting.ICraftingProviderHelper;
import appeng.api.config.PowerMultiplier;
import appeng.api.config.Actionable;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkCraftingPatternChange;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEMonitor;
import net.minecraftforge.items.IItemHandlerModifiable;
import io.github.phantamanta44.threng.util.AppEngUtils;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.api.networking.storage.IStorageGrid;
import appeng.api.networking.energy.IEnergyGrid;
import io.github.phantamanta44.libnine.util.helper.InventoryUtils;
import io.github.phantamanta44.libnine.util.collection.Accrue;
import net.minecraft.util.text.ITextComponent;
import io.github.phantamanta44.threng.util.ThrEngTextStyles;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import net.minecraftforge.items.IItemHandler;
import appeng.api.networking.GridFlags;
import appeng.me.helpers.AENetworkProxy;
import java.util.Iterator;
import net.minecraft.block.properties.IProperty;
import io.github.phantamanta44.threng.block.BlockBigAssembler;
import io.github.phantamanta44.libnine.component.multiblock.MultiBlockConnectable;
import io.github.phantamanta44.threng.ThrEngConfig;
import io.github.phantamanta44.libnine.component.multiblock.MultiBlockType;
import io.github.phantamanta44.libnine.component.multiblock.IMultiBlockUnit;
import io.github.phantamanta44.threng.multiblock.ThrEngMultiBlocks;
import javax.annotation.Nullable;
import java.util.List;
import io.github.phantamanta44.libnine.util.TriBool;
import io.github.phantamanta44.libnine.capability.impl.L9AspectInventory;
import io.github.phantamanta44.libnine.util.data.serialization.IDatum;
import io.github.phantamanta44.libnine.util.data.serialization.AutoSerialize;
import io.github.phantamanta44.libnine.component.multiblock.MultiBlockCore;
import io.github.phantamanta44.libnine.tile.RegisterTile;
import io.github.phantamanta44.threng.tile.base.IDroppableInventory;
import appeng.api.networking.crafting.ICraftingProvider;
import io.github.phantamanta44.threng.tile.base.IBigAssemblerUnit;
import io.github.phantamanta44.threng.tile.base.TileAENetworked;

@RegisterTile("threng")
public class TileBigAssemblerCore extends TileAENetworked implements IBigAssemblerUnit, ICraftingProvider, IDroppableInventory
{
    @AutoSerialize
    private final MultiBlockCore<IBigAssemblerUnit> multiBlock;
    @AutoSerialize
    private final IDatum.OfInt cpuCount;
    @AutoSerialize
    private final L9AspectInventory craftingBuffer;
    @AutoSerialize(sync = false)
    private final L9AspectInventory outputBuffer;
    @AutoSerialize
    private final JobQueue jobQueue;
    @AutoSerialize
    private final IDatum.OfInt work;
    private TriBool clientCachedFormStatus;
    private boolean patternsDirty;
    @Nullable
    private List<TileBigAssemblerPatternStore> patternStoreCache;
    
    public TileBigAssemblerCore() {
        this.multiBlock = (MultiBlockCore<IBigAssemblerUnit>)new MultiBlockCore((IMultiBlockUnit)this, (MultiBlockType)ThrEngMultiBlocks.BIG_ASSEMBLER);
        this.cpuCount = IDatum.ofInt(0);
        this.craftingBuffer = (L9AspectInventory)new L9AspectInventory.Observable(ThrEngConfig.massAssembler.jobQueueSize * 9, (i, o, n) -> this.setDirty());
        this.outputBuffer = (L9AspectInventory)new L9AspectInventory.Observable(ThrEngConfig.massAssembler.jobQueueSize * 10, (i, o, n) -> this.setDirty());
        this.jobQueue = new JobQueue();
        this.work = IDatum.ofInt(0);
        this.clientCachedFormStatus = TriBool.NONE;
        this.patternsDirty = false;
        this.patternStoreCache = null;
        this.markRequiresSync();
        this.multiBlock.onFormationStatusChange(() -> {
            this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
            if (this.multiBlock.isFormed()) {
                int cpus = 0;
                this.multiBlock.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final MultiBlockConnectable comp = iterator.next();
                    if (((IBigAssemblerUnit)comp.getUnit()).getWorldPos().getBlockState().func_177229_b((IProperty)BlockBigAssembler.TYPE) == BlockBigAssembler.Type.MODULE_CPU) {
                        ++cpus;
                    }
                }
                this.cpuCount.setInt(cpus);
            }
            else {
                this.cpuCount.setInt(0);
            }
            this.patternStoreCache = null;
            this.notifyPatternUpdate();
            this.setDirty();
        });
    }
    
    @Override
    protected void initProxy(final AENetworkProxy proxy) {
        if (ThrEngConfig.massAssembler.idlePower > 0.0) {
            proxy.setIdlePowerUsage(ThrEngConfig.massAssembler.idlePower);
        }
        proxy.setFlags(new GridFlags[] { GridFlags.REQUIRE_CHANNEL });
    }
    
    public int getCpuCount() {
        return this.cpuCount.getInt();
    }
    
    public int getJobCount() {
        return this.jobQueue.getOutstandingJobCount();
    }
    
    public int getWork() {
        return this.work.getInt();
    }
    
    public double getEnergyCost() {
        return ThrEngConfig.massAssembler.energyPerWorkBase + ThrEngConfig.massAssembler.energyPerWorkUpgrade * this.cpuCount.getInt();
    }
    
    public int getWorkRate() {
        return ThrEngConfig.massAssembler.workPerTickBase + ThrEngConfig.massAssembler.workPerTickUpgrade * this.cpuCount.getInt();
    }
    
    public int getWorkPerJob() {
        return ThrEngConfig.massAssembler.workPerJob;
    }
    
    public int getMaxEffectiveCpus() {
        return (int)Math.ceil((this.getWorkPerJob() * ThrEngConfig.massAssembler.jobQueueSize - ThrEngConfig.massAssembler.workPerTickBase) / (float)ThrEngConfig.massAssembler.workPerTickUpgrade);
    }
    
    @Nullable
    public IAssemblyJob getActiveJob() {
        return this.jobQueue.peek();
    }
    
    public IItemHandler getCraftingBuffer() {
        return (IItemHandler)this.craftingBuffer;
    }
    
    public List<TileBigAssemblerPatternStore> getPatternStores() {
        if (this.patternStoreCache == null) {
            this.patternStoreCache = new ArrayList<TileBigAssemblerPatternStore>();
            if (this.multiBlock.isFormed()) {
                for (final MultiBlockConnectable<IBigAssemblerUnit> comp : this.multiBlock) {
                    final IBigAssemblerUnit unit = (IBigAssemblerUnit)comp.getUnit();
                    if (unit instanceof TileBigAssemblerPatternStore) {
                        this.patternStoreCache.add((TileBigAssemblerPatternStore)unit);
                    }
                }
            }
        }
        return this.patternStoreCache;
    }
    
    public MultiBlockType<IBigAssemblerUnit> getMultiBlockType() {
        return ThrEngMultiBlocks.BIG_ASSEMBLER;
    }
    
    public MultiBlockConnectable<IBigAssemblerUnit> getMultiBlockConnection() {
        return (MultiBlockConnectable<IBigAssemblerUnit>)this.multiBlock;
    }
    
    @Nullable
    @Override
    protected ItemStack getNetworkRepresentation() {
        return BlockBigAssembler.Type.CONTROLLER.newStack(1);
    }
    
    public boolean isActive() {
        return this.multiBlock.isFormed();
    }
    
    @MENetworkEventSubscribe
    public void onPowerStatusChange(final MENetworkPowerStatusChange event) {
        this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
    }
    
    @MENetworkEventSubscribe
    public void onNetworkChannelsChange(final MENetworkChannelsChanged event) {
        this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
    }
    
    public void tryAssemble(final EntityPlayer player) {
        ITextComponent msg;
        if (this.multiBlock.isFormed()) {
            this.multiBlock.disconnect();
            msg = (ITextComponent)new TextComponentTranslation("threng.misc.notif.multiblock_unformed", new Object[0]);
            msg.func_150255_a(ThrEngTextStyles.SUCCESS);
        }
        else if (this.multiBlock.tryForm()) {
            msg = (ITextComponent)new TextComponentTranslation("threng.misc.notif.multiblock_formed", new Object[0]);
            msg.func_150255_a(ThrEngTextStyles.SUCCESS);
        }
        else {
            msg = (ITextComponent)new TextComponentTranslation("threng.misc.notif.multiblock_failed", new Object[0]);
            msg.func_150255_a(ThrEngTextStyles.FAILURE);
        }
        player.func_146105_b(msg, true);
    }
    
    public void collectDrops(final Accrue<ItemStack> drops) {
        InventoryUtils.accrue((Accrue)drops, new IItemHandler[] { (IItemHandler)this.craftingBuffer });
    }
    
    protected void tick() {
        if (!this.field_145850_b.field_72995_K) {
            this.aeGrid().ifPresent(grid -> {
                final IEnergyGrid energy = (IEnergyGrid)grid.getCache((Class)IEnergyGrid.class);
                final IMEMonitor storage = ((IStorageGrid)grid.getCache((Class)IStorageGrid.class)).getInventory(AEApi.instance().storage().getStorageChannel((Class)IItemStorageChannel.class));
                AppEngUtils.importItems((IItemHandlerModifiable)this.outputBuffer, (IMEMonitor<IAEItemStack>)storage, energy, this.actionSource);
                if (this.patternsDirty) {
                    grid.postEvent((MENetworkEvent)new MENetworkCraftingPatternChange((ICraftingProvider)this, this.getProxy().getNode()));
                    this.patternsDirty = false;
                }
                if (this.multiBlock.isFormed()) {
                    final int jobs = this.jobQueue.getOutstandingJobCount();
                    if (jobs > 0) {
                        final int currentWork = this.work.getInt();
                        final int workPerJob = this.getWorkPerJob();
                        final double energyUnitCost = this.getEnergyCost();
                        int workDone;
                        if (energyUnitCost > 0.0) {
                            final double extracted = energy.extractAEPower(energyUnitCost * Math.min(this.getWorkRate(), jobs * workPerJob - currentWork), Actionable.MODULATE, PowerMultiplier.CONFIG);
                            workDone = (int)Math.ceil(extracted / energyUnitCost);
                        }
                        else {
                            workDone = Math.min(this.getWorkRate(), jobs * workPerJob - currentWork);
                        }
                        if (workDone > 0) {
                            int currentWork2 = currentWork + workDone;
                            while (currentWork2 >= workPerJob) {
                                currentWork2 -= workPerJob;
                                this.jobQueue.dispatchJob();
                            }
                            this.work.setInt(currentWork2);
                            this.setDirty();
                        }
                    }
                    else if (this.work.getInt() > 0) {
                        this.work.setInt(0);
                        this.setDirty();
                    }
                }
            });
        }
    }
    
    public void notifyPatternUpdate() {
        this.patternsDirty = true;
    }
    
    public void provideCrafting(final ICraftingProviderHelper helper) {
        for (final TileBigAssemblerPatternStore patternStore : this.getPatternStores()) {
            patternStore.providePatterns((ICraftingMedium)this, helper);
        }
    }
    
    public boolean pushPattern(final ICraftingPatternDetails pattern, final InventoryCrafting inv) {
        if (pattern.isCraftable() && !this.jobQueue.isFull()) {
            final ItemStack output = pattern.getOutput(inv, this.func_145831_w());
            if (!output.func_190926_b()) {
                final ItemStack[] remaining = new ItemStack[9];
                for (int remMax = Math.min(inv.func_70302_i_(), 9), i = 0; i < remMax; ++i) {
                    remaining[i] = Platform.getContainerItem(inv.func_70301_a(i));
                }
                this.jobQueue.pushJob(inv, remaining, output);
            }
            return true;
        }
        return false;
    }
    
    public boolean isBusy() {
        return this.jobQueue.isFull();
    }
    
    public void deserBytes(final ByteUtils.Reader data) {
        super.deserBytes(data);
        final TriBool formStatus = TriBool.wrap(this.multiBlock.isFormed());
        if (this.clientCachedFormStatus != formStatus) {
            this.clientCachedFormStatus = formStatus;
            this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
            this.patternStoreCache = null;
        }
    }
    
    private class JobQueue implements ISerializable
    {
        private BitSet jobSlots;
        private final Deque<CraftingJob> queue;
        
        private JobQueue() {
            this.jobSlots = new BitSet(ThrEngConfig.massAssembler.jobQueueSize);
            this.queue = new ArrayDeque<CraftingJob>();
        }
        
        int getOutstandingJobCount() {
            return this.queue.size();
        }
        
        boolean isFull() {
            return this.queue.size() >= ThrEngConfig.massAssembler.jobQueueSize;
        }
        
        @Nullable
        CraftingJob peek() {
            return this.queue.peek();
        }
        
        void pushJob(final InventoryCrafting input, final ItemStack[] remaining, final ItemStack output) {
            final CraftingJob job = new CraftingJob(this.jobSlots.nextClearBit(0), remaining, output);
            this.queue.offer(job);
            this.jobSlots.set(job.index);
            for (int i = 0; i < 9; ++i) {
                TileBigAssemblerCore.this.craftingBuffer.setStackInSlot(job.index * 9 + i, input.func_70301_a(i));
            }
        }
        
        void dispatchJob() {
            final CraftingJob job = this.queue.peek();
            if (job != null) {
                for (int i = 0; i < 10; ++i) {
                    if (!TileBigAssemblerCore.this.outputBuffer.getStackInSlot(job.index * 10 + i).func_190926_b()) {
                        return;
                    }
                }
                for (int i = 0; i < 9; ++i) {
                    final ItemStack stack = job.remaining[i];
                    if (!stack.func_190926_b()) {
                        TileBigAssemblerCore.this.outputBuffer.setStackInSlot(job.index * 10 + i, stack);
                    }
                    TileBigAssemblerCore.this.craftingBuffer.setStackInSlot(job.index * 9 + i, ItemStack.field_190927_a);
                }
                TileBigAssemblerCore.this.outputBuffer.setStackInSlot(job.index * 10 + 9, job.result);
                this.queue.pop();
                this.jobSlots.clear(job.index);
            }
        }
        
        public void serBytes(final ByteUtils.Writer data) {
            final byte[] jobSlotData = this.jobSlots.toByteArray();
            data.writeInt(jobSlotData.length).writeBytes(jobSlotData).writeInt(this.queue.size());
            for (final CraftingJob job : this.queue) {
                data.writeInt(job.index);
                for (final ItemStack remStack : job.remaining) {
                    data.writeItemStack(remStack);
                }
                data.writeItemStack(job.result);
            }
        }
        
        public void deserBytes(final ByteUtils.Reader data) {
            this.jobSlots = BitSet.valueOf(data.readBytes(data.readInt()));
            this.queue.clear();
            for (int jobCount = data.readInt(); jobCount > 0; --jobCount) {
                this.queue.offer(new CraftingJob(data.readInt(), IntStream.range(0, 9).mapToObj(i -> data.readItemStack()).toArray(ItemStack[]::new), data.readItemStack()));
            }
        }
        
        public void serNBT(final NBTTagCompound tag) {
            tag.func_74773_a("JobSlots", this.jobSlots.toByteArray());
            final NBTTagList queueTag = new NBTTagList();
            for (final CraftingJob job : this.queue) {
                queueTag.func_74742_a((NBTBase)new ChainingTagCompound().withInt("Index", job.index).withList("Remaining", (List)Arrays.stream(job.remaining).map((Function<? super ItemStack, ?>)ItemStack::serializeNBT).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList())).withItemStack("Result", job.result));
            }
            tag.func_74782_a("Queue", (NBTBase)queueTag);
        }
        
        public void deserNBT(final NBTTagCompound tag) {
            this.jobSlots = BitSet.valueOf(tag.func_74770_j("JobSlots"));
            this.queue.clear();
            final NBTTagList queueTag = tag.func_150295_c("Queue", 10);
            for (int jobDeserCount = Math.min(queueTag.func_74745_c(), ThrEngConfig.massAssembler.jobQueueSize), i = 0; i < jobDeserCount; ++i) {
                final NBTTagCompound jobTag = queueTag.func_150305_b(i);
                final NBTTagList remTag = jobTag.func_150295_c("Remaining", 10);
                final ItemStack[] rem = new ItemStack[9];
                for (int j = 0; j < remTag.func_74745_c(); ++j) {
                    rem[j] = new ItemStack(remTag.func_150305_b(j));
                }
                this.queue.offer(new CraftingJob(jobTag.func_74762_e("Index"), rem, new ItemStack(jobTag.func_74775_l("Result"))));
            }
        }
        
        private class CraftingJob implements IAssemblyJob
        {
            final int index;
            final ItemStack[] remaining;
            final ItemStack result;
            
            CraftingJob(final int index, final ItemStack[] remaining, final ItemStack result) {
                this.index = index;
                this.remaining = remaining;
                this.result = result;
            }
            
            @Override
            public int getJobIndex() {
                return this.index;
            }
            
            @Override
            public ItemStack getResult() {
                return this.result;
            }
        }
    }
    
    public interface IAssemblyJob
    {
        int getJobIndex();
        
        ItemStack getResult();
    }
}
