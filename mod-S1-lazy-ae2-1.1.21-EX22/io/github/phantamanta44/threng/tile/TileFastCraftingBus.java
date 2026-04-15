// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.tile;

import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkCraftingPatternChange;
import appeng.api.networking.IGrid;
import net.minecraft.util.EnumFacing;
import io.github.phantamanta44.threng.util.ConjoinedItemHandler;
import net.minecraft.tileentity.TileEntity;
import io.github.phantamanta44.libnine.util.world.WorldUtils;
import java.util.Iterator;
import com.google.common.collect.UnmodifiableIterator;
import appeng.me.GridAccessException;
import appeng.me.cluster.implementations.CraftingCPUCluster;
import appeng.api.networking.crafting.ICraftingCPU;
import net.minecraft.inventory.InventoryCrafting;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import appeng.api.networking.crafting.ICraftingMedium;
import appeng.api.networking.crafting.ICraftingProviderHelper;
import net.minecraftforge.items.ItemHandlerHelper;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEMonitor;
import io.github.phantamanta44.threng.util.AppEngUtils;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.api.networking.storage.IStorageGrid;
import io.github.phantamanta44.libnine.util.world.BlockSide;
import io.github.phantamanta44.libnine.util.helper.InventoryUtils;
import io.github.phantamanta44.libnine.util.collection.Accrue;
import net.minecraftforge.items.IItemHandlerModifiable;
import appeng.api.networking.GridFlags;
import io.github.phantamanta44.threng.ThrEngConfig;
import appeng.me.helpers.AENetworkProxy;
import javax.annotation.Nullable;
import io.github.phantamanta44.threng.block.BlockMachine;
import net.minecraftforge.items.CapabilityItemHandler;
import io.github.phantamanta44.libnine.capability.provider.CapabilityBrokerDirPredicated;
import net.minecraftforge.items.IItemHandler;
import io.github.phantamanta44.threng.util.InsertOnlyItemHandler;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import java.util.function.Predicate;
import appeng.api.implementations.ICraftingPatternItem;
import java.util.ArrayList;
import java.util.function.Supplier;
import net.minecraft.item.ItemStack;
import java.util.List;
import io.github.phantamanta44.libnine.util.world.SideAlloc;
import io.github.phantamanta44.libnine.util.data.serialization.AutoSerialize;
import io.github.phantamanta44.libnine.capability.impl.L9AspectInventory;
import io.github.phantamanta44.libnine.tile.RegisterTile;
import io.github.phantamanta44.threng.tile.base.IDroppableInventory;
import io.github.phantamanta44.threng.util.SlotType;
import io.github.phantamanta44.libnine.util.world.IAllocableSides;
import appeng.api.networking.crafting.ICraftingProvider;
import io.github.phantamanta44.threng.tile.base.TileNetworkDevice;

@RegisterTile("threng")
public class TileFastCraftingBus extends TileNetworkDevice implements ICraftingProvider, IAllocableSides<SlotType.BasicIO>, IDroppableInventory
{
    @AutoSerialize(sync = false)
    private final L9AspectInventory patternInventory;
    @AutoSerialize(sync = false)
    private final L9AspectInventory importInventory;
    @AutoSerialize(sync = false)
    private final L9AspectInventory exportInventory;
    @AutoSerialize
    private final SideAlloc<SlotType.BasicIO> sides;
    private final List<ItemStack> cachedExportInvState;
    
    public TileFastCraftingBus() {
        this.patternInventory = (L9AspectInventory)new L9AspectInventory.Observable(9, (i, o, n) -> {
            if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
                this.aeGrid().ifPresent(grid -> grid.postEvent((MENetworkEvent)new MENetworkCraftingPatternChange((ICraftingProvider)this, this.getProxy().getNode())));
            }
            this.setDirty();
        });
        this.importInventory = (L9AspectInventory)new L9AspectInventory.Observable(9, (i, o, n) -> this.setDirty());
        this.exportInventory = (L9AspectInventory)new L9AspectInventory.Observable(9, (i, o, n) -> this.setDirty());
        this.sides = (SideAlloc<SlotType.BasicIO>)new SideAlloc((Enum)SlotType.BasicIO.OUTPUT, (Supplier)this::getFrontFace);
        this.cachedExportInvState = new ArrayList<ItemStack>();
        this.markRequiresSync();
        final Predicate<ItemStack> patternPred = stack -> stack.func_77973_b() instanceof ICraftingPatternItem;
        for (int i = 0; i < 9; ++i) {
            this.patternInventory.withPredicate(i, (Predicate)patternPred);
        }
    }
    
    protected ICapabilityProvider initCapabilities() {
        final InsertOnlyItemHandler imports = new InsertOnlyItemHandler((IItemHandler)this.importInventory);
        return (ICapabilityProvider)new CapabilityBrokerDirPredicated().with(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (Object)imports, this.sides.getPredicate((Enum)SlotType.BasicIO.INPUT)).with(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (Object)imports, this.sides.getPredicate((Enum)SlotType.BasicIO.OMNI));
    }
    
    @Nullable
    protected ItemStack getNetworkRepresentation() {
        return BlockMachine.Type.FAST_CRAFTER.newStack(1);
    }
    
    protected void initProxy(final AENetworkProxy proxy) {
        if (ThrEngConfig.networkDevices.fastCrafterIdlePower > 0.0) {
            proxy.setIdlePowerUsage(ThrEngConfig.networkDevices.fastCrafterIdlePower);
        }
        proxy.setFlags(new GridFlags[] { GridFlags.REQUIRE_CHANNEL });
    }
    
    public IItemHandlerModifiable getPatternInventory() {
        return (IItemHandlerModifiable)this.patternInventory;
    }
    
    public IItemHandlerModifiable getImportInventory() {
        return (IItemHandlerModifiable)this.importInventory;
    }
    
    public IItemHandlerModifiable getExportInventory() {
        return (IItemHandlerModifiable)this.exportInventory;
    }
    
    public void collectDrops(final Accrue<ItemStack> drops) {
        InventoryUtils.accrue((Accrue)drops, new IItemHandler[] { (IItemHandler)this.importInventory, (IItemHandler)this.exportInventory, (IItemHandler)this.patternInventory });
    }
    
    public void setFace(final BlockSide face, final SlotType.BasicIO state) {
        this.sides.setFace(face, (Enum)state);
        this.setDirty();
    }
    
    public SlotType.BasicIO getFace(final BlockSide face) {
        return (SlotType.BasicIO)this.sides.getFace(face);
    }
    
    public void tick() {
        if (!this.field_145850_b.field_72995_K) {
            this.aeGrid().ifPresent(grid -> {
                final IMEMonitor storage = ((IStorageGrid)grid.getCache((Class)IStorageGrid.class)).getInventory(AEApi.instance().storage().getStorageChannel((Class)IItemStorageChannel.class));
                final IEnergyGrid energy = (IEnergyGrid)grid.getCache((Class)IEnergyGrid.class);
                AppEngUtils.importItems((IItemHandlerModifiable)this.importInventory, (IMEMonitor<IAEItemStack>)storage, energy, this.actionSource);
                return;
            });
            if (this.isBusy()) {
                final IItemHandler conjItemHandler = this.computeAdjInvs();
                for (int i = 0; i < this.exportInventory.getSlots(); ++i) {
                    final ItemStack stack = this.exportInventory.getStackInSlot(i);
                    if (!stack.func_190926_b()) {
                        this.exportInventory.setStackInSlot(i, ItemHandlerHelper.insertItem(conjItemHandler, stack, false));
                    }
                }
            }
        }
    }
    
    public void provideCrafting(final ICraftingProviderHelper helper) {
        for (int i = 0; i < this.patternInventory.getSlots(); ++i) {
            final ItemStack stack = this.patternInventory.getStackInSlot(i);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ICraftingPatternItem) {
                final ICraftingPatternItem item = (ICraftingPatternItem)stack.func_77973_b();
                final ICraftingPatternDetails pattern = item.getPatternForItem(stack, this.field_145850_b);
                if (pattern != null) {
                    helper.addCraftingOption((ICraftingMedium)this, pattern);
                }
            }
        }
    }
    
    public boolean pushPattern(final ICraftingPatternDetails pattern, final InventoryCrafting inv) {
        final IItemHandler conjItemHandler = this.computeAdjInvs();
        for (final IAEItemStack input : pattern.getCondensedInputs()) {
            if (!ItemHandlerHelper.insertItem(conjItemHandler, input.getDefinition(), true).func_190926_b()) {
                return false;
            }
        }
        int outBufIndex = 0;
        for (final IAEItemStack input2 : pattern.getCondensedInputs()) {
            this.exportInventory.setStackInSlot(outBufIndex++, input2.createItemStack());
        }
        try {
        Label_0491:
            for (final ICraftingCPU cpu : this.getProxy().getCrafting().getCpus()) {
                if (cpu instanceof CraftingCPUCluster) {
                    for (final AppEngUtils.CraftingTask task : AppEngUtils.getTasks((CraftingCPUCluster)cpu)) {
                        if (task.getPattern().equals(pattern)) {
                            long invocations = task.getInvocations() - 1L;
                            while (invocations > 0L) {
                                for (int i = 0; i < this.exportInventory.getSlots(); ++i) {
                                    this.cachedExportInvState.add(this.exportInventory.getStackInSlot(i).func_77946_l());
                                }
                                for (final IAEItemStack input3 : pattern.getCondensedInputs()) {
                                    if (!ItemHandlerHelper.insertItem((IItemHandler)this.exportInventory, input3.createItemStack(), false).func_190926_b()) {
                                        for (int j = 0; j < this.cachedExportInvState.size(); ++j) {
                                            this.exportInventory.setStackInSlot(j, (ItemStack)this.cachedExportInvState.get(j));
                                        }
                                        this.cachedExportInvState.clear();
                                        break Label_0491;
                                    }
                                }
                                if (!task.tryExtractItems(cpu.getActionSource())) {
                                    for (int i = 0; i < this.cachedExportInvState.size(); ++i) {
                                        this.exportInventory.setStackInSlot(i, (ItemStack)this.cachedExportInvState.get(i));
                                    }
                                    this.cachedExportInvState.clear();
                                    break;
                                }
                                this.cachedExportInvState.clear();
                                --invocations;
                                task.decrement();
                            }
                            break;
                        }
                    }
                }
            }
        }
        catch (final GridAccessException ex) {}
        return true;
    }
    
    public boolean isBusy() {
        for (int i = 0; i < this.exportInventory.getSlots(); ++i) {
            if (!this.exportInventory.getStackInSlot(i).func_190926_b()) {
                return true;
            }
        }
        return false;
    }
    
    private IItemHandler computeAdjInvs() {
        final List<IItemHandler> adjInvs = new ArrayList<IItemHandler>();
        for (final BlockSide side : BlockSide.values()) {
            if (((SlotType.BasicIO)this.sides.getFace(side)).allowsOutput) {
                final EnumFacing dir = side.getDirection(this.getFrontFace());
                final EnumFacing fromDir = dir.func_176734_d();
                final TileEntity adj = WorldUtils.getAdjacentTile((TileEntity)this, dir);
                if (adj != null && adj.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, fromDir)) {
                    adjInvs.add((IItemHandler)adj.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, fromDir));
                }
            }
        }
        return (IItemHandler)new ConjoinedItemHandler(adjInvs);
    }
}
