// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import javax.annotation.Nonnull;
import appeng.api.networking.crafting.ICraftingCPU;

public class CraftingCPURecord implements Comparable<CraftingCPURecord>
{
    private final String myName;
    private final ICraftingCPU cpu;
    private final long size;
    private final int processors;
    
    public CraftingCPURecord(final long size, final int coProcessors, final ICraftingCPU server) {
        this.size = size;
        this.processors = coProcessors;
        this.cpu = server;
        this.myName = server.getName();
    }
    
    @Override
    public int compareTo(@Nonnull final CraftingCPURecord o) {
        final int a = Long.compare(o.getProcessors(), this.getProcessors());
        if (a != 0) {
            return a;
        }
        return Long.compare(o.getSize(), this.getSize());
    }
    
    ICraftingCPU getCpu() {
        return this.cpu;
    }
    
    String getName() {
        return this.myName;
    }
    
    int getProcessors() {
        return this.processors;
    }
    
    long getSize() {
        return this.size;
    }
}
