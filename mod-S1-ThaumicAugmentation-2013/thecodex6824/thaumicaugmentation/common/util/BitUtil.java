// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.util;

public final class BitUtil
{
    private BitUtil() {
    }
    
    public static boolean isBitSet(final int meta, final int bit) {
        return (meta >> bit & 0x1) == 0x1;
    }
    
    public static int getBits(final int meta, final int start, final int end) {
        int result = 0;
        for (int i = start; i < end; ++i) {
            result |= (meta & 1 << i) >>> start;
        }
        return result;
    }
    
    public static int setBit(int meta, final int bit, final boolean predicate) {
        return predicate ? (meta |= 1 << bit) : meta;
    }
    
    public static int setOrClearBit(int meta, final int bit, final boolean predicate) {
        return predicate ? (meta |= 1 << bit) : (meta & ~(1 << bit));
    }
    
    public static int setBits(int meta, final int start, final int end, final int number) {
        for (int i = start; i < end; ++i) {
            meta |= (number & 1 << i - start) << start;
        }
        return meta;
    }
}
