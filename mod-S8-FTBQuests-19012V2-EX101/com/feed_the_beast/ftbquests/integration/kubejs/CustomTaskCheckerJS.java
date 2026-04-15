// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.kubejs;

import dev.latvian.kubejs.player.PlayerJS;
import com.feed_the_beast.ftbquests.quest.task.CustomTask;

@FunctionalInterface
public interface CustomTaskCheckerJS
{
    void check(final CustomTask.Data p0, final PlayerJS p1);
}
