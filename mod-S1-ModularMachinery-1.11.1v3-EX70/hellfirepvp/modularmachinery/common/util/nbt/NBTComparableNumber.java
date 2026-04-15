// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util.nbt;

import javax.annotation.Nullable;
import net.minecraft.nbt.NBTPrimitive;

public interface NBTComparableNumber
{
    boolean test(final NBTPrimitive p0);
    
    public enum ComparisonMode
    {
        LESS_EQUAL("<="), 
        EQUAL("=="), 
        GREATER_EQUAL(">="), 
        LESS("<"), 
        GREATER(">");
        
        private final String identifier;
        
        private ComparisonMode(final String identifier) {
            this.identifier = identifier;
        }
        
        public String getIdentifier() {
            return this.identifier;
        }
        
        @Nullable
        public static ComparisonMode peekMode(final String strModeAndValue) {
            final ComparisonMode[] values = values();
            final int length = values.length;
            int j = 0;
        Label_0009:
            while (j < length) {
                final ComparisonMode mode = values[j];
                final String id = mode.getIdentifier();
                final char[] charArray = id.toCharArray();
                for (int i = 0; i < charArray.length; ++i) {
                    final char c = charArray[i];
                    if (strModeAndValue.charAt(i) != c) {
                        ++j;
                        continue Label_0009;
                    }
                }
                return mode;
            }
            return null;
        }
        
        public boolean testByte(final byte original, final byte toTest) {
            switch (this) {
                case LESS: {
                    return toTest < original;
                }
                case LESS_EQUAL: {
                    return toTest <= original;
                }
                case EQUAL: {
                    return toTest == original;
                }
                case GREATER_EQUAL: {
                    return toTest >= original;
                }
                case GREATER: {
                    return toTest > original;
                }
                default: {
                    throw new IllegalStateException("What am i?");
                }
            }
        }
        
        public boolean testInt(final int original, final int toTest) {
            switch (this) {
                case LESS: {
                    return toTest < original;
                }
                case LESS_EQUAL: {
                    return toTest <= original;
                }
                case EQUAL: {
                    return toTest == original;
                }
                case GREATER_EQUAL: {
                    return toTest >= original;
                }
                case GREATER: {
                    return toTest > original;
                }
                default: {
                    throw new IllegalStateException("What am i?");
                }
            }
        }
        
        public boolean testShort(final short original, final short toTest) {
            switch (this) {
                case LESS: {
                    return toTest < original;
                }
                case LESS_EQUAL: {
                    return toTest <= original;
                }
                case EQUAL: {
                    return toTest == original;
                }
                case GREATER_EQUAL: {
                    return toTest >= original;
                }
                case GREATER: {
                    return toTest > original;
                }
                default: {
                    throw new IllegalStateException("What am i?");
                }
            }
        }
        
        public boolean testLong(final long original, final long toTest) {
            switch (this) {
                case LESS: {
                    return toTest < original;
                }
                case LESS_EQUAL: {
                    return toTest <= original;
                }
                case EQUAL: {
                    return toTest == original;
                }
                case GREATER_EQUAL: {
                    return toTest >= original;
                }
                case GREATER: {
                    return toTest > original;
                }
                default: {
                    throw new IllegalStateException("What am i?");
                }
            }
        }
        
        public boolean testFloat(final float original, final float toTest) {
            switch (this) {
                case LESS: {
                    return toTest < original;
                }
                case LESS_EQUAL: {
                    return toTest <= original;
                }
                case EQUAL: {
                    return toTest == original;
                }
                case GREATER_EQUAL: {
                    return toTest >= original;
                }
                case GREATER: {
                    return toTest > original;
                }
                default: {
                    throw new IllegalStateException("What am i?");
                }
            }
        }
        
        public boolean testDouble(final double original, final double toTest) {
            switch (this) {
                case LESS: {
                    return toTest < original;
                }
                case LESS_EQUAL: {
                    return toTest <= original;
                }
                case EQUAL: {
                    return toTest == original;
                }
                case GREATER_EQUAL: {
                    return toTest >= original;
                }
                case GREATER: {
                    return toTest > original;
                }
                default: {
                    throw new IllegalStateException("What am i?");
                }
            }
        }
    }
}
