// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.ai;

import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import noppes.npcs.ability.AbstractAbility;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.Entity;
import noppes.npcs.NoppesUtilServer;
import net.minecraft.util.DamageSource;
import java.util.HashMap;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.EntityLivingBase;
import java.util.Map;

public class CombatHandler
{
    private Map<EntityLivingBase, Float> aggressors;
    private EntityNPCInterface npc;
    private long startTime;
    private int combatResetTimer;
    
    public CombatHandler(final EntityNPCInterface npc) {
        this.aggressors = new HashMap<EntityLivingBase, Float>();
        this.startTime = 0L;
        this.combatResetTimer = 0;
        this.npc = npc;
    }
    
    public void update() {
        if (this.npc.isKilled()) {
            if (this.npc.isAttacking()) {
                this.reset();
            }
            return;
        }
        if (this.npc.func_70638_az() != null && !this.npc.isAttacking()) {
            this.start();
        }
        if (!this.shouldCombatContinue()) {
            if (this.combatResetTimer++ > 40) {
                this.reset();
            }
            return;
        }
        this.combatResetTimer = 0;
    }
    
    private boolean shouldCombatContinue() {
        return this.npc.func_70638_az() != null && this.isValidTarget(this.npc.func_70638_az());
    }
    
    public void damage(final DamageSource source, final float damageAmount) {
        this.combatResetTimer = 0;
        final Entity e = NoppesUtilServer.GetDamageSourcee(source);
        if (e instanceof EntityLivingBase) {
            final EntityLivingBase el = (EntityLivingBase)e;
            Float f = this.aggressors.get(el);
            if (f == null) {
                f = 0.0f;
            }
            this.aggressors.put(el, f + damageAmount);
        }
    }
    
    public void start() {
        this.combatResetTimer = 0;
        this.startTime = this.npc.field_70170_p.func_72912_H().func_82573_f();
        this.npc.func_184212_Q().func_187227_b((DataParameter)EntityNPCInterface.Attacking, (Object)true);
        for (final AbstractAbility ab : this.npc.abilities.abilities) {
            ab.startCombat();
        }
    }
    
    public void reset() {
        this.combatResetTimer = 0;
        this.aggressors.clear();
        this.npc.func_184212_Q().func_187227_b((DataParameter)EntityNPCInterface.Attacking, (Object)false);
    }
    
    public boolean checkTarget() {
        if (this.aggressors.isEmpty() || this.npc.field_70173_aa % 10 != 0) {
            return false;
        }
        EntityLivingBase target = this.npc.func_70638_az();
        Float current = 0.0f;
        if (this.isValidTarget(target)) {
            current = this.aggressors.get(target);
            if (current == null) {
                current = 0.0f;
            }
        }
        else {
            target = null;
        }
        for (final Map.Entry<EntityLivingBase, Float> entry : this.aggressors.entrySet()) {
            if (entry.getValue() > current && this.isValidTarget(entry.getKey())) {
                current = entry.getValue();
                target = entry.getKey();
            }
        }
        return target == null;
    }
    
    public boolean isValidTarget(final EntityLivingBase target) {
        return target != null && target.func_70089_S() && (!(target instanceof EntityPlayer) || !((EntityPlayer)target).field_71075_bZ.field_75102_a) && this.npc.isInRange((Entity)target, this.npc.stats.aggroRange);
    }
}
