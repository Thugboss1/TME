// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import net.minecraft.client.resources.I18n;
import java.util.List;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftblib.lib.gui.Widget;

public class LabelCanRepeatQuest extends Widget
{
    public LabelCanRepeatQuest(final Panel panel) {
        super(panel);
    }
    
    public void addMouseOverText(final List<String> list) {
        list.add(I18n.func_135052_a("ftbquests.quest.can_repeat", new Object[0]));
    }
    
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
        GuiIcons.REFRESH.draw(x, y, w, h);
    }
}
