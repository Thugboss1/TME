// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.kubejs;

import java.util.Collection;
import dev.latvian.kubejs.player.EntityArrayList;
import com.feed_the_beast.ftbquests.quest.QuestObject;
import com.feed_the_beast.ftbquests.quest.QuestData;
import dev.latvian.kubejs.server.ServerJS;
import dev.latvian.kubejs.documentation.Ignore;
import com.feed_the_beast.ftbquests.events.ObjectCompletedEvent;
import dev.latvian.kubejs.documentation.Info;
import dev.latvian.kubejs.server.ServerEventJS;

@Info("Event that gets fired when an object is completed. It can be a file, quest, chapter, task")
public class QuestObjectCompletedEventJS extends ServerEventJS
{
    @Ignore
    public final ObjectCompletedEvent event;
    
    public ServerJS getServer() {
        return ServerJS.instance;
    }
    
    public QuestObjectCompletedEventJS(final ObjectCompletedEvent e) {
        this.event = e;
    }
    
    public QuestData getData() {
        return this.event.getData();
    }
    
    public QuestObject getObject() {
        return this.event.getObject();
    }
    
    @Info("List of notified players. It isn't always the list of online members of that team, for example, this list is empty when invisible quest was completed")
    public EntityArrayList getNotifiedPlayers() {
        return ServerJS.instance.getOverworld().createEntityList((Collection)this.event.getNotifiedPlayers());
    }
    
    @Info("List of all online team members")
    public EntityArrayList getOnlineMembers() {
        return ServerJS.instance.getOverworld().createEntityList((Collection)this.getData().getOnlineMembers());
    }
}
