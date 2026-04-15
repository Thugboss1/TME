// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity;

import com.google.common.collect.Maps;
import javax.annotation.Nullable;
import java.util.Random;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import java.util.Map;

public enum EntityClassType
{
    Tank(0.3, 0.0, 0.0), 
    Fighter(0.0, 0.1, 0.0), 
    Support(0.0, 0.0, 0.0), 
    Caster(0.0, 0.1, 0.0), 
    Assassin(0.0, 0.0, 0.08);
    
    public static final Map<EntityClassType, Integer> ENTITYCLASSTYPES;
    public static final Map<Integer, EntityClassType> ID;
    private AttributeModifier healthModifier;
    private AttributeModifier damageModifier;
    private AttributeModifier speedModifier;
    
    private EntityClassType(final double healthModifier, final double damageModifier, final double speedModifier) {
        this.healthModifier = new AttributeModifier("entity_class_health", healthModifier, 1);
        this.damageModifier = new AttributeModifier("entity_class_damage", damageModifier, 1);
        this.speedModifier = new AttributeModifier("entity_class_speed", speedModifier, 1);
    }
    
    public static EntityClassType getRandomClass(final Random rand) {
        return values()[rand.nextInt(values().length - 1)];
    }
    
    public AttributeModifier getHealthModifier() {
        return this.healthModifier;
    }
    
    public AttributeModifier getDamageModifier() {
        return this.damageModifier;
    }
    
    public AttributeModifier getSpeedModifier() {
        return this.speedModifier;
    }
    
    public static int getID(final EntityClassType entityclasstypes) {
        return EntityClassType.ENTITYCLASSTYPES.get(entityclasstypes);
    }
    
    @Nullable
    public static EntityClassType getEntityClassType(final int id) {
        return (id >= EntityClassType.ID.size() || id < 0) ? null : EntityClassType.ID.get(id);
    }
    
    static {
        ENTITYCLASSTYPES = Maps.newHashMap();
        ID = Maps.newHashMap();
        for (final EntityClassType entityclasstypes : values()) {
            EntityClassType.ENTITYCLASSTYPES.put(entityclasstypes, EntityClassType.ENTITYCLASSTYPES.size());
            EntityClassType.ID.put(EntityClassType.ID.size(), entityclasstypes);
        }
    }
}
