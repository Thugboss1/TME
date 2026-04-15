// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.vampire;

import javax.annotation.Nonnull;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.api.EnumStrength;
import de.teamlapen.vampirism.api.entity.factions.IFactionEntity;

public interface IVampire extends IFactionEntity
{
    boolean doesResistGarlic(final EnumStrength p0);
    
    default void drinkBlood(final int amt, final float saturationMod) {
        this.drinkBlood(amt, saturationMod, true);
    }
    
    void drinkBlood(final int p0, final float p1, final boolean p2);
    
    default IFaction getFaction() {
        return VReference.VAMPIRE_FACTION;
    }
    
    @Nonnull
    default EnumStrength isGettingGarlicDamage() {
        return this.isGettingGarlicDamage(false);
    }
    
    @Nonnull
    EnumStrength isGettingGarlicDamage(final boolean p0);
    
    boolean isGettingSundamage(final boolean p0);
    
    default boolean isGettingSundamage() {
        return this.isGettingSundamage(false);
    }
    
    boolean isIgnoringSundamage();
    
    default boolean isAdvancedBiter() {
        return false;
    }
    
    boolean useBlood(final int p0, final boolean p1);
    
    boolean wantsBlood();
}
