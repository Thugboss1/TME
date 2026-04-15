// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.localization;

import net.minecraft.util.text.translation.I18n;

public enum WailaText
{
    Crafting, 
    DeviceOnline, 
    DeviceOffline, 
    DeviceMissingChannel, 
    P2PUnlinked, 
    P2PInputOneOutput, 
    P2PInputManyOutputs, 
    P2POutput, 
    Locked, 
    Unlocked, 
    Showing, 
    Contains, 
    Channels;
    
    private final String root;
    
    private WailaText() {
        this.root = "waila.appliedenergistics2";
    }
    
    private WailaText(final String r) {
        this.root = r;
    }
    
    public String getLocal() {
        return I18n.func_74838_a(this.getUnlocalized());
    }
    
    public String getUnlocalized() {
        return this.root + '.' + this.toString();
    }
}
