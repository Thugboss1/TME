// 
// Decompiled by Procyon v0.6.0
// 

package appeng.crafting;

import appeng.me.cluster.implementations.CraftingCPUCluster;
import java.util.Iterator;
import java.util.Collection;
import java.util.List;
import appeng.api.storage.IMEInventory;
import appeng.api.config.Actionable;
import com.google.common.collect.Lists;
import appeng.api.config.FuzzyMode;
import appeng.api.networking.security.IActionSource;
import com.google.common.collect.UnmodifiableIterator;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.networking.crafting.ICraftingGrid;
import java.util.ArrayList;
import net.minecraft.world.World;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.data.IItemList;

public class CraftingTreeNode
{
    private final int slot;
    private final CraftingJob job;
    private final IItemList<IAEItemStack> used;
    private final CraftingTreeProcess parent;
    private final World world;
    private final IAEItemStack what;
    private final ArrayList<CraftingTreeProcess> nodes;
    private int bytes;
    private boolean canEmit;
    private long missing;
    private long howManyEmitted;
    private boolean exhausted;
    private boolean sim;
    
    public CraftingTreeNode(final ICraftingGrid cc, final CraftingJob job, final IAEItemStack wat, final CraftingTreeProcess par, final int slot, final int depth) {
        this.used = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        this.nodes = new ArrayList<CraftingTreeProcess>();
        this.bytes = 0;
        this.canEmit = false;
        this.missing = 0L;
        this.howManyEmitted = 0L;
        this.exhausted = false;
        this.what = wat;
        this.parent = par;
        this.slot = slot;
        this.world = job.getWorld();
        this.job = job;
        this.sim = false;
        this.canEmit = cc.canEmitFor(this.what);
        if (this.canEmit) {
            return;
        }
        for (final ICraftingPatternDetails details : cc.getCraftingFor(this.what, (this.parent == null) ? null : this.parent.details, slot, this.world)) {
            if (this.parent == null || this.parent.notRecursive(details)) {
                this.nodes.add(new CraftingTreeProcess(cc, job, details, this, depth + 1));
            }
        }
    }
    
    boolean notRecursive(final ICraftingPatternDetails details) {
        final IAEItemStack[] condensedOutputs;
        IAEItemStack[] o = condensedOutputs = details.getCondensedOutputs();
        for (final IAEItemStack i : condensedOutputs) {
            if (i.equals(this.what)) {
                return false;
            }
        }
        final IAEItemStack[] condensedInputs;
        o = (condensedInputs = details.getCondensedInputs());
        for (final IAEItemStack i : condensedInputs) {
            if (i.equals(this.what)) {
                return false;
            }
        }
        return this.parent == null || this.parent.notRecursive(details);
    }
    
    IAEItemStack request(final MECraftingInventory inv, long l, final IActionSource src) throws CraftBranchFailure, InterruptedException {
        this.job.handlePausing();
        final List<IAEItemStack> thingsUsed = new ArrayList<IAEItemStack>();
        this.what.setStackSize(l);
        if (this.getSlot() >= 0 && this.parent != null && this.parent.details.isCraftable()) {
            final IItemList<IAEItemStack> inventoryList = inv.getItemList();
            Collection<IAEItemStack> itemList;
            if (this.parent.details.canSubstitute()) {
                itemList = inventoryList.findFuzzy(this.what, FuzzyMode.IGNORE_ALL);
            }
            else {
                itemList = Lists.newArrayList();
                final IAEItemStack item = inventoryList.findPrecise(this.what);
                if (item != null) {
                    itemList.add(item);
                }
            }
            for (IAEItemStack fuzz : itemList) {
                if (this.parent.details.isValidItemForSlot(this.getSlot(), fuzz.createItemStack(), this.world)) {
                    fuzz = fuzz.copy();
                    fuzz.setStackSize(l);
                    final IAEItemStack available = inv.extractItems(fuzz, Actionable.MODULATE, src);
                    if (available == null) {
                        continue;
                    }
                    if (!this.exhausted) {
                        final IAEItemStack is = this.job.checkUse(available);
                        if (is != null) {
                            thingsUsed.add(is.copy());
                            this.used.add(is);
                        }
                    }
                    this.bytes += (int)available.getStackSize();
                    l -= available.getStackSize();
                    if (l == 0L) {
                        return available;
                    }
                    continue;
                }
            }
        }
        else {
            final IAEItemStack available2 = inv.extractItems(this.what, Actionable.MODULATE, src);
            if (available2 != null) {
                if (!this.exhausted) {
                    final IAEItemStack is2 = this.job.checkUse(available2);
                    if (is2 != null) {
                        thingsUsed.add(is2.copy());
                        this.used.add(is2);
                    }
                }
                this.bytes += (int)available2.getStackSize();
                l -= available2.getStackSize();
                if (l == 0L) {
                    return available2;
                }
            }
        }
        if (this.canEmit) {
            final IAEItemStack wat = this.what.copy();
            wat.setStackSize(l);
            this.howManyEmitted = wat.getStackSize();
            this.bytes += (int)wat.getStackSize();
            return wat;
        }
        this.exhausted = true;
        if (this.nodes.size() == 1) {
            final CraftingTreeProcess pro = this.nodes.get(0);
            while (pro.possible && l > 0L) {
                final IAEItemStack madeWhat = pro.getAmountCrafted(this.what);
                pro.request(inv, pro.getTimes(l, madeWhat.getStackSize()), src);
                madeWhat.setStackSize(l);
                final IAEItemStack available3 = inv.extractItems(madeWhat, Actionable.MODULATE, src);
                if (available3 != null) {
                    this.bytes += (int)available3.getStackSize();
                    l -= available3.getStackSize();
                    if (l <= 0L) {
                        return available3;
                    }
                    continue;
                }
                else {
                    pro.possible = false;
                }
            }
        }
        else if (this.nodes.size() > 1) {
            for (final CraftingTreeProcess pro2 : this.nodes) {
                try {
                    while (pro2.possible && l > 0L) {
                        final MECraftingInventory subInv = new MECraftingInventory(inv, true, true, true);
                        pro2.request(subInv, 1L, src);
                        this.what.setStackSize(l);
                        final IAEItemStack available4 = subInv.extractItems(this.what, Actionable.MODULATE, src);
                        if (available4 != null) {
                            if (!subInv.commit(src)) {
                                throw new CraftBranchFailure(this.what, l);
                            }
                            this.bytes += (int)available4.getStackSize();
                            l -= available4.getStackSize();
                            if (l <= 0L) {
                                return available4;
                            }
                            continue;
                        }
                        else {
                            pro2.possible = false;
                        }
                    }
                }
                catch (final CraftBranchFailure fail) {
                    pro2.possible = true;
                }
            }
        }
        if (this.sim) {
            this.missing += l;
            this.bytes += (int)l;
            final IAEItemStack rv = this.what.copy();
            rv.setStackSize(l);
            return rv;
        }
        for (final IAEItemStack o : thingsUsed) {
            this.job.refund(o.copy());
            o.setStackSize(-o.getStackSize());
            this.used.add(o);
        }
        throw new CraftBranchFailure(this.what, l);
    }
    
    void dive(final CraftingJob job) {
        if (this.missing > 0L) {
            job.addMissing(this.getStack(this.missing));
        }
        job.addBytes(8 + this.bytes);
        for (final CraftingTreeProcess pro : this.nodes) {
            pro.dive(job);
        }
    }
    
    IAEItemStack getStack(final long size) {
        final IAEItemStack is = this.what.copy();
        is.setStackSize(size);
        return is;
    }
    
    void setSimulate() {
        this.sim = true;
        this.missing = 0L;
        this.bytes = 0;
        this.used.resetStatus();
        this.exhausted = false;
        for (final CraftingTreeProcess pro : this.nodes) {
            pro.setSimulate();
        }
    }
    
    public void setJob(final MECraftingInventory storage, final CraftingCPUCluster craftingCPUCluster, final IActionSource src) throws CraftBranchFailure {
        for (final IAEItemStack i : this.used) {
            final IAEItemStack ex = storage.extractItems(i, Actionable.MODULATE, src);
            if (ex == null || ex.getStackSize() != i.getStackSize()) {
                throw new CraftBranchFailure(i, i.getStackSize());
            }
            craftingCPUCluster.addStorage(ex);
        }
        if (this.howManyEmitted > 0L) {
            final IAEItemStack j = this.what.copy().reset();
            j.setStackSize(this.howManyEmitted);
            craftingCPUCluster.addEmitable(j);
        }
        for (final CraftingTreeProcess pro : this.nodes) {
            pro.setJob(storage, craftingCPUCluster, src);
        }
    }
    
    void getPlan(final IItemList<IAEItemStack> plan) {
        if (this.missing > 0L) {
            final IAEItemStack o = this.what.copy();
            o.setStackSize(this.missing);
            plan.add(o);
        }
        if (this.howManyEmitted > 0L) {
            final IAEItemStack i = this.what.copy();
            i.setCountRequestable(this.howManyEmitted);
            plan.addRequestable(i);
        }
        for (final IAEItemStack j : this.used) {
            plan.add(j.copy());
        }
        for (final CraftingTreeProcess pro : this.nodes) {
            pro.getPlan(plan);
        }
    }
    
    int getSlot() {
        return this.slot;
    }
}
