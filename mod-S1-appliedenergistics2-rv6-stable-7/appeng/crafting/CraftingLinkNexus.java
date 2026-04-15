// 
// Decompiled by Procyon v0.6.0
// 

package appeng.crafting;

import appeng.api.networking.IGridHost;
import appeng.api.networking.crafting.ICraftingLink;
import appeng.me.cache.CraftingGridCache;
import appeng.api.networking.IGrid;

public class CraftingLinkNexus
{
    private final String craftID;
    private boolean canceled;
    private boolean done;
    private int tickOfDeath;
    private CraftingLink req;
    private CraftingLink cpu;
    
    public CraftingLinkNexus(final String craftID) {
        this.canceled = false;
        this.done = false;
        this.tickOfDeath = 0;
        this.craftID = craftID;
    }
    
    public boolean isDead(final IGrid g, final CraftingGridCache craftingGridCache) {
        if (this.canceled || this.done) {
            return true;
        }
        if (this.getRequest() == null || this.cpu == null) {
            ++this.tickOfDeath;
        }
        else {
            final boolean hasCpu = craftingGridCache.hasCpu(this.cpu.getCpu());
            final boolean hasMachine = this.getRequest().getRequester().getActionableNode().getGrid() == g;
            if (hasCpu && hasMachine) {
                this.tickOfDeath = 0;
            }
            else {
                this.tickOfDeath += 60;
            }
        }
        if (this.tickOfDeath > 60) {
            this.cancel();
            return true;
        }
        return false;
    }
    
    void cancel() {
        this.canceled = true;
        if (this.getRequest() != null) {
            this.getRequest().setCanceled(true);
            if (this.getRequest().getRequester() != null) {
                this.getRequest().getRequester().jobStateChange(this.getRequest());
            }
        }
        if (this.cpu != null) {
            this.cpu.setCanceled(true);
        }
    }
    
    void remove(final CraftingLink craftingLink) {
        if (this.getRequest() == craftingLink) {
            this.setRequest(null);
        }
        else if (this.cpu == craftingLink) {
            this.cpu = null;
        }
    }
    
    void add(final CraftingLink craftingLink) {
        if (craftingLink.getCpu() != null) {
            this.cpu = craftingLink;
        }
        else if (craftingLink.getRequester() != null) {
            this.setRequest(craftingLink);
        }
    }
    
    boolean isCanceled() {
        return this.canceled;
    }
    
    boolean isDone() {
        return this.done;
    }
    
    void markDone() {
        this.done = true;
        if (this.getRequest() != null) {
            this.getRequest().setDone(true);
            if (this.getRequest().getRequester() != null) {
                this.getRequest().getRequester().jobStateChange(this.getRequest());
            }
        }
        if (this.cpu != null) {
            this.cpu.setDone(true);
        }
    }
    
    public boolean isMachine(final IGridHost machine) {
        return this.getRequest() == machine;
    }
    
    public void removeNode() {
        if (this.getRequest() != null) {
            this.getRequest().setNexus(null);
        }
        this.setRequest(null);
        this.tickOfDeath = 0;
    }
    
    public CraftingLink getRequest() {
        return this.req;
    }
    
    public void setRequest(final CraftingLink req) {
        this.req = req;
    }
}
