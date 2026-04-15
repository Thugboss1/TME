// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.factions;

import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.ResourceLocation;
import com.google.common.base.Predicate;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;

public interface IFactionRegistry
{
    @Nullable
    IFaction getFaction(final Entity p0);
    
    @Nullable
    IFaction getFactionByName(final String p0);
    
    IFaction[] getFactions();
    
    IPlayableFaction[] getPlayableFactions();
    
    Predicate<Entity> getPredicate(final IFaction p0, final boolean p1);
    
    Predicate<Entity> getPredicate(final IFaction p0, final boolean p1, final boolean p2, final boolean p3, final boolean p4, final IFaction p5);
    
     <T extends IFactionEntity> IFaction registerFaction(final String p0, final Class<T> p1, final int p2);
    
     <T extends IFactionPlayer> IPlayableFaction registerPlayableFaction(final String p0, final Class<T> p1, final int p2, final ResourceLocation p3, final Capability<T> p4, final int p5);
}
