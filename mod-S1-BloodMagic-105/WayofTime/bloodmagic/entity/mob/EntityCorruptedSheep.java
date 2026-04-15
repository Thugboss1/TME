// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.mob;

import com.google.common.collect.Maps;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import java.util.Random;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import com.google.common.base.Predicate;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAISwimming;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraft.world.World;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import WayofTime.bloodmagic.entity.ai.EntityAIProtectAlly;
import WayofTime.bloodmagic.entity.ai.EntityAIEatAndCorruptBlock;
import net.minecraft.item.EnumDyeColor;
import java.util.Map;
import net.minecraft.network.datasync.DataParameter;
import net.minecraftforge.common.IShearable;

public class EntityCorruptedSheep extends EntityAspectedDemonBase implements IShearable
{
    private static final DataParameter<Byte> DYE_COLOR;
    private static final Map<EnumDyeColor, float[]> DYE_TO_RGB;
    public static int maxProtectionCooldown;
    private final int attackPriority = 3;
    public int protectionCooldown;
    private int sheepTimer;
    private int castTimer;
    private EntityAIEatAndCorruptBlock entityAIEatGrass;
    private EntityAIProtectAlly entityAIProtectAlly;
    private EntityAIAttackMelee aiAttackOnCollide;
    
    public EntityCorruptedSheep(final World world) {
        this(world, EnumDemonWillType.DEFAULT);
    }
    
    public EntityCorruptedSheep(final World world, final EnumDemonWillType type) {
        super(world);
        this.protectionCooldown = 0;
        this.castTimer = 0;
        this.func_70105_a(0.9f, 1.3f);
        this.setType(type);
    }
    
    protected void func_184651_r() {
        this.entityAIEatGrass = new EntityAIEatAndCorruptBlock(this);
        this.entityAIProtectAlly = new EntityAIProtectAlly(this);
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)this.entityAIProtectAlly);
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)this.entityAIEatGrass);
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIWander((EntityCreature)this, 1.0));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityPlayer.class, 6.0f));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityPlayer.class, true));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityLivingBase.class, 10, true, false, (Predicate)new TeamAttackPredicate(this)));
    }
    
    public void setCombatTask() {
        if (this.aiAttackOnCollide != null) {
            this.field_70714_bg.func_85156_a((EntityAIBase)this.aiAttackOnCollide);
        }
        this.aiAttackOnCollide = new EntityAIAttackMelee((EntityCreature)this, this.getBaseSprintModifier(this.getType()), false);
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)this.aiAttackOnCollide);
    }
    
    protected void func_70619_bc() {
        this.sheepTimer = this.entityAIEatGrass.getEatingGrassTimer();
        this.castTimer = this.entityAIProtectAlly.getCastTimer();
        super.func_70619_bc();
    }
    
    public void func_70636_d() {
        if (this.func_130014_f_().field_72995_K) {
            this.sheepTimer = Math.max(0, this.sheepTimer - 1);
            this.castTimer = Math.max(0, this.castTimer - 1);
            if (this.castTimer == 70) {
                this.func_184185_a(this.getHurtSound(), this.func_70599_aP() * 2.0f, this.func_70647_i());
            }
        }
        this.protectionCooldown = Math.max(0, this.protectionCooldown - 1);
        super.func_70636_d();
    }
    
    public boolean canProtectAlly(final EntityLivingBase entity) {
        return this.protectionCooldown <= 0 && entity.func_110143_aJ() < entity.func_110138_aP() && !entity.func_70644_a(MobEffects.field_76429_m);
    }
    
    public boolean applyProtectionToAlly(final EntityLivingBase entity) {
        if (this.canProtectAlly(entity)) {
            entity.func_70690_d(new PotionEffect(MobEffects.field_76429_m, 400, 3));
            this.protectionCooldown = EntityCorruptedSheep.maxProtectionCooldown;
        }
        return false;
    }
    
    @Override
    public double getBaseHP(final EnumDemonWillType type) {
        return super.getBaseHP(type) * 0.75;
    }
    
    @Override
    public double getBaseMeleeDamage(final EnumDemonWillType type) {
        return super.getBaseMeleeDamage(type) * 0.75;
    }
    
    @Override
    public double getBaseSpeed(final EnumDemonWillType type) {
        return super.getBaseSpeed(type);
    }
    
    @Override
    public double getBaseSprintModifier(final EnumDemonWillType type) {
        return super.getBaseSprintModifier(type);
    }
    
    @Override
    public double getBaseKnockbackResist(final EnumDemonWillType type) {
        return super.getBaseKnockbackResist(type) + 0.2;
    }
    
    @Override
    public double getMeleeResist() {
        return 0.2;
    }
    
    @Override
    public double getProjectileResist() {
        return 0.6;
    }
    
    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityCorruptedSheep.DYE_COLOR, (Object)0);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_70103_a(final byte id) {
        if (id == 10) {
            this.sheepTimer = 40;
        }
        else if (id == 53) {
            this.castTimer = 100;
        }
        else {
            super.func_70103_a(id);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public float getHeadRotationPointY(final float partialTick) {
        return (this.sheepTimer <= 0) ? 0.0f : ((this.sheepTimer >= 4 && this.sheepTimer <= 36) ? 1.0f : ((this.sheepTimer < 4) ? ((this.sheepTimer - partialTick) / 4.0f) : (-(this.sheepTimer - 40 - partialTick) / 4.0f)));
    }
    
    @SideOnly(Side.CLIENT)
    public float getHeadRotationAngleX(final float partialTick) {
        if (this.sheepTimer > 4 && this.sheepTimer <= 36) {
            final float f = (this.sheepTimer - 4 - partialTick) / 32.0f;
            return 0.62831855f + 0.2199115f * MathHelper.func_76126_a(f * 28.7f);
        }
        return (this.sheepTimer > 0) ? 0.62831855f : (this.field_70125_A * 0.017453292f);
    }
    
    @Override
    public void func_70014_b(final NBTTagCompound tag) {
        super.func_70014_b(tag);
        tag.func_74757_a("Sheared", this.getSheared());
        tag.func_74774_a("Color", (byte)this.getFleeceColor().func_176765_a());
        tag.func_74768_a("protection", this.protectionCooldown);
    }
    
    @Override
    public void func_70037_a(final NBTTagCompound tag) {
        super.func_70037_a(tag);
        this.setSheared(tag.func_74767_n("Sheared"));
        this.setFleeceColor(EnumDyeColor.func_176764_b((int)tag.func_74771_c("Color")));
        this.protectionCooldown = tag.func_74762_e("protection");
    }
    
    protected SoundEvent func_184639_G() {
        return SoundEvents.field_187757_eG;
    }
    
    protected SoundEvent getHurtSound() {
        return SoundEvents.field_187761_eI;
    }
    
    protected SoundEvent func_184615_bR() {
        return SoundEvents.field_187759_eH;
    }
    
    protected float func_70647_i() {
        return super.func_70647_i() * 0.5f;
    }
    
    protected void func_180429_a(final BlockPos pos, final Block blockIn) {
        this.func_184185_a(SoundEvents.field_187765_eK, 0.15f, 1.0f);
    }
    
    public EnumDyeColor getFleeceColor() {
        return EnumDyeColor.func_176764_b((byte)this.field_70180_af.func_187225_a((DataParameter)EntityCorruptedSheep.DYE_COLOR) & 0xF);
    }
    
    public void setFleeceColor(final EnumDyeColor color) {
        final byte b0 = (byte)this.field_70180_af.func_187225_a((DataParameter)EntityCorruptedSheep.DYE_COLOR);
        this.field_70180_af.func_187227_b((DataParameter)EntityCorruptedSheep.DYE_COLOR, (Object)(byte)((b0 & 0xF0) | (color.func_176765_a() & 0xF)));
    }
    
    public boolean getSheared() {
        return ((byte)this.field_70180_af.func_187225_a((DataParameter)EntityCorruptedSheep.DYE_COLOR) & 0x10) != 0x0;
    }
    
    public void setSheared(final boolean sheared) {
        final byte b0 = (byte)this.field_70180_af.func_187225_a((DataParameter)EntityCorruptedSheep.DYE_COLOR);
        if (sheared) {
            this.field_70180_af.func_187227_b((DataParameter)EntityCorruptedSheep.DYE_COLOR, (Object)(byte)(b0 | 0x10));
        }
        else {
            this.field_70180_af.func_187227_b((DataParameter)EntityCorruptedSheep.DYE_COLOR, (Object)(byte)(b0 & 0xFFFFFFEF));
        }
    }
    
    public void func_70615_aA() {
        this.setSheared(false);
        if (this.func_70631_g_()) {
            this.func_70691_i(3.0f);
        }
    }
    
    public IEntityLivingData func_180482_a(final DifficultyInstance difficulty, @Nullable IEntityLivingData livingdata) {
        livingdata = super.func_180482_a(difficulty, livingdata);
        this.setFleeceColor(getRandomSheepColor(this.func_130014_f_().field_73012_v));
        return livingdata;
    }
    
    public float func_70047_e() {
        return 0.95f * this.field_70131_O;
    }
    
    public boolean isShearable(final ItemStack item, final IBlockAccess world, final BlockPos pos) {
        return !this.getSheared() && !this.func_70631_g_();
    }
    
    public List<ItemStack> onSheared(final ItemStack item, final IBlockAccess world, final BlockPos pos, final int fortune) {
        this.setSheared(true);
        final int i = 1 + this.field_70146_Z.nextInt(3);
        final List<ItemStack> ret = new ArrayList<ItemStack>();
        for (int j = 0; j < i; ++j) {
            ret.add(new ItemStack(Item.func_150898_a(Blocks.field_150325_L), 1, this.getFleeceColor().func_176765_a()));
        }
        this.func_184185_a(SoundEvents.field_187763_eJ, 1.0f, 1.0f);
        return ret;
    }
    
    public int getCastTimer() {
        return this.castTimer;
    }
    
    public static float[] getDyeRgb(final EnumDyeColor dyeColor) {
        return EntityCorruptedSheep.DYE_TO_RGB.get(dyeColor);
    }
    
    public static EnumDyeColor getRandomSheepColor(final Random random) {
        final int i = random.nextInt(100);
        return (i < 5) ? EnumDyeColor.BLACK : ((i < 10) ? EnumDyeColor.GRAY : ((i < 15) ? EnumDyeColor.SILVER : ((i < 18) ? EnumDyeColor.BROWN : ((random.nextInt(500) == 0) ? EnumDyeColor.PINK : EnumDyeColor.WHITE))));
    }
    
    static {
        DYE_COLOR = EntityDataManager.func_187226_a((Class)EntityCorruptedSheep.class, DataSerializers.field_187191_a);
        DYE_TO_RGB = Maps.newEnumMap((Class)EnumDyeColor.class);
        EntityCorruptedSheep.maxProtectionCooldown = 1800;
        EntityCorruptedSheep.DYE_TO_RGB.put(EnumDyeColor.WHITE, new float[] { 1.0f, 1.0f, 1.0f });
        EntityCorruptedSheep.DYE_TO_RGB.put(EnumDyeColor.ORANGE, new float[] { 0.85f, 0.5f, 0.2f });
        EntityCorruptedSheep.DYE_TO_RGB.put(EnumDyeColor.MAGENTA, new float[] { 0.7f, 0.3f, 0.85f });
        EntityCorruptedSheep.DYE_TO_RGB.put(EnumDyeColor.LIGHT_BLUE, new float[] { 0.4f, 0.6f, 0.85f });
        EntityCorruptedSheep.DYE_TO_RGB.put(EnumDyeColor.YELLOW, new float[] { 0.9f, 0.9f, 0.2f });
        EntityCorruptedSheep.DYE_TO_RGB.put(EnumDyeColor.LIME, new float[] { 0.5f, 0.8f, 0.1f });
        EntityCorruptedSheep.DYE_TO_RGB.put(EnumDyeColor.PINK, new float[] { 0.95f, 0.5f, 0.65f });
        EntityCorruptedSheep.DYE_TO_RGB.put(EnumDyeColor.GRAY, new float[] { 0.3f, 0.3f, 0.3f });
        EntityCorruptedSheep.DYE_TO_RGB.put(EnumDyeColor.SILVER, new float[] { 0.6f, 0.6f, 0.6f });
        EntityCorruptedSheep.DYE_TO_RGB.put(EnumDyeColor.CYAN, new float[] { 0.3f, 0.5f, 0.6f });
        EntityCorruptedSheep.DYE_TO_RGB.put(EnumDyeColor.PURPLE, new float[] { 0.5f, 0.25f, 0.7f });
        EntityCorruptedSheep.DYE_TO_RGB.put(EnumDyeColor.BLUE, new float[] { 0.2f, 0.3f, 0.7f });
        EntityCorruptedSheep.DYE_TO_RGB.put(EnumDyeColor.BROWN, new float[] { 0.4f, 0.3f, 0.2f });
        EntityCorruptedSheep.DYE_TO_RGB.put(EnumDyeColor.GREEN, new float[] { 0.4f, 0.5f, 0.2f });
        EntityCorruptedSheep.DYE_TO_RGB.put(EnumDyeColor.RED, new float[] { 0.6f, 0.2f, 0.2f });
        EntityCorruptedSheep.DYE_TO_RGB.put(EnumDyeColor.BLACK, new float[] { 0.1f, 0.1f, 0.1f });
    }
}
