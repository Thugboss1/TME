// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.player.actions;

import javax.annotation.Nonnull;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;

public abstract class DefaultAction<T extends IFactionPlayer> extends IForgeRegistryEntry.Impl<IAction> implements IAction
{
    private final ResourceLocation icons;
    private final IPlayableFaction<T> faction;
    
    public DefaultAction(final IPlayableFaction<T> faction, final ResourceLocation icons) {
        this.icons = icons;
        this.faction = faction;
    }
    
    public boolean canBeUsedBy(final T player) {
        return true;
    }
    
    public PERM canUse(final IFactionPlayer player) {
        if (!this.isEnabled()) {
            return PERM.DISABLED;
        }
        if (this.faction.getFactionPlayerInterface().isInstance(player)) {
            return this.canBeUsedBy((T)player) ? PERM.ALLOWED : PERM.DISALLOWED;
        }
        throw new IllegalArgumentException("Faction player instance is of wrong class " + player.getClass() + " instead of " + this.faction.getFactionPlayerInterface());
    }
    
    @Nonnull
    public IPlayableFaction getFaction() {
        return this.faction;
    }
    
    public ResourceLocation getIconLoc() {
        return this.icons;
    }
    
    public abstract boolean isEnabled();
    
    public boolean onActivated(final IFactionPlayer player) {
        if (this.faction.getFactionPlayerInterface().isInstance(player)) {
            return this.activate((T)player);
        }
        throw new IllegalArgumentException("Faction player instance is of wrong class " + player.getClass() + " instead of " + this.faction.getFactionPlayerInterface());
    }
    
    public String toString() {
        return this.getRegistryName() + " (" + this.getClass().getSimpleName() + ")";
    }
    
    protected abstract boolean activate(final T p0);
}
