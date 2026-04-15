// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.util.EnumHandSide;
import javax.annotation.Nullable;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.item.Item;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.world.gen.feature.WorldGenSpikes;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import codechicken.lib.packet.PacketCustom;
import net.minecraft.network.play.server.SPacketExplosion;
import net.minecraft.util.math.Vec3d;
import java.util.Collections;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.EntityAreaEffectCloud;
import net.minecraft.init.Items;
import net.minecraft.entity.item.EntityItem;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.DEParticles;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.world.biome.BiomeEndDecorator;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.entity.Entity;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.boss.dragon.phase.IPhase;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.boss.dragon.phase.PhaseHover;
import net.minecraft.entity.boss.dragon.phase.PhaseTakeoff;
import net.minecraft.entity.boss.dragon.phase.PhaseList;
import net.minecraft.entity.boss.dragon.phase.PhaseSittingBase;
import net.minecraft.entity.boss.dragon.phase.PhaseLanding;
import net.minecraft.entity.boss.dragon.phase.PhaseLandingApproach;
import net.minecraft.util.EntitySelectors;
import net.minecraft.entity.MoverType;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.util.math.BlockPos;
import java.util.LinkedList;
import net.minecraft.world.end.DragonFightManager;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.EntityLivingBase;

public class EntityEnderEnergyManipulator extends EntityLivingBase
{
    private int soulsCollected;
    private int stageTime;
    public EntityDragon dragon;
    private DragonFightManager fightManager;
    private LinkedList<BlockPos> deadCrystals;
    public static final DataParameter<Integer> STAGE;
    private BlockPos exitPortalLocation;
    
    public EntityEnderEnergyManipulator(final World worldIn) {
        super(worldIn);
        this.soulsCollected = 0;
        this.stageTime = 0;
        this.dragon = null;
        this.fightManager = null;
        this.deadCrystals = new LinkedList<BlockPos>();
        this.exitPortalLocation = null;
        this.func_184224_h(true);
        this.field_70145_X = true;
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityEnderEnergyManipulator.STAGE, (Object)0);
    }
    
    public Stage getStage() {
        return Stage.getStageByID((int)this.field_70180_af.func_187225_a((DataParameter)EntityEnderEnergyManipulator.STAGE));
    }
    
    public void setStage(final Stage stage) {
        this.field_70180_af.func_187227_b((DataParameter)EntityEnderEnergyManipulator.STAGE, (Object)stage.getStageID());
    }
    
    public void func_70071_h_() {
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        if (this.exitPortalLocation == null) {
            this.exitPortalLocation = new BlockPos(0, 100, 0);
            while (this.field_70170_p.func_180495_p(this.exitPortalLocation).func_177230_c() != Blocks.field_150357_h && this.exitPortalLocation.func_177956_o() > 30) {
                this.exitPortalLocation = this.exitPortalLocation.func_177977_b();
            }
            if (this.exitPortalLocation.func_177956_o() <= 30) {
                this.cancel();
                return;
            }
            LogHelper.dev(this.exitPortalLocation);
            this.exitPortalLocation = this.exitPortalLocation.func_177981_b(1);
        }
        if (!this.field_70170_p.field_72995_K) {
            this.updateStage();
        }
        if (this.getStage() == Stage.POSITION) {
            this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
        }
        else {
            this.func_70107_b(0.5, this.exitPortalLocation.func_177956_o() + 0.5, 0.5);
            final double field_70159_w = 0.0;
            this.field_70179_y = field_70159_w;
            this.field_70181_x = field_70159_w;
            this.field_70159_w = field_70159_w;
        }
        if (!this.field_70170_p.field_72995_K && this.dragon != null) {
            this.dragon.func_70624_b((EntityLivingBase)null);
            if (!this.dragon.func_70089_S()) {
                this.dragon = null;
                LogHelper.dev((Object)"Re-Acquire Dragon");
                final List<EntityDragon> list = this.field_70170_p.func_175644_a((Class)EntityDragon.class, EntitySelectors.field_94557_a);
                for (final EntityDragon listItem : list) {
                    if (this.dragon == null || listItem.func_70011_f(0.0, this.exitPortalLocation.func_177956_o() + 0.5, 0.0) < this.dragon.func_70011_f(0.0, this.exitPortalLocation.func_177956_o() + 0.5, 0.0)) {
                        this.dragon = listItem;
                    }
                }
                if (this.dragon == null) {
                    this.cancel();
                    return;
                }
            }
            if (this.getStage() != Stage.EXTRACT) {
                final IPhase phase = this.dragon.func_184670_cT().func_188756_a();
                if (phase instanceof PhaseLandingApproach || phase instanceof PhaseLanding || phase instanceof PhaseSittingBase) {
                    this.dragon.func_184670_cT().func_188758_a(PhaseList.field_188741_a);
                }
            }
            else if (this.stageTime < 300) {
                final IPhase phase = this.dragon.func_184670_cT().func_188756_a();
                if (phase instanceof PhaseTakeoff) {
                    this.dragon.func_184670_cT().func_188758_a(PhaseList.field_188747_g);
                }
                else if (!(phase instanceof PhaseLandingApproach) && !(phase instanceof PhaseLanding) && !(phase instanceof PhaseSittingBase) && !(phase instanceof PhaseHover)) {
                    this.dragon.func_184670_cT().func_188758_a(PhaseList.field_188744_d);
                }
            }
        }
    }
    
    public void func_70030_z() {
    }
    
    private void updateStage() {
        switch (this.getStage()) {
            case POSITION: {
                if (this.func_70011_f(0.5, this.exitPortalLocation.func_177956_o() + 0.5, 0.5) > 0.1) {
                    ((WorldServer)this.field_70170_p).func_180505_a(EnumParticleTypes.END_ROD, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, 1, 0.0, 0.0, 0.0, 0.01, new int[] { 0 });
                    final double speed = 0.1;
                    final Vec3D dirVec = Vec3D.getDirectionVec(new Vec3D((Entity)this), new Vec3D(0.5, this.exitPortalLocation.func_177956_o() + 0.5, 0.5));
                    this.field_70159_w = dirVec.x * speed;
                    this.field_70181_x = dirVec.y * speed;
                    this.field_70179_y = dirVec.z * speed;
                    ++this.stageTime;
                    break;
                }
                final double field_70159_w = 0.0;
                this.field_70179_y = field_70159_w;
                this.field_70181_x = field_70159_w;
                this.field_70159_w = field_70159_w;
                this.func_70107_b(0.5, this.exitPortalLocation.func_177956_o() + 0.5, 0.5);
                this.setStage(Stage.ACQUIRE_DRAGON);
                this.stageTime = 0;
                break;
            }
            case ACQUIRE_DRAGON: {
                if (this.stageTime == 0) {
                    if (!(this.field_70170_p.field_73011_w instanceof WorldProviderEnd)) {
                        this.cancel();
                        return;
                    }
                    this.fightManager = ((WorldProviderEnd)this.field_70170_p.field_73011_w).func_186063_s();
                    final List<EntityDragon> list = this.field_70170_p.func_175644_a((Class)EntityDragon.class, EntitySelectors.field_94557_a);
                    if (this.fightManager.field_186117_k || list.isEmpty()) {
                        this.cancel();
                        return;
                    }
                    for (final EntityDragon listItem : list) {
                        if (this.dragon == null || listItem.func_70011_f(0.0, this.exitPortalLocation.func_177956_o() + 0.5, 0.0) < this.dragon.func_70011_f(0.0, this.exitPortalLocation.func_177956_o() + 0.5, 0.0)) {
                            this.dragon = listItem;
                        }
                    }
                    for (final WorldGenSpikes.EndSpike genSpike : BiomeEndDecorator.func_185426_a(this.field_70170_p)) {
                        boolean crystalFound = false;
                        for (final EntityEnderCrystal entityendercrystal : this.field_70170_p.func_72872_a((Class)EntityEnderCrystal.class, genSpike.func_186153_f())) {
                            entityendercrystal.func_184516_a(this.exitPortalLocation.func_177979_c(2));
                            entityendercrystal.func_184224_h(true);
                            crystalFound = true;
                        }
                        if (!crystalFound) {
                            this.deadCrystals.add(new BlockPos(genSpike.func_186151_a() + 0.5, (double)(genSpike.func_186149_d() + 1), genSpike.func_186152_b() + 0.5));
                        }
                    }
                }
                else if (this.deadCrystals.size() > 0 && this.stageTime > 50) {
                    final BlockPos pos = this.deadCrystals.remove(this.field_70146_Z.nextInt(this.deadCrystals.size()));
                    this.field_70170_p.func_72876_a((Entity)null, pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), pos.func_177952_p() + 0.5, 5.0f, true);
                    final EntityEnderCrystal crystal = new EntityEnderCrystal(this.field_70170_p);
                    crystal.func_70012_b(pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), pos.func_177952_p() + 0.5, this.field_70146_Z.nextFloat() * 360.0f, 0.0f);
                    this.field_70170_p.func_72838_d((Entity)crystal);
                    crystal.func_184224_h(true);
                    crystal.func_184516_a(this.exitPortalLocation.func_177979_c(2));
                    this.stageTime = 0;
                }
                if (this.stageTime > 50) {
                    this.setStage(Stage.COLLECT_SOULS);
                    this.stageTime = 0;
                    return;
                }
                ++this.stageTime;
                break;
            }
            case COLLECT_SOULS: {
                if (this.stageTime % 20 == 0) {
                    final List<EntityEnderman> list2 = this.field_70170_p.func_175647_a((Class)EntityEnderman.class, this.func_174813_aQ().func_72314_b(300.0, 300.0, 300.0), EntitySelectors.field_94557_a);
                    if (list2.size() < 20) {
                        this.spawnNewEnderman();
                    }
                    int targeting = 0;
                    for (final EntityEnderman enderman : list2) {
                        if (enderman.func_70011_f(0.0, 64.0, 0.0) > 60.0) {
                            enderman.func_70106_y();
                        }
                        else if (++targeting > 5 && enderman.func_70638_az() == this && this.field_70146_Z.nextInt(20) == 0) {
                            final EntityPlayer player = Utils.getClosestPlayer(this.field_70170_p, enderman.field_70165_t, enderman.field_70163_u, enderman.field_70161_v, 50.0, false);
                            if (player != null) {
                                enderman.func_70624_b((EntityLivingBase)player);
                            }
                            else {
                                enderman.func_70624_b((EntityLivingBase)this);
                            }
                        }
                        else {
                            if (targeting > 5 && enderman.func_70638_az() instanceof EntityPlayer) {
                                continue;
                            }
                            enderman.func_70624_b((EntityLivingBase)this);
                        }
                    }
                    for (int i = this.field_70146_Z.nextInt(4); i >= 0; --i) {
                        this.killnextEnderman();
                    }
                }
                if (this.soulsCollected > 100) {
                    this.stageTime = 0;
                    this.setStage(Stage.EXTRACT);
                }
                ++this.stageTime;
                break;
            }
            case EXTRACT: {
                if (this.stageTime % 20 == 0) {
                    final List<EntityEnderman> list2 = this.field_70170_p.func_175647_a((Class)EntityEnderman.class, this.func_174813_aQ().func_72314_b(300.0, 300.0, 300.0), EntitySelectors.field_94557_a);
                    for (final EntityEnderman enderman2 : list2) {
                        enderman2.func_70624_b((EntityLivingBase)this);
                    }
                }
                final double dragonDist = (this.dragon == null) ? 100.0 : this.dragon.func_70011_f(this.field_70165_t, this.field_70163_u, this.field_70161_v);
                if (this.dragon != null && dragonDist < 10.0) {
                    BCEffectHandler.spawnFX(DEParticles.SOUL_EXTRACTION, this.field_70170_p, new Vec3D((Entity)this.dragon).add(0.0, 2.0, 0.0), new Vec3D((Entity)this), 512.0, new int[] { 3 });
                }
                if (this.stageTime == 300) {
                    final List<Entity> list3 = this.field_70170_p.func_175647_a((Class)Entity.class, this.func_174813_aQ().func_72314_b(300.0, 300.0, 300.0), EntitySelectors.field_94557_a);
                    for (final Entity entity : list3) {
                        if (entity instanceof EntityEnderman || (entity instanceof EntityItem && ((EntityItem)entity).func_92059_d().func_77973_b() == Items.field_151079_bi) || entity instanceof EntityAreaEffectCloud) {
                            entity.func_70106_y();
                        }
                    }
                    this.field_70170_p.func_184148_a((EntityPlayer)null, this.field_70165_t, this.field_70163_u, this.field_70161_v, SoundEvents.field_187539_bB, SoundCategory.BLOCKS, 40.0f, (1.0f + (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) * 0.2f) * 0.7f);
                    PacketCustom.sendToAllAround((Packet)new SPacketExplosion(this.field_70165_t, this.field_70163_u, this.field_70161_v, 505.0f, (List)Collections.emptyList(), new Vec3d(0.0, 0.0, 0.0)), this.field_70165_t, this.field_70163_u, this.field_70161_v, 512.0, 1);
                    final EntityPersistentItem entityItem = new EntityPersistentItem(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, new ItemStack(Blocks.field_150380_bt));
                    this.field_70170_p.func_72838_d((Entity)entityItem);
                    final EntityPersistentItem entityPersistentItem = entityItem;
                    final EntityPersistentItem entityPersistentItem2 = entityItem;
                    final EntityPersistentItem entityPersistentItem3 = entityItem;
                    final double field_70159_w2 = 0.0;
                    entityPersistentItem3.field_70179_y = field_70159_w2;
                    entityPersistentItem2.field_70181_x = field_70159_w2;
                    entityPersistentItem.field_70159_w = field_70159_w2;
                    this.cleanup();
                    if (this.dragon != null) {
                        this.dragon.func_184670_cT().func_188758_a(PhaseList.field_188749_i);
                    }
                }
                if (this.stageTime > 320) {
                    this.field_70170_p.func_184148_a((EntityPlayer)null, this.field_70165_t, this.field_70163_u, this.field_70161_v, SoundEvents.field_187533_aW, SoundCategory.MASTER, 10.0f, 0.7f);
                    this.field_70170_p.func_184148_a((EntityPlayer)null, this.field_70165_t, this.field_70163_u, this.field_70161_v, SoundEvents.field_187533_aW, SoundCategory.MASTER, 10.0f, 1.0f);
                    this.field_70170_p.func_184148_a((EntityPlayer)null, this.field_70165_t, this.field_70163_u, this.field_70161_v, SoundEvents.field_187533_aW, SoundCategory.MASTER, 10.0f, 1.3f);
                    this.func_70106_y();
                }
                if (this.dragon != null && (dragonDist < 10.0 || this.stageTime >= 300)) {
                    ++this.stageTime;
                    break;
                }
                break;
            }
        }
    }
    
    private void cancel() {
        if (!this.field_70170_p.field_72995_K) {
            this.cleanup();
            this.field_70170_p.func_72838_d((Entity)new EntityItem(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, new ItemStack((Item)DEFeatures.enderEnergyManipulator)));
            this.func_70106_y();
        }
    }
    
    private void cleanup() {
        for (final WorldGenSpikes.EndSpike worldgenspikes$endspike : BiomeEndDecorator.func_185426_a(this.field_70170_p)) {
            for (final EntityEnderCrystal entityendercrystal : this.field_70170_p.func_72872_a((Class)EntityEnderCrystal.class, worldgenspikes$endspike.func_186153_f())) {
                entityendercrystal.func_184516_a((BlockPos)null);
                entityendercrystal.func_184224_h(false);
            }
        }
    }
    
    private void spawnNewEnderman() {
        if (this.field_70170_p.field_72995_K) {
            return;
        }
        for (int i = 0; i < 10; ++i) {
            final BlockPos spawnPos = this.field_70170_p.func_175672_r(new BlockPos(this.field_70165_t + this.field_70146_Z.nextInt(50) - 25.0, 255.0, this.field_70161_v + this.field_70146_Z.nextInt(50) - 25.0));
            if (!this.field_70170_p.func_175623_d(spawnPos)) {
                final EntityEnderman enderman = new EntityEnderman(this.field_70170_p);
                enderman.func_70107_b(spawnPos.func_177958_n() + 0.5, (double)(spawnPos.func_177956_o() + 1), spawnPos.func_177952_p() + 0.5);
                this.field_70170_p.func_72838_d((Entity)enderman);
            }
        }
    }
    
    private void killnextEnderman() {
        if (this.field_70170_p.field_72995_K) {
            return;
        }
        final List<EntityEnderman> list = this.field_70170_p.func_175647_a((Class)EntityEnderman.class, this.func_174813_aQ().func_72314_b(8.0, 15.0, 8.0), EntitySelectors.field_94557_a);
        if (!list.isEmpty()) {
            final EntityEnderman enderman = list.get(this.field_70146_Z.nextInt(list.size()));
            enderman.captureDrops = true;
            final Vec3D dirVec = Vec3D.getDirectionVec(new Vec3D((Entity)enderman), new Vec3D(0.5, this.exitPortalLocation.func_177956_o() + 0.5, 0.5));
            enderman.field_70159_w = dirVec.x;
            enderman.field_70181_x = dirVec.y;
            enderman.field_70179_y = dirVec.z;
            enderman.func_70097_a(DamageSource.field_76376_m, 10000.0f);
            ++this.soulsCollected;
            BCEffectHandler.spawnFX(DEParticles.SOUL_EXTRACTION, this.field_70170_p, new Vec3D((Entity)enderman), new Vec3D((Entity)this), new int[] { 100 });
        }
    }
    
    public void func_70037_a(final NBTTagCompound compound) {
        this.soulsCollected = compound.func_74762_e("SoulsCollected");
    }
    
    public void func_70014_b(final NBTTagCompound compound) {
        compound.func_74768_a("SoulsCollected", this.soulsCollected);
    }
    
    public Iterable<ItemStack> func_184193_aE() {
        return (Iterable<ItemStack>)Collections.emptyList();
    }
    
    @Nullable
    public ItemStack func_184582_a(final EntityEquipmentSlot slotIn) {
        return ItemStack.field_190927_a;
    }
    
    public void func_184201_a(final EntityEquipmentSlot slotIn, @Nullable final ItemStack stack) {
    }
    
    public EnumHandSide func_184591_cq() {
        return EnumHandSide.RIGHT;
    }
    
    protected boolean func_70610_aX() {
        return true;
    }
    
    public boolean func_70067_L() {
        return false;
    }
    
    public boolean func_70104_M() {
        return false;
    }
    
    static {
        STAGE = EntityDataManager.func_187226_a((Class)EntityEnderEnergyManipulator.class, DataSerializers.field_187192_b);
    }
    
    private enum Stage
    {
        POSITION(0), 
        ACQUIRE_DRAGON(1), 
        COLLECT_SOULS(2), 
        EXTRACT(3);
        
        public final int stageID;
        
        private Stage(final int stageID) {
            this.stageID = stageID;
        }
        
        public int getStageID() {
            return this.stageID;
        }
        
        public static Stage getStageByID(final int stageID) {
            if (stageID < 0 || stageID >= values().length) {
                return Stage.POSITION;
            }
            return values()[stageID];
        }
    }
}
