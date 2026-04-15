// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import com.feed_the_beast.ftblib.lib.gui.Theme;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.icon.ItemIcon;
import net.minecraft.init.Items;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;

public class ButtonOpenInGuide extends SimpleTextButton
{
    private final Quest quest;
    
    public ButtonOpenInGuide(final Panel panel, final Quest q) {
        super(panel, I18n.func_135052_a("ftbquests.gui.open_in_guide", new Object[0]), ItemIcon.getItemIcon(Items.field_151122_aG));
        this.setHeight(13);
        this.setX((panel.width - this.width) / 2);
        this.quest = q;
    }
    
    public void onClicked(final MouseButton button) {
        this.handleClick("guide", this.quest.guidePage);
    }
    
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
    }
}
