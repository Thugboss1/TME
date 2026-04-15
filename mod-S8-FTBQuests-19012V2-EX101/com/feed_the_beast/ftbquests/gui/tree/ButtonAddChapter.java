// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.net.edit.MessageCreateObject;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import com.feed_the_beast.ftbquests.quest.Chapter;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiEditConfigValue;
import com.feed_the_beast.ftblib.lib.config.ConfigString;
import java.util.regex.Pattern;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.Panel;

public class ButtonAddChapter extends ButtonTab
{
    public ButtonAddChapter(final Panel panel) {
        super(panel, I18n.func_135052_a("gui.add", new Object[0]), ThemeProperties.ADD_ICON.get());
    }
    
    public void onClicked(final MouseButton button) {
        GuiHelper.playClickSound();
        new GuiEditConfigValue("title", (ConfigValue)new ConfigString("", Pattern.compile("^.+$")), (value, set) -> {
            this.treeGui.openGui();
            if (set) {
                final Chapter chapter = new Chapter(this.treeGui.file);
                chapter.title = value.getString();
                new MessageCreateObject(chapter, null).sendToServer();
            }
        }).openGui();
    }
}
