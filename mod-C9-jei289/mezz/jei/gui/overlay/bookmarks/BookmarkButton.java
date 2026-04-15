// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.overlay.bookmarks;

import mezz.jei.config.Config;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.util.text.TextFormatting;
import mezz.jei.config.KeyBindings;
import mezz.jei.util.Translator;
import java.util.List;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.gui.GuiHelper;
import mezz.jei.bookmarks.BookmarkList;
import mezz.jei.gui.elements.GuiIconToggleButton;

public class BookmarkButton extends GuiIconToggleButton
{
    private final BookmarkOverlay bookmarkOverlay;
    private final BookmarkList bookmarkList;
    
    public static BookmarkButton create(final BookmarkOverlay bookmarkOverlay, final BookmarkList bookmarkList, final GuiHelper guiHelper) {
        final IDrawableStatic offIcon = guiHelper.getBookmarkButtonDisabledIcon();
        final IDrawableStatic onIcon = guiHelper.getBookmarkButtonEnabledIcon();
        return new BookmarkButton(offIcon, onIcon, bookmarkOverlay, bookmarkList);
    }
    
    private BookmarkButton(final IDrawable offIcon, final IDrawable onIcon, final BookmarkOverlay bookmarkOverlay, final BookmarkList bookmarkList) {
        super(offIcon, onIcon);
        this.bookmarkOverlay = bookmarkOverlay;
        this.bookmarkList = bookmarkList;
    }
    
    @Override
    protected void getTooltips(final List<String> tooltip) {
        tooltip.add(Translator.translateToLocal("jei.tooltip.bookmarks"));
        final KeyBinding bookmarkKey = KeyBindings.bookmark;
        if (bookmarkKey.func_151463_i() == 0) {
            tooltip.add(TextFormatting.RED + Translator.translateToLocal("jei.tooltip.bookmarks.usage.nokey"));
        }
        else if (!this.bookmarkOverlay.hasRoom()) {
            tooltip.add(TextFormatting.GOLD + Translator.translateToLocal("jei.tooltip.bookmarks.not.enough.space"));
        }
        else {
            tooltip.add(TextFormatting.GRAY + Translator.translateToLocalFormatted("jei.tooltip.bookmarks.usage.key", bookmarkKey.getDisplayName()));
        }
    }
    
    @Override
    protected boolean isIconToggledOn() {
        return this.bookmarkOverlay.isListDisplayed();
    }
    
    @Override
    protected boolean onMouseClicked(final int mouseX, final int mouseY) {
        if (!this.bookmarkList.isEmpty() && this.bookmarkOverlay.hasRoom()) {
            Config.toggleBookmarkEnabled();
            return true;
        }
        return false;
    }
}
