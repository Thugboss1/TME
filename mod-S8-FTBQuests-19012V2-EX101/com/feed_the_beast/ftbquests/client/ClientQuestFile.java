// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.client;

import com.feed_the_beast.ftbquests.quest.theme.QuestTheme;
import com.feed_the_beast.ftbquests.net.edit.MessageDeleteObject;
import java.util.Collection;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import com.feed_the_beast.ftbquests.quest.QuestData;
import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.net.MessageMyTeamGui;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.player.EntityPlayer;
import com.feed_the_beast.ftblib.lib.client.ClientUtils;
import com.feed_the_beast.ftbquests.quest.Movable;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.integration.jei.FTBQuestsJEIHelper;
import it.unimi.dsi.fastutil.ints.IntCollection;
import com.feed_the_beast.ftbquests.quest.task.Task;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.Chapter;
import com.feed_the_beast.ftbquests.net.MessageSyncQuests;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import java.util.UUID;
import it.unimi.dsi.fastutil.objects.Object2ShortOpenHashMap;
import com.feed_the_beast.ftblib.lib.gui.GuiBase;
import com.feed_the_beast.ftbquests.gui.tree.GuiQuestTree;
import it.unimi.dsi.fastutil.shorts.Short2ObjectOpenHashMap;
import com.feed_the_beast.ftbquests.quest.QuestFile;

public class ClientQuestFile extends QuestFile
{
    public static ClientQuestFile INSTANCE;
    private final Short2ObjectOpenHashMap<ClientQuestData> teamData;
    public ClientQuestData self;
    public GuiQuestTree questTreeGui;
    public GuiBase questGui;
    public boolean editingMode;
    public final Object2ShortOpenHashMap<UUID> playerTeams;
    public final IntOpenHashSet pinnedQuests;
    
    public static boolean exists() {
        return ClientQuestFile.INSTANCE != null && !ClientQuestFile.INSTANCE.invalid;
    }
    
    public static boolean existsWithTeam() {
        return exists() && ClientQuestFile.INSTANCE.self != null;
    }
    
    public ClientQuestFile() {
        this.teamData = (Short2ObjectOpenHashMap<ClientQuestData>)new Short2ObjectOpenHashMap();
        (this.playerTeams = (Object2ShortOpenHashMap<UUID>)new Object2ShortOpenHashMap()).defaultReturnValue((short)0);
        this.pinnedQuests = new IntOpenHashSet();
    }
    
    public void load(final MessageSyncQuests message) {
        if (ClientQuestFile.INSTANCE != null) {
            ClientQuestFile.INSTANCE.deleteChildren();
            ClientQuestFile.INSTANCE.deleteSelf();
        }
        ClientQuestFile.INSTANCE = this;
        for (final MessageSyncQuests.TeamInst team : message.teamData) {
            final ClientQuestData data = new ClientQuestData(team.uid, team.id, team.name);
            for (final Chapter chapter : this.chapters) {
                for (final Quest quest : chapter.quests) {
                    for (final Task task : quest.tasks) {
                        data.createTaskData(task);
                    }
                }
            }
            for (int i = 0; i < team.taskKeys.length; ++i) {
                final Task task2 = this.getTask(team.taskKeys[i]);
                if (task2 != null) {
                    data.getTaskData(task2).readProgress(team.taskValues[i]);
                }
            }
            for (int i = 0; i < team.playerRewardUUIDs.length; ++i) {
                data.claimedPlayerRewards.put(team.playerRewardUUIDs[i], this.fromArray(team.playerRewardIDs[i]));
            }
            data.claimedTeamRewards.addAll((IntCollection)this.fromArray(team.teamRewards));
            this.teamData.put(data.getTeamUID(), (Object)data);
        }
        this.self = ((message.team == 0) ? null : ((ClientQuestData)this.teamData.get(message.team)));
        this.editingMode = message.editingMode;
        this.playerTeams.clear();
        for (int j = 0; j < message.playerIDs.length; ++j) {
            this.playerTeams.put((Object)message.playerIDs[j], message.playerTeams[j]);
        }
        this.pinnedQuests.clear();
        for (final int i : message.favorites) {
            this.pinnedQuests.add(i);
        }
        this.refreshGui();
        FTBQuestsJEIHelper.refresh(this);
    }
    
    private IntOpenHashSet fromArray(final int[] array) {
        final IntOpenHashSet set = new IntOpenHashSet(array.length);
        for (final int i : array) {
            set.add(i);
        }
        return set;
    }
    
    @Override
    public boolean canEdit() {
        return this.editingMode;
    }
    
    public void refreshGui() {
        this.clearCachedData();
        boolean hasPrev = false;
        boolean guiOpen = false;
        int zoom = 0;
        double scrollX = 0.0;
        double scrollY = 0.0;
        int selectedChapter = 0;
        int[] selectedQuests = new int[0];
        if (this.questTreeGui != null) {
            hasPrev = true;
            zoom = this.questTreeGui.zoom;
            scrollX = this.questTreeGui.questPanel.centerQuestX;
            scrollY = this.questTreeGui.questPanel.centerQuestY;
            selectedChapter = ((this.questTreeGui.selectedChapter == null) ? 0 : this.questTreeGui.selectedChapter.id);
            selectedQuests = new int[this.questTreeGui.selectedObjects.size()];
            int i = 0;
            for (final Movable m : this.questTreeGui.selectedObjects) {
                if (m instanceof Quest) {
                    selectedQuests[i] = ((Quest)m).id;
                }
                ++i;
            }
            if (ClientUtils.getCurrentGuiAs((Class)GuiQuestTree.class) != null) {
                guiOpen = true;
            }
        }
        this.questTreeGui = new GuiQuestTree(this);
        this.questGui = this.questTreeGui;
        if (hasPrev) {
            this.questTreeGui.zoom = zoom;
            this.questTreeGui.selectChapter(this.getChapter(selectedChapter));
            for (final int j : selectedQuests) {
                final Quest q = this.getQuest(j);
                if (q != null) {
                    this.questTreeGui.selectedObjects.add(q);
                }
            }
            if (guiOpen) {
                this.questTreeGui.openGui();
            }
        }
        this.questTreeGui.refreshWidgets();
        if (hasPrev) {
            this.questTreeGui.questPanel.scrollTo(scrollX, scrollY);
        }
    }
    
    public void openQuestGui(final EntityPlayer player) {
        if (this.disableGui && !this.editingMode) {
            player.func_146105_b((ITextComponent)new TextComponentTranslation("item.ftbquests.book.disabled", new Object[0]), true);
        }
        else if (existsWithTeam()) {
            this.questGui.openGui();
        }
        else {
            new MessageMyTeamGui().sendToServer();
        }
    }
    
    @Override
    public boolean isClient() {
        return true;
    }
    
    @Nullable
    @Override
    public ClientQuestData getData(final short team) {
        return (team == 0) ? null : ((ClientQuestData)this.teamData.get(team));
    }
    
    @Nullable
    @Override
    public QuestData getData(final UUID player) {
        return this.getData(this.playerTeams.getShort((Object)player));
    }
    
    public ClientQuestData removeData(final short team) {
        return (ClientQuestData)this.teamData.remove(team);
    }
    
    public void addData(final ClientQuestData data) {
        this.teamData.put(data.getTeamUID(), (Object)data);
    }
    
    @Nullable
    @Override
    public ClientQuestData getData(final String team) {
        if (team.isEmpty()) {
            return null;
        }
        for (final ClientQuestData data : this.teamData.values()) {
            if (team.equals(data.getTeamID())) {
                return data;
            }
        }
        return null;
    }
    
    @Override
    public Collection<ClientQuestData> getAllData() {
        return (Collection<ClientQuestData>)this.teamData.values();
    }
    
    @Override
    public void deleteObject(final int id) {
        new MessageDeleteObject(id).sendToServer();
    }
    
    @Override
    public void clearCachedData() {
        super.clearCachedData();
        QuestTheme.instance.clearCache();
    }
}
