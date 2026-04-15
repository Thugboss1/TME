// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.entity.monster;

import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.SharedMonsterAttributes;
import cofh.thermalfoundation.entity.projectile.EntityBlizzBolt;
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

public class EntityBlizz extends EntityElemental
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
        EntityBlizz.lootTable = LootTableList.func_186375_a(new ResourceLocation("thermalfoundation", "entities/blizz"));
        EntityRegistry.registerModEntity(new ResourceLocation("thermalfoundation:blizz"), (Class)EntityBlizz.class, "thermalfoundation.blizz", id, (Object)ThermalFoundation.instance, 64, 1, true, 14744575, 7071487);
        if (!EntityBlizz.enable) {
            return;
        }
        final Set<Biome> validBiomes = new HashSet<Biome>();
        validBiomes.addAll(BiomeDictionary.getBiomes(BiomeDictionary.Type.COLD));
        validBiomes.addAll(BiomeDictionary.getBiomes(BiomeDictionary.Type.SNOWY));
        validBiomes.removeAll(BiomeDictionary.getBiomes(BiomeDictionary.Type.NETHER));
        validBiomes.removeAll(BiomeDictionary.getBiomes(BiomeDictionary.Type.END));
        EntityRegistry.addSpawn((Class)EntityBlizz.class, EntityBlizz.spawnWeight, EntityBlizz.spawnMin, EntityBlizz.spawnMax, EnumCreatureType.MONSTER, (Biome[])validBiomes.toArray(new Biome[validBiomes.size()]));
    }
    
    public static void config() {
        final String category = "Mob.Blizz";
        String comment = "If TRUE, Blizzes will spawn naturally.";
        EntityBlizz.enable = ThermalFoundation.CONFIG.getConfiguration().getBoolean("Enable", category, EntityBlizz.enable, comment);
        comment = "If TRUE, Blizzes will only spawn below a specified light level.";
        EntityBlizz.restrictLightLevel = ThermalFoundation.CONFIG.getConfiguration().getBoolean("LightLevelRestriction", category, EntityBlizz.restrictLightLevel, comment);
        comment = "This sets the maximum light level Blizzes can spawn at, if restricted.";
        EntityBlizz.spawnLightLevel = ThermalFoundation.CONFIG.getConfiguration().getInt("LightLevel", category, EntityBlizz.spawnLightLevel, 0, 15, comment);
        comment = "This sets the minimum number of Blizzes that spawn in a group.";
        EntityBlizz.spawnMin = ThermalFoundation.CONFIG.getConfiguration().getInt("MinGroupSize", category, EntityBlizz.spawnMin, 1, 10, comment);
        comment = "This sets the maximum number of Blizzes that spawn in a group.";
        EntityBlizz.spawnMax = ThermalFoundation.CONFIG.getConfiguration().getInt("MaxGroupSize", category, EntityBlizz.spawnMax, EntityBlizz.spawnMin, 24, comment);
        comment = "This sets the relative spawn weight for Blizzes.";
        EntityBlizz.spawnWeight = ThermalFoundation.CONFIG.getConfiguration().getInt("SpawnWeight", category, EntityBlizz.spawnWeight, 1, 20, comment);
        comment = "If TRUE, Blizz attacks will inflict Slowness.";
        EntityBlizz.effect = ThermalFoundation.CONFIG.getConfiguration().getBoolean("Effect", category, EntityBlizz.effect, comment);
    }
    
    public EntityBlizz(final World world) {
        super(world);
        this.ambientParticle = EnumParticleTypes.SNOWBALL;
        this.ambientSound = TFSounds.blizzAmbient;
    }
    
    @Nullable
    protected ResourceLocation func_184647_J() {
        return EntityBlizz.lootTable;
    }
    
    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new AIBlizzballAttack(this));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new EntityAIMoveTowardsRestriction((EntityCreature)this, 1.0));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new EntityAIWander((EntityCreature)this, 1.0));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityPlayer.class, 8.0f));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, true, new Class[0]));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityPlayer.class, true));
    }
    
    @Override
    protected boolean restrictLightLevel() {
        return EntityBlizz.restrictLightLevel;
    }
    
    @Override
    protected int getSpawnLightLevel() {
        return EntityBlizz.spawnLightLevel;
    }
    
    static {
        EntityBlizz.enable = true;
        EntityBlizz.restrictLightLevel = true;
        EntityBlizz.spawnLightLevel = 8;
        EntityBlizz.spawnWeight = 10;
        EntityBlizz.spawnMin = 1;
        EntityBlizz.spawnMax = 4;
        EntityBlizz.effect = true;
    }
    
    static class AIBlizzballAttack extends EntityAIBase
    {
        private final EntityBlizz blizz;
        private int attackStep;
        private int attackTime;
        
        public AIBlizzballAttack(final EntityBlizz entity) {
            this.blizz = entity;
            this.func_75248_a(3);
        }
        
        public boolean func_75250_a() {
            final EntityLivingBase target = this.blizz.func_70638_az();
            return target != null && target.func_70089_S();
        }
        
        public void func_75249_e() {
            this.attackStep = 0;
        }
        
        public void func_75251_c() {
            this.blizz.setInAttackMode(false);
        }
        
        public void func_75246_d() {
            --this.attackTime;
            final EntityLivingBase target = this.blizz.func_70638_az();
            final double d0 = this.blizz.func_70068_e((Entity)target);
            if (d0 < 4.0) {
                if (this.attackTime <= 0) {
                    this.attackTime = 20;
                    this.blizz.func_70652_k((Entity)target);
                }
                this.blizz.func_70605_aq().func_75642_a(target.field_70165_t, target.field_70163_u, target.field_70161_v, 1.0);
            }
            else if (d0 < this.getFollowDistance() * this.getFollowDistance()) {
                if (this.attackTime <= 0) {
                    ++this.attackStep;
                    if (this.attackStep == 1) {
                        this.attackTime = 60;
                        this.blizz.setInAttackMode(true);
                    }
                    else if (this.attackStep <= 4) {
                        this.attackTime = 6;
                    }
                    else {
                        this.attackTime = 100;
                        this.attackStep = 0;
                        this.blizz.setInAttackMode(false);
                    }
                    if (this.attackStep > 1) {
                        this.blizz.field_70170_p.func_180498_a((EntityPlayer)null, 1009, new BlockPos((int)this.blizz.field_70165_t, (int)this.blizz.field_70163_u, (int)this.blizz.field_70161_v), 0);
                        for (int i = 0; i < 1; ++i) {
                            final EntityBlizzBolt bolt = new EntityBlizzBolt(this.blizz.field_70170_p, (EntityLivingBase)this.blizz);
                            bolt.field_70163_u = this.blizz.field_70163_u + this.blizz.field_70131_O / 2.0f + 0.5;
                            bolt.func_70186_c(target.field_70165_t - this.blizz.field_70165_t, target.field_70163_u - this.blizz.field_70163_u, target.field_70161_v - this.blizz.field_70161_v, 1.5f, 1.0f);
                            this.blizz.func_184185_a(TFSounds.blizzAttack, 2.0f, (this.blizz.field_70146_Z.nextFloat() - this.blizz.field_70146_Z.nextFloat()) * 0.2f + 1.0f);
                            this.blizz.field_70170_p.func_72838_d((Entity)bolt);
                        }
                    }
                }
                this.blizz.func_70671_ap().func_75651_a((Entity)target, 10.0f, 10.0f);
            }
            else {
                this.blizz.func_70661_as().func_75499_g();
                this.blizz.func_70605_aq().func_75642_a(target.field_70165_t, target.field_70163_u, target.field_70161_v, 1.0);
            }
            super.func_75246_d();
        }
        
        private double getFollowDistance() {
            final IAttributeInstance attribute = this.blizz.func_110148_a(SharedMonsterAttributes.field_111265_b);
            return (attribute == null) ? 16.0 : attribute.func_111126_e();
        }
    }
}
