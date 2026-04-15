// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.config.data;

import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.advancements.critereon.EntityPredicate;
import javax.annotation.Nullable;
import net.minecraft.advancements.critereon.DamageSourcePredicate;

public class DamageSourcePredicateExtended extends DamageSourcePredicate
{
    private final String damageType;
    
    public DamageSourcePredicateExtended() {
        this.damageType = null;
    }
    
    public DamageSourcePredicateExtended(@Nullable final Boolean isProjectile, @Nullable final Boolean isExplosion, @Nullable final Boolean bypassesArmor, @Nullable final Boolean bypassesInvulnerability, @Nullable final Boolean bypassesMagic, @Nullable final Boolean isFire, @Nullable final Boolean isMagic, final EntityPredicate directEntity, final EntityPredicate sourceEntity, @Nullable final String damageType) {
        super(isProjectile, isExplosion, bypassesArmor, bypassesInvulnerability, bypassesMagic, isFire, isMagic, directEntity, sourceEntity);
        this.damageType = damageType;
    }
    
    public boolean func_193418_a(final EntityPlayerMP player, final DamageSource source) {
        return (this.damageType == null || this.damageType.equalsIgnoreCase(source.func_76355_l())) && super.func_193418_a(player, source);
    }
}
