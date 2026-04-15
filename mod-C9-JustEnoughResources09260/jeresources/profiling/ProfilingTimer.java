// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.profiling;

import net.minecraft.world.World;
import jeresources.util.TranslationHelper;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import java.util.Iterator;
import jeresources.config.ConfigHandler;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.command.ICommandSender;

public class ProfilingTimer
{
    private final ICommandSender sender;
    private int totalChunks;
    private final Map<Integer, DimensionCounters> dimensionsMap;
    
    public ProfilingTimer(final ICommandSender sender, final int chunkCount) {
        this.dimensionsMap = new HashMap<Integer, DimensionCounters>();
        this.sender = sender;
        this.totalChunks = chunkCount;
    }
    
    public void startChunk(final int dim) {
        DimensionCounters counters = this.dimensionsMap.get(dim);
        if (counters == null) {
            counters = new DimensionCounters();
            this.dimensionsMap.put(dim, counters);
            this.send("[" + getDimensionName(dim) + "] Started profiling");
        }
        final DimensionCounters dimensionCounters = counters;
        ++dimensionCounters.threadCounter;
    }
    
    public void endChunk(final int dim) {
        final DimensionCounters dimensionCounters;
        final DimensionCounters counters = dimensionCounters = this.dimensionsMap.get(dim);
        --dimensionCounters.threadCounter;
        if (++counters.chunkCounter % 100 == 0) {
            this.sendSpeed(dim);
        }
        if (this.totalChunks == counters.chunkCounter) {
            counters.completed = true;
        }
    }
    
    public void complete() {
        for (final int dim : this.dimensionsMap.keySet()) {
            final DimensionCounters counters = this.dimensionsMap.get(dim);
            counters.completed = true;
            this.send("[" + getDimensionName(dim) + "] Completed profiling of " + this.getBlocksPerLayer(dim) * 256L + " blocks in " + (System.currentTimeMillis() - counters.start) + " ms saved to " + ConfigHandler.getWorldGenFile());
        }
    }
    
    public synchronized boolean isCompleted() {
        for (final DimensionCounters counters : this.dimensionsMap.values()) {
            if (!counters.completed) {
                return false;
            }
        }
        return true;
    }
    
    private void send(final String s) {
        this.sender.func_145747_a((ITextComponent)new TextComponentTranslation(s, new Object[0]));
    }
    
    private void sendSpeed(final int dim) {
        final DimensionCounters counters = this.dimensionsMap.get(dim);
        final float time = (System.currentTimeMillis() - counters.start) * 1.0f / counters.chunkCounter;
        final String message = "[" + getDimensionName(dim) + "] Scanned " + counters.chunkCounter + " chunks at " + String.format("%3.2f", time) + " ms/chunk";
        this.send(message);
    }
    
    public long getBlocksPerLayer(final int dim) {
        final DimensionCounters counters = this.dimensionsMap.get(dim);
        return counters.chunkCounter * 16 * 16;
    }
    
    private static String getDimensionName(final int dim) {
        final World world = (World)DimensionManager.getWorld(dim);
        if (world == null || world.field_73011_w == null) {
            return "Dim " + dim;
        }
        return "Dim " + dim + ": " + TranslationHelper.tryDimensionTranslate(DimensionManager.getProvider(dim).func_186058_p().func_186065_b());
    }
    
    private static class DimensionCounters
    {
        public final long start;
        public int chunkCounter;
        public int threadCounter;
        public boolean completed;
        
        private DimensionCounters() {
            this.start = System.currentTimeMillis();
        }
    }
}
