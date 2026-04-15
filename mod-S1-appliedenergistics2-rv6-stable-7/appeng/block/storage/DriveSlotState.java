// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.storage;

import net.minecraft.util.IStringSerializable;

public enum DriveSlotState implements IStringSerializable
{
    EMPTY("empty"), 
    OFFLINE("offline"), 
    ONLINE("online"), 
    TYPES_FULL("types_full"), 
    FULL("full");
    
    private final String name;
    
    private DriveSlotState(final String name) {
        this.name = name;
    }
    
    public String func_176610_l() {
        return this.name;
    }
    
    public static DriveSlotState fromCellStatus(final int cellStatus) {
        switch (cellStatus) {
            default: {
                return DriveSlotState.EMPTY;
            }
            case 1: {
                return DriveSlotState.ONLINE;
            }
            case 2: {
                return DriveSlotState.TYPES_FULL;
            }
            case 3: {
                return DriveSlotState.FULL;
            }
        }
    }
}
