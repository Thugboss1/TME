// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.task;

import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import javax.annotation.Nullable;
import com.feed_the_beast.ftbquests.quest.Quest;

public class CheckmarkTask extends Task
{
    public CheckmarkTask(final Quest quest) {
        super(quest);
    }
    
    @Override
    public TaskType getType() {
        return FTBQuestsTasks.CHECKMARK;
    }
    
    @Override
    public void drawGUI(@Nullable final TaskData data, final int x, final int y, final int w, final int h) {
        ((data == null || !data.isComplete()) ? GuiIcons.ACCEPT_GRAY : GuiIcons.ACCEPT).draw(x, y, w, h);
    }
    
    @Override
    public void drawScreen(@Nullable final TaskData data) {
        ((data == null || !data.isComplete()) ? GuiIcons.ACCEPT_GRAY : GuiIcons.ACCEPT).draw3D();
    }
    
    @Override
    public TaskData createData(final QuestData data) {
        return new BooleanTaskData(this, data);
    }
}
