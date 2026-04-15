// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import com.latmod.mods.itemfilters.api.IRegisteredItemFilter;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import com.feed_the_beast.ftbquests.quest.task.TaskData;
import net.minecraft.util.text.TextFormatting;
import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;
import com.latmod.mods.itemfilters.api.IItemFilter;
import java.util.List;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiButtonListBase;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.net.edit.MessageEditObject;
import com.latmod.mods.itemfilters.filters.OreDictionaryFilter;
import com.latmod.mods.itemfilters.api.ItemFiltersAPI;
import com.latmod.mods.itemfilters.item.ItemFiltersItems;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.resources.I18n;
import java.util.Collection;
import java.util.Set;
import com.feed_the_beast.ftblib.lib.util.InvUtils;
import net.minecraft.item.ItemStack;
import com.latmod.mods.itemfilters.item.ItemFilter;
import com.feed_the_beast.ftbquests.quest.task.ItemTask;
import com.feed_the_beast.ftblib.lib.gui.ContextMenuItem;
import java.util.ArrayList;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftblib.lib.gui.WidgetType;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftbquests.quest.task.Task;
import com.feed_the_beast.ftblib.lib.gui.Button;

public class ButtonTask extends Button
{
    public final GuiQuestTree treeGui;
    public Task task;
    
    public ButtonTask(final Panel panel, final Task t) {
        super(panel, t.getTitle(), GuiIcons.ACCEPT);
        this.treeGui = (GuiQuestTree)panel.getGui();
        this.task = t;
    }
    
    public boolean mousePressed(final MouseButton button) {
        if (this.isMouseOver()) {
            if (button.isRight() || this.getWidgetType() != WidgetType.DISABLED) {
                this.onClicked(button);
            }
            return true;
        }
        return false;
    }
    
    public void onClicked(final MouseButton button) {
        if (button.isLeft()) {
            this.task.onButtonClicked(!this.task.invalid && this.treeGui.file.self != null && this.task.quest.canStartTasks(this.treeGui.file.self) && !this.task.isComplete(this.treeGui.file.self));
        }
        else if (button.isRight() && this.treeGui.file.canEdit()) {
            GuiHelper.playClickSound();
            final List<ContextMenuItem> contextMenu = new ArrayList<ContextMenuItem>();
            if (this.task instanceof ItemTask) {
                final ItemTask i = (ItemTask)this.task;
                if (i.items.size() == 1 && !(i.items.get(0).func_77973_b() instanceof ItemFilter)) {
                    final List<String> oreNames = new ArrayList<String>(InvUtils.getOreNames((Set)null, (ItemStack)i.items.get(0)));
                    if (!oreNames.isEmpty()) {
                        contextMenu.add(new ContextMenuItem(I18n.func_135052_a("ftbquests.task.ftbquests.item.convert_oredict", new Object[0]), (Icon)ThemeProperties.RELOAD_ICON.get(), () -> {
                            final ItemStack oreFilter = new ItemStack(ItemFiltersItems.FILTER);
                            final IItemFilter filter = ItemFiltersAPI.getFilter(oreFilter);
                            if (filter instanceof ItemFilter.ItemFilterData) {
                                ((ItemFilter.ItemFilterData)filter).filter = (IRegisteredItemFilter)new OreDictionaryFilter();
                                if (oreNames.size() == 1) {
                                    ((OreDictionaryFilter)((ItemFilter.ItemFilterData)filter).filter).setValue((String)oreNames.get(0));
                                    i.items.clear();
                                    i.items.add(oreFilter);
                                    if (i.title.isEmpty()) {
                                        i.title = "Any " + oreNames.get(0);
                                    }
                                    new MessageEditObject(i).sendToServer();
                                }
                                else {
                                    new GuiButtonListBase() {
                                        final /* synthetic */ List val$oreNames;
                                        final /* synthetic */ IItemFilter val$filter;
                                        final /* synthetic */ ItemTask val$i;
                                        final /* synthetic */ ItemStack val$oreFilter;
                                        
                                        public void addButtons(final Panel panel) {
                                            for (final String s : this.val$oreNames) {
                                                panel.add((Widget)new SimpleTextButton(panel, s, Icon.EMPTY) {
                                                    final /* synthetic */ String val$s;
                                                    
                                                    public void onClicked(final MouseButton button) {
                                                        ButtonTask.this.treeGui.openGui();
                                                        ((OreDictionaryFilter)((ItemFilter.ItemFilterData)GuiButtonListBase.this.val$filter).filter).setValue(this.val$s);
                                                        GuiButtonListBase.this.val$i.items.clear();
                                                        GuiButtonListBase.this.val$i.items.add(GuiButtonListBase.this.val$oreFilter);
                                                        if (GuiButtonListBase.this.val$i.title.isEmpty()) {
                                                            GuiButtonListBase.this.val$i.title = "Any " + this.val$s;
                                                        }
                                                        new MessageEditObject(GuiButtonListBase.this.val$i).sendToServer();
                                                    }
                                                });
                                            }
                                        }
                                    }.openGui();
                                }
                            }
                            return;
                        }));
                        contextMenu.add(ContextMenuItem.SEPARATOR);
                    }
                }
            }
            GuiQuestTree.addObjectMenuItems(contextMenu, (IOpenableGui)this.getGui(), this.task);
            this.getGui().openContextMenu((List)contextMenu);
        }
    }
    
    @Nullable
    public Object getIngredientUnderMouse() {
        return this.task.getIngredient();
    }
    
    public void addMouseOverText(final List<String> list) {
        if (isShiftKeyDown() && isCtrlKeyDown()) {
            list.add(TextFormatting.DARK_GRAY + this.task.toString());
        }
        if (this.task.addTitleInMouseOverText()) {
            list.add(this.getTitle());
        }
        TaskData data;
        if (this.treeGui.file.self != null && this.task.quest.canStartTasks(this.treeGui.file.self)) {
            data = this.treeGui.file.self.getTaskData(this.task);
            final long maxp = this.task.getMaxProgress();
            if (maxp > 1L) {
                if (this.task.hideProgressNumbers()) {
                    list.add(TextFormatting.DARK_GREEN + "[" + data.getRelativeProgress() + "%]");
                }
                else {
                    final String max = isShiftKeyDown() ? Long.toUnsignedString(maxp) : this.task.getMaxProgressString();
                    final String prog = isShiftKeyDown() ? Long.toUnsignedString(data.progress) : data.getProgressString();
                    if (maxp < 100L) {
                        list.add(TextFormatting.DARK_GREEN + ((data.progress > maxp) ? max : prog) + " / " + max);
                    }
                    else {
                        list.add(TextFormatting.DARK_GREEN + ((data.progress > maxp) ? max : prog) + " / " + max + TextFormatting.DARK_GRAY + " [" + data.getRelativeProgress() + "%]");
                    }
                }
            }
        }
        else {
            data = null;
        }
        this.task.addMouseOverText(list, data);
    }
    
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
        if (this.isMouseOver()) {
            super.drawBackground(theme, x, y, w, h);
        }
    }
    
    public void drawIcon(final Theme theme, final int x, final int y, final int w, final int h) {
        this.task.drawGUI((this.treeGui.file.self == null) ? null : this.treeGui.file.self.getTaskData(this.task), x, y, w, h);
    }
    
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
        final int bs = (h >= 32) ? 32 : 16;
        this.drawBackground(theme, x, y, w, h);
        this.drawIcon(theme, x + (w - bs) / 2, y + (h - bs) / 2, bs, bs);
        if (this.treeGui.file.self == null || this.treeGui.contextMenu != null) {
            return;
        }
        if (this.task.isComplete(this.treeGui.file.self)) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.0f, 0.0f, 500.0f);
            ThemeProperties.CHECK_ICON.get().draw(x + w - 9, y + 1, 8, 8);
            GlStateManager.func_179121_F();
        }
        else {
            final String s = this.task.getButtonText();
            if (!s.isEmpty()) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b(x + 19.0f - theme.getStringWidth(s) / 2.0f, y + 15.0f, 500.0f);
                GlStateManager.func_179152_a(0.5f, 0.5f, 1.0f);
                theme.drawString(s, 0, 0, Color4I.WHITE, 2);
                GlStateManager.func_179121_F();
            }
        }
    }
}
