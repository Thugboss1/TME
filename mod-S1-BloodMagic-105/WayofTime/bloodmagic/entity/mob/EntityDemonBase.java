// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.mob;

import net.minecraft.entity.monster.EntityMob;
import com.google.common.base.Predicate;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundEvent;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.server.management.PreYggdrasilConverter;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import net.minecraft.world.Explosion;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.init.Items;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.MathHelper;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.World;
import java.util.UUID;
import com.google.common.base.Optional;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.IEntityOwnable;
import net.minecraft.entity.EntityCreature;

public class EntityDemonBase extends EntityCreature implements IEntityOwnable
{
    protected static final DataParameter<Byte> TAMED;
    protected static final DataParameter<Optional<UUID>> OWNER_UNIQUE_ID;
    
    public EntityDemonBase(final World worldIn) {
        super(worldIn);
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityDemonBase.TAMED, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityDemonBase.OWNER_UNIQUE_ID, (Object)Optional.absent());
    }
    
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
    }
    
    public void setCombatTask() {
    }
    
    public boolean func_70687_e(final PotionEffect effect) {
        return super.func_70687_e(effect);
    }
    
    public void func_70636_d() {
        this.func_82168_bl();
        super.func_70636_d();
    }
    
    public boolean func_70097_a(final DamageSource source, final float amount) {
        return !this.func_180431_b(source) && super.func_70097_a(source, amount);
    }
    
    public boolean func_70652_k(final Entity attackedEntity) {
        float f = (float)this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
        int i = 0;
        if (attackedEntity instanceof EntityLivingBase) {
            f += EnchantmentHelper.func_152377_a(this.func_184614_ca(), ((EntityLivingBase)attackedEntity).func_70668_bt());
            i += EnchantmentHelper.func_77501_a((EntityLivingBase)this);
        }
        final boolean flag = attackedEntity.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this), f);
        if (flag) {
            if (i > 0) {
                ((EntityLivingBase)attackedEntity).func_70653_a((Entity)this, i * 0.5f, (double)MathHelper.func_76126_a(this.field_70177_z * 0.017453292f), (double)(-MathHelper.func_76134_b(this.field_70177_z * 0.017453292f)));
                this.field_70159_w *= 0.6;
                this.field_70179_y *= 0.6;
            }
            final int j = EnchantmentHelper.func_90036_a((EntityLivingBase)this);
            if (j > 0) {
                attackedEntity.func_70015_d(j * 4);
            }
            if (attackedEntity instanceof EntityPlayer) {
                final EntityPlayer entityplayer = (EntityPlayer)attackedEntity;
                final ItemStack itemstack = this.func_184614_ca();
                final ItemStack itemstack2 = entityplayer.func_184587_cr() ? entityplayer.func_184607_cu() : ItemStack.field_190927_a;
                if (!itemstack.func_190926_b() && !itemstack2.func_190926_b() && itemstack.func_77973_b() instanceof ItemAxe && itemstack2.func_77973_b() == Items.field_185159_cQ) {
                    final float f2 = 0.25f + EnchantmentHelper.func_185293_e((EntityLivingBase)this) * 0.05f;
                    if (this.field_70146_Z.nextFloat() < f2) {
                        entityplayer.func_184811_cZ().func_185145_a(Items.field_185159_cQ, 100);
                        this.func_130014_f_().func_72960_a((Entity)entityplayer, (byte)30);
                    }
                }
            }
            this.func_174815_a((EntityLivingBase)this, attackedEntity);
        }
        return flag;
    }
    
    public void func_184201_a(final EntityEquipmentSlot slotIn, final ItemStack stack) {
        super.func_184201_a(slotIn, stack);
        if (!this.func_130014_f_().field_72995_K && slotIn == EntityEquipmentSlot.MAINHAND) {
            this.setCombatTask();
        }
    }
    
    public boolean isStationary() {
        return false;
    }
    
    public boolean absorbExplosion(final Explosion explosion) {
        return false;
    }
    
    public void performEmergencyHeal(final double toHeal) {
        this.func_70691_i((float)toHeal);
        if (this.func_130014_f_() instanceof WorldServer) {
            final WorldServer server = (WorldServer)this.func_130014_f_();
            server.func_175739_a(EnumParticleTypes.HEART, this.field_70165_t + this.field_70146_Z.nextFloat() * this.field_70130_N * 2.0f - this.field_70130_N, this.field_70163_u + 0.5 + this.field_70146_Z.nextFloat() * this.field_70131_O, this.field_70161_v + this.field_70146_Z.nextFloat() * this.field_70130_N * 2.0f - this.field_70130_N, 7, 0.2, 0.2, 0.2, 0.0, new int[0]);
        }
    }
    
    public boolean shouldEmergencyHeal() {
        return this.func_110143_aJ() < this.func_110138_aP() * 0.5;
    }
    
    protected boolean func_70692_ba() {
        return !this.isTamed() && super.func_70692_ba();
    }
    
    public void func_70014_b(final NBTTagCompound tag) {
        super.func_70014_b(tag);
        if (this.func_184753_b() == null) {
            tag.func_74778_a("OwnerUUID", "");
        }
        else {
            tag.func_74778_a("OwnerUUID", this.func_184753_b().toString());
        }
    }
    
    public void func_70037_a(final NBTTagCompound tag) {
        super.func_70037_a(tag);
        String s;
        if (tag.func_150297_b("OwnerUUID", 8)) {
            s = tag.func_74779_i("OwnerUUID");
        }
        else {
            final String s2 = tag.func_74779_i("Owner");
            s = PreYggdrasilConverter.func_187473_a(this.func_184102_h(), s2);
        }
        if (!s.isEmpty()) {
            try {
                this.setOwnerId(UUID.fromString(s));
                this.setTamed(true);
            }
            catch (final Throwable var4) {
                this.setTamed(false);
            }
        }
        this.setCombatTask();
    }
    
    public boolean shouldAttackEntity(final EntityLivingBase attacker, final EntityLivingBase owner) {
        if (!(attacker instanceof EntityCreeper) && !(attacker instanceof EntityGhast)) {
            if (attacker instanceof IEntityOwnable) {
                final IEntityOwnable entityOwnable = (IEntityOwnable)attacker;
                if (entityOwnable.func_70902_q() == owner) {
                    return false;
                }
            }
            return (!(attacker instanceof EntityPlayer) || !(owner instanceof EntityPlayer) || ((EntityPlayer)owner).func_96122_a((EntityPlayer)attacker)) && (!(attacker instanceof EntityHorse) || !((EntityHorse)attacker).func_110248_bS());
        }
        return false;
    }
    
    public void attackEntityWithRangedAttack(final EntityLivingBase target, final float velocity) {
    }
    
    public boolean isTamed() {
        return ((byte)this.field_70180_af.func_187225_a((DataParameter)EntityDemonBase.TAMED) & 0x4) != 0x0;
    }
    
    public void setTamed(final boolean tamed) {
        final byte b0 = (byte)this.field_70180_af.func_187225_a((DataParameter)EntityDemonBase.TAMED);
        if (tamed) {
            this.field_70180_af.func_187227_b((DataParameter)EntityDemonBase.TAMED, (Object)(byte)(b0 | 0x4));
        }
        else {
            this.field_70180_af.func_187227_b((DataParameter)EntityDemonBase.TAMED, (Object)(byte)(b0 & 0xFFFFFFFB));
        }
    }
    
    protected SoundEvent func_184639_G() {
        return SoundEvents.field_187558_ak;
    }
    
    @Nullable
    protected SoundEvent func_184601_bQ(final DamageSource damageSourceIn) {
        return this.getHurtSound();
    }
    
    protected SoundEvent getHurtSound() {
        return SoundEvents.field_187562_am;
    }
    
    protected SoundEvent func_184615_bR() {
        return SoundEvents.field_187560_al;
    }
    
    protected void func_180429_a(final BlockPos pos, final Block block) {
        this.func_184185_a(SoundEvents.field_187566_ao, 0.15f, 1.0f);
    }
    
    protected float func_70599_aP() {
        return 0.4f;
    }
    
    public UUID func_184753_b() {
        return (UUID)((Optional)this.field_70180_af.func_187225_a((DataParameter)EntityDemonBase.OWNER_UNIQUE_ID)).orNull();
    }
    
    public void setOwnerId(final UUID uuid) {
        this.field_70180_af.func_187227_b((DataParameter)EntityDemonBase.OWNER_UNIQUE_ID, (Object)Optional.fromNullable((Object)uuid));
    }
    
    public EntityLivingBase getOwner() {
        try {
            final UUID uuid = this.func_184753_b();
            return (EntityLivingBase)((uuid == null) ? null : this.func_130014_f_().func_152378_a(uuid));
        }
        catch (final IllegalArgumentException var2) {
            return null;
        }
    }
    
    public void setOwner(final EntityPlayer player) {
        this.setOwnerId(player.func_110124_au());
    }
    
    static {
        TAMED = EntityDataManager.func_187226_a((Class)EntityDemonBase.class, DataSerializers.field_187191_a);
        OWNER_UNIQUE_ID = EntityDataManager.func_187226_a((Class)EntityDemonBase.class, DataSerializers.field_187203_m);
    }
    
    public class TargetPredicate implements Predicate<EntityMob>
    {
        EntityDemonBase entity;
        
        public TargetPredicate(final EntityDemonBase entity) {
            this.entity = entity;
        }
        
        public boolean apply(final EntityMob input) {
            return this.entity.shouldAttackEntity((EntityLivingBase)input, this.entity.getOwner());
        }
    }
}
