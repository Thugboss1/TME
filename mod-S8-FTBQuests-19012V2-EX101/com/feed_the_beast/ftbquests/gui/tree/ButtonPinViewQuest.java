// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import com.feed_the_beast.ftblib.lib.gui.Theme;
import com.feed_the_beast.ftbquests.net.MessageTogglePinned;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;

public class ButtonPinViewQuest extends SimpleTextButton
{
    public ButtonPinViewQuest(final PanelViewQuest parent) {
        super((Panel)parent, I18n.func_135052_a(parent.gui.file.pinnedQuests.contains(parent.quest.id) ? "ftbquests.gui.unpin" : "ftbquests.gui.pin", new Object[0]), parent.gui.file.pinnedQuests.contains(parent.quest.id) ? ThemeProperties.PIN_ICON_ON.get() : ThemeProperties.PIN_ICON_OFF.get());
    }
    
    public void onClicked(final MouseButton button) {
        GuiHelper.playClickSound();
        new MessageTogglePinned(((PanelViewQuest)this.parent).quest.id).sendToServer();
    }
    
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
    }
}
