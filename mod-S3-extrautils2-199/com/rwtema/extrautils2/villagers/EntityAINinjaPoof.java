// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.villagers;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import java.util.List;
import net.minecraft.world.World;
import com.google.common.base.Predicates;
import net.minecraft.util.EntitySelectors;
import java.util.Iterator;
import net.minecraft.potion.PotionEffect;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import net.minecraft.init.PotionTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.init.MobEffects;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.Entity;
import com.google.common.base.Predicate;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIAvoidEntity;

public class EntityAINinjaPoof extends EntityAIAvoidEntity<EntityPlayer>
{
    private final EntityVillager villager;
    private final float avoidDistance;
    private Predicate<Entity> canBeSeenSelector;
    
    public EntityAINinjaPoof(final EntityVillager villager, final float avoidDistanceIn, final double farSpeedIn, final double nearSpeedIn) {
        super((EntityCreature)villager, (Class)EntityPlayer.class, avoidDistanceIn, farSpeedIn, nearSpeedIn);
        this.villager = villager;
        this.avoidDistance = avoidDistanceIn;
        this.canBeSeenSelector = (Predicate<Entity>)new Predicate<Entity>() {
            public boolean apply(@Nullable final Entity p_apply_1_) {
                return p_apply_1_ != null && p_apply_1_.func_70089_S() && EntityAINinjaPoof.this.villager.func_70635_at().func_75522_a(p_apply_1_);
            }
        };
    }
    
    public void func_75246_d() {
        super.func_75246_d();
    }
    
    public void func_75249_e() {
        super.func_75249_e();
        if (!this.villager.func_70644_a(MobEffects.field_76441_p)) {
            CompatHelper.addPotionEffect(this.villager.field_70170_p, new BlockPos((Entity)this.villager), PotionTypes.field_185236_h);
            for (final PotionEffect potionEffect : PotionTypes.field_185236_h.func_185170_a()) {
                this.villager.func_70690_d(new PotionEffect(potionEffect));
            }
        }
    }
    
    public void func_75251_c() {
        super.func_75251_c();
        final World worldObj = this.field_75380_a.field_70170_p;
        if (worldObj == null) {
            return;
        }
        final List<EntityPlayer> list = worldObj.func_175647_a((Class)EntityPlayer.class, this.field_75380_a.func_174813_aQ().func_72314_b((double)this.avoidDistance, 3.0, (double)this.avoidDistance), Predicates.and(EntitySelectors.field_188444_d, (Predicate)this.canBeSeenSelector));
        if (list.isEmpty() && this.villager.field_70956_bz > 0) {
            final EntityVillager villager = this.villager;
            --villager.field_70956_bz;
        }
    }
    
    public boolean func_75250_a() {
        return this.villager.field_70956_bz != 0 && !this.villager.func_70940_q() && this.villager.getProfessionForge() == XU2Entries.shadyMerchant.value && super.func_75250_a();
    }
    
    public static class Handler
    {
        @SubscribeEvent
        public void a(final EntityJoinWorldEvent event) {
            final World world = event.getWorld();
            if (world == null || world.field_72995_K) {
                return;
            }
            final Entity base = event.getEntity();
            if (base.getClass() == EntityVillager.class) {
                final EntityVillager villager = (EntityVillager)base;
                villager.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAINinjaPoof(villager, 16.0f, 0.699999988079071, 0.699999988079071));
            }
        }
        
        @SubscribeEvent(priority = EventPriority.HIGH)
        public void getDrops(final LivingDropsEvent event) {
            final EntityLivingBase living = event.getEntityLiving();
            if (!(living instanceof EntityVillager)) {
                return;
            }
            if (!living.field_70170_p.func_82736_K().func_82766_b("doMobLoot")) {
                return;
            }
            final EntityVillager villager = (EntityVillager)living;
            final VillagerRegistry.VillagerProfession professionForge = villager.getProfessionForge();
            if (villager.field_70956_bz > 0 && professionForge == XU2Entries.shadyMerchant.value) {
                while (villager.field_70956_bz > 0) {
                    int i = villager.field_70170_p.field_73012_v.nextInt(5) + 4;
                    if (i > villager.field_70956_bz) {
                        i = villager.field_70956_bz;
                    }
                    final EntityVillager entityVillager = villager;
                    entityVillager.field_70956_bz -= i;
                    final EntityItem entityitem = new EntityItem(villager.field_70170_p, villager.field_70165_t, villager.field_70163_u, villager.field_70161_v, new ItemStack(Items.field_151166_bC, i));
                    entityitem.func_174869_p();
                    event.getDrops().add(entityitem);
                }
            }
        }
    }
}
