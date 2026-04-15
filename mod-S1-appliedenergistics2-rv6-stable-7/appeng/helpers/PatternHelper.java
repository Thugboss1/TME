// 
// Decompiled by Procyon v0.6.0
// 

package appeng.helpers;

import net.minecraft.item.Item;
import java.util.StringJoiner;
import appeng.core.AELog;
import appeng.core.features.AEFeature;
import appeng.core.AEConfig;
import appeng.util.Platform;
import java.util.Iterator;
import java.util.Map;
import java.util.List;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.HashMap;
import net.minecraft.item.crafting.CraftingManager;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import java.util.ArrayList;
import appeng.util.item.AEItemStack;
import java.util.HashSet;
import net.minecraft.inventory.Container;
import appeng.container.ContainerNull;
import net.minecraft.world.World;
import java.util.Set;
import appeng.api.storage.data.IAEItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import appeng.api.networking.crafting.ICraftingPatternDetails;

public class PatternHelper implements ICraftingPatternDetails, Comparable<PatternHelper>
{
    private final ItemStack patternItem;
    private final InventoryCrafting crafting;
    private final InventoryCrafting testFrame;
    private final ItemStack correctOutput;
    private final IRecipe standardRecipe;
    private final IAEItemStack[] condensedInputs;
    private final IAEItemStack[] condensedOutputs;
    private final IAEItemStack[] inputs;
    private final IAEItemStack[] outputs;
    private final boolean isCrafting;
    private final boolean canSubstitute;
    private final Set<TestLookup> failCache;
    private final Set<TestLookup> passCache;
    private final IAEItemStack pattern;
    private int priority;
    
    public PatternHelper(final ItemStack is, final World w) {
        this.crafting = new InventoryCrafting((Container)new ContainerNull(), 3, 3);
        this.testFrame = new InventoryCrafting((Container)new ContainerNull(), 3, 3);
        this.failCache = new HashSet<TestLookup>();
        this.passCache = new HashSet<TestLookup>();
        this.priority = 0;
        final NBTTagCompound encodedValue = is.func_77978_p();
        if (encodedValue == null) {
            throw new IllegalArgumentException("No pattern here!");
        }
        final NBTTagList inTag = encodedValue.func_150295_c("in", 10);
        final NBTTagList outTag = encodedValue.func_150295_c("out", 10);
        this.isCrafting = encodedValue.func_74767_n("crafting");
        this.canSubstitute = (this.isCrafting && encodedValue.func_74767_n("substitute"));
        this.patternItem = is;
        this.pattern = AEItemStack.fromItemStack(is);
        final List<IAEItemStack> in = new ArrayList<IAEItemStack>();
        final List<IAEItemStack> out = new ArrayList<IAEItemStack>();
        for (int x = 0; x < inTag.func_74745_c(); ++x) {
            final NBTTagCompound ingredient = inTag.func_150305_b(x);
            final ItemStack gs = new ItemStack(ingredient);
            if (!ingredient.func_82582_d() && gs.func_190926_b()) {
                throw new IllegalArgumentException("No pattern here!");
            }
            this.crafting.func_70299_a(x, gs);
            if (!gs.func_190926_b() && (!this.isCrafting || !gs.func_77942_o())) {
                this.markItemAs(x, gs, TestStatus.ACCEPT);
            }
            in.add(AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createStack(gs));
            this.testFrame.func_70299_a(x, gs);
        }
        if (this.isCrafting) {
            this.standardRecipe = CraftingManager.func_192413_b(this.crafting, w);
            if (this.standardRecipe == null) {
                throw new IllegalStateException("No pattern here!");
            }
            this.correctOutput = this.standardRecipe.func_77572_b(this.crafting);
            out.add(AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createStack(this.correctOutput));
        }
        else {
            this.standardRecipe = null;
            this.correctOutput = ItemStack.field_190927_a;
            for (int x = 0; x < outTag.func_74745_c(); ++x) {
                final NBTTagCompound resultItemTag = outTag.func_150305_b(x);
                final ItemStack gs = new ItemStack(resultItemTag);
                if (!resultItemTag.func_82582_d() && gs.func_190926_b()) {
                    throw new IllegalArgumentException("No pattern here!");
                }
                if (!gs.func_190926_b()) {
                    out.add(AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createStack(gs));
                }
            }
        }
        this.outputs = out.toArray(new IAEItemStack[out.size()]);
        this.inputs = in.toArray(new IAEItemStack[in.size()]);
        final Map<IAEItemStack, IAEItemStack> tmpOutputs = new HashMap<IAEItemStack, IAEItemStack>();
        for (final IAEItemStack io : this.outputs) {
            if (io != null) {
                final IAEItemStack g = tmpOutputs.get(io);
                if (g == null) {
                    tmpOutputs.put(io, io.copy());
                }
                else {
                    g.add(io);
                }
            }
        }
        final Map<IAEItemStack, IAEItemStack> tmpInputs = new HashMap<IAEItemStack, IAEItemStack>();
        for (final IAEItemStack io2 : this.inputs) {
            if (io2 != null) {
                final IAEItemStack g2 = tmpInputs.get(io2);
                if (g2 == null) {
                    tmpInputs.put(io2, io2.copy());
                }
                else {
                    g2.add(io2);
                }
            }
        }
        if (tmpOutputs.isEmpty() || tmpInputs.isEmpty()) {
            throw new IllegalStateException("No pattern here!");
        }
        this.condensedInputs = new IAEItemStack[tmpInputs.size()];
        int offset = 0;
        for (final IAEItemStack io : tmpInputs.values()) {
            this.condensedInputs[offset] = io;
            ++offset;
        }
        offset = 0;
        this.condensedOutputs = new IAEItemStack[tmpOutputs.size()];
        for (final IAEItemStack io : tmpOutputs.values()) {
            this.condensedOutputs[offset] = io;
            ++offset;
        }
    }
    
    private void markItemAs(final int slotIndex, final ItemStack i, final TestStatus b) {
        if (b == TestStatus.TEST || i.func_77942_o()) {
            return;
        }
        ((b == TestStatus.ACCEPT) ? this.passCache : this.failCache).add(new TestLookup(slotIndex, i));
    }
    
    @Override
    public ItemStack getPattern() {
        return this.patternItem;
    }
    
    @Override
    public synchronized boolean isValidItemForSlot(final int slotIndex, final ItemStack i, final World w) {
        if (!this.isCrafting) {
            throw new IllegalStateException("Only crafting recipes supported.");
        }
        final TestStatus result = this.getStatus(slotIndex, i);
        switch (result) {
            case ACCEPT: {
                return true;
            }
            case DECLINE: {
                return false;
            }
            default: {
                for (int x = 0; x < this.crafting.func_70302_i_(); ++x) {
                    this.testFrame.func_70299_a(x, this.crafting.func_70301_a(x));
                }
                this.testFrame.func_70299_a(slotIndex, i);
                if (this.standardRecipe.func_77569_a(this.testFrame, w)) {
                    final ItemStack testOutput = this.standardRecipe.func_77572_b(this.testFrame);
                    if (Platform.itemComparisons().isSameItem(this.correctOutput, testOutput)) {
                        this.testFrame.func_70299_a(slotIndex, this.crafting.func_70301_a(slotIndex));
                        this.markItemAs(slotIndex, i, TestStatus.ACCEPT);
                        return true;
                    }
                }
                else if (AEConfig.instance().isFeatureEnabled(AEFeature.CRAFTING_MANAGER_FALLBACK)) {
                    final ItemStack testOutput = CraftingManager.func_82787_a(this.testFrame, w);
                    if (Platform.itemComparisons().isSameItem(this.correctOutput, testOutput)) {
                        this.testFrame.func_70299_a(slotIndex, this.crafting.func_70301_a(slotIndex));
                        this.markItemAs(slotIndex, i, TestStatus.ACCEPT);
                        if (AELog.isCraftingDebugLogEnabled()) {
                            this.warnAboutCraftingManager(true);
                        }
                        return true;
                    }
                    this.warnAboutCraftingManager(false);
                }
                this.markItemAs(slotIndex, i, TestStatus.DECLINE);
                return false;
            }
        }
    }
    
    @Override
    public boolean isCraftable() {
        return this.isCrafting;
    }
    
    @Override
    public IAEItemStack[] getInputs() {
        return this.inputs;
    }
    
    @Override
    public IAEItemStack[] getCondensedInputs() {
        return this.condensedInputs;
    }
    
    @Override
    public IAEItemStack[] getCondensedOutputs() {
        return this.condensedOutputs;
    }
    
    @Override
    public IAEItemStack[] getOutputs() {
        return this.outputs;
    }
    
    @Override
    public boolean canSubstitute() {
        return this.canSubstitute;
    }
    
    @Override
    public ItemStack getOutput(final InventoryCrafting craftingInv, final World w) {
        if (!this.isCrafting) {
            throw new IllegalStateException("Only crafting recipes supported.");
        }
        for (int x = 0; x < craftingInv.func_70302_i_(); ++x) {
            if (!this.isValidItemForSlot(x, craftingInv.func_70301_a(x), w)) {
                return ItemStack.field_190927_a;
            }
        }
        if (this.outputs != null && this.outputs.length > 0) {
            return this.outputs[0].createItemStack();
        }
        return ItemStack.field_190927_a;
    }
    
    private TestStatus getStatus(final int slotIndex, final ItemStack i) {
        if (this.crafting.func_70301_a(slotIndex).func_190926_b()) {
            return i.func_190926_b() ? TestStatus.ACCEPT : TestStatus.DECLINE;
        }
        if (i.func_190926_b()) {
            return TestStatus.DECLINE;
        }
        if (i.func_77942_o()) {
            return TestStatus.TEST;
        }
        if (this.passCache.contains(new TestLookup(slotIndex, i))) {
            return TestStatus.ACCEPT;
        }
        if (this.failCache.contains(new TestLookup(slotIndex, i))) {
            return TestStatus.DECLINE;
        }
        return TestStatus.TEST;
    }
    
    @Override
    public int getPriority() {
        return this.priority;
    }
    
    @Override
    public void setPriority(final int priority) {
        this.priority = priority;
    }
    
    @Override
    public int compareTo(final PatternHelper o) {
        return Integer.compare(o.priority, this.priority);
    }
    
    @Override
    public int hashCode() {
        return this.pattern.hashCode();
    }
    
    private void warnAboutCraftingManager(final boolean foundAlternative) {
        final String foundAlternativeRecipe = foundAlternative ? "Found alternative recipe." : "NOT FOUND, please report.";
        final StringJoiner joinActualInputs = new StringJoiner(", ");
        for (int j = 0; j < this.testFrame.func_70302_i_(); ++j) {
            final ItemStack stack = this.testFrame.func_70301_a(j);
            if (!stack.func_190926_b()) {
                joinActualInputs.add(stack.toString());
            }
        }
        AELog.warn("Using CraftingManager fallback: Recipe <%s> for output <%s> rejected inputs [%s]. %s", this.standardRecipe.getRegistryName(), this.standardRecipe.func_77571_b(), joinActualInputs, foundAlternativeRecipe);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final PatternHelper other = (PatternHelper)obj;
        return this.pattern != null && other.pattern != null && this.pattern.equals(other.pattern);
    }
    
    private enum TestStatus
    {
        ACCEPT, 
        DECLINE, 
        TEST;
    }
    
    private static final class TestLookup
    {
        private final int slot;
        private final int ref;
        private final int hash;
        
        public TestLookup(final int slot, final ItemStack i) {
            this(slot, i.func_77973_b(), i.func_77952_i());
        }
        
        public TestLookup(final int slot, final Item item, final int dmg) {
            this.slot = slot;
            this.ref = (dmg << 16 | (Item.func_150891_b(item) & 0xFFFF));
            final int offset = 3 * slot;
            this.hash = (this.ref << offset | this.ref >> offset + 32);
        }
        
        @Override
        public int hashCode() {
            return this.hash;
        }
        
        @Override
        public boolean equals(final Object obj) {
            boolean equality;
            if (obj instanceof TestLookup) {
                final TestLookup b = (TestLookup)obj;
                equality = (b.slot == this.slot && b.ref == this.ref);
            }
            else {
                equality = false;
            }
            return equality;
        }
    }
}
