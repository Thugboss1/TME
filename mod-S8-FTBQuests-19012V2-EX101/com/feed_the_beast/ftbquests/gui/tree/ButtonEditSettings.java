// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import net.minecraft.client.entity.EntityPlayerSP;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import com.feed_the_beast.ftbquests.quest.theme.ThemeLoader;
import net.minecraft.util.text.ITextComponent;
import java.util.List;
import com.feed_the_beast.ftblib.lib.util.FileUtils;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.Chapter;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.util.text.TextComponentTranslation;
import java.io.File;
import net.minecraft.client.Minecraft;
import java.util.Calendar;
import com.feed_the_beast.ftbquests.gui.GuiRewardTables;
import com.feed_the_beast.ftbquests.net.edit.MessageChangeProgress;
import com.feed_the_beast.ftbquests.quest.ChangeProgress;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftbquests.smit01.TaskTypeDisplayManager;
import com.feed_the_beast.ftblib.lib.gui.ContextMenuItem;
import java.util.ArrayList;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.Panel;

public class ButtonEditSettings extends ButtonTab
{
    public ButtonEditSettings(final Panel panel) {
        super(panel, I18n.func_135052_a("gui.settings", new Object[0]), ThemeProperties.SETTINGS_ICON.get());
    }
    
    public void onClicked(final MouseButton button) {
        GuiHelper.playClickSound();
        if (this.treeGui.contextMenu != null) {
            this.treeGui.closeContextMenu();
            return;
        }
        final List<ContextMenuItem> contextMenu = new ArrayList<ContextMenuItem>();
        contextMenu.add(new ContextMenuItem(I18n.func_135052_a("ftbquests.gui.settings.display.task", new Object[0]), (Icon)ThemeProperties.SETTINGS_ICON.get(), () -> TaskTypeDisplayManager.openContextMenu(this.treeGui)));
        contextMenu.add(new ContextMenuItem(I18n.func_135052_a("ftbquests.gui.edit_file", new Object[0]), (Icon)ThemeProperties.SETTINGS_ICON.get(), this.treeGui.file::onEditButtonClicked));
        contextMenu.add(new ContextMenuItem(I18n.func_135052_a("ftbquests.gui.reset_progress", new Object[0]), (Icon)ThemeProperties.RELOAD_ICON.get(), () -> new MessageChangeProgress(ClientQuestFile.INSTANCE.self.getTeamUID(), this.treeGui.file.id, ChangeProgress.RESET).sendToServer()).setYesNo(I18n.func_135052_a("ftbquests.gui.reset_progress_q", new Object[0])));
        contextMenu.add(new ContextMenuItem(I18n.func_135052_a("ftbquests.gui.complete_instantly", new Object[0]), (Icon)ThemeProperties.CHECK_ICON.get(), () -> new MessageChangeProgress(ClientQuestFile.INSTANCE.self.getTeamUID(), this.treeGui.file.id, ChangeProgress.COMPLETE).sendToServer()).setYesNo(I18n.func_135052_a("ftbquests.gui.complete_instantly_q", new Object[0])));
        contextMenu.add(new ContextMenuItem(I18n.func_135052_a("ftbquests.reward_tables", new Object[0]), (Icon)ThemeProperties.REWARD_TABLE_ICON.get(), () -> new GuiRewardTables().openGui()));
        contextMenu.add(new ContextMenuItem(I18n.func_135052_a("ftbquests.gui.save_as_file", new Object[0]), (Icon)ThemeProperties.DOWNLOAD_ICON.get(), () -> {
            try {
                final Calendar time = Calendar.getInstance();
                final StringBuilder fileName = new StringBuilder("local/ftbquests/saved/");
                this.appendNum(fileName, time.get(1), '-');
                this.appendNum(fileName, time.get(2) + 1, '-');
                this.appendNum(fileName, time.get(5), '-');
                this.appendNum(fileName, time.get(11), '-');
                this.appendNum(fileName, time.get(12), '-');
                this.appendNum(fileName, time.get(13), '\0');
                final File file = new File(Minecraft.func_71410_x().field_71412_D, fileName.toString()).getCanonicalFile();
                ClientQuestFile.INSTANCE.writeDataFull(file);
                new TextComponentTranslation("ftbquests.gui.saved_as_file", new Object[] { file.getPath().replace(Minecraft.func_71410_x().field_71412_D.getCanonicalFile().getAbsolutePath(), "") });
                final TextComponentTranslation textComponentTranslation;
                final ITextComponent component = (ITextComponent)textComponentTranslation;
                component.func_150256_b().func_150241_a(new ClickEvent(ClickEvent.Action.OPEN_FILE, file.getAbsolutePath()));
                Minecraft.func_71410_x().field_71439_g.func_145747_a(component);
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
            return;
        }));
        contextMenu.add(new ContextMenuItem(I18n.func_135052_a("ftbquests.gui.export_spreadsheet", new Object[0]), (Icon)ThemeProperties.DOWNLOAD_ICON.get(), () -> {
            try {
                int maxQuests = 0;
                ClientQuestFile.INSTANCE.chapters.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Chapter chapter = iterator.next();
                    maxQuests = Math.max(maxQuests, chapter.quests.size());
                }
                final String[][] cells = new String[ClientQuestFile.INSTANCE.chapters.size() * 2][maxQuests + 1];
                for (int x = 0; x < ClientQuestFile.INSTANCE.chapters.size(); ++x) {
                    final Chapter c = ClientQuestFile.INSTANCE.chapters.get(x);
                    cells[x * 2][0] = c.getUnformattedTitle();
                    for (int y = 0; y < c.quests.size(); ++y) {
                        final Quest q = c.quests.get(y);
                        cells[x * 2][y + 1] = q.getUnformattedTitle();
                    }
                }
                final Calendar time2 = Calendar.getInstance();
                final StringBuilder fileName2 = new StringBuilder("local/ftbquests/saved/");
                this.appendNum(fileName2, time2.get(1), '-');
                this.appendNum(fileName2, time2.get(2) + 1, '-');
                this.appendNum(fileName2, time2.get(5), '-');
                this.appendNum(fileName2, time2.get(11), '-');
                this.appendNum(fileName2, time2.get(12), '-');
                this.appendNum(fileName2, time2.get(13), '\0');
                fileName2.append(".csv");
                final File file2 = new File(Minecraft.func_71410_x().field_71412_D, fileName2.toString());
                final List<String> csv = new ArrayList<String>();
                for (int y2 = 0; y2 < maxQuests + 1; ++y2) {
                    final StringBuilder builder = new StringBuilder();
                    for (int x2 = 0; x2 < ClientQuestFile.INSTANCE.chapters.size() * 2; ++x2) {
                        if (x2 > 0) {
                            builder.append(',');
                        }
                        builder.append('\"');
                        builder.append((cells[x2][y2] == null) ? "" : cells[x2][y2]);
                        builder.append('\"');
                    }
                    csv.add(builder.toString());
                }
                FileUtils.saveSafe(file2, (List)csv);
                final EntityPlayerSP field_71439_g = Minecraft.func_71410_x().field_71439_g;
                new TextComponentTranslation("ftbquests.gui.saved_as_file", new Object[] { fileName2.toString() });
                final TextComponentTranslation textComponentTranslation2;
                field_71439_g.func_145747_a((ITextComponent)textComponentTranslation2);
            }
            catch (final Exception ex2) {
                ex2.printStackTrace();
            }
            return;
        }));
        contextMenu.add(new ContextMenuItem(I18n.func_135052_a("ftbquests.gui.reload_theme", new Object[0]), (Icon)ThemeProperties.RELOAD_ICON.get(), () -> {
            final Minecraft mc = Minecraft.func_71410_x();
            mc.func_110434_K().func_110549_a(mc.func_110442_L());
            ThemeLoader.loadTheme(mc.func_110442_L());
            ClientQuestFile.INSTANCE.refreshGui();
            return;
        }));
        contextMenu.add(new ContextMenuItem(I18n.func_135052_a("ftbquests.gui.wiki", new Object[0]), GuiIcons.INFO, () -> this.handleClick("https://faq.ftb.world/books/ftb-quests-112")));
        this.treeGui.openContextMenu((List)contextMenu);
    }
    
    private void appendNum(final StringBuilder sb, final int num, final char c) {
        if (num < 10) {
            sb.append('0');
        }
        sb.append(num);
        if (c != '\0') {
            sb.append(c);
        }
    }
}
