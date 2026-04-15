// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.config;

import net.minecraftforge.fml.common.eventhandler.Event;

public class BookmarkOverlayToggleEvent extends Event
{
    private final boolean bookmarkOverlayEnabled;
    
    public BookmarkOverlayToggleEvent(final boolean bookmarkOverlayEnabled) {
        this.bookmarkOverlayEnabled = bookmarkOverlayEnabled;
    }
    
    public boolean isBookmarkOverlayEnabled() {
        return this.bookmarkOverlayEnabled;
    }
}
