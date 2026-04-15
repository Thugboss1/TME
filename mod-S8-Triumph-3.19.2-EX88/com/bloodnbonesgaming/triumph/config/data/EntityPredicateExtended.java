// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.config.data;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import javax.annotation.Nullable;
import net.minecraft.advancements.critereon.NBTPredicate;
import net.minecraft.advancements.critereon.MobEffectsPredicate;
import net.minecraft.advancements.critereon.LocationPredicate;
import net.minecraft.advancements.critereon.DistancePredicate;
import net.minecraft.util.ResourceLocation;
import net.minecraft.advancements.critereon.EntityPredicate;

public class EntityPredicateExtended extends EntityPredicate
{
    public static final EntityPredicateExtended ANY;
    private final ScoreBoardPredicate score;
    private final String name;
    
    public EntityPredicateExtended(final ResourceLocation type, final DistancePredicate distance, final LocationPredicate location, final MobEffectsPredicate effects, final NBTPredicate nbt, final ScoreBoardPredicate score, @Nullable final String name) {
        super(type, distance, location, effects, nbt);
        this.score = score;
        this.name = name;
    }
    
    public boolean func_192482_a(final EntityPlayerMP player, final Entity entity) {
        return this == EntityPredicateExtended.ANY || ((this.name == null || entity.func_70005_c_().equals(this.name)) && this.score.test(entity) && super.func_192482_a(player, entity));
    }
    
    static {
        ANY = new EntityPredicateExtended(null, DistancePredicate.field_193423_a, LocationPredicate.field_193455_a, MobEffectsPredicate.field_193473_a, NBTPredicate.field_193479_a, ScoreBoardPredicate.ANY, null);
    }
}
