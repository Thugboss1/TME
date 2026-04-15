// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.localization;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;

public enum PlayerMessages
{
    ChestCannotReadStorageCell, 
    InvalidMachine, 
    LoadedSettings, 
    SavedSettings, 
    ResetSettings, 
    MachineNotPowered, 
    isNowLocked, 
    isNowUnlocked, 
    AmmoDepleted, 
    CommunicationError, 
    OutOfRange, 
    DeviceNotPowered, 
    DeviceNotWirelessTerminal, 
    DeviceNotLinked, 
    StationCanNotBeLocated, 
    SettingCleared;
    
    public ITextComponent get() {
        return (ITextComponent)new TextComponentTranslation(this.getName(), new Object[0]);
    }
    
    String getName() {
        return "chat.appliedenergistics2." + this.toString();
    }
}
