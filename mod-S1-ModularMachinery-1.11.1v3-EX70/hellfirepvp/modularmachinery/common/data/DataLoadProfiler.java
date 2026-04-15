// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.data;

import java.util.Arrays;
import java.util.Iterator;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import hellfirepvp.modularmachinery.ModularMachinery;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import java.util.LinkedList;
import java.util.List;

public class DataLoadProfiler
{
    private List<StatusLine> statusLines;
    
    public DataLoadProfiler() {
        this.statusLines = new LinkedList<StatusLine>();
    }
    
    public StatusLine createLine(final String name) {
        final StatusLine sl = new StatusLine(name);
        this.statusLines.add(sl);
        return sl;
    }
    
    public void printLines(@Nullable final EntityPlayer additionalReceiver) {
        for (final StatusLine sl : this.statusLines) {
            final String out = sl.toString();
            ModularMachinery.log.info(out);
            if (additionalReceiver != null) {
                additionalReceiver.func_145747_a((ITextComponent)new TextComponentString(out));
            }
        }
    }
    
    public static class StatusLine
    {
        private List<Status> lineComponents;
        private String name;
        
        public StatusLine(final String name) {
            this.lineComponents = new LinkedList<Status>();
            this.name = name;
        }
        
        public Status appendStatus(final String regexName) {
            final Status s = new Status(regexName);
            this.lineComponents.add(s);
            return s;
        }
        
        @Override
        public String toString() {
            return this.name + Arrays.toString(this.lineComponents.toArray());
        }
    }
    
    public static class Status
    {
        private int counter;
        private final String name;
        
        public Status(final String name) {
            this.counter = 0;
            this.name = name;
        }
        
        public void incrementCounter() {
            ++this.counter;
        }
        
        public void setCounter(final int counter) {
            this.counter = counter;
        }
        
        public int getCounter() {
            return this.counter;
        }
        
        @Override
        public String toString() {
            return String.format(this.name, this.counter);
        }
    }
}
