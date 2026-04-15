// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import com.feed_the_beast.ftbquests.net.MessageTogglePinned;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.Panel;

public class ButtonAutopin extends ButtonTab
{
    public ButtonAutopin(final Panel panel) {
        super(panel, I18n.func_135052_a(((GuiQuestTree)panel.getGui()).file.pinnedQuests.contains(1) ? "ftbquests.gui.autopin.on" : "ftbquests.gui.autopin.off", new Object[0]), ((GuiQuestTree)panel.getGui()).file.pinnedQuests.contains(1) ? ThemeProperties.PIN_ICON_ON.get() : ThemeProperties.PIN_ICON_OFF.get());
    }
    
    public void onClicked(final MouseButton button) {
        GuiHelper.playClickSound();
        new MessageTogglePinned(1).sendToServer();
    }
}
