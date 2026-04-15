// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.factions;

import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.api.entity.factions.IFactionEntity;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import net.minecraft.entity.Entity;
import com.google.common.base.Predicate;

public class PredicateFaction implements Predicate<Entity>
{
    private final IFaction thisFaction;
    private final boolean player;
    private final boolean nonPlayer;
    private final boolean neutralPlayer;
    private final boolean ignoreDisguise;
    @Nullable
    private final IFaction otherFaction;
    
    protected PredicateFaction(@Nonnull final IFaction thisFaction, final boolean player, final boolean nonPlayer, final boolean neutralPlayer, final boolean ignoreDisguise, @Nullable final IFaction otherFaction) {
        this.thisFaction = thisFaction;
        this.player = player;
        this.nonPlayer = nonPlayer;
        this.neutralPlayer = neutralPlayer;
        this.otherFaction = otherFaction;
        this.ignoreDisguise = ignoreDisguise;
    }
    
    protected PredicateFaction(final Faction thisFaction, final boolean player, final boolean nonPlayer, final boolean neutralPlayer, final boolean ignoreDisguise) {
        this(thisFaction, player, nonPlayer, neutralPlayer, ignoreDisguise, null);
    }
    
    public boolean apply(@Nullable final Entity input) {
        if (input == null || !(input instanceof EntityLivingBase)) {
            return false;
        }
        if (this.nonPlayer && input instanceof IFactionEntity) {
            final IFaction other = ((IFactionEntity)input).getFaction();
            return !this.thisFaction.equals(other) && (this.otherFaction == null || this.otherFaction.equals(other));
        }
        if (!this.player || !(input instanceof EntityPlayer)) {
            return false;
        }
        final IFactionPlayer fp = VampirismAPI.getFactionPlayerHandler((EntityPlayer)input).getCurrentFactionPlayer();
        final IFaction f = (fp == null) ? null : (this.ignoreDisguise ? fp.getFaction() : fp.getDisguisedAs());
        if (f == null) {
            return this.neutralPlayer;
        }
        return !this.thisFaction.equals(f) && (this.otherFaction == null || this.otherFaction.equals(f));
    }
    
    @Override
    public String toString() {
        return "PredicateFaction{thisFaction=" + this.thisFaction + ", player=" + this.player + ", nonPlayer=" + this.nonPlayer + ", neutralPlayer=" + this.neutralPlayer + ", otherFaction=" + this.otherFaction + '}';
    }
}
