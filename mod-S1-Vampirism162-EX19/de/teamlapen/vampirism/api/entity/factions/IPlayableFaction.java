// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.factions;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;

public interface IPlayableFaction<T extends IFactionPlayer> extends IFaction<T>
{
    Class<T> getFactionPlayerInterface();
    
    int getHighestReachableLevel();
    
    ResourceLocation getKey();
    
    T getPlayerCapability(final EntityPlayer p0);
    
    boolean renderLevel();
    
    IPlayableFaction<T> setRenderLevel(final boolean p0);
}
