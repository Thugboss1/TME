// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.task;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.quest.QuestData;

public class BooleanTaskData<T extends Task> extends TaskData<T>
{
    public BooleanTaskData(final T q, final QuestData d) {
        super(q, d);
    }
    
    public boolean canSubmit(final EntityPlayerMP player) {
        return true;
    }
    
    @Override
    public void submitTask(final EntityPlayerMP player, final ItemStack item) {
        if (!this.isComplete() && this.canSubmit(player)) {
            this.setProgress(1L);
        }
    }
}
