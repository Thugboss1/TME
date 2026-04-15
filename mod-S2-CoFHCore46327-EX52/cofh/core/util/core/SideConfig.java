// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.core;

public class SideConfig
{
    public int numConfig;
    public int[] sideTypes;
    public int[][] slotGroups;
    public byte[] defaultSides;
    public static final int NONE = 0;
    public static final int INPUT_ALL = 1;
    public static final int OUTPUT_PRIMARY = 2;
    public static final int OUTPUT_SECONDARY = 3;
    public static final int OUTPUT_ALL = 4;
    public static final int INPUT_PRIMARY = 5;
    public static final int INPUT_SECONDARY = 6;
    public static final int OPEN = 7;
    public static final int OMNI = 8;
    public static boolean[] SIDE_INSERTION;
    public static boolean[] SIDE_EXTRACTION;
    public static boolean[] SIDE_INPUT_PRIMARY;
    public static boolean[] SIDE_INPUT_SECONDARY;
    public static boolean[] SIDE_OUTPUT_PRIMARY;
    public static boolean[] SIDE_OUTPUT_SECONDARY;
    
    public static boolean allowInsertion(final int type) {
        return SideConfig.SIDE_INSERTION[type];
    }
    
    public static boolean allowExtraction(final int type) {
        return SideConfig.SIDE_EXTRACTION[type];
    }
    
    public static boolean isPrimaryInput(final int type) {
        return SideConfig.SIDE_INPUT_PRIMARY[type];
    }
    
    public static boolean isSecondaryInput(final int type) {
        return SideConfig.SIDE_INPUT_SECONDARY[type];
    }
    
    public static boolean isPrimaryOutput(final int type) {
        return SideConfig.SIDE_OUTPUT_PRIMARY[type];
    }
    
    public static boolean isSecondaryOutput(final int type) {
        return SideConfig.SIDE_OUTPUT_SECONDARY[type];
    }
    
    static {
        SideConfig.SIDE_INSERTION = new boolean[] { false, true, false, false, false, true, true, true, true };
        SideConfig.SIDE_EXTRACTION = new boolean[] { false, true, true, true, true, true, true, true, true };
        SideConfig.SIDE_INPUT_PRIMARY = new boolean[] { false, true, false, false, false, true, false, false, true };
        SideConfig.SIDE_INPUT_SECONDARY = new boolean[] { false, true, false, false, false, false, true, false, true };
        SideConfig.SIDE_OUTPUT_PRIMARY = new boolean[] { false, false, true, false, true, false, false, false, true };
        SideConfig.SIDE_OUTPUT_SECONDARY = new boolean[] { false, false, false, true, true, false, false, false, true };
    }
}
