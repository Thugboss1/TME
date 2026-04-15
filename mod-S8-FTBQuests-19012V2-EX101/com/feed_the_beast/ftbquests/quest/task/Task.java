// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.task;

import com.feed_the_beast.ftbquests.integration.jei.FTBQuestsJEIHelper;
import com.feed_the_beast.ftblib.lib.gui.WrappedIngredient;
import com.feed_the_beast.ftbquests.net.MessageSubmitTask;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import com.feed_the_beast.ftbquests.tile.TileTaskScreenPart;
import com.feed_the_beast.ftbquests.tile.TileTaskScreenCore;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftbquests.events.CustomTaskEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.lib.client.ClientUtils;
import com.feed_the_beast.ftbquests.gui.tree.GuiQuestTree;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.ChangeProgress;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import com.feed_the_beast.ftbquests.net.MessageDisplayCompletionToast;
import com.feed_the_beast.ftbquests.events.ObjectCompletedEvent;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.List;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.quest.Chapter;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import com.feed_the_beast.ftbquests.quest.QuestObjectType;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.QuestObject;

public abstract class Task extends QuestObject
{
    public final Quest quest;
    
    public Task(final Quest q) {
        this.quest = q;
    }
    
    @Override
    public final QuestObjectType getObjectType() {
        return QuestObjectType.TASK;
    }
    
    @Override
    public final QuestFile getQuestFile() {
        return this.quest.chapter.file;
    }
    
    @Override
    public final Chapter getQuestChapter() {
        return this.quest.chapter;
    }
    
    @Override
    public final int getParentID() {
        return this.quest.id;
    }
    
    public abstract TaskType getType();
    
    public abstract TaskData createData(final QuestData p0);
    
    @Override
    public final int getRelativeProgressFromChildren(final QuestData data) {
        return data.getTaskData(this).getRelativeProgress();
    }
    
    @Override
    public final void onCompleted(final QuestData data, final List<EntityPlayerMP> onlineMembers, final List<EntityPlayerMP> notifiedPlayers) {
        super.onCompleted(data, onlineMembers, notifiedPlayers);
        new ObjectCompletedEvent.TaskEvent(data, this, onlineMembers, notifiedPlayers).post();
        final boolean questComplete = this.quest.isComplete(data);
        if (this.quest.tasks.size() > 1 && !questComplete && !this.disableToast) {
            new MessageDisplayCompletionToast(this.id).sendTo((Iterable)notifiedPlayers);
        }
        if (questComplete) {
            this.quest.onCompleted(data, onlineMembers, notifiedPlayers);
        }
    }
    
    public long getMaxProgress() {
        return 1L;
    }
    
    public String getMaxProgressString() {
        return StringUtils.formatDouble((double)this.getMaxProgress(), true);
    }
    
    @Override
    public final void changeProgress(final QuestData data, final ChangeProgress type) {
        data.getTaskData(this).setProgress(type.reset ? 0L : this.getMaxProgress());
    }
    
    @Override
    public final void deleteSelf() {
        this.quest.tasks.remove(this);
        for (final QuestData data : this.quest.chapter.file.getAllData()) {
            data.removeTask(this);
        }
        super.deleteSelf();
    }
    
    @Override
    public final void deleteChildren() {
        for (final QuestData data : this.quest.chapter.file.getAllData()) {
            data.removeTask(this);
        }
        super.deleteChildren();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void editedFromGUI() {
        final GuiQuestTree gui = (GuiQuestTree)ClientUtils.getCurrentGuiAs((Class)GuiQuestTree.class);
        if (gui != null) {
            gui.questPanel.refreshWidgets();
            gui.viewQuestPanel.refreshWidgets();
        }
    }
    
    @Override
    public final void onCreated() {
        this.quest.tasks.add(this);
        for (final QuestData data : this.quest.chapter.file.getAllData()) {
            data.createTaskData(this);
        }
        if (this instanceof CustomTask) {
            new CustomTaskEvent((CustomTask)this).post();
        }
    }
    
    @Override
    public Icon getAltIcon() {
        return this.getType().getIcon();
    }
    
    @Override
    public String getAltTitle() {
        return this.getType().getDisplayName();
    }
    
    @Override
    public final ConfigGroup createSubGroup(final ConfigGroup group) {
        final TaskType type = this.getType();
        return group.getGroup(this.getObjectType().getId()).getGroup(type.getRegistryName().func_110624_b()).getGroup(type.getRegistryName().func_110623_a());
    }
    
    public Class<? extends TileTaskScreenCore> getScreenCoreClass() {
        return TileTaskScreenCore.class;
    }
    
    public Class<? extends TileTaskScreenPart> getScreenPartClass() {
        return TileTaskScreenPart.class;
    }
    
    public TileTaskScreenCore createScreenCore(final World world) {
        return new TileTaskScreenCore();
    }
    
    public TileTaskScreenPart createScreenPart(final World world) {
        return new TileTaskScreenPart();
    }
    
    public void drawGUI(@Nullable final TaskData data, final int x, final int y, final int w, final int h) {
        this.getIcon().draw(x, y, w, h);
    }
    
    public void drawScreen(@Nullable final TaskData data) {
        this.getIcon().draw3D();
    }
    
    public boolean canInsertItem() {
        return false;
    }
    
    public boolean consumesResources() {
        return this.canInsertItem();
    }
    
    public boolean hideProgressNumbers() {
        return this.getMaxProgress() <= 1L;
    }
    
    @SideOnly(Side.CLIENT)
    public void addMouseOverText(final List<String> list, @Nullable final TaskData data) {
        if (this.consumesResources()) {
            list.add("");
            list.add(TextFormatting.YELLOW.toString() + TextFormatting.UNDERLINE + I18n.func_135052_a("ftbquests.task.click_to_submit", new Object[0]));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addTitleInMouseOverText() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void onButtonClicked(final boolean canClick) {
        if (canClick && this.autoSubmitOnPlayerTick() <= 0) {
            GuiHelper.playClickSound();
            new MessageSubmitTask(this.id).sendToServer();
        }
    }
    
    public boolean submitItemsOnInventoryChange() {
        return false;
    }
    
    @Nullable
    public Object getIngredient() {
        if (this.addTitleInMouseOverText()) {
            return this.getIcon().getIngredient();
        }
        return new WrappedIngredient(this.getIcon().getIngredient()).tooltip();
    }
    
    @Override
    public final int refreshJEI() {
        return FTBQuestsJEIHelper.QUESTS;
    }
    
    @SideOnly(Side.CLIENT)
    public String getButtonText() {
        return (this.getMaxProgress() > 1L || this.consumesResources()) ? this.getMaxProgressString() : "";
    }
    
    public int autoSubmitOnPlayerTick() {
        return 0;
    }
    
    @Override
    public boolean cacheProgress() {
        return false;
    }
}
