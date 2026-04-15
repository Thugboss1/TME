// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.vampire;

import de.teamlapen.vampirism.api.entity.convertible.IConvertedCreature;
import net.minecraft.entity.EntityCreature;
import de.teamlapen.vampirism.entity.converted.EntityConvertedCreature;
import de.teamlapen.vampirism.entity.ExtendedCreature;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLiving;

public class EntityDummyBittenAnimal extends EntityLiving
{
    public EntityDummyBittenAnimal(final World p_i1595_1_) {
        super(p_i1595_1_);
    }
    
    public boolean isCreatureType(final EnumCreatureType type, final boolean forSpawnCount) {
        return type == EnumCreatureType.CREATURE;
    }
    
    public void func_70636_d() {
        super.func_70636_d();
        if (this.field_70173_aa > 4 && !this.func_130014_f_().field_72995_K) {
            final int rand = this.field_70146_Z.nextInt(3);
            EntityCreature entity = null;
            switch (rand) {
                case 0: {
                    entity = (EntityCreature)new EntityPig(this.field_70170_p);
                    break;
                }
                case 1: {
                    entity = (EntityCreature)new EntitySheep(this.field_70170_p);
                    break;
                }
                default: {
                    entity = (EntityCreature)new EntityCow(this.field_70170_p);
                    break;
                }
            }
            entity.func_82149_j((Entity)this);
            if (ExtendedCreature.get(entity).canBecomeVampire()) {
                final IConvertedCreature c = ExtendedCreature.get(entity).makeVampire();
                if (c instanceof EntityConvertedCreature) {
                    ((EntityConvertedCreature)c).setCanDespawn();
                }
            }
            this.func_70106_y();
        }
    }
}
