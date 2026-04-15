// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.factions;

import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.LoaderState;
import net.minecraftforge.fml.common.Loader;
import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.VampirismMod;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.api.entity.factions.IFactionEntity;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import java.util.HashMap;
import java.util.ArrayList;
import net.minecraft.entity.Entity;
import com.google.common.base.Predicate;
import java.util.Map;
import java.util.List;
import de.teamlapen.vampirism.api.entity.factions.IFactionRegistry;

public class FactionRegistry implements IFactionRegistry
{
    private static final String TAG = "FactionRegistry";
    private List<Faction> temp;
    private Faction[] allFactions;
    private PlayableFaction[] playableFactions;
    private Map<Integer, Predicate<Entity>> predicateMap;
    
    public FactionRegistry() {
        this.temp = new ArrayList<Faction>();
        this.predicateMap = new HashMap<Integer, Predicate<Entity>>();
    }
    
    public void finish() {
        this.allFactions = this.temp.toArray(new Faction[this.temp.size()]);
        this.temp = null;
        final List<PlayableFaction> temp2 = new ArrayList<PlayableFaction>();
        for (final Faction allFaction : this.allFactions) {
            if (allFaction instanceof PlayableFaction) {
                temp2.add((PlayableFaction)allFaction);
            }
        }
        this.playableFactions = temp2.toArray(new PlayableFaction[temp2.size()]);
    }
    
    @Nullable
    @Override
    public IFaction getFaction(final Entity entity) {
        if (entity instanceof IFactionEntity) {
            return ((IFactionEntity)entity).getFaction();
        }
        if (entity instanceof EntityPlayer) {
            return VampirismAPI.getFactionPlayerHandler((EntityPlayer)entity).getCurrentFaction();
        }
        return null;
    }
    
    @Nullable
    @Override
    public IFaction getFactionByName(final String name) {
        if (this.allFactions == null) {
            return null;
        }
        for (final IFaction f : this.allFactions) {
            if (f.name().equals(name)) {
                return f;
            }
        }
        return null;
    }
    
    @Override
    public Faction[] getFactions() {
        return this.allFactions;
    }
    
    @Override
    public PlayableFaction[] getPlayableFactions() {
        return this.playableFactions;
    }
    
    @Override
    public Predicate<Entity> getPredicate(final IFaction thisFaction, final boolean ignoreDisguise) {
        return this.getPredicate(thisFaction, true, true, true, ignoreDisguise, null);
    }
    
    @Override
    public Predicate<Entity> getPredicate(final IFaction thisFaction, final boolean player, final boolean mob, final boolean neutralPlayer, final boolean ignoreDisguise, final IFaction otherFaction) {
        int key = 0;
        if (otherFaction != null) {
            final int id = ((Faction)otherFaction).getId();
            if (id > 63) {
                VampirismMod.log.w("FactionRegistry", "Faction id over 64, predicates won't work", new Object[0]);
            }
            key |= (id & 0x3F) << 10;
        }
        if (player) {
            key |= 0x200;
        }
        if (mob) {
            key |= 0x100;
        }
        if (neutralPlayer) {
            key |= 0x80;
        }
        if (ignoreDisguise) {
            key |= 0x40;
        }
        final int id = ((Faction)thisFaction).getId();
        if (id > 64) {
            VampirismMod.log.w("FactionRegistry", "Faction id over 64, predicates won't work", new Object[0]);
        }
        key |= (id & 0x3F);
        Predicate<Entity> predicate;
        if (this.predicateMap.containsKey(key)) {
            predicate = this.predicateMap.get(key);
        }
        else {
            predicate = (Predicate<Entity>)new PredicateFaction(thisFaction, player, mob, neutralPlayer, ignoreDisguise, otherFaction);
            this.predicateMap.put(key, predicate);
        }
        return predicate;
    }
    
    @Override
    public <T extends IFactionEntity> IFaction registerFaction(final String name, final Class<T> entityInterface, final int color) {
        if (!UtilLib.isNonNull(name, entityInterface)) {
            throw new IllegalArgumentException("[Vampirism]Parameter for faction cannot be null");
        }
        if (!Loader.instance().isInState(LoaderState.PREINITIALIZATION)) {
            throw new IllegalStateException("Factions have to be registered during PRE-INIT");
        }
        final Faction<T> f = new Faction<T>(name, entityInterface, color);
        this.addFaction(f);
        return f;
    }
    
    @Override
    public <T extends IFactionPlayer> IPlayableFaction registerPlayableFaction(final String name, final Class<T> entityInterface, final int color, final ResourceLocation key, final Capability<T> playerCapabiltiy, final int highestLevel) {
        if (!UtilLib.isNonNull(name, entityInterface, playerCapabiltiy)) {
            throw new IllegalArgumentException("[Vampirism]Parameters for faction cannot be null");
        }
        if (!Loader.instance().isInState(LoaderState.PREINITIALIZATION)) {
            throw new IllegalStateException("Factions have to be registered during PRE-INIT");
        }
        final PlayableFaction<T> f = new PlayableFaction<T>(name, entityInterface, color, key, playerCapabiltiy, highestLevel);
        this.addFaction(f);
        return f;
    }
    
    private void addFaction(final Faction faction) {
        if (this.temp == null) {
            throw new IllegalStateException(String.format("[Vampirism]You have to register factions BEFORE post init. (%s)", faction.name));
        }
        this.temp.add(faction);
    }
}
