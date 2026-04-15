// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.kubejs;

import com.feed_the_beast.ftbquests.quest.task.TaskData;
import com.feed_the_beast.ftbquests.events.TaskStartedEvent;
import dev.latvian.kubejs.documentation.Info;
import dev.latvian.kubejs.event.EventJS;

@Info("Event that gets fired when a task is started")
public class TaskStartedEventJS extends EventJS
{
    public final transient TaskStartedEvent event;
    
    public TaskStartedEventJS(final TaskStartedEvent e) {
        this.event = e;
    }
    
    public TaskData getTaskData() {
        return this.event.getTaskData();
    }
}
