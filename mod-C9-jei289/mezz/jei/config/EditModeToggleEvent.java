// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.config;

import net.minecraftforge.fml.common.eventhandler.Event;

public class EditModeToggleEvent extends Event
{
    private final boolean editModeEnabled;
    
    public EditModeToggleEvent(final boolean editModeEnabled) {
        this.editModeEnabled = editModeEnabled;
    }
    
    public boolean isEditModeEnabled() {
        return this.editModeEnabled;
    }
}
