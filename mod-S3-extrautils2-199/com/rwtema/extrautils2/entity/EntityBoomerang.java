// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.entity;

import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import com.rwtema.extrautils2.ExtraUtils2;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.items.ItemHandlerHelper;
import java.util.Random;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.RayTraceResult;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketChangeGameState;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.potion.PotionUtils;
import com.rwtema.extrautils2.utils.helpers.WorldHelper;
import net.minecraftforge.common.IShearable;
import net.minecraftforge.common.IPlantable;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraft.world.WorldServer;
import net.minecraft.init.Blocks;
import java.util.Collection;
import com.google.common.collect.Iterables;
import net.minecraft.util.math.BlockPos;
import java.util.HashSet;
import com.rwtema.extrautils2.compatibility.EntityCompat;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import com.rwtema.extrautils2.enchants.BoomerangEnchantment;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.nbt.NBTBase;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.Vec3d;
import com.rwtema.extrautils2.items.ItemBoomerang;
import net.minecraft.util.math.MathHelper;
import com.rwtema.extrautils2.utils.helpers.PlayerHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import java.util.UUID;
import com.rwtema.extrautils2.compatibility.DataWatcherItemStack;
import net.minecraft.util.math.Rotations;
import net.minecraft.network.datasync.DataParameter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import net.minecraft.entity.IProjectile;
import net.minecraftforge.fml.common.registry.IEntityAdditionalSpawnData;
import net.minecraft.entity.Entity;

public class EntityBoomerang extends Entity implements IEntityAdditionalSpawnData, IProjectile
{
    public static final WeakHashMap<Object, WeakReference<EntityBoomerang>> boomerangOwners;
    public static final WeakHashMap<Object, WeakReference<EntityBoomerang>> boomerangOwnersClient;
    private static final DataParameter<Byte> DATAWATCHER_OUT_FLAG;
    private static final DataParameter<Rotations> DATAWATCHER_HOME;
    private static final DataParameter<Integer> DATAWATCHER_OWNER_ID;
    private static final DataWatcherItemStack.Wrapper DATAWATCHER_STACK;
    int flyTime;
    int potionColor;
    UUID owner;
    
    public EntityBoomerang(final World worldIn) {
        super(worldIn);
        this.potionColor = 0;
        this.owner = null;
        this.func_70105_a(0.5f, 0.5f);
        this.field_70145_X = true;
    }
    
    public EntityBoomerang(final World worldIn, final double x, final double y, final double z, final ItemStack stack, final Object owner) {
        this(worldIn);
        this.func_70012_b(x, y, z, 0.0f, 0.0f);
        this.setHome((float)this.field_70165_t, (float)this.field_70163_u, (float)this.field_70161_v);
        DataWatcherItemStack.setStack(this.field_70180_af, stack, EntityBoomerang.DATAWATCHER_STACK);
        if (owner != null) {
            getBoomerangOwners(worldIn).put(owner, new WeakReference<EntityBoomerang>(this));
        }
    }
    
    public EntityBoomerang(final World worldIn, final EntityLivingBase shooter, final ItemStack stack) {
        this(worldIn);
        DataWatcherItemStack.setStack(this.field_70180_af, stack, EntityBoomerang.DATAWATCHER_STACK);
        if (!(shooter instanceof EntityPlayer) || PlayerHelper.isPlayerReal((EntityPlayer)shooter)) {
            this.owner = shooter.func_110124_au();
        }
        if (worldIn.field_72995_K) {
            EntityBoomerang.boomerangOwnersClient.put(shooter, new WeakReference<EntityBoomerang>(this));
        }
        else {
            EntityBoomerang.boomerangOwners.put(shooter, new WeakReference<EntityBoomerang>(this));
        }
        final Vec3d eyeVec = this.getEyeVec((Entity)shooter);
        this.func_70012_b(eyeVec.field_72450_a, eyeVec.field_72448_b, eyeVec.field_72449_c, shooter.field_70177_z, shooter.field_70125_A);
        this.field_70159_w = -MathHelper.func_76126_a(this.field_70177_z / 180.0f * 3.1415927f) * MathHelper.func_76134_b(this.field_70125_A / 180.0f * 3.1415927f);
        this.field_70179_y = MathHelper.func_76134_b(this.field_70177_z / 180.0f * 3.1415927f) * MathHelper.func_76134_b(this.field_70125_A / 180.0f * 3.1415927f);
        this.field_70181_x = -MathHelper.func_76126_a(this.field_70125_A / 180.0f * 3.1415927f);
        this.func_70186_c(this.field_70159_w, this.field_70181_x, this.field_70179_y, 1.25f * (1.0f + 0.3f * this.getEnchantmentLevel(ItemBoomerang.SPEED)), 0.0f);
        this.setHome((float)eyeVec.field_72450_a, (float)eyeVec.field_72448_b, (float)eyeVec.field_72449_c);
    }
    
    public static WeakHashMap<Object, WeakReference<EntityBoomerang>> getBoomerangOwners(final World worldIn) {
        return worldIn.field_72995_K ? EntityBoomerang.boomerangOwnersClient : EntityBoomerang.boomerangOwners;
    }
    
    public void func_70186_c(double x, double y, double z, final float velocity, final float inaccuracy) {
        final float f = MathHelper.func_76133_a(x * x + y * y + z * z);
        x /= f;
        y /= f;
        z /= f;
        x += this.field_70146_Z.nextGaussian() * (this.field_70146_Z.nextBoolean() ? -1 : 1) * 0.007499999832361937 * inaccuracy;
        y += this.field_70146_Z.nextGaussian() * (this.field_70146_Z.nextBoolean() ? -1 : 1) * 0.007499999832361937 * inaccuracy;
        z += this.field_70146_Z.nextGaussian() * (this.field_70146_Z.nextBoolean() ? -1 : 1) * 0.007499999832361937 * inaccuracy;
        x *= velocity;
        y *= velocity;
        z *= velocity;
        this.field_70159_w = x;
        this.field_70181_x = y;
        this.field_70179_y = z;
        final float f2 = MathHelper.func_76133_a(x * x + z * z);
        final float n = (float)(MathHelper.func_181159_b(x, z) * 180.0 / 3.141592653589793);
        this.field_70177_z = n;
        this.field_70126_B = n;
        final float n2 = (float)(MathHelper.func_181159_b(y, (double)f2) * 180.0 / 3.141592653589793);
        this.field_70125_A = n2;
        this.field_70127_C = n2;
    }
    
    public void setHome(final float x, final float y, final float z) {
        this.field_70180_af.func_187227_b((DataParameter)EntityBoomerang.DATAWATCHER_HOME, (Object)new Rotations(x, y, z));
    }
    
    public Vec3d getHome() {
        final Rotations rotations = (Rotations)this.field_70180_af.func_187225_a((DataParameter)EntityBoomerang.DATAWATCHER_HOME);
        return new Vec3d((double)rotations.func_179415_b(), (double)rotations.func_179416_c(), (double)rotations.func_179413_d());
    }
    
    @SideOnly(Side.CLIENT)
    public void func_70016_h(final double x, final double y, final double z) {
        this.field_70159_w = x;
        this.field_70181_x = y;
        this.field_70179_y = z;
        if (this.field_70127_C == 0.0f && this.field_70126_B == 0.0f) {
            final float f = MathHelper.func_76133_a(x * x + z * z);
            final float n = (float)(MathHelper.func_181159_b(x, z) * 180.0 / 3.141592653589793);
            this.field_70177_z = n;
            this.field_70126_B = n;
            final float n2 = (float)(MathHelper.func_181159_b(y, (double)f) * 180.0 / 3.141592653589793);
            this.field_70125_A = n2;
            this.field_70127_C = n2;
            this.field_70127_C = this.field_70125_A;
            this.field_70126_B = this.field_70177_z;
            this.func_70012_b(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70177_z, this.field_70125_A);
        }
    }
    
    protected void func_70088_a() {
        this.field_70180_af.func_187214_a((DataParameter)EntityBoomerang.DATAWATCHER_OUT_FLAG, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityBoomerang.DATAWATCHER_HOME, (Object)new Rotations(0.0f, 0.0f, 0.0f));
        this.field_70180_af.func_187214_a((DataParameter)EntityBoomerang.DATAWATCHER_OWNER_ID, (Object)(-1));
        DataWatcherItemStack.register(this.field_70180_af, EntityBoomerang.DATAWATCHER_STACK);
    }
    
    protected void func_70037_a(@Nonnull final NBTTagCompound tag) {
        if (tag.func_74764_b("Target_UUIDL")) {
            this.owner = new UUID(tag.func_74763_f("Target_UUIDU"), tag.func_74763_f("Target_UUIDL"));
        }
        else {
            this.owner = null;
        }
        tag.func_74774_a("OutFlag", (byte)this.field_70180_af.func_187225_a((DataParameter)EntityBoomerang.DATAWATCHER_OUT_FLAG));
        tag.func_74782_a("Home", (NBTBase)((Rotations)this.field_70180_af.func_187225_a((DataParameter)EntityBoomerang.DATAWATCHER_HOME)).func_179414_a());
        tag.func_74768_a("Owner", (int)this.field_70180_af.func_187225_a((DataParameter)EntityBoomerang.DATAWATCHER_OWNER_ID));
        final ItemStack stack = DataWatcherItemStack.getStack(this.field_70180_af, EntityBoomerang.DATAWATCHER_STACK);
        if (!StackHelper.isNonNull(stack)) {
            final NBTTagCompound t = new NBTTagCompound();
            stack.func_77955_b(t);
            tag.func_74782_a("Stack", (NBTBase)t);
        }
    }
    
    protected void func_70014_b(@Nonnull final NBTTagCompound tag) {
        if (this.owner != null) {
            tag.func_74772_a("Target_UUIDL", this.owner.getLeastSignificantBits());
            tag.func_74772_a("Target_UUIDU", this.owner.getMostSignificantBits());
        }
        this.field_70180_af.func_187227_b((DataParameter)EntityBoomerang.DATAWATCHER_OUT_FLAG, (Object)tag.func_74771_c("OutFlag"));
        this.field_70180_af.func_187227_b((DataParameter)EntityBoomerang.DATAWATCHER_HOME, (Object)new Rotations(tag.func_150295_c("Home", 3)));
        this.field_70180_af.func_187227_b((DataParameter)EntityBoomerang.DATAWATCHER_OWNER_ID, (Object)tag.func_74762_e("Owner"));
        DataWatcherItemStack.setStack(this.field_70180_af, StackHelper.loadFromNBT(tag.func_74775_l("Stack")), EntityBoomerang.DATAWATCHER_STACK);
    }
    
    public int getEnchantmentLevel(final BoomerangEnchantment enchantment) {
        final ItemStack stack = DataWatcherItemStack.getStack(this.field_70180_af, EntityBoomerang.DATAWATCHER_STACK);
        return StackHelper.isNonNull(stack) ? EnchantmentHelper.func_77506_a((Enchantment)enchantment, stack) : 0;
    }
    
    public boolean func_180427_aV() {
        return true;
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        final Entity owner = this.getOwner();
        final boolean isRemote = this.field_70170_p.field_72995_K;
        final Vec3d dest = this.calcTargetVec();
        ++this.flyTime;
        boolean returning = (byte)this.field_70180_af.func_187225_a((DataParameter)EntityBoomerang.DATAWATCHER_OUT_FLAG) != 0;
        Vec3d destDiff = dest.func_178786_a(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        final float d = MathHelper.func_76133_a(destDiff.field_72450_a * destDiff.field_72450_a + destDiff.field_72448_b * destDiff.field_72448_b + destDiff.field_72449_c * destDiff.field_72449_c);
        destDiff = destDiff.func_72432_b();
        double acceleration = this.flyTime * 0.001 + (returning ? 0.05 : 0.0);
        if (returning) {
            acceleration *= 1 + this.getEnchantmentLevel(ItemBoomerang.SPEED);
        }
        if ((d < 1.0E-4 && this.flyTime > 25) || acceleration > 1.0) {
            this.setMeDead();
            return;
        }
        this.field_70159_w *= 1.0 - acceleration;
        this.field_70181_x *= 1.0 - acceleration;
        this.field_70179_y *= 1.0 - acceleration;
        this.field_70159_w += destDiff.field_72450_a * acceleration;
        this.field_70181_x += destDiff.field_72448_b * acceleration;
        this.field_70179_y += destDiff.field_72449_c * acceleration;
        final float f = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
        this.field_70177_z = (float)(MathHelper.func_181159_b(this.field_70159_w, this.field_70179_y) * 180.0 / 3.141592653589793);
        this.field_70125_A = (float)(MathHelper.func_181159_b(this.field_70181_x, (double)f) * 180.0 / 3.141592653589793);
        if ((this.flyTime > 5 || returning) && MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y) >= d) {
            this.func_70012_b(dest.field_72450_a, dest.field_72448_b, dest.field_72449_c, this.field_70177_z, this.field_70125_A);
            this.setMeDead();
            return;
        }
        if (this.field_70170_p.field_72995_K) {
            EntityCompat.move(this, this.field_70159_w, this.field_70181_x, this.field_70179_y);
        }
        else {
            final HashSet<BlockPos> prevPosSet = new HashSet<BlockPos>();
            if (this.flyTime > 1) {
                Iterables.addAll((Collection)prevPosSet, (Iterable)this.getNeighbourBlocks());
            }
            EntityCompat.move(this, this.field_70159_w, this.field_70181_x, this.field_70179_y);
            for (final BlockPos newPos : this.getNeighbourBlocks()) {
                if (prevPosSet.contains(newPos)) {
                    continue;
                }
                final IBlockState blockState = this.field_70170_p.func_180495_p(newPos);
                final Block block = blockState.func_177230_c();
                if (block == Blocks.field_150430_aB || block == Blocks.field_150471_bO || block == Blocks.field_150442_at) {
                    CompatHelper.activateBlock(block, this.field_70170_p, newPos, blockState, (EntityPlayer)FakePlayerFactory.getMinecraft((WorldServer)this.field_70170_p), EnumHand.MAIN_HAND, null, EnumFacing.DOWN, 0.0f, 0.0f, 0.0f);
                }
                if (this.getEnchantmentLevel(ItemBoomerang.DIGGING) <= 0 || (!(block instanceof IPlantable) && !(block instanceof IShearable))) {
                    continue;
                }
                block.func_176226_b(this.field_70170_p, newPos, blockState, 0);
                this.field_70170_p.func_180501_a(newPos, Blocks.field_150350_a.func_176223_P(), 3);
                WorldHelper.markBlockForUpdate(this.field_70170_p, newPos);
            }
        }
        final ItemStack potionStack = DataWatcherItemStack.getStack(this.field_70180_af, EntityBoomerang.DATAWATCHER_STACK);
        if (isRemote && !returning) {
            if (this.potionColor == -1) {
                if (StackHelper.isNonNull(potionStack)) {
                    final List<PotionEffect> effectsFromStack = PotionUtils.func_185189_a(potionStack);
                    if (effectsFromStack.isEmpty()) {
                        this.potionColor = 0;
                    }
                    else {
                        this.potionColor = PotionUtils.func_185181_a((Collection)effectsFromStack);
                    }
                }
                else {
                    this.potionColor = 0;
                }
            }
            final double dx = this.field_70165_t - this.field_70169_q;
            final double dy = this.field_70163_u - this.field_70167_r;
            final double dz = this.field_70161_v - this.field_70166_s;
            for (int k = 0; k < 4; ++k) {
                final double t = k / 4.0;
                this.field_70170_p.func_175688_a(EnumParticleTypes.CRIT, this.field_70165_t + dx * t, this.field_70163_u + dy * t, this.field_70161_v + dz * t, -dx, -dy + 0.2, -dz, new int[0]);
            }
            if (this.potionColor != 0) {
                final double d2 = (this.potionColor >> 16 & 0xFF) / 255.0;
                final double d3 = (this.potionColor >> 8 & 0xFF) / 255.0;
                final double d4 = (this.potionColor & 0xFF) / 255.0;
                for (int j = 0; j < 3; ++j) {
                    final double t2 = j / 3.0;
                    this.field_70170_p.func_175688_a(EnumParticleTypes.SPELL_MOB, this.field_70165_t + dx * t2, this.field_70163_u + dy * t2, this.field_70161_v + dz * t2, d2, d3, d4, new int[0]);
                }
            }
        }
        final Vec3d startVec = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        final Vec3d endVec = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
        final RayTraceResult movingobjectposition = this.field_70170_p.func_147447_a(startVec, endVec, false, true, false);
        if (!isRemote) {
            Entity entity = null;
            final List<Entity> list = this.field_70170_p.func_72839_b((Entity)this, this.func_174813_aQ().func_72317_d(this.field_70159_w, this.field_70181_x, this.field_70179_y).func_72314_b(1.0, 1.0, 1.0));
            double d5 = -1.0;
            for (final Entity e : list) {
                if (e instanceof EntityItem || e instanceof EntityXPOrb) {
                    if (e.func_184187_bx() != null) {
                        continue;
                    }
                    this.addItem(e);
                }
                else {
                    if (returning) {
                        continue;
                    }
                    if (!e.func_70067_L() || this.isOwner(e)) {
                        continue;
                    }
                    if (e instanceof EntityPlayer) {
                        final EntityPlayer entityplayer = (EntityPlayer)e;
                        if (entityplayer.field_71075_bZ.field_75102_a) {
                            continue;
                        }
                        if (owner instanceof EntityPlayer && !((EntityPlayer)owner).func_96122_a(entityplayer)) {
                            continue;
                        }
                    }
                    final float f2 = 0.3f;
                    final AxisAlignedBB axisAlignedBB = e.func_174813_aQ().func_72314_b((double)f2, (double)f2, (double)f2);
                    final RayTraceResult mop = axisAlignedBB.func_72327_a(startVec, endVec);
                    if (mop == null) {
                        continue;
                    }
                    final double d6 = startVec.func_72436_e(mop.field_72307_f);
                    if (d6 >= d5 && d5 != -1.0) {
                        continue;
                    }
                    entity = e;
                    d5 = d6;
                }
            }
            if (!returning && entity != null && entity.func_70097_a((DamageSource)new DamageSourceBoomerang(this, owner), 4.0f + 4 * this.getEnchantmentLevel(ItemBoomerang.SHARPNESS)) && entity instanceof EntityLivingBase && !(entity instanceof EntityEnderman)) {
                final double field_70159_w = 0.0;
                this.field_70179_y = field_70159_w;
                this.field_70181_x = field_70159_w;
                this.field_70159_w = field_70159_w;
                this.field_70180_af.func_187227_b((DataParameter)EntityBoomerang.DATAWATCHER_OUT_FLAG, (Object)1);
                returning = true;
                final EntityLivingBase entitylivingbase = (EntityLivingBase)entity;
                if (owner instanceof EntityLivingBase) {
                    EnchantmentHelper.func_151384_a(entitylivingbase, owner);
                    EnchantmentHelper.func_151385_b((EntityLivingBase)owner, (Entity)entitylivingbase);
                }
                if (StackHelper.isNonNull(potionStack)) {
                    final List<PotionEffect> potionEffects = PotionUtils.func_185189_a(potionStack);
                    for (final PotionEffect potionEffect : potionEffects) {
                        if (potionEffect.func_188419_a().func_76403_b()) {
                            potionEffect.func_188419_a().func_180793_a((Entity)this, owner, entitylivingbase, potionEffect.func_76458_c(), 0.25);
                        }
                        else {
                            entitylivingbase.func_70690_d(new PotionEffect(potionEffect.func_188419_a(), potionEffect.func_76459_b() / 8, potionEffect.func_76458_c(), potionEffect.func_82720_e(), potionEffect.func_188418_e()));
                        }
                    }
                }
                final int boom = this.getEnchantmentLevel(ItemBoomerang.EXPLODE);
                if (boom > 0) {
                    this.field_70170_p.func_72876_a(owner, this.field_70165_t, this.field_70163_u, this.field_70161_v, (float)boom, false);
                }
                final int flame = this.getEnchantmentLevel(ItemBoomerang.FLAMING);
                if (flame > 0) {
                    entity.func_70015_d(5);
                }
                if (owner != null && entity != owner && entity instanceof EntityPlayer && owner instanceof EntityPlayerMP) {
                    ((EntityPlayerMP)owner).field_71135_a.func_147359_a((Packet)new SPacketChangeGameState(6, 0.0f));
                }
            }
        }
        if (movingobjectposition != null) {
            final double field_70159_w2 = 0.0;
            this.field_70179_y = field_70159_w2;
            this.field_70181_x = field_70159_w2;
            this.field_70159_w = field_70159_w2;
            this.field_70180_af.func_187227_b((DataParameter)EntityBoomerang.DATAWATCHER_OUT_FLAG, (Object)1);
            if (!returning && !this.field_70170_p.field_72995_K) {
                final int boom2 = this.getEnchantmentLevel(ItemBoomerang.EXPLODE);
                if (boom2 > 0) {
                    final Random rand = this.field_70170_p.field_73012_v;
                    this.field_70170_p.func_72876_a((Entity)this, this.field_70165_t + rand.nextGaussian() * 0.1, this.field_70163_u + rand.nextGaussian() * 0.1, this.field_70161_v + rand.nextGaussian() * 0.1, (float)boom2, false);
                }
            }
        }
    }
    
    public void addItem(final Entity entity) {
        if (this.field_70128_L || entity == null || entity.field_70128_L) {
            return;
        }
        final EntityItem entityItem = (entity instanceof EntityItem) ? entity : null;
        final EntityXPOrb xp = (entity instanceof EntityXPOrb) ? entity : null;
        for (final Entity checkEntity : this.func_184188_bt()) {
            if (entityItem != null && checkEntity instanceof EntityItem && this.combine(entityItem, (EntityItem)checkEntity)) {
                this.field_70170_p.func_72900_e((Entity)entityItem);
                return;
            }
            if (xp != null && checkEntity instanceof EntityXPOrb) {
                final EntityXPOrb entityXPOrb = (EntityXPOrb)checkEntity;
                entityXPOrb.field_70530_e += xp.field_70530_e;
                this.field_70170_p.func_72900_e((Entity)xp);
                return;
            }
        }
        entity.func_184220_m((Entity)this);
    }
    
    public boolean combine(final EntityItem adding, final EntityItem current) {
        if (adding == current) {
            return true;
        }
        if (!adding.func_70089_S() || !current.func_70089_S()) {
            return true;
        }
        final ItemStack addingStack = adding.func_92059_d();
        final ItemStack currentStack = current.func_92059_d();
        if (StackHelper.isNull(addingStack) || StackHelper.isNull(currentStack)) {
            return true;
        }
        if (!ItemHandlerHelper.canItemStacksStack(addingStack, currentStack)) {
            return false;
        }
        final int allowedAmount = currentStack.func_77976_d() - StackHelper.getStacksize(currentStack);
        if (allowedAmount == 0) {
            return false;
        }
        final int toAdd = StackHelper.getStacksize(addingStack);
        if (toAdd <= allowedAmount) {
            StackHelper.decrease(addingStack, toAdd);
            adding.func_92058_a(addingStack);
            StackHelper.increase(currentStack, toAdd);
            current.func_92058_a(currentStack);
            return true;
        }
        StackHelper.decrease(addingStack, allowedAmount);
        adding.func_92058_a(addingStack);
        StackHelper.increase(currentStack, allowedAmount);
        current.func_92058_a(currentStack);
        return false;
    }
    
    public void setMeDead() {
        final double field_70159_w = 0.0;
        this.field_70179_y = field_70159_w;
        this.field_70181_x = field_70159_w;
        this.field_70159_w = field_70159_w;
        this.func_184226_ay();
        if (this.func_184187_bx() != null) {
            this.func_184210_p();
        }
        this.field_70170_p.func_72900_e((Entity)this);
    }
    
    @Nonnull
    public Iterable<BlockPos> getNeighbourBlocks() {
        final AxisAlignedBB expand = this.func_174813_aQ();
        return BlockPos.func_177980_a(new BlockPos(MathHelper.func_76128_c(expand.field_72340_a), MathHelper.func_76128_c(expand.field_72338_b), MathHelper.func_76128_c(expand.field_72339_c)), new BlockPos(MathHelper.func_76143_f(expand.field_72336_d), MathHelper.func_76143_f(expand.field_72337_e), MathHelper.func_76143_f(expand.field_72334_f)));
    }
    
    public boolean isOwner(final Entity entity) {
        if (this.field_70170_p.field_72995_K) {
            final int i = (int)this.field_70180_af.func_187225_a((DataParameter)EntityBoomerang.DATAWATCHER_OWNER_ID);
            return entity.func_145782_y() == i;
        }
        return this.owner != null && this.owner.equals(entity.func_110124_au());
    }
    
    public Entity getOwner() {
        Entity entity;
        WeakHashMap<Object, WeakReference<EntityBoomerang>> boomerangOwners;
        if (this.field_70170_p.field_72995_K) {
            final int i = (int)this.field_70180_af.func_187225_a((DataParameter)EntityBoomerang.DATAWATCHER_OWNER_ID);
            entity = this.field_70170_p.func_73045_a(i);
            boomerangOwners = EntityBoomerang.boomerangOwnersClient;
        }
        else {
            if (this.owner == null) {
                return null;
            }
            entity = ((WorldServer)this.field_70170_p).func_175733_a(this.owner);
            boomerangOwners = EntityBoomerang.boomerangOwners;
        }
        if (entity != null) {
            final WeakReference<EntityBoomerang> reference = boomerangOwners.get(entity);
            if (reference == null || reference.get() == null) {
                boomerangOwners.put(entity, new WeakReference<EntityBoomerang>(this));
            }
        }
        return entity;
    }
    
    public void func_70106_y() {
        super.func_70106_y();
        if (this.field_70170_p.field_72995_K) {
            EntityBoomerang.boomerangOwnersClient.remove(this.getOwner());
        }
        else {
            EntityBoomerang.boomerangOwners.remove(this.getOwner());
        }
    }
    
    public Vec3d calcTargetVec() {
        if (this.field_70170_p.field_72995_K) {
            final int i = (int)this.field_70180_af.func_187225_a((DataParameter)EntityBoomerang.DATAWATCHER_OWNER_ID);
            if (i != -1) {
                final Entity entity = this.field_70170_p.func_73045_a(i);
                if (entity != null) {
                    return this.getEyeVec(entity);
                }
            }
        }
        else {
            if (this.owner != null) {
                final Entity entity2 = ((WorldServer)this.field_70170_p).func_175733_a(this.owner);
                if (entity2 != null) {
                    this.field_70180_af.func_187227_b((DataParameter)EntityBoomerang.DATAWATCHER_OWNER_ID, (Object)entity2.func_145782_y());
                    final Vec3d eyeVec = this.getEyeVec(entity2);
                    this.setHome((float)eyeVec.field_72450_a, (float)eyeVec.field_72448_b, (float)eyeVec.field_72449_c);
                    return eyeVec;
                }
            }
            this.field_70180_af.func_187227_b((DataParameter)EntityBoomerang.DATAWATCHER_OWNER_ID, (Object)(-1));
        }
        return this.getHome();
    }
    
    @Nonnull
    public Vec3d getEyeVec(final Entity entity) {
        return new Vec3d(entity.field_70165_t, entity.field_70163_u + entity.func_70047_e() * 0.8, entity.field_70161_v);
    }
    
    public void writeSpawnData(final ByteBuf buffer) {
        buffer.writeInt(this.flyTime);
    }
    
    public void func_184206_a(final DataParameter<?> key) {
        super.func_184206_a((DataParameter)key);
        if (key == EntityBoomerang.DATAWATCHER_STACK.wrapper) {
            this.potionColor = -1;
        }
    }
    
    public void readSpawnData(final ByteBuf additionalData) {
        this.flyTime = additionalData.readInt();
    }
    
    static {
        boomerangOwners = new WeakHashMap<Object, WeakReference<EntityBoomerang>>();
        boomerangOwnersClient = ExtraUtils2.proxy.nullifyOnServer(new WeakHashMap<Object, WeakReference<EntityBoomerang>>());
        DATAWATCHER_OUT_FLAG = EntityDataManager.func_187226_a((Class)EntityBoomerang.class, DataSerializers.field_187191_a);
        DATAWATCHER_HOME = EntityDataManager.func_187226_a((Class)EntityBoomerang.class, DataSerializers.field_187199_i);
        DATAWATCHER_OWNER_ID = EntityDataManager.func_187226_a((Class)EntityBoomerang.class, DataSerializers.field_187192_b);
        DATAWATCHER_STACK = new DataWatcherItemStack.Wrapper((DataParameter<ItemStack>)EntityDataManager.func_187226_a((Class)EntityBoomerang.class, DataSerializers.field_187196_f));
    }
    
    public class DamageSourceBoomerang extends EntityDamageSourceIndirect
    {
        public DamageSourceBoomerang(final EntityBoomerang indirectEntityIn, final Entity owner) {
            super("boomerang", (Entity)indirectEntityIn, owner);
        }
    }
}
