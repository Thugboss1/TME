// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.util;

import com.google.common.collect.ImmutableList;
import java.util.List;

public class SlotType
{
    public enum BasicIO
    {
        INPUT(true, false), 
        OUTPUT(false, true), 
        OMNI(true, true), 
        NONE(false, false);
        
        public static final List<BasicIO> VALUES;
        public boolean allowsInput;
        public boolean allowsOutput;
        
        public static BasicIO get(final int index) {
            return (index >= 0 && index < BasicIO.VALUES.size()) ? BasicIO.VALUES.get(index) : BasicIO.NONE;
        }
        
        private BasicIO(final boolean allowsInput, final boolean allowsOutput) {
            this.allowsInput = allowsInput;
            this.allowsOutput = allowsOutput;
        }
        
        public BasicIO next() {
            return BasicIO.VALUES.get((this.ordinal() + 1) % BasicIO.VALUES.size());
        }
        
        public BasicIO prev() {
            final int valueCount = BasicIO.VALUES.size();
            return BasicIO.VALUES.get((this.ordinal() + valueCount - 1) % valueCount);
        }
        
        static {
            VALUES = (List)ImmutableList.copyOf((Object[])values());
        }
    }
}
