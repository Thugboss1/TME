// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.Panel;

public class ButtonOpenGuides extends ButtonTab
{
    public ButtonOpenGuides(final Panel panel) {
        super(panel, I18n.func_135052_a("sidebar_button.ftbguides.guides", new Object[0]), ThemeProperties.GUIDE_ICON.get());
    }
    
    public void onClicked(final MouseButton button) {
        GuiHelper.playClickSound();
        this.handleClick("ftbguides:open_gui");
    }
}
