// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.util;

import java.util.Iterator;
import java.util.List;
import appeng.api.config.Actionable;
import java.util.ArrayList;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import io.github.phantamanta44.libnine.util.ImpossibilityRealizedException;
import appeng.api.storage.IMEInventory;
import appeng.api.networking.energy.IEnergySource;
import appeng.util.Platform;
import java.util.Objects;
import appeng.util.item.AEItemStack;
import appeng.api.storage.data.IAEStack;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.storage.IMEMonitor;
import net.minecraftforge.items.IItemHandlerModifiable;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Set;
import appeng.me.cluster.implementations.CraftingCPUCluster;
import net.minecraft.init.Blocks;
import io.github.phantamanta44.libnine.util.helper.ItemUtils;
import appeng.api.AEApi;
import appeng.api.definitions.IItemDefinition;
import appeng.api.definitions.IDefinitions;
import java.util.function.Function;
import java.lang.reflect.Field;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.data.IItemList;
import appeng.crafting.MECraftingInventory;
import java.util.Map;
import io.github.phantamanta44.libnine.util.helper.MirrorUtils;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.util.IDisplayableMatcher;

public class AppEngUtils
{
    public static final IDisplayableMatcher<ItemStack> IS_UPGRADE_ACCEL;
    private static final MirrorUtils.IField<Map<?, ?>> fTasks;
    private static final MirrorUtils.IField<MECraftingInventory> fInventory;
    private static final MirrorUtils.IField<IItemList<IAEItemStack>> fWaitingFor;
    private static final Field fValue;
    
    private static IDisplayableMatcher<ItemStack> genItemPredicate(final Function<IDefinitions, IItemDefinition> item) {
        return (IDisplayableMatcher<ItemStack>)item.apply(AEApi.instance().definitions()).maybeStack(1).map(ItemUtils::matchesWithWildcard).orElse(IDisplayableMatcher.of(() -> new ItemStack(Blocks.field_180401_cv), s -> false));
    }
    
    public static Set<CraftingTask> getTasks(final CraftingCPUCluster cpu) {
        return (Set)((Map)AppEngUtils.fTasks.get((Object)cpu)).entrySet().stream().map(t -> new CraftingTask(cpu, t)).collect(Collectors.toSet());
    }
    
    public static void importItems(final IItemHandlerModifiable inventory, final IMEMonitor<IAEItemStack> storage, final IEnergyGrid energy, final IActionSource actionSource) {
        for (int i = 0; i < inventory.getSlots(); ++i) {
            final ItemStack stack = inventory.getStackInSlot(i);
            if (!stack.func_190926_b()) {
                final IAEItemStack remaining = (IAEItemStack)Platform.poweredInsert((IEnergySource)energy, (IMEInventory)storage, (IAEStack)Objects.requireNonNull((IAEStack)AEItemStack.fromItemStack(stack)), actionSource);
                inventory.setStackInSlot(i, (remaining != null) ? remaining.createItemStack() : ItemStack.field_190927_a);
            }
        }
    }
    
    static {
        IS_UPGRADE_ACCEL = genItemPredicate(defs -> defs.materials().cardSpeed());
        fTasks = MirrorUtils.reflectField((Class)CraftingCPUCluster.class, "tasks");
        fInventory = MirrorUtils.reflectField((Class)CraftingCPUCluster.class, "inventory");
        fWaitingFor = MirrorUtils.reflectField((Class)CraftingCPUCluster.class, "waitingFor");
        try {
            (fValue = Class.forName("appeng.me.cluster.implementations.CraftingCPUCluster$TaskProgress").getDeclaredField("value")).setAccessible(true);
        }
        catch (final NoSuchFieldException | ClassNotFoundException e) {
            throw new ImpossibilityRealizedException((Throwable)e);
        }
    }
    
    public static class CraftingTask
    {
        private final CraftingCPUCluster cpu;
        private final Map.Entry<?, ?> entry;
        
        CraftingTask(final CraftingCPUCluster cpu, final Map.Entry<?, ?> entry) {
            this.cpu = cpu;
            this.entry = entry;
        }
        
        public ICraftingPatternDetails getPattern() {
            return (ICraftingPatternDetails)this.entry.getKey();
        }
        
        public long getInvocations() {
            try {
                return AppEngUtils.fValue.getLong(this.entry.getValue());
            }
            catch (final IllegalAccessException e) {
                throw new ImpossibilityRealizedException((Throwable)e);
            }
        }
        
        public boolean tryExtractItems(final IActionSource actionSource) {
            final MECraftingInventory inv = (MECraftingInventory)AppEngUtils.fInventory.get((Object)this.cpu);
            final List<IAEItemStack> extracted = new ArrayList<IAEItemStack>();
            for (final IAEItemStack input : this.getPattern().getCondensedInputs()) {
                final IAEItemStack stack = inv.extractItems(input, Actionable.MODULATE, actionSource);
                extracted.add(stack);
                if (stack == null || stack.getStackSize() != input.getStackSize()) {
                    for (final IAEItemStack extractedStack : extracted) {
                        inv.injectItems(extractedStack, Actionable.MODULATE, actionSource);
                    }
                    return false;
                }
            }
            return true;
        }
        
        public void decrement() {
            try {
                AppEngUtils.fValue.setLong(this.entry.getValue(), this.getInvocations() - 1L);
                final IItemList<IAEItemStack> waitingFor = (IItemList<IAEItemStack>)AppEngUtils.fWaitingFor.get((Object)this.cpu);
                for (final IAEItemStack output : this.getPattern().getCondensedOutputs()) {
                    waitingFor.add((IAEStack)output.copy());
                }
            }
            catch (final IllegalAccessException e) {
                throw new ImpossibilityRealizedException((Throwable)e);
            }
        }
    }
}
