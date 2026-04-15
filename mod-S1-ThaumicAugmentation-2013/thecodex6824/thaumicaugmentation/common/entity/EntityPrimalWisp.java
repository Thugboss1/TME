// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.entity;

import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.SoundCategory;
import net.minecraft.block.Block;
import net.minecraft.util.math.AxisAlignedBB;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.nbt.NBTBase;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayerMP;
import thecodex6824.thaumicaugmentation.api.TALootTables;
import net.minecraft.util.ResourceLocation;
import thecodex6824.thaumicaugmentation.api.util.QuadConsumer;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.util.DamageSource;
import thecodex6824.thaumicaugmentation.api.entity.PrimalWispAttackRegistry;
import thecodex6824.thaumicaugmentation.api.util.RaytraceHelper;
import net.minecraft.entity.EntityLivingBase;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import java.util.Map;
import thaumcraft.api.internal.CommonInternals;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.common.network.PacketFollowingOrb;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import net.minecraft.world.EnumDifficulty;
import javax.annotation.Nullable;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import thaumcraft.common.lib.utils.EntityUtils;
import thaumcraft.common.entities.monster.mods.ChampionModifier;
import thecodex6824.thaumicaugmentation.common.entity.ai.EntityAINearestAttackableTargetAnyLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLiving;
import thecodex6824.thaumicaugmentation.common.entity.ai.EntityAIHurtByTargetAnyLiving;
import thecodex6824.thaumicaugmentation.common.entity.ai.EntityAIFlyWander;
import thecodex6824.thaumicaugmentation.common.entity.ai.EntityAIFlyToTarget;
import net.minecraft.entity.ai.EntityAIBase;
import thecodex6824.thaumicaugmentation.common.entity.ai.EntityAIAttackRangedCustomMutex;
import thaumcraft.api.ThaumcraftApiHelper;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.BossInfo;
import net.minecraft.world.World;
import java.util.ArrayList;
import thaumcraft.api.aspects.Aspect;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.world.BossInfoServer;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.EntityFlying;

public class EntityPrimalWisp extends EntityFlying implements IMob, IRangedAttackMob
{
    protected BossInfoServer boss;
    protected Object2IntOpenHashMap<Aspect> aspectTotals;
    protected ArrayList<Aspect> aspectList;
    
    public EntityPrimalWisp(final World world) {
        super(world);
        this.func_70105_a(2.25f, 2.25f);
        this.field_70728_aV = 50;
        this.boss = new BossInfoServer(this.func_145748_c_(), BossInfo.Color.PINK, BossInfo.Overlay.PROGRESS);
        this.aspectTotals = (Object2IntOpenHashMap<Aspect>)new Object2IntOpenHashMap();
        this.aspectList = new ArrayList<Aspect>();
    }
    
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(32.0);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(150.0);
        this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(3.0);
        this.func_110140_aT().func_111150_b(ThaumcraftApiHelper.CHAMPION_MOD).func_111128_a(-2.0);
    }
    
    protected void func_184651_r() {
        super.func_184651_r();
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIAttackRangedCustomMutex<Object>(this, 20, 40, 16.0f, 2));
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAIFlyToTarget(this, 0.1f, false));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new EntityAIFlyWander(this, 0.1f));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTargetAnyLiving((EntityLiving)this, true));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTargetAnyLiving<Object>((EntityLiving)this, EntityPlayer.class, true));
    }
    
    protected void makeChampion() {
        if (this.func_110148_a(ThaumcraftApiHelper.CHAMPION_MOD).func_111126_e() > -2.0) {
            return;
        }
        final int type = this.field_70146_Z.nextInt(ChampionModifier.mods.length);
        final IAttributeInstance mod = this.func_110148_a(ThaumcraftApiHelper.CHAMPION_MOD);
        mod.func_111124_b(ChampionModifier.mods[type].attributeMod);
        mod.func_111121_a(ChampionModifier.mods[type].attributeMod);
        final IAttributeInstance health = this.func_110148_a(SharedMonsterAttributes.field_111267_a);
        health.func_111124_b(EntityUtils.CHAMPION_HEALTH);
        health.func_111121_a(EntityUtils.CHAMPION_HEALTH);
        final IAttributeInstance attackDamage = this.func_110148_a(SharedMonsterAttributes.field_111264_e);
        attackDamage.func_111124_b(EntityUtils.CHAMPION_DAMAGE);
        attackDamage.func_111121_a(EntityUtils.CHAMPION_DAMAGE);
        this.func_70606_j(this.func_110138_aP());
        this.func_96094_a(ChampionModifier.mods[type].getModNameLocalized() + " " + this.func_70005_c_());
        this.func_110163_bv();
        switch (type) {
            case 0: {
                final IAttributeInstance movementSpeed = this.func_110148_a(SharedMonsterAttributes.field_111263_d);
                movementSpeed.func_111124_b(EntityUtils.BOLDBUFF);
                movementSpeed.func_111121_a(EntityUtils.BOLDBUFF);
                break;
            }
            case 3: {
                attackDamage.func_111124_b(EntityUtils.MIGHTYBUFF);
                attackDamage.func_111121_a(EntityUtils.MIGHTYBUFF);
                break;
            }
            case 5: {
                final int warding = (int)(this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111125_b() / 2.0);
                this.func_110149_m(this.func_110139_bj() + warding);
                break;
            }
        }
    }
    
    @Nullable
    public IEntityLivingData func_180482_a(final DifficultyInstance difficulty, @Nullable final IEntityLivingData data) {
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)(1.0f + this.field_70170_p.func_175659_aa().func_151525_a()));
        this.makeChampion();
        final IEntityLivingData d = super.func_180482_a(difficulty, data);
        this.boss.func_186739_a(this.func_145748_c_());
        return d;
    }
    
    public void func_96094_a(final String name) {
        super.func_96094_a(name);
        this.boss.func_186739_a(this.func_145748_c_());
    }
    
    public void func_70636_d() {
        super.func_70636_d();
        if (!this.field_70170_p.field_72995_K) {
            if (this.field_70170_p.func_175659_aa() == EnumDifficulty.PEACEFUL) {
                this.func_70106_y();
            }
            else {
                this.boss.func_186735_a(this.func_110143_aJ() / this.func_110138_aP());
                if (this.field_70173_aa % 20 == 0) {
                    final BlockPos consume = this.func_180425_c().func_177982_a(this.field_70146_Z.nextInt(6) - this.field_70146_Z.nextInt(6), this.field_70146_Z.nextInt(6) - this.field_70146_Z.nextInt(6), this.field_70146_Z.nextInt(6) - this.field_70146_Z.nextInt(6));
                    if (!this.field_70170_p.func_175667_e(consume) || this.field_70170_p.func_175623_d(consume)) {
                        if (this.aspectTotals.addTo((Object)Aspect.AIR, 1) == 0) {
                            this.aspectList.add(Aspect.AIR);
                        }
                        TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketFollowingOrb(consume.func_177958_n() + 0.5, consume.func_177956_o() + 0.5, consume.func_177952_p() + 0.5, Aspect.AIR.getColor(), this.func_145782_y()), (Entity)this);
                    }
                    else {
                        final IBlockState state = this.field_70170_p.func_180495_p(consume);
                        final ItemStack stack = new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state));
                        final AspectList aspects = CommonInternals.objectTags.get(CommonInternals.generateUniqueItemstackId(stack));
                        if (aspects != null && aspects.size() > 0) {
                            float aR = 0.0f;
                            float aG = 0.0f;
                            float aB = 0.0f;
                            for (final Map.Entry<Aspect, Integer> entry : aspects.aspects.entrySet()) {
                                if (this.aspectTotals.addTo((Object)entry.getKey(), Math.min(entry.getValue(), 10)) == 0) {
                                    this.aspectList.add(entry.getKey());
                                }
                                final int color = entry.getKey().getColor();
                                aR = aR * 0.5f + (color >> 16 & 0xFF) / 510.0f;
                                aG = aG * 0.5f + (color >> 8 & 0xFF) / 510.0f;
                                aB = aB * 0.5f + (color & 0xFF) / 510.0f;
                            }
                            final int packed = (int)(aR * 255.0f) << 16 | (int)(aG * 255.0f) << 8 | (int)(aB * 255.0f);
                            TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketFollowingOrb(consume.func_177958_n() + 0.5, consume.func_177956_o() + 0.5, consume.func_177952_p() + 0.5, packed, this.func_145782_y()), (Entity)this);
                        }
                    }
                }
            }
        }
        else if (this.field_70170_p.field_72995_K) {
            if (this.field_70173_aa < 2) {
                ThaumicAugmentation.proxy.getRenderHelper().renderBurst(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, 10.0f, 16777215);
            }
            if (this.field_70146_Z.nextBoolean()) {
                final Aspect selected = Aspect.getPrimalAspects().get(this.field_70146_Z.nextInt(Aspect.getPrimalAspects().size()));
                ThaumicAugmentation.proxy.getRenderHelper().renderWispParticles(this.field_70165_t + (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.7f, this.field_70163_u + (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.7f, this.field_70161_v + (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.7f, 0.0, 0.0, 0.0, selected.getColor(), 0);
            }
        }
    }
    
    public void func_82196_d(final EntityLivingBase target, final float distanceFactor) {
        final double dx = target.field_70165_t - this.field_70165_t;
        final double dz = target.field_70161_v - this.field_70161_v;
        final float field_70761_aq = (float)Math.toDegrees(-Math.atan2(dx, dz));
        this.field_70759_as = field_70761_aq;
        this.field_70177_z = field_70761_aq;
        this.field_70761_aq = field_70761_aq;
        this.field_70125_A = (float)Math.toDegrees(-Math.atan2(target.field_70163_u - this.field_70163_u, Math.sqrt(dx * dx + dz * dz)));
        final float baseDamage = (float)this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
        Entity t = RaytraceHelper.raytraceEntity((EntityLivingBase)this, target.func_70032_d((Entity)this), entity -> entity instanceof EntityLivingBase);
        if (!(t instanceof EntityLivingBase)) {
            t = (Entity)target;
        }
        if (!this.aspectList.isEmpty() && this.field_70146_Z.nextBoolean()) {
            final Aspect chosen = this.aspectList.get(this.field_70146_Z.nextInt(this.aspectList.size()));
            final QuadConsumer<EntityPrimalWisp, EntityLivingBase, Aspect, Integer> attack = PrimalWispAttackRegistry.getAttack(chosen);
            if (attack != null) {
                attack.accept(this, (EntityLivingBase)t, chosen, this.aspectTotals.getInt((Object)chosen));
            }
            else {
                t.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this).func_82726_p(), baseDamage);
                PrimalWispAttackRegistry.createWispZap((Entity)this, t, chosen.getColor());
            }
        }
        else {
            t.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this).func_82726_p(), baseDamage);
            this.func_184185_a(SoundsTC.zap, 1.0f, 1.1f);
            final Aspect chosen = this.aspectList.isEmpty() ? Aspect.ORDER : this.aspectList.get(this.field_70146_Z.nextInt(this.aspectList.size()));
            PrimalWispAttackRegistry.createWispZap((Entity)this, t, chosen.getColor());
        }
    }
    
    public float func_70047_e() {
        return this.field_70131_O / 2.0f;
    }
    
    @Nullable
    protected ResourceLocation func_184647_J() {
        return TALootTables.PRIMAL_WISP;
    }
    
    public void func_184724_a(final boolean swingingArms) {
    }
    
    public void func_184178_b(final EntityPlayerMP player) {
        super.func_184178_b(player);
        this.boss.func_186760_a(player);
    }
    
    public void func_184203_c(final EntityPlayerMP player) {
        super.func_184203_c(player);
        this.boss.func_186761_b(player);
    }
    
    public void func_70014_b(final NBTTagCompound compound) {
        super.func_70014_b(compound);
        final NBTTagCompound aspects = new NBTTagCompound();
        for (final Object2IntMap.Entry<Aspect> entry : this.aspectTotals.object2IntEntrySet()) {
            aspects.func_74768_a(((Aspect)entry.getKey()).getTag(), entry.getIntValue());
        }
        compound.func_74782_a("aspectTotals", (NBTBase)aspects);
    }
    
    public void func_70037_a(final NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.boss.func_186739_a(this.func_145748_c_());
        final NBTTagCompound aspects = compound.func_74775_l("aspectTotals");
        for (final String name : aspects.func_150296_c()) {
            if (aspects.func_150297_b(name, 3)) {
                final Aspect aspect = Aspect.getAspect(name);
                if (aspect == null) {
                    continue;
                }
                this.aspectTotals.addTo((Object)aspect, aspects.func_74762_e(name));
                this.aspectList.add(aspect);
            }
        }
    }
    
    @Nullable
    public AxisAlignedBB func_70046_E() {
        return null;
    }
    
    protected void func_180429_a(final BlockPos pos, final Block block) {
    }
    
    public boolean func_184222_aU() {
        return false;
    }
    
    public boolean func_70648_aU() {
        return true;
    }
    
    public boolean func_70104_M() {
        return false;
    }
    
    protected int func_70682_h(final int air) {
        return air;
    }
    
    public void func_70110_aj() {
    }
    
    protected boolean func_70692_ba() {
        return false;
    }
    
    public SoundCategory func_184176_by() {
        return SoundCategory.HOSTILE;
    }
    
    @Nullable
    protected SoundEvent func_184639_G() {
        return SoundsTC.wisplive;
    }
    
    @Nullable
    protected SoundEvent func_184601_bQ(final DamageSource damageSourceIn) {
        return SoundEvents.field_187659_cY;
    }
    
    @Nullable
    protected SoundEvent func_184615_bR() {
        return SoundsTC.wispdead;
    }
    
    public boolean shouldRenderInPass(final int pass) {
        return pass == 1;
    }
}
