// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.events;

import com.feed_the_beast.ftbquests.quest.task.Task;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.Chapter;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.List;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.quest.QuestObject;

public class ObjectCompletedEvent<T extends QuestObject> extends FTBQuestsEvent
{
    private final QuestData data;
    private final T object;
    private final List<EntityPlayerMP> onlineMembers;
    private final List<EntityPlayerMP> notifiedPlayers;
    
    private ObjectCompletedEvent(final QuestData t, final T o, final List<EntityPlayerMP> om, final List<EntityPlayerMP> n) {
        this.data = t;
        this.object = o;
        this.onlineMembers = om;
        this.notifiedPlayers = n;
    }
    
    public QuestData getData() {
        return this.data;
    }
    
    public T getObject() {
        return this.object;
    }
    
    public List<EntityPlayerMP> getOnlineMembers() {
        return this.onlineMembers;
    }
    
    public List<EntityPlayerMP> getNotifiedPlayers() {
        return this.notifiedPlayers;
    }
    
    @Deprecated
    public QuestData getTeam() {
        return this.getData();
    }
    
    public static class FileEvent extends ObjectCompletedEvent<QuestFile>
    {
        public FileEvent(final QuestData t, final QuestFile o, final List<EntityPlayerMP> om, final List<EntityPlayerMP> n) {
            super(t, o, om, n, null);
        }
        
        public QuestFile getFile() {
            return this.getObject();
        }
    }
    
    public static class ChapterEvent extends ObjectCompletedEvent<Chapter>
    {
        public ChapterEvent(final QuestData t, final Chapter o, final List<EntityPlayerMP> om, final List<EntityPlayerMP> n) {
            super(t, o, om, n, null);
        }
        
        public Chapter getChapter() {
            return this.getObject();
        }
    }
    
    public static class QuestEvent extends ObjectCompletedEvent<Quest>
    {
        public QuestEvent(final QuestData t, final Quest o, final List<EntityPlayerMP> om, final List<EntityPlayerMP> n) {
            super(t, o, om, n, null);
        }
        
        public Quest getQuest() {
            return this.getObject();
        }
    }
    
    public static class TaskEvent extends ObjectCompletedEvent<Task>
    {
        public TaskEvent(final QuestData t, final Task o, final List<EntityPlayerMP> om, final List<EntityPlayerMP> n) {
            super(t, o, om, n, null);
        }
        
        public Task getTask() {
            return this.getObject();
        }
    }
}
