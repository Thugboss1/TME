// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.botania;

import com.feed_the_beast.ftbquests.quest.task.TaskData;
import vazkii.botania.api.mana.IManaReceiver;
import com.feed_the_beast.ftbquests.tile.TileTaskScreenCore;

public class TileTaskScreenCoreBotania extends TileTaskScreenCore implements IManaReceiver
{
    public boolean isFull() {
        final TaskData d = this.getTaskData();
        return !(d instanceof IManaReceiver) || !d.task.quest.canStartTasks(d.data) || ((IManaReceiver)d).isFull();
    }
    
    public void recieveMana(final int mana) {
        final TaskData d = this.getTaskData();
        if (d instanceof IManaReceiver && d.task.quest.canStartTasks(d.data)) {
            ((IManaReceiver)d).recieveMana(mana);
        }
    }
    
    public boolean canRecieveManaFromBursts() {
        return !this.isFull();
    }
    
    public int getCurrentMana() {
        return 0;
    }
}
