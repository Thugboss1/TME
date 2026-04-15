// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics.alleles;

import java.util.Optional;
import java.util.function.Consumer;
import forestry.core.utils.EntityUtil;
import forestry.core.utils.ItemStackUtil;
import java.util.Iterator;
import java.util.Collections;
import net.minecraft.entity.item.EntityItem;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.genetics.IEffectData;
import forestry.api.apiculture.IBeeGenome;
import net.minecraft.entity.boss.dragon.phase.PhaseList;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.init.Blocks;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityCaveSpider;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import java.util.ArrayList;
import java.util.List;

public class AlleleEffectResurrection extends AlleleEffectThrottled
{
    private final List<Resurrectable> resurrectables;
    
    public static List<Resurrectable> getReanimationList() {
        final ArrayList<Resurrectable> list = new ArrayList<Resurrectable>();
        list.add(new Resurrectable(new ItemStack(Items.field_151103_aS), (Class<? extends EntityLiving>)EntitySkeleton.class));
        list.add(new Resurrectable(new ItemStack(Items.field_151032_g), (Class<? extends EntityLiving>)EntitySkeleton.class));
        list.add(new Resurrectable(new ItemStack(Items.field_151078_bh), (Class<? extends EntityLiving>)EntityZombie.class));
        list.add(new Resurrectable(new ItemStack(Items.field_151072_bj), (Class<? extends EntityLiving>)EntityBlaze.class));
        return list;
    }
    
    public static List<Resurrectable> getResurrectionList() {
        final ArrayList<Resurrectable> list = new ArrayList<Resurrectable>();
        list.add(new Resurrectable(new ItemStack(Items.field_151016_H), (Class<? extends EntityLiving>)EntityCreeper.class));
        list.add(new Resurrectable(new ItemStack(Items.field_151079_bi), (Class<? extends EntityLiving>)EntityEnderman.class));
        list.add(new Resurrectable(new ItemStack(Items.field_151007_F), (Class<? extends EntityLiving>)EntitySpider.class));
        list.add(new Resurrectable(new ItemStack(Items.field_151070_bp), (Class<? extends EntityLiving>)EntitySpider.class));
        list.add(new Resurrectable(new ItemStack(Items.field_151007_F), (Class<? extends EntityLiving>)EntityCaveSpider.class));
        list.add(new Resurrectable(new ItemStack(Items.field_151070_bp), (Class<? extends EntityLiving>)EntityCaveSpider.class));
        list.add(new Resurrectable(new ItemStack(Items.field_151073_bk), (Class<? extends EntityLiving>)EntityGhast.class));
        list.add(new Resurrectable(new ItemStack(Blocks.field_150380_bt), (Class<E>)EntityDragon.class, dragon -> dragon.func_184670_cT().func_188758_a(PhaseList.field_188741_a)));
        return list;
    }
    
    public AlleleEffectResurrection(final String name, final List<Resurrectable> resurrectables) {
        super(name, true, 40, true, true);
        this.resurrectables = resurrectables;
    }
    
    public IEffectData doEffectThrottled(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        final List<EntityItem> entities = AlleleEffect.getEntitiesInRange(genome, housing, EntityItem.class);
        if (entities.isEmpty()) {
            return storedData;
        }
        Collections.shuffle(this.resurrectables);
        for (final EntityItem entity : entities) {
            if (this.resurrectEntity(entity)) {
                break;
            }
        }
        return storedData;
    }
    
    private boolean resurrectEntity(final EntityItem entity) {
        if (entity.field_70128_L) {
            return false;
        }
        final ItemStack contained = entity.func_92059_d();
        for (final Resurrectable entry : this.resurrectables) {
            if (ItemStackUtil.isIdenticalItem(entry.res, contained)) {
                final EntityLiving spawnedEntity = EntityUtil.spawnEntity(entity.field_70170_p, (Class<EntityLiving>)entry.risen, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v);
                if (spawnedEntity != null) {
                    entry.risenTransformer.ifPresent(transformer -> transformer.accept(spawnedEntity));
                }
                contained.func_190918_g(1);
                if (contained.func_190916_E() <= 0) {
                    entity.func_70106_y();
                }
                return true;
            }
        }
        return false;
    }
    
    public static class Resurrectable
    {
        public final ItemStack res;
        public final Class<? extends EntityLiving> risen;
        public final Optional<Consumer<EntityLiving>> risenTransformer;
        
        public Resurrectable(final ItemStack res, final Class<? extends EntityLiving> risen) {
            this.res = res;
            this.risen = risen;
            this.risenTransformer = Optional.empty();
        }
        
        public <E extends EntityLiving> Resurrectable(final ItemStack res, final Class<E> risen, final Consumer<E> risenTransformer) {
            this.res = res;
            this.risen = risen;
            this.risenTransformer = Optional.of((Consumer<EntityLiving>)risenTransformer);
        }
    }
}
