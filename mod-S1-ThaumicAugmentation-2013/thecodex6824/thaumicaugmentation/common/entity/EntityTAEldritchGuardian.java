// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import thecodex6824.thaumicaugmentation.api.TALootTables;
import net.minecraft.util.ResourceLocation;
import thaumcraft.api.entities.IEldritchMob;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thaumcraft.common.lib.network.fx.PacketFXSonic;
import thaumcraft.common.lib.network.PacketHandler;
import thaumcraft.api.capabilities.IPlayerWarp;
import thaumcraft.api.ThaumcraftApi;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import thaumcraft.common.lib.SoundsTC;
import thaumcraft.common.entities.projectile.EntityEldritchOrb;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import thecodex6824.thaumicaugmentation.api.world.TADimensions;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.api.event.EntityInOuterLandsEvent;
import javax.annotation.Nullable;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.world.DifficultyInstance;
import thaumcraft.common.entities.monster.cult.EntityCultistPortalLesser;
import thaumcraft.common.entities.monster.boss.EntityCultistPortalGreater;
import thaumcraft.common.entities.monster.cult.EntityCultist;
import thaumcraft.common.entities.monster.boss.EntityCultistLeader;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.IRangedAttackMob;
import thaumcraft.common.entities.ai.combat.AILongRangeAttack;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.world.World;
import java.lang.reflect.Field;
import net.minecraft.network.datasync.DataParameter;
import thaumcraft.common.entities.monster.EntityEldritchGuardian;

public class EntityTAEldritchGuardian extends EntityEldritchGuardian
{
    protected static final DataParameter<Boolean> TRANSPARENT;
    protected static final Field LAST_BLAST;
    
    public EntityTAEldritchGuardian(final World world) {
        super(world);
    }
    
    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new AILongRangeAttack((IRangedAttackMob)this, 3.0, 1.0, 20, 40, 24.0f));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAIAttackMelee((EntityCreature)this, 1.0, false));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new EntityAIMoveTowardsRestriction((EntityCreature)this, 0.8));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new EntityAIWander((EntityCreature)this, 1.0));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityPlayer.class, 8.0f));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, false, new Class[0]));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityPlayer.class, true));
        this.field_70715_bh.func_75776_a(3, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityCultistLeader.class, true));
        this.field_70715_bh.func_75776_a(3, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityCultist.class, true));
        this.field_70715_bh.func_75776_a(4, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityCultistPortalGreater.class, true));
        this.field_70715_bh.func_75776_a(4, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityCultistPortalLesser.class, true));
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityTAEldritchGuardian.TRANSPARENT, (Object)true);
    }
    
    public boolean isTransparent() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityTAEldritchGuardian.TRANSPARENT);
    }
    
    public IEntityLivingData func_180482_a(final DifficultyInstance diff, @Nullable final IEntityLivingData data) {
        final IEntityLivingData d = super.func_180482_a(diff, data);
        final EntityInOuterLandsEvent event = new EntityInOuterLandsEvent((Entity)this);
        MinecraftForge.EVENT_BUS.post((Event)event);
        if (event.getResult() == Event.Result.ALLOW || (event.getResult() == Event.Result.DEFAULT && this.field_70170_p.field_73011_w.getDimension() == TADimensions.EMPTINESS.func_186068_a())) {
            this.field_70180_af.func_187227_b((DataParameter)EntityTAEldritchGuardian.TRANSPARENT, (Object)false);
            final float difficultyMod = this.field_70170_p.func_175659_aa().func_151525_a() / 3.0f;
            if (difficultyMod > 0.0f) {
                final float absorbAmount = (float)this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111125_b() / 2.0f * difficultyMod;
                this.func_110149_m(this.func_110139_bj() + absorbAmount);
            }
        }
        else {
            this.field_70180_af.func_187227_b((DataParameter)EntityTAEldritchGuardian.TRANSPARENT, (Object)true);
        }
        return d;
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (!this.field_70170_p.field_72995_K && this.field_70172_ad <= 0 && this.field_70173_aa % 25 == 0) {
            final EntityInOuterLandsEvent event = new EntityInOuterLandsEvent((Entity)this);
            MinecraftForge.EVENT_BUS.post((Event)event);
            if (event.getResult() == Event.Result.ALLOW || (event.getResult() == Event.Result.DEFAULT && this.field_70170_p.field_73011_w.getDimension() == TADimensions.EMPTINESS.func_186068_a())) {
                final double bh = this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111125_b() / 2.0;
                if (this.func_110139_bj() < bh) {
                    this.func_110149_m(this.func_110139_bj() + 1.0f);
                }
            }
        }
    }
    
    protected void setLastBlast(final boolean newValue) {
        try {
            EntityTAEldritchGuardian.LAST_BLAST.setBoolean(this, newValue);
        }
        catch (final Exception ex) {
            throw new RuntimeException(ex);
        }
    }
    
    protected boolean getLastBlast() {
        try {
            return EntityTAEldritchGuardian.LAST_BLAST.getBoolean(this);
        }
        catch (final Exception ex) {
            throw new RuntimeException(ex);
        }
    }
    
    public void func_82196_d(final EntityLivingBase target, final float distanceFactor) {
        if (this.field_70146_Z.nextFloat() > 0.15f) {
            final EntityEldritchOrb blast = new EntityEldritchOrb(this.field_70170_p, (EntityLivingBase)this);
            blast.field_184539_c = (Entity)this;
            final boolean newBlast = !this.getLastBlast();
            this.setLastBlast(newBlast);
            this.field_70170_p.func_72960_a((Entity)this, (byte)(newBlast ? 16 : 15));
            final int rr = newBlast ? 90 : 180;
            final double xx = Math.cos((this.field_70177_z + rr) % 360.0 / 180.0 * 3.141592653589793) * 0.5;
            final double zz = Math.sin((this.field_70177_z + rr) % 360.0 / 180.0 * 3.141592653589793) * 0.5;
            blast.func_70107_b(blast.field_70165_t - xx, blast.field_70163_u, blast.field_70161_v - zz);
            final Vec3d v = target.func_174791_d().func_72441_c(target.field_70159_w * 10.0, target.field_70181_x * 10.0, target.field_70179_y * 10.0).func_178788_d(this.func_174791_d()).func_72432_b();
            blast.func_70186_c(v.field_72450_a, v.field_72448_b, v.field_72449_c, 1.25f, 1.5f);
            this.func_184185_a(SoundsTC.egattack, 2.0f, 1.0f + this.field_70146_Z.nextFloat() * 0.1f);
            this.field_70170_p.func_72838_d((Entity)blast);
        }
        else if (this.func_70685_l((Entity)target)) {
            target.func_70690_d(new PotionEffect(MobEffects.field_82731_v, 400, 0));
            if (target instanceof EntityPlayer) {
                ThaumcraftApi.internalMethods.addWarpToPlayer((EntityPlayer)target, 1 + this.field_70146_Z.nextInt(3), IPlayerWarp.EnumWarpType.TEMPORARY);
            }
            this.func_184185_a(SoundsTC.egscreech, 3.0f, 1.0f + this.field_70146_Z.nextFloat() * 0.1f);
            PacketHandler.INSTANCE.sendToAllTracking((IMessage)new PacketFXSonic(this.func_145782_y()), (Entity)this);
        }
    }
    
    public boolean func_70601_bi() {
        return this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL && this.func_180484_a(new BlockPos(this.field_70165_t, this.func_174813_aQ().field_72338_b, this.field_70161_v)) >= 0.0f && this.field_70170_p.func_180495_p(this.func_180425_c().func_177977_b()).func_189884_a((Entity)this);
    }
    
    public boolean func_184191_r(final Entity entity) {
        if (this.func_96124_cp() != null) {
            return this.func_184194_a(entity.func_96124_cp());
        }
        return entity instanceof IEldritchMob;
    }
    
    @Nullable
    protected ResourceLocation func_184647_J() {
        return TALootTables.ELDRITCH_GUARDIAN;
    }
    
    public void func_70014_b(final NBTTagCompound nbt) {
        super.func_70014_b(nbt);
        nbt.func_74757_a("transparent", (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityTAEldritchGuardian.TRANSPARENT));
    }
    
    public void func_70037_a(final NBTTagCompound nbt) {
        super.func_70037_a(nbt);
        this.field_70180_af.func_187227_b((DataParameter)EntityTAEldritchGuardian.TRANSPARENT, (Object)nbt.func_74767_n("transparent"));
    }
    
    protected Item func_146068_u() {
        return null;
    }
    
    public EnumCreatureAttribute func_70668_bt() {
        return EnumCreatureAttribute.UNDEFINED;
    }
    
    static {
        TRANSPARENT = EntityDataManager.func_187226_a((Class)EntityTAEldritchGuardian.class, DataSerializers.field_187198_h);
        try {
            (LAST_BLAST = EntityEldritchGuardian.class.getDeclaredField("lastBlast")).setAccessible(true);
        }
        catch (final Exception ex) {
            throw new RuntimeException(ex);
        }
    }
}
