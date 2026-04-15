// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui.misc;

import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import com.feed_the_beast.ftblib.lib.config.ConfigTeamClient;

public class GuiSelectTeamValue extends GuiButtonListBase
{
    private final ConfigTeamClient value;
    private final IOpenableGui callbackGui;
    private final Runnable callback;
    
    public GuiSelectTeamValue(final ConfigTeamClient v, final IOpenableGui c, final Runnable cb) {
        this.setTitle(I18n.func_135052_a("ftblib.select_team.gui", new Object[0]));
        this.setHasSearchBox(true);
        this.value = v;
        this.callbackGui = c;
        this.callback = cb;
    }
    
    @Override
    public void addButtons(final Panel panel) {
        for (final ConfigTeamClient.TeamInst inst : this.value.map.values()) {
            panel.add(new SimpleTextButton(panel, inst.title.func_150254_d(), inst.icon) {
                @Override
                public void onClicked(final MouseButton button) {
                    GuiHelper.playClickSound();
                    GuiSelectTeamValue.this.callbackGui.openGui();
                    GuiSelectTeamValue.this.value.setString(inst.getId());
                    GuiSelectTeamValue.this.callback.run();
                }
            });
        }
    }
}
