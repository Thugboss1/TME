// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui;

import javax.annotation.Nullable;
import com.feed_the_beast.ftbquests.net.MessageClaimChoiceReward;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import java.util.List;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftbquests.quest.loot.WeightedReward;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftbquests.quest.reward.ChoiceReward;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiButtonListBase;

public class GuiSelectChoiceReward extends GuiButtonListBase
{
    private final ChoiceReward choiceReward;
    
    public GuiSelectChoiceReward(final ChoiceReward r) {
        this.choiceReward = r;
        this.setTitle(I18n.func_135052_a("ftbquests.reward.ftbquests.choice", new Object[0]));
        this.setBorder(1, 1, 1);
    }
    
    public void addButtons(final Panel panel) {
        for (final WeightedReward r : this.choiceReward.getTable().rewards) {
            panel.add((Widget)new ButtonChoiceReward(panel, r));
        }
    }
    
    public Theme getTheme() {
        return FTBQuestsTheme.INSTANCE;
    }
    
    private class ButtonChoiceReward extends SimpleTextButton
    {
        private final WeightedReward weightedReward;
        
        private ButtonChoiceReward(final Panel panel, final WeightedReward r) {
            super(panel, r.reward.getTitle(), r.reward.getIcon());
            this.weightedReward = r;
        }
        
        public void addMouseOverText(final List<String> list) {
            super.addMouseOverText((List)list);
            this.weightedReward.reward.addMouseOverText(list);
        }
        
        public void onClicked(final MouseButton button) {
            GuiHelper.playClickSound();
            this.closeGui();
            new MessageClaimChoiceReward(GuiSelectChoiceReward.this.choiceReward.id, GuiSelectChoiceReward.this.choiceReward.getTable().rewards.indexOf(this.weightedReward)).sendToServer();
        }
        
        @Nullable
        public Object getIngredientUnderMouse() {
            return this.weightedReward.reward.getIngredient();
        }
    }
}
