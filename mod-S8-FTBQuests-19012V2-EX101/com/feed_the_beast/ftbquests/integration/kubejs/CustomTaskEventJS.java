// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.kubejs;

import com.feed_the_beast.ftbquests.quest.task.CustomTask;
import dev.latvian.kubejs.documentation.Ignore;
import com.feed_the_beast.ftbquests.events.CustomTaskEvent;
import dev.latvian.kubejs.documentation.Info;
import dev.latvian.kubejs.event.EventJS;

@Info("Custom task check override event. You can use this to have custom condition combinations for quests")
public class CustomTaskEventJS extends EventJS
{
    @Ignore
    public final CustomTaskEvent event;
    
    CustomTaskEventJS(final CustomTaskEvent e) {
        this.event = e;
    }
    
    public boolean canCancel() {
        return true;
    }
    
    public CustomTask getTask() {
        return this.event.getTask();
    }
    
    @Info("Check callback - function (player), is called every x ticks. You can change x with setCheckTimer()")
    public void setCheck(final CustomTaskCheckerJS c) {
        this.getTask().check = new CheckWrapper(c);
    }
    
    @Info("How often in ticks the callback function should be checked")
    public void setCheckTimer(final int t) {
        this.getTask().checkTimer = t;
    }
    
    @Info("Enable checking on button click")
    public void setEnableButton(final boolean b) {
        this.getTask().enableButton = b;
    }
    
    @Info("Max progress of this task")
    public void setMaxProgress(final long max) {
        this.getTask().maxProgress = max;
    }
}
