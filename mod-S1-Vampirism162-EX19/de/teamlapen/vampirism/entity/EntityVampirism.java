// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity;

import de.teamlapen.vampirism.api.entity.factions.IFactionEntity;
import de.teamlapen.vampirism.api.VampirismAPI;
import de.teamlapen.vampirism.api.entity.actions.IEntityAction;
import java.util.List;
import de.teamlapen.vampirism.core.ModParticles;
import de.teamlapen.lib.VampLib;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.DamageSource;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.world.World;
import net.minecraft.util.math.AxisAlignedBB;
import de.teamlapen.vampirism.api.entity.actions.EntityActionTier;
import de.teamlapen.vampirism.api.entity.EntityClassType;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.entity.action.EntityActionHandler;
import net.minecraft.entity.ai.EntityAIBase;
import de.teamlapen.vampirism.api.entity.IVampirismEntity;
import de.teamlapen.vampirism.api.entity.IEntityWithHome;
import net.minecraft.entity.EntityCreature;

public abstract class EntityVampirism extends EntityCreature implements IEntityWithHome, IVampirismEntity
{
    private final EntityAIBase moveTowardsRestriction;
    protected boolean hasArms;
    protected boolean peaceful;
    @Nullable
    protected EntityActionHandler<?> entityActionHandler;
    @Nullable
    protected EntityClassType entityclass;
    @Nullable
    protected EntityActionTier entitytier;
    protected boolean saveHome;
    private AxisAlignedBB home;
    private boolean moveTowardsRestrictionAdded;
    private int moveTowardsRestrictionPrio;
    private int randomTickDivider;
    
    public EntityVampirism(final World world) {
        super(world);
        this.hasArms = true;
        this.peaceful = false;
        this.saveHome = false;
        this.moveTowardsRestrictionAdded = false;
        this.moveTowardsRestrictionPrio = -1;
        this.setupEntityClass();
        this.moveTowardsRestriction = (EntityAIBase)new EntityAIMoveTowardsRestriction((EntityCreature)this, 1.0);
    }
    
    public boolean func_70652_k(final Entity entity) {
        float f = (float)this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
        int i = 0;
        if (entity instanceof EntityLivingBase) {
            f += EnchantmentHelper.func_152377_a(this.func_184614_ca(), ((EntityLivingBase)entity).func_70668_bt());
            i += EnchantmentHelper.func_77501_a((EntityLivingBase)this);
        }
        final boolean flag = entity.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this), f);
        if (flag) {
            if (i > 0) {
                entity.func_70024_g((double)(-MathHelper.func_76126_a(this.field_70177_z * 3.1415927f / 180.0f) * i * 0.5f), 0.1, (double)(MathHelper.func_76134_b(this.field_70177_z * 3.1415927f / 180.0f) * i * 0.5f));
                this.field_70159_w *= 0.6;
                this.field_70179_y *= 0.6;
            }
            final int j = EnchantmentHelper.func_90036_a((EntityLivingBase)this);
            if (j > 0) {
                entity.func_70015_d(j * 4);
            }
            this.func_174815_a((EntityLivingBase)this, entity);
            if (entity instanceof EntityLivingBase) {
                this.attackedEntityAsMob((EntityLivingBase)entity);
            }
        }
        return flag;
    }
    
    @Nullable
    public EntityActionHandler getActionHandler() {
        return this.entityActionHandler;
    }
    
    public void func_110177_bN() {
        this.home = null;
    }
    
    public boolean func_70601_bi() {
        return (this.peaceful || this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL) && super.func_70601_bi();
    }
    
    @Nullable
    public AxisAlignedBB getHome() {
        return this.home;
    }
    
    public void setHome(@Nullable final AxisAlignedBB home) {
        this.home = home;
    }
    
    public BlockPos func_180486_cf() {
        if (!this.func_110175_bO()) {
            return new BlockPos(0, 0, 0);
        }
        final int posX = (int)(this.home.field_72340_a + (this.home.field_72336_d - this.home.field_72340_a) / 2.0);
        final int posY = (int)(this.home.field_72338_b + (this.home.field_72337_e - this.home.field_72338_b) / 2.0);
        final int posZ = (int)(this.home.field_72339_c + (this.home.field_72334_f - this.home.field_72339_c) / 2.0);
        return new BlockPos(posX, posY, posZ);
    }
    
    public boolean func_110175_bO() {
        return this.home != null;
    }
    
    public boolean isWithinHomeDistance(final double x, final double y, final double z) {
        return this.home == null || this.home.func_72318_a(new Vec3d(x, y, z));
    }
    
    public boolean func_110173_bK() {
        return this.isWithinHomeDistance(this.field_70165_t, this.field_70163_u, this.field_70161_v);
    }
    
    public boolean func_180485_d(final BlockPos pos) {
        return this.isWithinHomeDistance(pos);
    }
    
    public void func_70636_d() {
        if (this.hasArms) {
            this.func_82168_bl();
        }
        super.func_70636_d();
        if (this.entityActionHandler != null) {
            this.entityActionHandler.handle();
        }
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (!this.field_70170_p.field_72995_K && !this.peaceful && this.field_70170_p.func_175659_aa() == EnumDifficulty.PEACEFUL) {
            this.func_70106_y();
        }
    }
    
    public void func_70037_a(final NBTTagCompound nbt) {
        super.func_70037_a(nbt);
        if (nbt.func_74764_b("home")) {
            this.saveHome = true;
            final int[] h = nbt.func_74759_k("home");
            this.home = new AxisAlignedBB((double)h[0], (double)h[1], (double)h[2], (double)h[3], (double)h[4], (double)h[5]);
            if (nbt.func_74764_b("homeMovePrio")) {
                this.setMoveTowardsRestriction(nbt.func_74762_e("moveHomePrio"), true);
            }
        }
        if (this.entityActionHandler != null) {
            this.entityActionHandler.readFromNBT(nbt);
        }
        if (nbt.func_74764_b("entityclasstype")) {
            final EntityClassType type = EntityClassType.getEntityClassType(nbt.func_74762_e("entityclasstype"));
            if (type != null) {
                this.entityclass = type;
            }
        }
    }
    
    public void setHomeArea(final BlockPos pos, final int r) {
        this.setHome(new AxisAlignedBB(pos.func_177982_a(-r, -r, -r), pos.func_177982_a(r, r, r)));
    }
    
    public void func_175449_a(final BlockPos pos, final int distance) {
        this.setHomeArea(pos, distance);
    }
    
    public void func_70014_b(final NBTTagCompound nbt) {
        super.func_70014_b(nbt);
        if (this.saveHome && this.func_110175_bO()) {
            final int[] h = { (int)this.home.field_72340_a, (int)this.home.field_72338_b, (int)this.home.field_72339_c, (int)this.home.field_72336_d, (int)this.home.field_72337_e, (int)this.home.field_72334_f };
            nbt.func_74783_a("home", h);
            if (this.moveTowardsRestrictionAdded && this.moveTowardsRestrictionPrio > -1) {
                nbt.func_74768_a("homeMovePrio", this.moveTowardsRestrictionPrio);
            }
        }
        if (this.entityActionHandler != null) {
            this.entityActionHandler.writeToNBT(nbt);
        }
        nbt.func_74768_a("entityclasstype", EntityClassType.getID(this.entityclass));
    }
    
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
    }
    
    protected void attackedEntityAsMob(final EntityLivingBase entity) {
    }
    
    protected boolean func_146066_aG() {
        return true;
    }
    
    protected void disableMoveTowardsRestriction() {
        if (this.moveTowardsRestrictionAdded) {
            this.field_70714_bg.func_85156_a(this.moveTowardsRestriction);
            this.moveTowardsRestrictionAdded = false;
        }
    }
    
    protected SoundEvent func_184615_bR() {
        return SoundEvents.field_187738_cy;
    }
    
    protected SoundEvent func_184588_d(final int heightIn) {
        return (heightIn > 4) ? SoundEvents.field_187735_cx : SoundEvents.field_187589_cA;
    }
    
    @Nullable
    protected SoundEvent func_184601_bQ(final DamageSource damageSourceIn) {
        return SoundEvents.field_187741_cz;
    }
    
    protected SoundEvent func_184181_aa() {
        return SoundEvents.field_187591_cB;
    }
    
    protected SoundEvent func_184184_Z() {
        return SoundEvents.field_187593_cC;
    }
    
    protected boolean isLowLightLevel() {
        final BlockPos blockpos = new BlockPos(this.field_70165_t, this.func_174813_aQ().field_72338_b, this.field_70161_v);
        if (this.field_70170_p.func_175642_b(EnumSkyBlock.SKY, blockpos) > this.field_70146_Z.nextInt(32)) {
            return false;
        }
        int i = this.field_70170_p.func_175671_l(blockpos);
        if (this.field_70170_p.func_72911_I()) {
            final int j = this.field_70170_p.func_175657_ab();
            this.field_70170_p.func_175692_b(10);
            i = this.field_70170_p.func_175671_l(blockpos);
            this.field_70170_p.func_175692_b(j);
        }
        return i <= this.field_70146_Z.nextInt(8);
    }
    
    protected void onRandomTick() {
    }
    
    protected void setDontDropEquipment() {
        for (int i = 0; i < this.field_184655_bs.length; ++i) {
            this.field_184655_bs[i] = 0.0f;
        }
        for (int j = 0; j < this.field_82174_bp.length; ++j) {
            this.field_82174_bp[j] = 0.0f;
        }
    }
    
    protected void setMoveTowardsRestriction(final int prio, final boolean active) {
        if (this.moveTowardsRestrictionAdded) {
            if (active && this.moveTowardsRestrictionPrio == prio) {
                return;
            }
            this.field_70714_bg.func_85156_a(this.moveTowardsRestriction);
            this.moveTowardsRestrictionAdded = false;
        }
        if (active) {
            this.field_70714_bg.func_75776_a(prio, this.moveTowardsRestriction);
            this.moveTowardsRestrictionAdded = true;
            this.moveTowardsRestrictionPrio = prio;
        }
    }
    
    protected void teleportAway() {
        this.func_82142_c(true);
        VampLib.proxy.getParticleHandler().spawnParticles(this.field_70170_p, ModParticles.GENERIC_PARTICLE, this.field_70165_t, this.field_70163_u + this.field_70131_O / 2.0f, this.field_70161_v, 20, 1.0, this.field_70146_Z, 134, 10, 657930, 0.6);
        this.func_184185_a(SoundEvents.field_187534_aX, 1.0f, 1.0f);
        this.func_70106_y();
    }
    
    protected void func_70619_bc() {
        super.func_70619_bc();
        final int randomTickDivider = this.randomTickDivider - 1;
        this.randomTickDivider = randomTickDivider;
        if (randomTickDivider <= 0) {
            this.randomTickDivider = 70 + this.field_70146_Z.nextInt(50);
            this.onRandomTick();
        }
    }
    
    public List<IEntityAction> getAvailableActions() {
        return VampirismAPI.entityActionManager().getAllEntityActionsByTierAndClassType(((IFactionEntity)this).getFaction(), this.entitytier, this.entityclass);
    }
    
    @Nullable
    public EntityClassType getEntityClass() {
        return this.entityclass;
    }
    
    @Nullable
    public EntityActionTier getEntityTier() {
        return this.entitytier;
    }
    
    protected void setupEntityClass() {
        this.entitytier = EntityActionTier.Default;
        this.entityclass = EntityClassType.getRandomClass(this.func_70681_au());
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111121_a(this.entityclass.getHealthModifier());
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111121_a(this.entityclass.getDamageModifier());
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111121_a(this.entityclass.getSpeedModifier());
    }
}
