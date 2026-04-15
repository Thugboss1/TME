// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.ability;

import noppes.npcs.constants.EnumAbilityType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.entity.EntityNPCInterface;

public abstract class AbstractAbility implements IAbility
{
    private long cooldown;
    private int cooldownTime;
    private int startCooldownTime;
    protected EntityNPCInterface npc;
    public float maxHP;
    public float minHP;
    
    public AbstractAbility(final EntityNPCInterface npc) {
        this.cooldown = 0L;
        this.cooldownTime = 10;
        this.startCooldownTime = 10;
        this.maxHP = 1.0f;
        this.minHP = 0.0f;
        this.npc = npc;
    }
    
    private boolean onCooldown() {
        return System.currentTimeMillis() < this.cooldown;
    }
    
    public int getRNG() {
        return 0;
    }
    
    public boolean canRun(final EntityLivingBase target) {
        if (this.onCooldown()) {
            return false;
        }
        final float f = this.npc.func_110143_aJ() / this.npc.func_110138_aP();
        return f >= this.minHP && f <= this.maxHP && (this.getRNG() <= 1 || this.npc.func_70681_au().nextInt(this.getRNG()) == 0) && this.npc.func_70685_l((Entity)target);
    }
    
    public void endAbility() {
        this.cooldown = System.currentTimeMillis() + this.cooldownTime * 1000;
    }
    
    public abstract boolean isType(final EnumAbilityType p0);
    
    public void startCombat() {
        this.cooldown = System.currentTimeMillis() + this.startCooldownTime * 1000;
    }
}
