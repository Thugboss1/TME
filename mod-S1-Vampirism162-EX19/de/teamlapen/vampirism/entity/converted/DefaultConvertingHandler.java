// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.converted;

import net.minecraft.entity.ai.attributes.IAttributeInstance;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.monster.EntityPolarBear;
import net.minecraft.entity.passive.EntityLlama;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.init.Items;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.Entity;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import de.teamlapen.vampirism.api.entity.convertible.IConvertedCreature;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.convertible.IConvertingHandler;
import net.minecraft.entity.EntityCreature;

public class DefaultConvertingHandler<T extends EntityCreature> implements IConvertingHandler<T>
{
    private static final IDefaultHelper defaultHelper;
    protected final IDefaultHelper helper;
    
    public DefaultConvertingHandler(@Nullable final IDefaultHelper helper) {
        if (helper == null) {
            this.helper = DefaultConvertingHandler.defaultHelper;
        }
        else {
            this.helper = helper;
        }
    }
    
    @Override
    public IConvertedCreature<T> createFrom(final T entity) {
        final EntityConvertedCreature<T> convertedCreature = new EntityConvertedCreature<T>(entity.func_130014_f_());
        this.copyImportantStuff(convertedCreature, entity);
        convertedCreature.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 200, 2));
        return convertedCreature;
    }
    
    public IDefaultHelper<T> getHelper() {
        return this.helper;
    }
    
    protected void copyImportantStuff(final EntityConvertedCreature converted, final T entity) {
        converted.func_82149_j((Entity)entity);
        converted.setEntityCreature(entity);
        converted.updateEntityAttributes();
        converted.func_70606_j(converted.func_110138_aP() / 3.0f * 2.0f);
    }
    
    static {
        defaultHelper = new IDefaultHelper() {
            @Override
            public void dropConvertedItems(final EntityCreature converted, final EntityCreature entity, final boolean recentlyHit, final int looting) {
                if (entity instanceof EntityCow) {
                    for (int j = converted.func_70681_au().nextInt(3) + converted.func_70681_au().nextInt(1 + looting), k = 0; k < j; ++k) {
                        converted.func_145779_a(Items.field_151116_aA, 1);
                    }
                    for (int j = converted.func_70681_au().nextInt(3) + converted.func_70681_au().nextInt(1 + looting), k = 0; k < j; ++k) {
                        converted.func_145779_a(Items.field_151078_bh, 1);
                    }
                }
                else if (entity instanceof EntityPig || entity instanceof EntityHorse) {
                    for (int j = converted.func_70681_au().nextInt(2) + converted.func_70681_au().nextInt(1 + looting), k = 0; k < j; ++k) {
                        converted.func_145779_a(Items.field_151078_bh, 1);
                    }
                }
                else if (entity instanceof EntityLlama) {
                    final int j = converted.func_70681_au().nextInt(3);
                    if (j > 0) {
                        converted.func_145779_a(Items.field_151116_aA, j);
                    }
                }
                else if (entity instanceof EntityPolarBear) {
                    final int j = converted.func_70681_au().nextInt(3);
                    if (j > 0) {
                        converted.func_145779_a(Items.field_151115_aP, j);
                    }
                    final int k = converted.func_70681_au().nextInt(2);
                    if (k > 0) {
                        converted.func_145779_a(Items.field_151078_bh, k);
                    }
                }
                else if (entity instanceof EntityRabbit) {
                    final int j = converted.func_70681_au().nextInt(2);
                    if (j > 0) {
                        converted.func_145779_a(Items.field_179555_bs, j);
                    }
                }
            }
            
            @Override
            public double getConvertedDMG(final EntityCreature entity) {
                final IAttributeInstance dmg = entity.func_110148_a(SharedMonsterAttributes.field_111264_e);
                if (dmg != null) {
                    return dmg.func_111125_b() * 1.3;
                }
                return Balance.mobProps.CONVERTED_MOB_DEFAULT_DMG;
            }
            
            @Override
            public double getConvertedKnockbackResistance(final EntityCreature entity) {
                return entity.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111125_b();
            }
            
            @Override
            public double getConvertedMaxHealth(final EntityCreature entity) {
                return entity.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111125_b() * 1.5;
            }
            
            @Override
            public double getConvertedSpeed(final EntityCreature entity) {
                return Math.min(entity.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111125_b() * 1.2, 2.9);
            }
        };
    }
}
