// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import thaumcraft.common.entities.EntitySpecialItem;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.api.TALootTables;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.DamageSource;
import thaumcraft.api.entities.IEldritchMob;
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
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import java.util.UUID;
import net.minecraft.world.gen.structure.StructureStart;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.WorldServer;
import thecodex6824.thaumicaugmentation.api.ward.WardSyncManager;
import net.minecraft.util.math.BlockPos;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorageServer;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.ward.storage.CapabilityWardStorage;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorage;
import thecodex6824.thaumicaugmentation.common.world.structure.MapGenEldritchSpire;
import net.minecraft.world.gen.structure.MapGenStructureIO;
import net.minecraft.world.gen.structure.MapGenStructureData;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.util.text.TextComponentTranslation;
import thaumcraft.common.entities.monster.mods.ChampionModifier;
import thaumcraft.api.ThaumcraftApiHelper;
import thecodex6824.thaumicaugmentation.api.world.TADimensions;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.api.event.EntityInOuterLandsEvent;
import net.minecraft.entity.monster.EntityMob;
import thaumcraft.common.lib.utils.EntityUtils;
import javax.annotation.Nullable;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.entity.SharedMonsterAttributes;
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
import java.util.Random;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import java.lang.reflect.Field;
import net.minecraft.network.datasync.DataParameter;
import thaumcraft.common.entities.monster.boss.EntityEldritchWarden;

public class EntityTAEldritchWarden extends EntityEldritchWarden implements IEldritchSpireWardHolder
{
    protected static final DataParameter<Boolean> TRANSPARENT;
    protected static final Field LAST_BLAST;
    protected static final Field FRENZY_COUNTER;
    protected static final String[] NAMES;
    protected DimensionalBlockPos structurePos;
    
    protected static String generateName(final Random rng) {
        return EntityTAEldritchWarden.NAMES[rng.nextInt(EntityTAEldritchWarden.NAMES.length)];
    }
    
    public EntityTAEldritchWarden(final World world) {
        super(world);
        this.func_70105_a(0.8f, 2.25f);
        this.structurePos = DimensionalBlockPos.INVALID;
    }
    
    public void setStructurePos(final DimensionalBlockPos pos) {
        this.structurePos = pos;
    }
    
    public float func_70047_e() {
        return 2.1f;
    }
    
    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new AILongRangeAttack((IRangedAttackMob)this, 2.5, 1.0, 20, 40, 24.0f));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAIAttackMelee((EntityCreature)this, 1.1, false));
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
    
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(12.0);
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityTAEldritchWarden.TRANSPARENT, (Object)true);
    }
    
    public boolean isTransparent() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityTAEldritchWarden.TRANSPARENT);
    }
    
    public IEntityLivingData func_180482_a(final DifficultyInstance diff, @Nullable final IEntityLivingData data) {
        EntityUtils.makeChampion((EntityMob)this, true);
        final IEntityLivingData d = super.func_180482_a(diff, data);
        this.bossInfo.func_186739_a(this.func_145748_c_());
        final EntityInOuterLandsEvent event = new EntityInOuterLandsEvent((Entity)this);
        MinecraftForge.EVENT_BUS.post((Event)event);
        if (event.getResult() == Event.Result.ALLOW || (event.getResult() == Event.Result.DEFAULT && this.field_70170_p.field_73011_w.getDimension() == TADimensions.EMPTINESS.func_186068_a())) {
            this.field_70180_af.func_187227_b((DataParameter)EntityTAEldritchWarden.TRANSPARENT, (Object)false);
        }
        else {
            this.field_70180_af.func_187227_b((DataParameter)EntityTAEldritchWarden.TRANSPARENT, (Object)true);
        }
        return d;
    }
    
    public void func_96094_a(final String name) {
        super.func_96094_a(name);
        this.bossInfo.func_186739_a(this.func_145748_c_());
    }
    
    public void generateName() {
        final int cIndex = (int)this.func_110148_a(ThaumcraftApiHelper.CHAMPION_MOD).func_111126_e();
        this.func_96094_a(new TextComponentTranslation("thaumicaugmentation.text.entity.eldritch_warden", new Object[] { generateName(this.field_70146_Z), ChampionModifier.mods[cIndex].getModNameLocalized() }).func_150254_d());
    }
    
    protected void handleStructureWard() {
        if (!this.field_70170_p.field_72995_K && !this.structurePos.isInvalid()) {
            final WorldServer structureDim = DimensionManager.getWorld(this.structurePos.getDimension());
            if (structureDim != null) {
                final MapGenStructureData data = (MapGenStructureData)structureDim.getPerWorldStorage().func_75742_a((Class)MapGenStructureData.class, "EldritchSpire");
                if (data != null) {
                    final NBTTagCompound nbt = data.func_143041_a();
                    for (final String s : nbt.func_150296_c()) {
                        final NBTTagCompound tag = nbt.func_74775_l(s);
                        if (tag.func_150297_b("ChunkX", 3) && tag.func_150297_b("ChunkZ", 3)) {
                            final int testX = tag.func_74762_e("ChunkX");
                            final int testZ = tag.func_74762_e("ChunkZ");
                            if (testX != this.structurePos.getPos().func_177958_n() >> 4 || testZ != this.structurePos.getPos().func_177952_p() >> 4) {
                                continue;
                            }
                            final StructureStart start = MapGenStructureIO.func_143035_a(tag, (World)structureDim);
                            if (!(start instanceof MapGenEldritchSpire.Start)) {
                                continue;
                            }
                            final UUID ward = ((MapGenEldritchSpire.Start)start).getWard();
                            final StructureBoundingBox bb = start.func_75071_a();
                            for (int z = bb.field_78896_c >> 4; z <= bb.field_78892_f >> 4; ++z) {
                                for (int x = bb.field_78897_a >> 4; x <= bb.field_78893_d >> 4; ++x) {
                                    final IWardStorage storage = (IWardStorage)this.field_70170_p.func_72964_e(x, z).getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
                                    if (storage instanceof IWardStorageServer) {
                                        ((IWardStorageServer)storage).removeOwner(ward);
                                        WardSyncManager.markChunkForFullSync(this.field_70170_p, new BlockPos(x << 4, 0, z << 4));
                                    }
                                }
                            }
                        }
                    }
                }
                this.structurePos = DimensionalBlockPos.INVALID;
            }
        }
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.field_70729_aU) {
            this.handleStructureWard();
        }
        if (!this.field_70170_p.field_72995_K && this.getSpawnTimer() == 1) {
            if (this.field_70170_p.func_175659_aa() == EnumDifficulty.HARD) {
                for (int i = 0; i < 3; ++i) {
                    final EntityFocusShield shield = new EntityFocusShield(this.field_70170_p);
                    shield.setOwner((Entity)this);
                    shield.setCasterID(this.getPersistentID());
                    shield.setColor(6316128);
                    shield.setMaxHealth(150.0f, false);
                    shield.setInfiniteLifespan();
                    shield.setReflect(true);
                    shield.setYawOffset(i * 120.0f);
                    shield.setRotate(true);
                    shield.func_70606_j(shield.func_110138_aP());
                    this.field_70170_p.func_72838_d((Entity)shield);
                    this.field_70170_p.func_184133_a((EntityPlayer)null, shield.func_180425_c(), SoundEvents.field_191244_bn, SoundCategory.HOSTILE, 0.75f, 1.2f);
                }
            }
            else if (this.field_70170_p.func_175659_aa() == EnumDifficulty.NORMAL) {
                final EntityFocusShield shield2 = new EntityFocusShield(this.field_70170_p);
                shield2.setOwner((Entity)this);
                shield2.setCasterID(this.getPersistentID());
                shield2.setColor(6316128);
                shield2.setMaxHealth(100.0f, false);
                shield2.setInfiniteLifespan();
                shield2.setReflect(true);
                shield2.func_70606_j(shield2.func_110138_aP());
                this.field_70170_p.func_72838_d((Entity)shield2);
                this.field_70170_p.func_184133_a((EntityPlayer)null, shield2.func_180425_c(), SoundEvents.field_191244_bn, SoundCategory.HOSTILE, 1.0f, 1.2f);
            }
            else {
                final EntityFocusShield shield2 = new EntityFocusShield(this.field_70170_p);
                shield2.setOwner((Entity)this);
                shield2.setCasterID(this.getPersistentID());
                shield2.setColor(6316128);
                shield2.setMaxHealth(50.0f, false);
                shield2.setInfiniteLifespan();
                shield2.func_70606_j(shield2.func_110138_aP());
                this.field_70170_p.func_72838_d((Entity)shield2);
                this.field_70170_p.func_184133_a((EntityPlayer)null, shield2.func_180425_c(), SoundEvents.field_191244_bn, SoundCategory.HOSTILE, 1.0f, 1.2f);
            }
        }
    }
    
    protected int getFieldFrenzyCounter() {
        try {
            return EntityTAEldritchWarden.FRENZY_COUNTER.getInt(this);
        }
        catch (final Exception ex) {
            throw new RuntimeException(ex);
        }
    }
    
    protected void func_70626_be() {
        if (this.getSpawnTimer() == 0 && this.getFieldFrenzyCounter() == 0) {
            super.func_70626_be();
        }
    }
    
    protected void func_70619_bc() {
        super.func_70619_bc();
        this.bossInfo2.func_186735_a(Math.min(this.bossInfo2.func_186738_f(), 1.0f));
    }
    
    protected void setLastBlast(final boolean newValue) {
        try {
            EntityTAEldritchWarden.LAST_BLAST.setBoolean(this, newValue);
        }
        catch (final Exception ex) {
            throw new RuntimeException(ex);
        }
    }
    
    protected boolean getLastBlast() {
        try {
            return EntityTAEldritchWarden.LAST_BLAST.getBoolean(this);
        }
        catch (final Exception ex) {
            throw new RuntimeException(ex);
        }
    }
    
    public void func_82196_d(final EntityLivingBase target, final float distanceFactor) {
        if (this.field_70146_Z.nextFloat() > 0.2f) {
            final EntityEldritchOrb blast = new EntityEldritchOrb(this.field_70170_p, (EntityLivingBase)this);
            blast.field_184539_c = (Entity)this;
            final boolean newBlast = !this.getLastBlast();
            this.setLastBlast(newBlast);
            this.field_70170_p.func_72960_a((Entity)this, (byte)(newBlast ? 16 : 15));
            final int rr = newBlast ? 90 : 180;
            final double xx = Math.cos((this.field_70177_z + rr) % 360.0 / 180.0 * 3.141592653589793) * 0.5;
            final double zz = Math.sin((this.field_70177_z + rr) % 360.0 / 180.0 * 3.141592653589793) * 0.5;
            blast.func_70107_b(blast.field_70165_t - xx, blast.field_70163_u, blast.field_70161_v - zz);
            final double x = target.field_70165_t + target.field_70159_w - this.field_70165_t;
            final double y = target.field_70163_u + target.field_70181_x - this.field_70163_u - target.field_70131_O / 2.0f;
            final double z = target.field_70161_v + target.field_70179_y - this.field_70161_v;
            blast.func_70186_c(x, y, z, 2.0f, 0.25f);
            this.func_184185_a(SoundsTC.egattack, 2.0f, 1.0f + this.field_70146_Z.nextFloat() * 0.1f);
            this.field_70170_p.func_72838_d((Entity)blast);
        }
        else if (this.func_70685_l((Entity)target)) {
            target.func_70024_g(-Math.sin(this.field_70177_z * 3.141592653589793 / 180.0) * 1.5, 0.1, Math.cos(this.field_70177_z * 3.141592653589793 / 180.0) * 1.5);
            target.func_70690_d(new PotionEffect(MobEffects.field_82731_v, 400, 0));
            target.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 400, 0));
            if (target instanceof EntityPlayer) {
                ThaumcraftApi.internalMethods.addWarpToPlayer((EntityPlayer)target, 3 + this.field_70146_Z.nextInt(3), IPlayerWarp.EnumWarpType.TEMPORARY);
            }
            this.func_184185_a(SoundsTC.egscreech, 4.0f, 1.0f + this.field_70146_Z.nextFloat() * 0.1f);
            PacketHandler.INSTANCE.sendToAllTracking((IMessage)new PacketFXSonic(this.func_145782_y()), (Entity)this);
        }
    }
    
    public boolean func_184191_r(final Entity entity) {
        if (this.func_96124_cp() != null) {
            return this.func_184194_a(entity.func_96124_cp());
        }
        return entity instanceof IEldritchMob;
    }
    
    public void func_70645_a(final DamageSource cause) {
        super.func_70645_a(cause);
        this.handleStructureWard();
    }
    
    public void func_70014_b(final NBTTagCompound nbt) {
        super.func_70014_b(nbt);
        nbt.func_74757_a("transparent", (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityTAEldritchWarden.TRANSPARENT));
        if (!this.structurePos.isInvalid()) {
            nbt.func_74783_a("structure", this.structurePos.toArray());
        }
    }
    
    public void func_70037_a(final NBTTagCompound nbt) {
        super.func_70037_a(nbt);
        this.field_70180_af.func_187227_b((DataParameter)EntityTAEldritchWarden.TRANSPARENT, (Object)nbt.func_74767_n("transparent"));
        if (nbt.func_150297_b("structure", 11)) {
            this.structurePos = new DimensionalBlockPos(nbt.func_74759_k("structure"));
        }
        this.bossInfo.func_186739_a(this.func_145748_c_());
    }
    
    @Nullable
    protected ResourceLocation func_184647_J() {
        return TALootTables.ELDRITCH_WARDEN;
    }
    
    @Nullable
    public EntityItem func_70099_a(final ItemStack stack, final float offsetY) {
        if (stack.func_190926_b()) {
            return null;
        }
        EntityItem entity = null;
        if (stack.func_77973_b() == ItemsTC.primordialPearl) {
            entity = (EntityItem)new EntitySpecialItem(this.field_70170_p, this.field_70165_t, this.field_70163_u + offsetY, this.field_70161_v, stack);
            entity.field_70159_w = 0.0;
            entity.field_70181_x = 0.1;
            entity.field_70179_y = 0.0;
        }
        else {
            entity = new EntityItem(this.field_70170_p, this.field_70165_t, this.field_70163_u + offsetY, this.field_70161_v, stack);
        }
        entity.func_174869_p();
        if (this.captureDrops) {
            this.capturedDrops.add(entity);
        }
        else {
            this.field_70170_p.func_72838_d((Entity)entity);
        }
        return entity;
    }
    
    static {
        TRANSPARENT = EntityDataManager.func_187226_a((Class)EntityTAEldritchWarden.class, DataSerializers.field_187198_h);
        try {
            (LAST_BLAST = EntityEldritchWarden.class.getDeclaredField("lastBlast")).setAccessible(true);
            (FRENZY_COUNTER = EntityEldritchWarden.class.getDeclaredField("fieldFrenzyCounter")).setAccessible(true);
        }
        catch (final Exception ex) {
            throw new RuntimeException(ex);
        }
        NAMES = new String[] { "Aphoom-Zhah", "Basatan", "Chaugnar Faugn", "Mnomquah", "Nyogtha", "Oorn", "Shaikorth", "Rhan-Tegoth", "Rhogog", "Shudde M'ell", "Vulthoom", "Yag-Kosha", "Yibb-Tstll", "Zathog", "Zushakon" };
    }
}
