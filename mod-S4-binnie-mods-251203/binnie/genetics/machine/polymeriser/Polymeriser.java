// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.polymeriser;

public class Polymeriser
{
    public static final int TANK_BACTERIA = 0;
    public static final int TANK_DNA = 1;
    public static final int SLOT_SERUM = 0;
    public static final int SLOT_GOLD = 1;
    public static final int[] SLOT_SERUM_RESERVE;
    public static final int[] SLOT_SERUM_FINISHED;
    
    static {
        SLOT_SERUM_RESERVE = new int[] { 2, 3, 4, 5 };
        SLOT_SERUM_FINISHED = new int[] { 6, 7, 8, 9 };
    }
}
