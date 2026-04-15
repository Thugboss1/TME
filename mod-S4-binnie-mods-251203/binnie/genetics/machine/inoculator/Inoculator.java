// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.inoculator;

public class Inoculator
{
    public static final int SLOT_SERUM_VIAL = 0;
    public static final int[] SLOT_SERUM_RESERVE;
    public static final int[] SLOT_SERUM_EXPENDED;
    public static final int[] SLOT_RESERVE;
    public static final int SLOT_TARGET = 9;
    public static final int[] SLOT_FINISHED;
    public static final int TANK_VEKTOR = 0;
    
    static {
        SLOT_SERUM_RESERVE = new int[] { 1, 2 };
        SLOT_SERUM_EXPENDED = new int[] { 3, 4 };
        SLOT_RESERVE = new int[] { 5, 6, 7, 8 };
        SLOT_FINISHED = new int[] { 10, 11, 12, 13 };
    }
}
