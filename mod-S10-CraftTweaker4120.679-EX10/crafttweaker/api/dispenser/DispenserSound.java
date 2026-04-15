// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.dispenser;

import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("crafttweaker.dispenser.DispenserSound")
public enum DispenserSound
{
    DISPENSE(1000), 
    FAIL(1001), 
    LAUNCH(1002);
    
    private final int soundType;
    
    private DispenserSound(final int soundType) {
        this.soundType = soundType;
    }
    
    public int getSoundType() {
        return this.soundType;
    }
    
    @ZenMethod
    public static DispenserSound dispense() {
        return DispenserSound.DISPENSE;
    }
    
    @ZenMethod
    public static DispenserSound fail() {
        return DispenserSound.FAIL;
    }
    
    @ZenMethod
    public static DispenserSound launch() {
        return DispenserSound.LAUNCH;
    }
}
