// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.config;

import javax.annotation.Nonnull;
import java.util.EnumSet;

public enum Settings
{
    LEVEL_EMITTER_MODE((EnumSet<? extends Enum<?>>)EnumSet.allOf(LevelEmitterMode.class)), 
    REDSTONE_EMITTER((EnumSet<? extends Enum<?>>)EnumSet.of(RedstoneMode.HIGH_SIGNAL, RedstoneMode.LOW_SIGNAL)), 
    REDSTONE_CONTROLLED((EnumSet<? extends Enum<?>>)EnumSet.allOf(RedstoneMode.class)), 
    CONDENSER_OUTPUT((EnumSet<? extends Enum<?>>)EnumSet.allOf(CondenserOutput.class)), 
    POWER_UNITS((EnumSet<? extends Enum<?>>)EnumSet.allOf(PowerUnits.class)), 
    ACCESS((EnumSet<? extends Enum<?>>)EnumSet.of(AccessRestriction.READ_WRITE, AccessRestriction.READ, AccessRestriction.WRITE)), 
    SORT_DIRECTION((EnumSet<? extends Enum<?>>)EnumSet.allOf(SortDir.class)), 
    SORT_BY((EnumSet<? extends Enum<?>>)EnumSet.allOf(SortOrder.class)), 
    SEARCH_TOOLTIPS((EnumSet<? extends Enum<?>>)EnumSet.of(YesNo.YES, YesNo.NO)), 
    VIEW_MODE((EnumSet<? extends Enum<?>>)EnumSet.allOf(ViewItems.class)), 
    SEARCH_MODE((EnumSet<? extends Enum<?>>)EnumSet.allOf(SearchBoxMode.class)), 
    ACTIONS((EnumSet<? extends Enum<?>>)EnumSet.allOf(ActionItems.class)), 
    IO_DIRECTION((EnumSet<? extends Enum<?>>)EnumSet.of(RelativeDirection.LEFT, RelativeDirection.RIGHT)), 
    BLOCK((EnumSet<? extends Enum<?>>)EnumSet.of(YesNo.YES, YesNo.NO)), 
    OPERATION_MODE((EnumSet<? extends Enum<?>>)EnumSet.allOf(OperationMode.class)), 
    FULLNESS_MODE((EnumSet<? extends Enum<?>>)EnumSet.allOf(FullnessMode.class)), 
    CRAFT_ONLY((EnumSet<? extends Enum<?>>)EnumSet.of(YesNo.YES, YesNo.NO)), 
    FUZZY_MODE((EnumSet<? extends Enum<?>>)EnumSet.allOf(FuzzyMode.class)), 
    LEVEL_TYPE((EnumSet<? extends Enum<?>>)EnumSet.allOf(LevelType.class)), 
    TERMINAL_STYLE((EnumSet<? extends Enum<?>>)EnumSet.of(TerminalStyle.TALL, TerminalStyle.SMALL)), 
    COPY_MODE((EnumSet<? extends Enum<?>>)EnumSet.allOf(CopyMode.class)), 
    INTERFACE_TERMINAL((EnumSet<? extends Enum<?>>)EnumSet.of(YesNo.YES, YesNo.NO)), 
    CRAFT_VIA_REDSTONE((EnumSet<? extends Enum<?>>)EnumSet.of(YesNo.YES, YesNo.NO)), 
    STORAGE_FILTER((EnumSet<? extends Enum<?>>)EnumSet.allOf(StorageFilter.class)), 
    PLACE_BLOCK((EnumSet<? extends Enum<?>>)EnumSet.of(YesNo.YES, YesNo.NO)), 
    SCHEDULING_MODE((EnumSet<? extends Enum<?>>)EnumSet.allOf(SchedulingMode.class));
    
    private final EnumSet<? extends Enum<?>> values;
    
    private Settings(final EnumSet<? extends Enum<?>> possibleOptions) {
        if (possibleOptions.isEmpty()) {
            throw new IllegalArgumentException("Tried to instantiate an empty setting.");
        }
        this.values = possibleOptions;
    }
    
    public EnumSet<? extends Enum<?>> getPossibleValues() {
        return this.values;
    }
}
