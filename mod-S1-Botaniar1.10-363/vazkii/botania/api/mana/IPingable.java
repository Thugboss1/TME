// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

import java.util.UUID;
import vazkii.botania.api.internal.IManaBurst;

public interface IPingable
{
    void pingback(final IManaBurst p0, final UUID p1);
    
    UUID getIdentifier();
}
