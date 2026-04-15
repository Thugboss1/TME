// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.theoneprobe;

import java.util.Locale;
import net.minecraft.util.text.translation.I18n;

public enum TheOneProbeText
{
    CRAFTING, 
    DEVICE_ONLINE, 
    DEVICE_OFFLINE, 
    DEVICE_MISSING_CHANNEL, 
    P2P_UNLINKED, 
    P2P_INPUT_ONE_OUTPUT, 
    P2P_INPUT_MANY_OUTPUTS, 
    P2P_OUTPUT, 
    P2P_FREQUENCY, 
    LOCKED, 
    UNLOCKED, 
    SHOWING, 
    CONTAINS, 
    CHANNELS, 
    STORED_ENERGY;
    
    private final String root;
    
    private TheOneProbeText() {
        this.root = "theoneprobe.appliedenergistics2";
    }
    
    public String getLocal() {
        return I18n.func_74838_a(this.getUnlocalized());
    }
    
    public String getUnlocalized() {
        return this.root + '.' + this.name().toLowerCase(Locale.ENGLISH);
    }
}
