// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public class ItemSimpleCrossbow extends VampirismItemCrossbow
{
    private final float speed;
    private final int coolDownTicks;
    
    public ItemSimpleCrossbow(final String regName, final float speed, final int coolDownTicks, final int maxDamage) {
        super(regName, maxDamage);
        this.speed = speed;
        this.coolDownTicks = coolDownTicks;
        if (coolDownTicks < 0) {
            throw new IllegalArgumentException("Cooldown ticks have to be >= 0");
        }
        if (speed > 20.0f || speed < 0.1f) {
            throw new IllegalArgumentException("Invalid speed");
        }
    }
    
    @Override
    protected float getArrowVelocity() {
        return this.speed;
    }
    
    @Override
    protected int getCooldown(final EntityPlayer player, final ItemStack stack) {
        return this.coolDownTicks;
    }
}
