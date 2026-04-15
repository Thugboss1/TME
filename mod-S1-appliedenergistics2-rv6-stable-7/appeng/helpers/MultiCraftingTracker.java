// 
// Decompiled by Procyon v0.6.0
// 

package appeng.helpers;

import java.util.Iterator;
import com.google.common.collect.ImmutableSet;
import appeng.api.networking.crafting.ICraftingCallback;
import java.util.concurrent.ExecutionException;
import appeng.api.networking.crafting.ICraftingCPU;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.crafting.ICraftingGrid;
import appeng.api.networking.IGrid;
import net.minecraft.world.World;
import appeng.util.InventoryAdaptor;
import appeng.api.storage.data.IAEItemStack;
import net.minecraft.nbt.NBTBase;
import appeng.api.AEApi;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.networking.crafting.ICraftingLink;
import appeng.api.networking.crafting.ICraftingJob;
import java.util.concurrent.Future;
import appeng.api.networking.crafting.ICraftingRequester;

public class MultiCraftingTracker
{
    private final int size;
    private final ICraftingRequester owner;
    private Future<ICraftingJob>[] jobs;
    private ICraftingLink[] links;
    
    public MultiCraftingTracker(final ICraftingRequester o, final int size) {
        this.jobs = null;
        this.links = null;
        this.owner = o;
        this.size = size;
    }
    
    public void readFromNBT(final NBTTagCompound extra) {
        for (int x = 0; x < this.size; ++x) {
            final NBTTagCompound link = extra.func_74775_l("links-" + x);
            if (link != null && !link.func_82582_d()) {
                this.setLink(x, AEApi.instance().storage().loadCraftingLink(link, this.owner));
            }
        }
    }
    
    public void writeToNBT(final NBTTagCompound extra) {
        for (int x = 0; x < this.size; ++x) {
            final ICraftingLink link = this.getLink(x);
            if (link != null) {
                final NBTTagCompound ln = new NBTTagCompound();
                link.writeToNBT(ln);
                extra.func_74782_a("links-" + x, (NBTBase)ln);
            }
        }
    }
    
    public boolean handleCrafting(final int x, final long itemToCraft, final IAEItemStack ais, final InventoryAdaptor d, final World w, final IGrid g, final ICraftingGrid cg, final IActionSource mySrc) {
        if (ais != null && d.simulateAdd(ais.createItemStack()).func_190926_b()) {
            final Future<ICraftingJob> craftingJob = this.getJob(x);
            if (this.getLink(x) != null) {
                return false;
            }
            if (craftingJob != null) {
                try {
                    ICraftingJob job = null;
                    if (craftingJob.isDone()) {
                        job = craftingJob.get();
                    }
                    if (job != null) {
                        final ICraftingLink link = cg.submitJob(job, this.owner, null, false, mySrc);
                        this.setJob(x, null);
                        if (link != null) {
                            this.setLink(x, link);
                            return true;
                        }
                    }
                }
                catch (final InterruptedException ex) {}
                catch (final ExecutionException ex2) {}
            }
            else if (this.getLink(x) == null) {
                final IAEItemStack aisC = ais.copy();
                aisC.setStackSize(itemToCraft);
                this.setJob(x, cg.beginCraftingJob(w, g, mySrc, aisC, null));
            }
        }
        return false;
    }
    
    public ImmutableSet<ICraftingLink> getRequestedJobs() {
        if (this.links == null) {
            return (ImmutableSet<ICraftingLink>)ImmutableSet.of();
        }
        return (ImmutableSet<ICraftingLink>)ImmutableSet.copyOf((Iterator)new NonNullArrayIterator(this.links));
    }
    
    public void jobStateChange(final ICraftingLink link) {
        if (this.links != null) {
            for (int x = 0; x < this.links.length; ++x) {
                if (this.links[x] == link) {
                    this.setLink(x, null);
                    return;
                }
            }
        }
    }
    
    int getSlot(final ICraftingLink link) {
        if (this.links != null) {
            for (int x = 0; x < this.links.length; ++x) {
                if (this.links[x] == link) {
                    return x;
                }
            }
        }
        return -1;
    }
    
    void cancel() {
        if (this.links != null) {
            for (final ICraftingLink l : this.links) {
                if (l != null) {
                    l.cancel();
                }
            }
            this.links = null;
        }
        if (this.jobs != null) {
            for (final Future<ICraftingJob> i : this.jobs) {
                if (i != null) {
                    i.cancel(true);
                }
            }
            this.jobs = null;
        }
    }
    
    boolean isBusy(final int slot) {
        return this.getLink(slot) != null || this.getJob(slot) != null;
    }
    
    private ICraftingLink getLink(final int slot) {
        if (this.links == null) {
            return null;
        }
        return this.links[slot];
    }
    
    private void setLink(final int slot, final ICraftingLink l) {
        if (this.links == null) {
            this.links = new ICraftingLink[this.size];
        }
        this.links[slot] = l;
        boolean hasStuff = false;
        for (int x = 0; x < this.links.length; ++x) {
            final ICraftingLink g = this.links[x];
            if (g == null || g.isCanceled() || g.isDone()) {
                this.links[x] = null;
            }
            else {
                hasStuff = true;
            }
        }
        if (!hasStuff) {
            this.links = null;
        }
    }
    
    private Future<ICraftingJob> getJob(final int slot) {
        if (this.jobs == null) {
            return null;
        }
        return this.jobs[slot];
    }
    
    private void setJob(final int slot, final Future<ICraftingJob> l) {
        if (this.jobs == null) {
            this.jobs = new Future[this.size];
        }
        this.jobs[slot] = l;
        boolean hasStuff = false;
        for (final Future<ICraftingJob> job : this.jobs) {
            if (job != null) {
                hasStuff = true;
            }
        }
        if (!hasStuff) {
            this.jobs = null;
        }
    }
}
