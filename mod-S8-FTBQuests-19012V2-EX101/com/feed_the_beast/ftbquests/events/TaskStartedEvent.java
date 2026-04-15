// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.events;

import com.feed_the_beast.ftbquests.quest.task.TaskData;

public class TaskStartedEvent extends FTBQuestsEvent
{
    private final TaskData data;
    
    public TaskStartedEvent(final TaskData d) {
        this.data = d;
    }
    
    public TaskData getTaskData() {
        return this.data;
    }
}
