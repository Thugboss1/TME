// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.entity.monster;

import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.SharedMonsterAttributes;
import cofh.thermalfoundation.entity.projectile.EntityBasalzBolt;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import java.util.Random;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.ai.EntityAIBase;
import javax.annotation.Nullable;
import cofh.thermalfoundation.init.TFSounds;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import java.util.Set;
import net.minecraft.entity.EnumCreatureType;
import java.util.Collection;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraft.world.biome.Biome;
import java.util.HashSet;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraft.util.ResourceLocation;

public class EntityBasalz extends EntityElemental
{
    static boolean enable;
    static boolean restrictLightLevel;
    static ResourceLocation lootTable;
    static int spawnLightLevel;
    static int spawnWeight;
    static int spawnMin;
    static int spawnMax;
    public static boolean effect;
    
    public static void initialize(final int id) {
        config();
        EntityBasalz.lootTable = LootTableList.func_186375_a(new ResourceLocation("thermalfoundation", "entities/basalz"));
        EntityRegistry.registerModEntity(new ResourceLocation("thermalfoundation:basalz"), (Class)EntityBasalz.class, "thermalfoundation.basalz", id, (Object)ThermalFoundation.instance, 64, 1, true, 6316128, 11774883);
        if (!EntityBasalz.enable) {
            return;
        }
        final Set<Biome> validBiomes = new HashSet<Biome>();
        validBiomes.addAll(BiomeDictionary.getBiomes(BiomeDictionary.Type.MOUNTAIN));
        validBiomes.addAll(BiomeDictionary.getBiomes(BiomeDictionary.Type.WASTELAND));
        validBiomes.removeAll(BiomeDictionary.getBiomes(BiomeDictionary.Type.NETHER));
        validBiomes.removeAll(BiomeDictionary.getBiomes(BiomeDictionary.Type.END));
        EntityRegistry.addSpawn((Class)EntityBasalz.class, EntityBasalz.spawnWeight, EntityBasalz.spawnMin, EntityBasalz.spawnMax, EnumCreatureType.MONSTER, (Biome[])validBiomes.toArray(new Biome[validBiomes.size()]));
    }
    
    public static void config() {
        final String category = "Mob.Basalz";
        String comment = "If TRUE, Basalzes will spawn naturally.";
        EntityBasalz.enable = ThermalFoundation.CONFIG.getConfiguration().getBoolean("Enable", category, EntityBasalz.enable, comment);
        comment = "If TRUE, Basalzes will only spawn below a specified light level.";
        EntityBasalz.restrictLightLevel = ThermalFoundation.CONFIG.getConfiguration().getBoolean("LightLevelRestriction", category, EntityBasalz.restrictLightLevel, comment);
        comment = "This sets the maximum light level Basalzes can spawn at, if restricted.";
        EntityBasalz.spawnLightLevel = ThermalFoundation.CONFIG.getConfiguration().getInt("LightLevel", category, EntityBasalz.spawnLightLevel, 0, 15, comment);
        comment = "This sets the minimum number of Basalzes that spawn in a group.";
        EntityBasalz.spawnMin = ThermalFoundation.CONFIG.getConfiguration().getInt("MinGroupSize", category, EntityBasalz.spawnMin, 1, 10, comment);
        comment = "This sets the maximum number of Basalzes that spawn in a group.";
        EntityBasalz.spawnMax = ThermalFoundation.CONFIG.getConfiguration().getInt("MaxGroupSize", category, EntityBasalz.spawnMax, EntityBasalz.spawnMin, 24, comment);
        comment = "This sets the relative spawn weight for Basalzes.";
        EntityBasalz.spawnWeight = ThermalFoundation.CONFIG.getConfiguration().getInt("SpawnWeight", category, EntityBasalz.spawnWeight, 1, 20, comment);
        comment = "If TRUE, Basalz attacks will inflict Weakness.";
        EntityBasalz.effect = ThermalFoundation.CONFIG.getConfiguration().getBoolean("Effect", category, EntityBasalz.effect, comment);
    }
    
    public EntityBasalz(final World world) {
        super(world);
        this.ambientParticle = EnumParticleTypes.TOWN_AURA;
        this.ambientSound = TFSounds.basalzAmbient;
    }
    
    @Nullable
    protected ResourceLocation func_184647_J() {
        return EntityBasalz.lootTable;
    }
    
    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new AIBasalzBoltAttack(this));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new EntityAIMoveTowardsRestriction((EntityCreature)this, 1.0));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new EntityAIWander((EntityCreature)this, 1.0));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityPlayer.class, 8.0f));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, true, new Class[0]));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityPlayer.class, true));
    }
    
    @Override
    protected boolean restrictLightLevel() {
        return EntityBasalz.restrictLightLevel;
    }
    
    @Override
    protected int getSpawnLightLevel() {
        return EntityBasalz.spawnLightLevel;
    }
    
    static {
        EntityBasalz.enable = true;
        EntityBasalz.restrictLightLevel = true;
        EntityBasalz.spawnLightLevel = 8;
        EntityBasalz.spawnWeight = 10;
        EntityBasalz.spawnMin = 1;
        EntityBasalz.spawnMax = 4;
        EntityBasalz.effect = true;
    }
    
    static class AIBasalzBoltAttack extends EntityAIBase
    {
        private final EntityBasalz basalz;
        private int attackStep;
        private int attackTime;
        
        public AIBasalzBoltAttack(final EntityBasalz entity) {
            this.basalz = entity;
            this.func_75248_a(3);
        }
        
        public boolean func_75250_a() {
            final EntityLivingBase target = this.basalz.func_70638_az();
            return target != null && target.func_70089_S();
        }
        
        public void func_75249_e() {
            this.attackStep = 0;
        }
        
        public void func_75251_c() {
            this.basalz.setInAttackMode(false);
        }
        
        public void func_75246_d() {
            --this.attackTime;
            final EntityLivingBase target = this.basalz.func_70638_az();
            final double d0 = this.basalz.func_70068_e((Entity)target);
            if (d0 < 4.0) {
                if (this.attackTime <= 0) {
                    this.attackTime = 20;
                    this.basalz.func_70652_k((Entity)target);
                }
                this.basalz.func_70605_aq().func_75642_a(target.field_70165_t, target.field_70163_u, target.field_70161_v, 1.0);
            }
            else if (d0 < this.getFollowDistance() * this.getFollowDistance()) {
                if (this.attackTime <= 0) {
                    ++this.attackStep;
                    if (this.attackStep == 1) {
                        this.attackTime = 60;
                        this.basalz.setInAttackMode(true);
                    }
                    else if (this.attackStep <= 4) {
                        this.attackTime = 6;
                    }
                    else {
                        this.attackTime = 100;
                        this.attackStep = 0;
                        this.basalz.setInAttackMode(false);
                    }
                    if (this.attackStep > 1) {
                        this.basalz.field_70170_p.func_180498_a((EntityPlayer)null, 1009, new BlockPos((int)this.basalz.field_70165_t, (int)this.basalz.field_70163_u, (int)this.basalz.field_70161_v), 0);
                        for (int i = 0; i < 1; ++i) {
                            final EntityBasalzBolt bolt = new EntityBasalzBolt(this.basalz.field_70170_p, (EntityLivingBase)this.basalz);
                            bolt.func_70186_c(target.field_70165_t - this.basalz.field_70165_t, target.field_70163_u - this.basalz.field_70163_u, target.field_70161_v - this.basalz.field_70161_v, 1.5f, 1.0f);
                            bolt.field_70163_u = this.basalz.field_70163_u + this.basalz.field_70131_O / 2.0f + 0.5;
                            this.basalz.func_184185_a(TFSounds.basalzAttack, 2.0f, (this.basalz.field_70146_Z.nextFloat() - this.basalz.field_70146_Z.nextFloat()) * 0.2f + 1.0f);
                            this.basalz.field_70170_p.func_72838_d((Entity)bolt);
                        }
                    }
                }
                this.basalz.func_70671_ap().func_75651_a((Entity)target, 10.0f, 10.0f);
            }
            else {
                this.basalz.func_70661_as().func_75499_g();
                this.basalz.func_70605_aq().func_75642_a(target.field_70165_t, target.field_70163_u, target.field_70161_v, 1.0);
            }
            super.func_75246_d();
        }
        
        private double getFollowDistance() {
            final IAttributeInstance attribute = this.basalz.func_110148_a(SharedMonsterAttributes.field_111265_b);
            return (attribute == null) ? 16.0 : attribute.func_111126_e();
        }
    }
}
