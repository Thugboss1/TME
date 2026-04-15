// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.ai;

import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.api.entity.IExtendedCreatureVampirism;
import java.util.Iterator;
import java.util.List;
import de.teamlapen.vampirism.api.entity.vampire.IVampire;
import de.teamlapen.vampirism.entity.ExtendedCreature;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import de.teamlapen.vampirism.api.entity.vampire.IVampireMob;
import net.minecraft.entity.ai.EntityAIBase;

public class VampireAIMoveToBiteable extends EntityAIBase
{
    private final IVampireMob vampire;
    private final EntityLiving vampireEntity;
    private final double movementSpeed;
    private EntityCreature target;
    private int timeout;
    
    public VampireAIMoveToBiteable(final IVampireMob vampire, final double movementSpeed) {
        this.vampire = vampire;
        this.vampireEntity = (EntityLiving)vampire.getRepresentingEntity();
        this.movementSpeed = movementSpeed;
        this.func_75248_a(1);
    }
    
    public void func_75251_c() {
        this.target = null;
        this.timeout = ((this.vampireEntity.func_70681_au().nextInt(5) == 0) ? 80 : 3);
    }
    
    public boolean func_75253_b() {
        return !this.vampireEntity.func_70661_as().func_75500_f() && !this.target.field_70128_L;
    }
    
    public boolean func_75250_a() {
        if (this.timeout > 0) {
            --this.timeout;
            return false;
        }
        if (!this.vampire.wantsBlood()) {
            return false;
        }
        final List list = this.vampireEntity.func_130014_f_().func_72872_a((Class)EntityCreature.class, this.vampireEntity.func_174813_aQ().func_72314_b(10.0, 3.0, 10.0));
        for (final Object o : list) {
            final IExtendedCreatureVampirism creature = ExtendedCreature.get((EntityCreature)o);
            if (creature.canBeBitten(this.vampire) && !((EntityCreature)o).func_145818_k_() && !creature.hasPoisonousBlood()) {
                this.target = (EntityCreature)o;
                return true;
            }
        }
        this.target = null;
        return false;
    }
    
    public void func_75249_e() {
        this.vampireEntity.func_70661_as().func_75497_a((Entity)this.target, 1.0);
    }
}
