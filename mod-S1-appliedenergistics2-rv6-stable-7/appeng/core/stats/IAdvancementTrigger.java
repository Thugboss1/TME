// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.stats;

import net.minecraft.entity.player.EntityPlayerMP;

@FunctionalInterface
public interface IAdvancementTrigger
{
    void trigger(final EntityPlayerMP p0);
}
