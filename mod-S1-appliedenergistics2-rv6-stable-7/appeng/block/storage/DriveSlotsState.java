// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.storage;

import appeng.api.implementations.tiles.IChestOrDrive;

public class DriveSlotsState
{
    private final DriveSlotState[] slots;
    
    private DriveSlotsState(final DriveSlotState[] slots) {
        this.slots = slots;
    }
    
    public DriveSlotState getState(final int index) {
        if (index >= this.slots.length) {
            return DriveSlotState.EMPTY;
        }
        return this.slots[index];
    }
    
    public int getSlotCount() {
        return this.slots.length;
    }
    
    public static DriveSlotsState fromChestOrDrive(final IChestOrDrive chestOrDrive) {
        final DriveSlotState[] slots = new DriveSlotState[chestOrDrive.getCellCount()];
        for (int i = 0; i < chestOrDrive.getCellCount(); ++i) {
            if (!chestOrDrive.isPowered()) {
                if (chestOrDrive.getCellStatus(i) != 0) {
                    slots[i] = DriveSlotState.OFFLINE;
                }
                else {
                    slots[i] = DriveSlotState.EMPTY;
                }
            }
            else {
                slots[i] = DriveSlotState.fromCellStatus(chestOrDrive.getCellStatus(i));
            }
        }
        return new DriveSlotsState(slots);
    }
    
    public static DriveSlotsState createEmpty(final int slotCount) {
        final DriveSlotState[] slots = new DriveSlotState[slotCount];
        for (int i = 0; i < slotCount; ++i) {
            slots[i] = DriveSlotState.EMPTY;
        }
        return new DriveSlotsState(slots);
    }
}
