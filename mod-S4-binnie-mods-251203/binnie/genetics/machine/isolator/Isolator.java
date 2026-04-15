// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.isolator;

public class Isolator
{
    public static final int SLOT_ENZYME = 0;
    public static final int SLOT_SEQUENCER_VIAL = 1;
    public static final int[] SLOT_RESERVE;
    public static final int SLOT_TARGET = 5;
    public static final int SLOT_RESULUT = 6;
    public static final int[] SLOT_FINISHED;
    public static final int TANK_ETHANOL = 0;
    
    static {
        SLOT_RESERVE = new int[] { 2, 3, 4 };
        SLOT_FINISHED = new int[] { 7, 8, 9, 10, 11, 12 };
    }
}
