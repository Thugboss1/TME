// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.sequencer;

import binnie.core.resource.BinnieSprite;

public class Sequencer
{
    public static final int SLOT_DYE = 0;
    public static final int[] SLOT_RESERVE;
    public static final int SLOT_TARGET = 5;
    public static final int SLOT_DONE = 6;
    public static BinnieSprite fxSeqA;
    public static BinnieSprite fxSeqG;
    public static BinnieSprite fxSeqT;
    public static BinnieSprite fxSeqC;
    
    static {
        SLOT_RESERVE = new int[] { 1, 2, 3, 4 };
    }
}
