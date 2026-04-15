// 
// Decompiled by Procyon v0.6.0
// 

package appeng.crafting;

import appeng.api.config.Actionable;
import appeng.api.storage.data.IAEItemStack;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.networking.crafting.ICraftingCPU;
import appeng.api.networking.crafting.ICraftingRequester;
import appeng.api.networking.crafting.ICraftingLink;

public class CraftingLink implements ICraftingLink
{
    private final ICraftingRequester req;
    private final ICraftingCPU cpu;
    private final String CraftID;
    private final boolean standalone;
    private boolean canceled;
    private boolean done;
    private CraftingLinkNexus tie;
    
    public CraftingLink(final NBTTagCompound data, final ICraftingRequester req) {
        this.canceled = false;
        this.done = false;
        this.CraftID = data.func_74779_i("CraftID");
        this.setCanceled(data.func_74767_n("canceled"));
        this.setDone(data.func_74767_n("done"));
        this.standalone = data.func_74767_n("standalone");
        if (!data.func_74764_b("req") || !data.func_74767_n("req")) {
            throw new IllegalStateException("Invalid Crafting Link for Object");
        }
        this.req = req;
        this.cpu = null;
    }
    
    public CraftingLink(final NBTTagCompound data, final ICraftingCPU cpu) {
        this.canceled = false;
        this.done = false;
        this.CraftID = data.func_74779_i("CraftID");
        this.setCanceled(data.func_74767_n("canceled"));
        this.setDone(data.func_74767_n("done"));
        this.standalone = data.func_74767_n("standalone");
        if (!data.func_74764_b("req") || data.func_74767_n("req")) {
            throw new IllegalStateException("Invalid Crafting Link for Object");
        }
        this.cpu = cpu;
        this.req = null;
    }
    
    @Override
    public boolean isCanceled() {
        return this.canceled || (!this.done && this.tie != null && this.tie.isCanceled());
    }
    
    @Override
    public boolean isDone() {
        return this.done || (!this.canceled && this.tie != null && this.tie.isDone());
    }
    
    @Override
    public void cancel() {
        if (this.done) {
            return;
        }
        this.setCanceled(true);
        if (this.tie != null) {
            this.tie.cancel();
        }
        this.tie = null;
    }
    
    @Override
    public boolean isStandalone() {
        return this.standalone;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74778_a("CraftID", this.CraftID);
        tag.func_74757_a("canceled", this.isCanceled());
        tag.func_74757_a("done", this.isDone());
        tag.func_74757_a("standalone", this.standalone);
        tag.func_74757_a("req", this.getRequester() != null);
    }
    
    @Override
    public String getCraftingID() {
        return this.CraftID;
    }
    
    public void setNexus(final CraftingLinkNexus n) {
        if (this.tie != null) {
            this.tie.remove(this);
        }
        if (this.isCanceled() && n != null) {
            n.cancel();
            this.tie = null;
            return;
        }
        if ((this.tie = n) != null) {
            n.add(this);
        }
    }
    
    public IAEItemStack injectItems(final IAEItemStack input, final Actionable mode) {
        if (this.tie == null || this.tie.getRequest() == null || this.tie.getRequest().getRequester() == null) {
            return input;
        }
        return this.tie.getRequest().getRequester().injectCraftedItems(this.tie.getRequest(), input, mode);
    }
    
    public void markDone() {
        if (this.tie != null) {
            this.tie.markDone();
        }
    }
    
    void setCanceled(final boolean canceled) {
        this.canceled = canceled;
    }
    
    ICraftingRequester getRequester() {
        return this.req;
    }
    
    ICraftingCPU getCpu() {
        return this.cpu;
    }
    
    void setDone(final boolean done) {
        this.done = done;
    }
}
