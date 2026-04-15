// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.kubejs;

import net.minecraft.entity.player.EntityPlayer;
import dev.latvian.kubejs.server.ServerJS;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.quest.task.CustomTask;

public class CheckWrapper implements CustomTask.Check
{
    private final CustomTaskCheckerJS checkerJS;
    
    CheckWrapper(final CustomTaskCheckerJS c) {
        this.checkerJS = c;
    }
    
    @Override
    public void check(final CustomTask.Data taskData, final EntityPlayerMP player) {
        this.checkerJS.check(taskData, ServerJS.instance.getPlayer((EntityPlayer)player));
    }
}
