// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import thecodex6824.thaumicaugmentation.api.impetus.CapabilityImpetusStorage;
import thecodex6824.thaumicaugmentation.api.ward.entity.CapabilityWardOwnerProvider;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.DamageSource;
import thecodex6824.thaumicaugmentation.api.TALootTables;
import net.minecraft.util.ResourceLocation;
import thecodex6824.thaumicaugmentation.init.GUIHandler;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.api.TAItems;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.EnumHand;
import javax.annotation.Nullable;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import thecodex6824.thaumicaugmentation.common.util.BitUtil;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.passive.IAnimals;
import net.minecraft.scoreboard.Team;
import net.minecraft.entity.EntityLivingBase;
import thecodex6824.thaumicaugmentation.api.impetus.ImpetusStorage;
import thecodex6824.thaumicaugmentation.api.ward.entity.WardOwnerProviderOwnable;
import net.minecraft.entity.Entity;
import java.lang.ref.WeakReference;
import java.util.UUID;
import com.google.common.base.Optional;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.IEntityOwnable;

public class EntityAutocaster extends EntityAutocasterBase implements IEntityOwnable
{
    protected static final DataParameter<Optional<UUID>> OWNER_ID;
    protected static final DataParameter<Byte> TARGETS;
    protected WeakReference<Entity> ownerRef;
    protected EntityAINearestValidTarget targeting;
    protected WardOwnerProviderOwnable<EntityAutocaster> wardOwner;
    protected ImpetusStorage impetus;
    
    protected boolean teamCheck(final EntityLivingBase target) {
        final Team myTeam = this.func_96124_cp();
        final Team theirTeam = target.func_96124_cp();
        final boolean onSameTeam = myTeam != null && myTeam == theirTeam;
        if (onSameTeam && !this.getTargetFriendly()) {
            return false;
        }
        if (myTeam != null && !onSameTeam && this.getTargetFriendly()) {
            return false;
        }
        if (target.equals((Object)this.func_70902_q()) && !this.getTargetFriendly()) {
            return false;
        }
        if (target instanceof IEntityOwnable) {
            final IEntityOwnable ownable = (IEntityOwnable)target;
            if (ownable.func_70902_q() != null && ownable.func_70902_q().equals((Object)this.func_70902_q()) && !this.getTargetFriendly()) {
                return false;
            }
            if (ownable.func_70902_q() != null && !onSameTeam && !ownable.func_70902_q().equals((Object)this.func_70902_q()) && this.getTargetFriendly()) {
                return false;
            }
        }
        return true;
    }
    
    protected boolean animalTargetSelector(final EntityLivingBase entity) {
        return entity instanceof IAnimals && this.teamCheck(entity);
    }
    
    protected boolean mobTargetSelector(final EntityLivingBase entity) {
        return entity instanceof IMob && this.teamCheck(entity);
    }
    
    protected boolean playerTargetSelector(final EntityLivingBase entity) {
        return entity instanceof EntityPlayer && ThaumicAugmentation.proxy.isPvPEnabled() && this.teamCheck(entity);
    }
    
    public EntityAutocaster(final World world) {
        super(world);
        this.ownerRef = new WeakReference<Entity>(null);
        this.func_184642_a(EntityEquipmentSlot.MAINHAND, 0.0f);
        this.impetus = new ImpetusStorage(50L, 25L);
    }
    
    @Override
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(25.0);
    }
    
    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityAutocaster.OWNER_ID, (Object)Optional.absent());
        this.field_70180_af.func_187214_a((DataParameter)EntityAutocaster.TARGETS, (Object)2);
    }
    
    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIWatchTarget());
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityPlayer.class, 12.0f));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, false, new Class[0]));
        (this.targeting = new EntityAINearestValidTarget(true, 2)).addTargetSelector(this::mobTargetSelector);
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)this.targeting);
    }
    
    public boolean getTargetAnimals() {
        return BitUtil.isBitSet((byte)this.field_70180_af.func_187225_a((DataParameter)EntityAutocaster.TARGETS), 0);
    }
    
    public void setTargetAnimals(final boolean target) {
        this.field_70180_af.func_187227_b((DataParameter)EntityAutocaster.TARGETS, (Object)(byte)BitUtil.setOrClearBit((byte)this.field_70180_af.func_187225_a((DataParameter)EntityAutocaster.TARGETS), 0, target));
        if (this.targeting != null) {
            if (target) {
                this.targeting.addTargetSelector(this::animalTargetSelector);
            }
            else {
                this.targeting.removeTargetSelector(this::animalTargetSelector);
            }
            this.targeting.func_75251_c();
        }
    }
    
    public boolean getTargetMobs() {
        return BitUtil.isBitSet((byte)this.field_70180_af.func_187225_a((DataParameter)EntityAutocaster.TARGETS), 1);
    }
    
    public void setTargetMobs(final boolean target) {
        this.field_70180_af.func_187227_b((DataParameter)EntityAutocaster.TARGETS, (Object)(byte)BitUtil.setOrClearBit((byte)this.field_70180_af.func_187225_a((DataParameter)EntityAutocaster.TARGETS), 1, target));
        if (this.targeting != null) {
            if (target) {
                this.targeting.addTargetSelector(this::mobTargetSelector);
            }
            else {
                this.targeting.removeTargetSelector(this::mobTargetSelector);
            }
            this.targeting.func_75251_c();
        }
    }
    
    public boolean getTargetPlayers() {
        return BitUtil.isBitSet((byte)this.field_70180_af.func_187225_a((DataParameter)EntityAutocaster.TARGETS), 2);
    }
    
    public void setTargetPlayers(final boolean target) {
        this.field_70180_af.func_187227_b((DataParameter)EntityAutocaster.TARGETS, (Object)(byte)BitUtil.setOrClearBit((byte)this.field_70180_af.func_187225_a((DataParameter)EntityAutocaster.TARGETS), 2, target));
        if (this.targeting != null) {
            if (target) {
                this.targeting.addTargetSelector(this::playerTargetSelector);
            }
            else {
                this.targeting.removeTargetSelector(this::playerTargetSelector);
            }
            this.targeting.func_75251_c();
        }
    }
    
    public boolean getTargetFriendly() {
        return BitUtil.isBitSet((byte)this.field_70180_af.func_187225_a((DataParameter)EntityAutocaster.TARGETS), 3);
    }
    
    public void setTargetFriendly(final boolean target) {
        this.field_70180_af.func_187227_b((DataParameter)EntityAutocaster.TARGETS, (Object)(byte)BitUtil.setOrClearBit((byte)this.field_70180_af.func_187225_a((DataParameter)EntityAutocaster.TARGETS), 3, target));
        if (this.targeting != null) {
            this.targeting.func_75251_c();
        }
    }
    
    public boolean getRedstoneControl() {
        return BitUtil.isBitSet((byte)this.field_70180_af.func_187225_a((DataParameter)EntityAutocaster.TARGETS), 4);
    }
    
    public void setRedstoneControl(final boolean redstone) {
        this.field_70180_af.func_187227_b((DataParameter)EntityAutocaster.TARGETS, (Object)(byte)BitUtil.setOrClearBit((byte)this.field_70180_af.func_187225_a((DataParameter)EntityAutocaster.TARGETS), 4, redstone));
        if (this.targeting != null) {
            this.targeting.func_75251_c();
        }
    }
    
    @Override
    public void func_70071_h_() {
        super.func_70071_h_();
    }
    
    protected void func_70626_be() {
        if (this.isDisabled()) {
            this.targeting.func_75251_c();
            final BlockPos base = this.func_180425_c().func_177977_b();
            this.field_70749_g.func_75650_a(base.func_177958_n() + 0.5, base.func_177956_o() + 0.5, base.func_177952_p() + 0.5, (float)this.func_184649_cE(), (float)this.func_70646_bf());
            this.field_70749_g.func_75649_a();
        }
        else {
            super.func_70626_be();
        }
    }
    
    public int func_70658_aO() {
        return 4;
    }
    
    @Nullable
    public Entity func_70902_q() {
        if (this.ownerRef.get() == null && ((Optional)this.field_70180_af.func_187225_a((DataParameter)EntityAutocaster.OWNER_ID)).isPresent() && this.ownerRef.get() == null) {
            final List<Entity> entities = this.field_70170_p.func_175644_a((Class)Entity.class, entity -> entity != null && entity.getPersistentID().equals(((Optional)this.field_70180_af.func_187225_a((DataParameter)EntityAutocaster.OWNER_ID)).get()));
            if (!entities.isEmpty()) {
                this.ownerRef = new WeakReference<Entity>(entities.get(0));
            }
        }
        return this.ownerRef.get();
    }
    
    @Nullable
    public UUID func_184753_b() {
        return (UUID)((Optional)this.field_70180_af.func_187225_a((DataParameter)EntityAutocaster.OWNER_ID)).orNull();
    }
    
    public void setOwner(final Entity newOwner) {
        this.field_70180_af.func_187227_b((DataParameter)EntityAutocaster.OWNER_ID, (Object)Optional.of((Object)newOwner.getPersistentID()));
        this.ownerRef = new WeakReference<Entity>(newOwner);
    }
    
    public boolean func_184191_r(final Entity other) {
        final Entity owner = this.func_70902_q();
        return other.equals((Object)owner) || (owner != null && other.func_184191_r(this.func_70902_q())) || super.func_184191_r(other);
    }
    
    protected boolean func_184645_a(final EntityPlayer player, final EnumHand hand) {
        if (this.field_70170_p.field_72995_K || this.field_70128_L) {
            return super.func_184645_a(player, hand);
        }
        if (!player.equals((Object)this.func_70902_q())) {
            player.func_146105_b(new TextComponentTranslation("tc.notowned", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE).func_150217_b(Boolean.valueOf(true))), true);
            return false;
        }
        if (player.func_70093_af()) {
            this.func_184185_a(SoundsTC.zap, 1.0f, 1.0f);
            this.dropFocus();
            this.func_70099_a(new ItemStack(TAItems.AUTOCASTER_PLACER), 0.5f);
            this.func_70106_y();
            player.func_184609_a(hand);
            return true;
        }
        player.openGui((Object)ThaumicAugmentation.instance, GUIHandler.TAInventory.AUTOCASTER.getID(), this.field_70170_p, this.func_145782_y(), 0, 0);
        return true;
    }
    
    @Override
    protected boolean isDisabled() {
        return BitUtil.isBitSet((byte)this.field_70180_af.func_187225_a((DataParameter)EntityAutocaster.TARGETS), 4) && this.field_70170_p.func_175640_z(this.func_180425_c());
    }
    
    @Nullable
    protected ResourceLocation func_184647_J() {
        return TALootTables.AUTOCASTER;
    }
    
    @Override
    protected void dropItemFromPlacement() {
        this.dropFocus();
        this.func_70099_a(new ItemStack(TAItems.AUTOCASTER_PLACER), 0.5f);
    }
    
    @Override
    protected int getHealRate() {
        return 100;
    }
    
    protected void dropFocus() {
        if (this.func_184614_ca() != null && !this.func_184614_ca().func_190926_b()) {
            this.func_70099_a(this.func_184614_ca(), 0.5f);
        }
    }
    
    public void func_70645_a(final DamageSource cause) {
        super.func_70645_a(cause);
        if (!this.field_70170_p.field_72995_K) {
            this.dropFocus();
        }
    }
    
    public ItemStack getPickedResult(final RayTraceResult target) {
        return new ItemStack(TAItems.AUTOCASTER_PLACER);
    }
    
    @Override
    public void func_70014_b(final NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74782_a("energy", (NBTBase)this.impetus.serializeNBT());
        if (((Optional)this.field_70180_af.func_187225_a((DataParameter)EntityAutocaster.OWNER_ID)).isPresent()) {
            compound.func_186854_a("owner", (UUID)((Optional)this.field_70180_af.func_187225_a((DataParameter)EntityAutocaster.OWNER_ID)).get());
        }
        compound.func_74768_a("dir", ((EnumFacing)this.field_70180_af.func_187225_a((DataParameter)EntityAutocaster.FACING)).func_176745_a());
        compound.func_74768_a("cooldown", this.cooldown);
        compound.func_74774_a("targets", (byte)this.field_70180_af.func_187225_a((DataParameter)EntityAutocaster.TARGETS));
    }
    
    @Override
    public void func_70037_a(final NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.impetus.deserializeNBT(compound.func_74775_l("energy"));
        if (compound.func_186855_b("owner")) {
            this.field_70180_af.func_187227_b((DataParameter)EntityAutocaster.OWNER_ID, (Object)Optional.of((Object)compound.func_186857_a("owner")));
        }
        this.field_70180_af.func_187227_b((DataParameter)EntityAutocaster.FACING, (Object)EnumFacing.func_82600_a(compound.func_74762_e("dir")));
        this.cooldown = compound.func_74762_e("cooldown");
        this.field_70180_af.func_187227_b((DataParameter)EntityAutocaster.TARGETS, (Object)compound.func_74771_c("targets"));
        this.setTargetAnimals(this.getTargetAnimals());
        this.setTargetMobs(this.getTargetMobs());
        this.setTargetPlayers(this.getTargetPlayers());
        this.setTargetFriendly(this.getTargetFriendly());
    }
    
    public boolean func_70686_a(final Class<? extends EntityLivingBase> cls) {
        return (!BitUtil.isBitSet((byte)this.field_70180_af.func_187225_a((DataParameter)EntityAutocaster.TARGETS), 4) || !this.field_70170_p.func_175640_z(this.func_180425_c().func_177972_a(((EnumFacing)this.field_70180_af.func_187225_a((DataParameter)EntityAutocaster.FACING)).func_176734_d()))) && ((this.getTargetAnimals() && IAnimals.class.isAssignableFrom(cls) && !IMob.class.isAssignableFrom(cls)) || (this.getTargetMobs() && IMob.class.isAssignableFrom(cls)) || (this.getTargetPlayers() && EntityPlayer.class.isAssignableFrom(cls)));
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityWardOwnerProvider.WARD_OWNER || capability == CapabilityImpetusStorage.IMPETUS_STORAGE || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityWardOwnerProvider.WARD_OWNER) {
            if (this.wardOwner == null) {
                this.wardOwner = new WardOwnerProviderOwnable<EntityAutocaster>(this);
            }
            return (T)CapabilityWardOwnerProvider.WARD_OWNER.cast((Object)this.wardOwner);
        }
        if (capability == CapabilityImpetusStorage.IMPETUS_STORAGE) {
            return (T)CapabilityImpetusStorage.IMPETUS_STORAGE.cast((Object)this.impetus);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    static {
        OWNER_ID = EntityDataManager.func_187226_a((Class)EntityAutocaster.class, DataSerializers.field_187203_m);
        TARGETS = EntityDataManager.func_187226_a((Class)EntityAutocaster.class, DataSerializers.field_187191_a);
    }
}
