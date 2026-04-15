// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.tile;

import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.config.IConfigCallback;

public interface IHasConfig extends IConfigCallback
{
    void editConfig(final EntityPlayerMP p0, final boolean p1);
}
