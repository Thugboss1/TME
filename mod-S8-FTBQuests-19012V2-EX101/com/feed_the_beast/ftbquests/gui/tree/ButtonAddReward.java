// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import com.feed_the_beast.ftbquests.quest.reward.Reward;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import java.util.Iterator;
import java.util.List;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.net.edit.MessageCreateObject;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.reward.RewardType;
import com.feed_the_beast.ftblib.lib.gui.ContextMenuItem;
import java.util.ArrayList;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftblib.lib.gui.Button;

public class ButtonAddReward extends Button
{
    private final Quest quest;
    
    public ButtonAddReward(final Panel panel, final Quest q) {
        super(panel, I18n.func_135052_a("gui.add", new Object[0]), (Icon)ThemeProperties.ADD_ICON.get());
        this.quest = q;
        this.setSize(18, 18);
    }
    
    public void onClicked(final MouseButton button) {
        GuiHelper.playClickSound();
        final List<ContextMenuItem> contextMenu = new ArrayList<ContextMenuItem>();
        for (final RewardType type : RewardType.getRegistry()) {
            contextMenu.add(new ContextMenuItem(type.getDisplayName(), type.getIcon(), () -> {
                GuiHelper.playClickSound();
                type.getGuiProvider().openCreationGui((IOpenableGui)this, this.quest, reward -> {
                    final NBTTagCompound extra = new NBTTagCompound();
                    extra.func_74778_a("type", type.getTypeForNBT());
                    new MessageCreateObject(reward, extra).sendToServer();
                });
                return;
            }));
        }
        this.getGui().openContextMenu((List)contextMenu);
    }
    
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
        if (this.isMouseOver()) {
            super.drawBackground(theme, x, y, w, h);
        }
    }
}
