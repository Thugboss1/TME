// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.util;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import appeng.api.AEApi;
import net.minecraft.nbt.NBTTagCompound;
import io.github.phantamanta44.libnine.util.data.ByteUtils;
import java.util.Iterator;
import appeng.helpers.NonNullArrayIterator;
import com.google.common.collect.ImmutableSet;
import java.util.concurrent.ExecutionException;
import io.github.phantamanta44.libnine.util.ImpossibilityRealizedException;
import appeng.api.networking.crafting.ICraftingCPU;
import appeng.api.networking.crafting.ICraftingCallback;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.crafting.ICraftingGrid;
import appeng.api.networking.IGrid;
import net.minecraft.world.World;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.networking.crafting.ICraftingLink;
import appeng.api.networking.crafting.ICraftingJob;
import java.util.concurrent.Future;
import appeng.api.networking.crafting.ICraftingRequester;
import io.github.phantamanta44.libnine.util.data.ISerializable;

public class ThrEngCraftingTracker implements ISerializable
{
    private final ICraftingRequester owner;
    private final Future<ICraftingJob>[] jobs;
    private final ICraftingLink[] links;
    
    public ThrEngCraftingTracker(final ICraftingRequester owner, final int size) {
        this.owner = owner;
        this.jobs = new Future[size];
        this.links = new ICraftingLink[size];
    }
    
    public boolean requestCrafting(final int slot, final IAEItemStack item, final World world, final IGrid grid, final ICraftingGrid crafting, final IActionSource actionSrc) {
        if (this.links[slot] != null) {
            return false;
        }
        final Future<ICraftingJob> jobTask = this.jobs[slot];
        if (jobTask == null) {
            this.jobs[slot] = crafting.beginCraftingJob(world, grid, actionSrc, item.copy(), (ICraftingCallback)null);
        }
        else if (jobTask.isDone()) {
            try {
                final ICraftingJob job = jobTask.get();
                if (job != null) {
                    final ICraftingLink link = crafting.submitJob(job, this.owner, (ICraftingCPU)null, false, actionSrc);
                    this.jobs[slot] = null;
                    if (link != null) {
                        this.links[slot] = link;
                        this.updateLinks();
                        return true;
                    }
                }
            }
            catch (final InterruptedException | ExecutionException e) {
                throw new ImpossibilityRealizedException((Throwable)e);
            }
        }
        return false;
    }
    
    public ImmutableSet<ICraftingLink> getRequestedJobs() {
        return (ImmutableSet<ICraftingLink>)ImmutableSet.copyOf((Iterator)new NonNullArrayIterator((Object[])this.links));
    }
    
    public boolean isSlotOpen(final int slot) {
        return this.links[slot] == null;
    }
    
    public boolean onJobStateChange(final ICraftingLink link) {
        for (int i = 0; i < this.links.length; ++i) {
            if (this.links[i] == link) {
                this.links[i] = null;
                this.updateLinks();
                return true;
            }
        }
        return false;
    }
    
    private void updateLinks() {
        for (int i = 0; i < this.links.length; ++i) {
            if (this.links[i] != null && (this.links[i].isCanceled() || this.links[i].isDone())) {
                this.links[i] = null;
            }
        }
    }
    
    public void serBytes(final ByteUtils.Writer data) {
        int mask = 0;
        for (int i = 0; i < this.links.length; ++i) {
            if (this.links[i] != null) {
                mask |= 1 << i;
            }
        }
        data.writeVarPrecision(mask);
        for (final ICraftingLink link : this.links) {
            if (link != null) {
                final NBTTagCompound dto = new NBTTagCompound();
                link.writeToNBT(dto);
                data.writeTagCompound(dto);
            }
        }
    }
    
    public void deserBytes(final ByteUtils.Reader data) {
        final int mask = data.readVarPrecision();
        for (int i = 0; i < this.links.length; ++i) {
            if ((mask & 1 << i) != 0x0) {
                this.links[i] = AEApi.instance().storage().loadCraftingLink(data.readTagCompound(), this.owner);
            }
            else {
                this.links[i] = null;
            }
        }
    }
    
    public void serNBT(final NBTTagCompound tag) {
        final NBTTagList linksDto = new NBTTagList();
        for (final ICraftingLink link : this.links) {
            final NBTTagCompound linkDto = new NBTTagCompound();
            if (link != null) {
                link.writeToNBT(linkDto);
            }
            linksDto.func_74742_a((NBTBase)linkDto);
        }
        tag.func_74782_a("Links", (NBTBase)linksDto);
    }
    
    public void deserNBT(final NBTTagCompound tag) {
        final NBTTagList linksDto = tag.func_150295_c("Links", 10);
        for (int i = 0; i < this.links.length; ++i) {
            final NBTTagCompound linkDto = linksDto.func_150305_b(i);
            if (linkDto.func_82582_d()) {
                this.links[i] = null;
            }
            else {
                this.links[i] = AEApi.instance().storage().loadCraftingLink(linkDto, this.owner);
            }
        }
    }
}
