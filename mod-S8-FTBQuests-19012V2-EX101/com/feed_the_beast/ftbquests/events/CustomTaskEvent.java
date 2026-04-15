// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.events;

import com.feed_the_beast.ftbquests.quest.task.CustomTask;
import net.minecraftforge.fml.common.eventhandler.Cancelable;

@Cancelable
public class CustomTaskEvent extends FTBQuestsEvent
{
    private final CustomTask task;
    
    public CustomTaskEvent(final CustomTask t) {
        this.task = t;
    }
    
    public CustomTask getTask() {
        return this.task;
    }
}
