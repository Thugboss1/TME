// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.localization;

import net.minecraft.util.text.translation.I18n;

public enum ButtonToolTips
{
    PowerUnits, 
    IOMode, 
    CondenserOutput, 
    RedstoneMode, 
    MatchingFuzzy, 
    MatchingMode, 
    TransferDirection, 
    SortOrder, 
    SortBy, 
    View, 
    PartitionStorage, 
    Clear, 
    FuzzyMode, 
    OperationMode, 
    TrashController, 
    InterfaceBlockingMode, 
    InterfaceCraftingMode, 
    Trash, 
    MatterBalls, 
    Singularity, 
    Read, 
    Write, 
    ReadWrite, 
    AlwaysActive, 
    ActiveWithoutSignal, 
    ActiveWithSignal, 
    ActiveOnPulse, 
    EmitLevelsBelow, 
    EmitLevelAbove, 
    MatchingExact, 
    TransferToNetwork, 
    TransferToStorageCell, 
    ToggleSortDirection, 
    SearchMode_Auto, 
    SearchMode_Standard, 
    SearchMode_JEIAuto, 
    SearchMode_JEIStandard, 
    SearchMode_AutoKeep, 
    SearchMode_StandardKeep, 
    SearchMode_JEIAutoKeep, 
    SearchMode_JEIStandardKeep, 
    SearchMode, 
    ItemName, 
    NumberOfItems, 
    PartitionStorageHint, 
    ClearSettings, 
    StoredItems, 
    StoredCraftable, 
    Craftable, 
    FZPercent_25, 
    FZPercent_50, 
    FZPercent_75, 
    FZPercent_99, 
    FZIgnoreAll, 
    MoveWhenEmpty, 
    MoveWhenWorkIsDone, 
    MoveWhenFull, 
    Disabled, 
    Enable, 
    Blocking, 
    NonBlocking, 
    LevelType, 
    LevelType_Energy, 
    LevelType_Item, 
    InventoryTweaks, 
    TerminalStyle, 
    TerminalStyle_Full, 
    TerminalStyle_Tall, 
    TerminalStyle_Small, 
    Stash, 
    StashDesc, 
    Encode, 
    EncodeDescription, 
    Substitutions, 
    SubstitutionsOn, 
    SubstitutionsOff, 
    SubstitutionsDescEnabled, 
    SubstitutionsDescDisabled, 
    CraftOnly, 
    CraftEither, 
    Craft, 
    Mod, 
    DoesntDespawn, 
    EmitterMode, 
    CraftViaRedstone, 
    EmitWhenCrafting, 
    ReportInaccessibleItems, 
    ReportInaccessibleItemsYes, 
    ReportInaccessibleItemsNo, 
    ReportInaccessibleFluids, 
    ReportInaccessibleFluidsYes, 
    ReportInaccessibleFluidsNo, 
    BlockPlacement, 
    BlockPlacementYes, 
    BlockPlacementNo, 
    ItemsStored, 
    ItemsRequestable, 
    SchedulingMode, 
    SchedulingModeDefault, 
    SchedulingModeRoundRobin, 
    SchedulingModeRandom, 
    FilterMode, 
    FilterModeKeep, 
    FilterModeClear;
    
    private final String root;
    
    private ButtonToolTips() {
        this.root = "gui.tooltips.appliedenergistics2";
    }
    
    private ButtonToolTips(final String r) {
        this.root = r;
    }
    
    public String getLocal() {
        return I18n.func_74838_a(this.getUnlocalized());
    }
    
    public String getUnlocalized() {
        return this.root + '.' + this.toString();
    }
}
