// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.ai;

import net.minecraft.util.math.AxisAlignedBB;
import de.teamlapen.vampirism.core.ModSounds;
import java.util.Iterator;
import java.util.List;
import de.teamlapen.vampirism.api.entity.vampire.IVampire;
import de.teamlapen.vampirism.entity.ExtendedCreature;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import de.teamlapen.vampirism.api.entity.IExtendedCreatureVampirism;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.api.entity.vampire.IVampireMob;
import net.minecraft.entity.ai.EntityAIBase;

public class VampireAIBiteNearbyEntity extends EntityAIBase
{
    private final IVampireMob vampire;
    private final EntityLivingBase vampireEntity;
    @Nullable
    private final EntityLiving vampireEntityLiving;
    private IExtendedCreatureVampirism creature;
    private int timer;
    
    public VampireAIBiteNearbyEntity(final IVampireMob vampire) {
        this.vampire = vampire;
        this.vampireEntity = vampire.getRepresentingEntity();
        this.vampireEntityLiving = ((this.vampireEntity instanceof EntityLiving) ? this.vampireEntity : null);
        this.func_75248_a(3);
    }
    
    public void func_75251_c() {
        this.creature = null;
    }
    
    public boolean func_75253_b() {
        return this.creature.getEntity().func_70089_S() && this.creature.getEntity().func_174813_aQ().func_72326_a(this.getBiteBoundingBox()) && this.timer > 0;
    }
    
    public boolean func_75250_a() {
        if (this.vampire.wantsBlood()) {
            final List<EntityCreature> list = this.vampireEntity.func_130014_f_().func_72872_a((Class)EntityCreature.class, this.getBiteBoundingBox());
            if (list.size() > 1) {
                try {
                    list.sort((o1, o2) -> (this.vampireEntity.func_70068_e((Entity)o1) > this.vampireEntity.func_70068_e((Entity)o2)) ? 1 : -1);
                }
                catch (final Exception ex) {}
            }
            for (final EntityCreature o : list) {
                if (this.vampireEntityLiving != null) {
                    if (!this.vampireEntityLiving.func_70635_at().func_75522_a((Entity)o)) {
                        continue;
                    }
                    if (o.func_145818_k_()) {
                        continue;
                    }
                }
                this.creature = ExtendedCreature.get(o);
                if (this.creature.canBeBitten(this.vampire) && !this.creature.hasPoisonousBlood()) {
                    return true;
                }
            }
        }
        this.creature = null;
        return false;
    }
    
    public void func_75249_e() {
        this.timer = 20 + this.vampireEntity.func_70681_au().nextInt(20);
    }
    
    public void func_75246_d() {
        final EntityCreature e = this.creature.getEntity();
        if (this.vampireEntity instanceof EntityLiving) {
            ((EntityLiving)this.vampireEntity).func_70671_ap().func_75650_a(e.field_70165_t, e.field_70163_u + e.func_70047_e(), e.field_70161_v, 10.0f, (float)((EntityLiving)this.vampireEntity).func_70646_bf());
        }
        --this.timer;
        if (this.timer == 1) {
            final int amount = this.creature.onBite(this.vampire);
            this.vampireEntity.func_184185_a(ModSounds.player_bite, 1.0f, 1.0f);
            this.vampire.drinkBlood(amount, this.creature.getBloodSaturation());
        }
    }
    
    protected AxisAlignedBB getBiteBoundingBox() {
        return this.vampireEntity.func_174813_aQ().func_72314_b(0.5, 0.7, 0.5);
    }
}
