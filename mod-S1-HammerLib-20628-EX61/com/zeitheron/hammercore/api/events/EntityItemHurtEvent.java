// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.events;

import com.zeitheron.hammercore.asm.McHooks;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraftforge.event.entity.EntityEvent;

@Cancelable
public class EntityItemHurtEvent extends EntityEvent
{
    private final EntityItem entityItem;
    private final DamageSource src;
    private final float amount;
    
    public EntityItemHurtEvent(final EntityItem entityItem, final DamageSource src, final float amount) {
        super((Entity)entityItem);
        this.entityItem = entityItem;
        this.src = src;
        this.amount = amount;
    }
    
    public EntityItem getEntityItem() {
        return this.entityItem;
    }
    
    public DamageSource getDamageSrc() {
        return this.src;
    }
    
    public float getAmount() {
        return this.amount;
    }
    
    public static void enable() {
        McHooks.enableFeature(McHooks.EnumMcHook.ENTITY_ITEM_HURT);
    }
}
