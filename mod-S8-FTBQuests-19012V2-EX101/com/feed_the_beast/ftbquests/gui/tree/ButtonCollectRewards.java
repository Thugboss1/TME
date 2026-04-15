// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import com.feed_the_beast.ftbquests.net.MessageClaimAllRewards;
import com.feed_the_beast.ftbquests.gui.GuiRewardNotifications;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import com.feed_the_beast.ftblib.lib.gui.Panel;

public class ButtonCollectRewards extends ButtonTab
{
    public ButtonCollectRewards(final Panel panel, final int r) {
        super(panel, I18n.func_135052_a("ftbquests.gui.collect_rewards", new Object[] { TextFormatting.GOLD.toString() + r }), ThemeProperties.COLLECT_REWARDS_ICON.get());
    }
    
    public void onClicked(final MouseButton button) {
        GuiHelper.playClickSound();
        if (ClientQuestFile.existsWithTeam()) {
            new GuiRewardNotifications().openGui();
            new MessageClaimAllRewards().sendToServer();
        }
    }
}
