// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.init.SoundEvents;
import noppes.npcs.entity.data.DataRanged;
import java.util.UUID;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import noppes.npcs.api.constants.PotionEffectType;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.util.DamageSource;
import noppes.npcs.api.event.ProjectileEvent;
import noppes.npcs.api.NpcAPI;
import noppes.npcs.api.entity.IProjectile;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.state.IBlockState;
import noppes.npcs.api.constants.ParticleType;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.init.Blocks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import noppes.npcs.EventHooks;
import net.minecraft.util.math.MathHelper;
import net.minecraft.init.Items;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.ArrayList;
import net.minecraft.world.World;
import noppes.npcs.controllers.ScriptContainer;
import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.projectile.EntityThrowable;

public class EntityProjectile extends EntityThrowable
{
    private static final DataParameter<Boolean> Gravity;
    private static final DataParameter<Boolean> Arrow;
    private static final DataParameter<Boolean> Is3d;
    private static final DataParameter<Boolean> Glows;
    private static final DataParameter<Boolean> Rotating;
    private static final DataParameter<Boolean> Sticks;
    private static final DataParameter<ItemStack> ItemStackThrown;
    private static final DataParameter<Integer> Velocity;
    private static final DataParameter<Integer> Size;
    private static final DataParameter<Integer> Particle;
    private BlockPos tilePos;
    private Block inTile;
    protected boolean field_174854_a;
    private int inData;
    public int field_70191_b;
    public int arrowShake;
    public boolean canBePickedUp;
    public boolean destroyedOnEntityHit;
    private EntityLivingBase thrower;
    private EntityNPCInterface npc;
    private String throwerName;
    private int ticksInGround;
    public int field_70195_i;
    private double accelerationX;
    private double accelerationY;
    private double accelerationZ;
    public float damage;
    public int punch;
    public boolean accelerate;
    public boolean explosiveDamage;
    public int explosiveRadius;
    public int effect;
    public int duration;
    public int amplify;
    public int accuracy;
    public IProjectileCallback callback;
    public List<ScriptContainer> scripts;
    
    public EntityProjectile(final World par1World) {
        super(par1World);
        this.tilePos = BlockPos.field_177992_a;
        this.field_174854_a = false;
        this.inData = 0;
        this.field_70191_b = 0;
        this.arrowShake = 0;
        this.canBePickedUp = false;
        this.destroyedOnEntityHit = true;
        this.throwerName = null;
        this.field_70195_i = 0;
        this.damage = 5.0f;
        this.punch = 0;
        this.accelerate = false;
        this.explosiveDamage = true;
        this.explosiveRadius = 0;
        this.effect = 0;
        this.duration = 5;
        this.amplify = 0;
        this.accuracy = 60;
        this.scripts = new ArrayList<ScriptContainer>();
        this.func_70105_a(0.25f, 0.25f);
    }
    
    protected void func_70088_a() {
        this.field_70180_af.func_187214_a((DataParameter)EntityProjectile.ItemStackThrown, (Object)ItemStack.field_190927_a);
        this.field_70180_af.func_187214_a((DataParameter)EntityProjectile.Velocity, (Object)10);
        this.field_70180_af.func_187214_a((DataParameter)EntityProjectile.Size, (Object)10);
        this.field_70180_af.func_187214_a((DataParameter)EntityProjectile.Particle, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityProjectile.Gravity, (Object)false);
        this.field_70180_af.func_187214_a((DataParameter)EntityProjectile.Glows, (Object)false);
        this.field_70180_af.func_187214_a((DataParameter)EntityProjectile.Arrow, (Object)false);
        this.field_70180_af.func_187214_a((DataParameter)EntityProjectile.Is3d, (Object)false);
        this.field_70180_af.func_187214_a((DataParameter)EntityProjectile.Rotating, (Object)false);
        this.field_70180_af.func_187214_a((DataParameter)EntityProjectile.Sticks, (Object)false);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_70112_a(final double par1) {
        double d1 = this.func_174813_aQ().func_72320_b() * 4.0;
        d1 *= 64.0;
        return par1 < d1 * d1;
    }
    
    public EntityProjectile(final World par1World, final EntityLivingBase par2EntityLiving, final ItemStack item, final boolean isNPC) {
        super(par1World);
        this.tilePos = BlockPos.field_177992_a;
        this.field_174854_a = false;
        this.inData = 0;
        this.field_70191_b = 0;
        this.arrowShake = 0;
        this.canBePickedUp = false;
        this.destroyedOnEntityHit = true;
        this.throwerName = null;
        this.field_70195_i = 0;
        this.damage = 5.0f;
        this.punch = 0;
        this.accelerate = false;
        this.explosiveDamage = true;
        this.explosiveRadius = 0;
        this.effect = 0;
        this.duration = 5;
        this.amplify = 0;
        this.accuracy = 60;
        this.scripts = new ArrayList<ScriptContainer>();
        this.thrower = par2EntityLiving;
        if (this.thrower != null) {
            this.throwerName = this.thrower.func_110124_au().toString();
        }
        this.setThrownItem(item);
        this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.Arrow, (Object)(this.getItem() == Items.field_151032_g));
        this.func_70105_a(this.getSize() / 10.0f, this.getSize() / 10.0f);
        this.func_70012_b(par2EntityLiving.field_70165_t, par2EntityLiving.field_70163_u + par2EntityLiving.func_70047_e(), par2EntityLiving.field_70161_v, par2EntityLiving.field_70177_z, par2EntityLiving.field_70125_A);
        this.field_70165_t -= MathHelper.func_76134_b(this.field_70177_z / 180.0f * 3.1415927f) * 0.1f;
        this.field_70163_u -= 0.10000000149011612;
        this.field_70161_v -= MathHelper.func_76126_a(this.field_70177_z / 180.0f * 3.1415927f) * 0.1f;
        this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        if (isNPC) {
            this.npc = (EntityNPCInterface)this.thrower;
            this.getStatProperties(this.npc.stats.ranged);
        }
    }
    
    public void setThrownItem(final ItemStack item) {
        this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.ItemStackThrown, (Object)item);
    }
    
    public int getSize() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityProjectile.Size);
    }
    
    public void func_70186_c(final double par1, final double par3, final double par5, final float par7, final float par8) {
        final float f2 = MathHelper.func_76133_a(par1 * par1 + par3 * par3 + par5 * par5);
        final float f3 = MathHelper.func_76133_a(par1 * par1 + par5 * par5);
        final float yaw = (float)(Math.atan2(par1, par5) * 180.0 / 3.141592653589793);
        final float pitch = this.hasGravity() ? par7 : ((float)(Math.atan2(par3, f3) * 180.0 / 3.141592653589793));
        final float n = yaw;
        this.field_70177_z = n;
        this.field_70126_B = n;
        final float n2 = pitch;
        this.field_70125_A = n2;
        this.field_70127_C = n2;
        this.field_70159_w = MathHelper.func_76126_a(yaw / 180.0f * 3.1415927f) * MathHelper.func_76134_b(pitch / 180.0f * 3.1415927f);
        this.field_70179_y = MathHelper.func_76134_b(yaw / 180.0f * 3.1415927f) * MathHelper.func_76134_b(pitch / 180.0f * 3.1415927f);
        this.field_70181_x = MathHelper.func_76126_a((pitch + 1.0f) / 180.0f * 3.1415927f);
        this.field_70159_w += this.field_70146_Z.nextGaussian() * 0.007499999832361937 * par8;
        this.field_70179_y += this.field_70146_Z.nextGaussian() * 0.007499999832361937 * par8;
        this.field_70181_x += this.field_70146_Z.nextGaussian() * 0.007499999832361937 * par8;
        this.field_70159_w *= this.getSpeed();
        this.field_70179_y *= this.getSpeed();
        this.field_70181_x *= this.getSpeed();
        this.accelerationX = par1 / f2 * 0.1;
        this.accelerationY = par3 / f2 * 0.1;
        this.accelerationZ = par5 / f2 * 0.1;
        this.ticksInGround = 0;
    }
    
    public float getAngleForXYZ(final double varX, final double varY, final double varZ, final double horiDist, final boolean arc) {
        final float g = this.func_70185_h();
        final float var1 = this.getSpeed() * this.getSpeed();
        final double var2 = g * horiDist;
        final double var3 = g * horiDist * horiDist + 2.0 * varY * var1;
        final double var4 = var1 * var1 - g * var3;
        if (var4 < 0.0) {
            return 30.0f;
        }
        final float var5 = arc ? (var1 + MathHelper.func_76133_a(var4)) : (var1 - MathHelper.func_76133_a(var4));
        final float var6 = (float)(Math.atan2(var5, var2) * 180.0 / 3.141592653589793);
        return var6;
    }
    
    public void shoot(final float speed) {
        final double varX = -MathHelper.func_76126_a(this.field_70177_z / 180.0f * 3.1415927f) * MathHelper.func_76134_b(this.field_70125_A / 180.0f * 3.1415927f);
        final double varZ = MathHelper.func_76134_b(this.field_70177_z / 180.0f * 3.1415927f) * MathHelper.func_76134_b(this.field_70125_A / 180.0f * 3.1415927f);
        final double varY = -MathHelper.func_76126_a(this.field_70125_A / 180.0f * 3.1415927f);
        this.func_70186_c(varX, varY, varZ, -this.field_70125_A, speed);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180426_a(final double par1, final double par3, final double par5, final float par7, final float par8, final int par9, final boolean bo) {
        if (this.field_70170_p.field_72995_K && this.field_174854_a) {
            return;
        }
        this.func_70107_b(par1, par3, par5);
        this.func_70101_b(par7, par8);
    }
    
    public void func_70071_h_() {
        super.func_70030_z();
        if (++this.field_70173_aa % 10 == 0) {
            EventHooks.onProjectileTick(this);
        }
        if (this.effect == 1 && !this.field_174854_a) {
            this.func_70015_d(1);
        }
        final IBlockState state = this.field_70170_p.func_180495_p(this.tilePos);
        final Block block = state.func_177230_c();
        if ((this.isArrow() || this.sticksToWalls()) && this.tilePos != BlockPos.field_177992_a) {
            final AxisAlignedBB axisalignedbb = state.func_185890_d((IBlockAccess)this.field_70170_p, this.tilePos);
            if (axisalignedbb != null && axisalignedbb.func_72318_a(new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v))) {
                this.field_174854_a = true;
            }
        }
        if (this.arrowShake > 0) {
            --this.arrowShake;
        }
        if (this.field_174854_a) {
            final int j = block.func_176201_c(state);
            if (block == this.inTile && j == this.inData) {
                ++this.ticksInGround;
                if (this.ticksInGround == 1200) {
                    this.func_70106_y();
                }
            }
            else {
                this.field_174854_a = false;
                this.field_70159_w *= this.field_70146_Z.nextFloat() * 0.2f;
                this.field_70181_x *= this.field_70146_Z.nextFloat() * 0.2f;
                this.field_70179_y *= this.field_70146_Z.nextFloat() * 0.2f;
                this.ticksInGround = 0;
                this.field_70195_i = 0;
            }
        }
        else {
            ++this.field_70195_i;
            if (this.field_70195_i == 1200) {
                this.func_70106_y();
            }
            Vec3d vec3 = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            Vec3d vec4 = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
            RayTraceResult movingobjectposition = this.field_70170_p.func_147447_a(vec3, vec4, false, true, false);
            vec3 = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            vec4 = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
            if (movingobjectposition != null) {
                vec4 = new Vec3d(movingobjectposition.field_72307_f.field_72450_a, movingobjectposition.field_72307_f.field_72448_b, movingobjectposition.field_72307_f.field_72449_c);
            }
            if (!this.field_70170_p.field_72995_K) {
                Entity entity = null;
                final List list = this.field_70170_p.func_72839_b((Entity)this, this.func_174813_aQ().func_72314_b(this.field_70159_w, this.field_70181_x, this.field_70179_y).func_72314_b(1.0, 1.0, 1.0));
                double d0 = 0.0;
                final EntityLivingBase entityliving = this.func_85052_h();
                for (int k = 0; k < list.size(); ++k) {
                    final Entity entity2 = list.get(k);
                    if (entity2.func_70067_L() && (!entity2.func_70028_i((Entity)this.thrower) || this.field_70195_i >= 25)) {
                        final float f = 0.3f;
                        final AxisAlignedBB axisalignedbb2 = entity2.func_174813_aQ().func_72314_b((double)f, (double)f, (double)f);
                        final RayTraceResult movingobjectposition2 = axisalignedbb2.func_72327_a(vec3, vec4);
                        if (movingobjectposition2 != null) {
                            final double d2 = vec3.func_72438_d(movingobjectposition2.field_72307_f);
                            if (d2 < d0 || d0 == 0.0) {
                                entity = entity2;
                                d0 = d2;
                            }
                        }
                    }
                }
                if (entity != null) {
                    movingobjectposition = new RayTraceResult(entity);
                }
                if (movingobjectposition != null && movingobjectposition.field_72308_g != null) {
                    if (this.npc != null && movingobjectposition.field_72308_g instanceof EntityLivingBase && this.npc.func_184191_r(movingobjectposition.field_72308_g)) {
                        movingobjectposition = null;
                    }
                    else if (movingobjectposition.field_72308_g instanceof EntityPlayer) {
                        final EntityPlayer entityplayer = (EntityPlayer)movingobjectposition.field_72308_g;
                        if (entityplayer.field_71075_bZ.field_75102_a || (this.thrower instanceof EntityPlayer && !((EntityPlayer)this.thrower).func_96122_a(entityplayer))) {
                            movingobjectposition = null;
                        }
                    }
                }
            }
            if (movingobjectposition != null) {
                if (movingobjectposition.field_72313_a == RayTraceResult.Type.BLOCK && this.field_70170_p.func_180495_p(movingobjectposition.func_178782_a()).func_177230_c() == Blocks.field_150427_aO) {
                    this.func_181015_d(movingobjectposition.func_178782_a());
                }
                else {
                    this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.Rotating, (Object)false);
                    this.func_70184_a(movingobjectposition);
                }
            }
            this.field_70165_t += this.field_70159_w;
            this.field_70163_u += this.field_70181_x;
            this.field_70161_v += this.field_70179_y;
            final float f2 = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
            this.field_70177_z = (float)(Math.atan2(this.field_70159_w, this.field_70179_y) * 180.0 / 3.141592653589793);
            this.field_70125_A = (float)(Math.atan2(this.field_70181_x, f2) * 180.0 / 3.141592653589793);
            while (this.field_70125_A - this.field_70127_C < -180.0f) {
                this.field_70127_C -= 360.0f;
            }
            while (this.field_70125_A - this.field_70127_C >= 180.0f) {
                this.field_70127_C += 360.0f;
            }
            while (this.field_70177_z - this.field_70126_B < -180.0f) {
                this.field_70126_B -= 360.0f;
            }
            while (this.field_70177_z - this.field_70126_B >= 180.0f) {
                this.field_70126_B += 360.0f;
            }
            this.field_70125_A = this.field_70127_C + (this.field_70125_A - this.field_70127_C);
            this.field_70177_z = this.field_70126_B + (this.field_70177_z - this.field_70126_B);
            if (this.isRotating()) {
                final int spin = this.isBlock() ? 10 : 20;
                this.field_70125_A -= this.field_70195_i % 15 * spin * this.getSpeed();
            }
            float f3 = this.getMotionFactor();
            final float f4 = this.func_70185_h();
            if (this.func_70090_H()) {
                if (this.field_70170_p.field_72995_K) {
                    for (int i = 0; i < 4; ++i) {
                        final float f5 = 0.25f;
                        this.field_70170_p.func_175688_a(EnumParticleTypes.WATER_BUBBLE, this.field_70165_t - this.field_70159_w * f5, this.field_70163_u - this.field_70181_x * f5, this.field_70161_v - this.field_70179_y * f5, this.field_70159_w, this.field_70181_x, this.field_70179_y, new int[0]);
                    }
                }
                f3 = 0.8f;
            }
            this.field_70159_w *= f3;
            this.field_70181_x *= f3;
            this.field_70179_y *= f3;
            if (this.hasGravity()) {
                this.field_70181_x -= f4;
            }
            if (this.accelerate) {
                this.field_70159_w += this.accelerationX;
                this.field_70181_x += this.accelerationY;
                this.field_70179_y += this.accelerationZ;
            }
            if (this.field_70170_p.field_72995_K && (int)this.field_70180_af.func_187225_a((DataParameter)EntityProjectile.Particle) > 0) {
                this.field_70170_p.func_175688_a(ParticleType.getMCType((int)this.field_70180_af.func_187225_a((DataParameter)EntityProjectile.Particle)), this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0, new int[0]);
            }
            this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            this.func_145775_I();
        }
    }
    
    public boolean isBlock() {
        final ItemStack item = this.getItemDisplay();
        return !item.func_190926_b() && item.func_77973_b() instanceof ItemBlock;
    }
    
    private Item getItem() {
        final ItemStack item = this.getItemDisplay();
        if (item.func_190926_b()) {
            return Items.field_190931_a;
        }
        return item.func_77973_b();
    }
    
    protected float getMotionFactor() {
        return this.accelerate ? 0.95f : 1.0f;
    }
    
    protected void func_70184_a(final RayTraceResult movingobjectposition) {
        if (!this.field_70170_p.field_72995_K) {
            BlockPos pos = null;
            ProjectileEvent.ImpactEvent event;
            if (movingobjectposition.field_72308_g != null) {
                pos = movingobjectposition.field_72308_g.func_180425_c();
                event = new ProjectileEvent.ImpactEvent((IProjectile)NpcAPI.Instance().getIEntity((Entity)this), 0, movingobjectposition.field_72308_g);
            }
            else {
                pos = movingobjectposition.func_178782_a();
                event = new ProjectileEvent.ImpactEvent((IProjectile)NpcAPI.Instance().getIEntity((Entity)this), 1, NpcAPI.Instance().getIBlock(this.field_70170_p, pos));
            }
            if (pos == BlockPos.field_177992_a) {
                pos = new BlockPos(movingobjectposition.field_72307_f);
            }
            if (this.callback != null && this.callback.onImpact(this, pos, movingobjectposition.field_72308_g)) {
                return;
            }
            EventHooks.onProjectileImpact(this, event);
        }
        if (movingobjectposition.field_72308_g != null) {
            float damage = this.damage;
            if (damage == 0.0f) {
                damage = 0.001f;
            }
            if (movingobjectposition.field_72308_g.func_70097_a(DamageSource.func_76356_a((Entity)this, (Entity)this.func_85052_h()), damage)) {
                if (movingobjectposition.field_72308_g instanceof EntityLivingBase && (this.isArrow() || this.sticksToWalls())) {
                    final EntityLivingBase entityliving = (EntityLivingBase)movingobjectposition.field_72308_g;
                    if (!this.field_70170_p.field_72995_K) {
                        entityliving.func_85034_r(entityliving.func_85035_bI() + 1);
                    }
                    if (this.destroyedOnEntityHit && !(movingobjectposition.field_72308_g instanceof EntityEnderman)) {
                        this.func_70106_y();
                    }
                }
                if (this.isBlock()) {
                    this.field_70170_p.func_180498_a((EntityPlayer)null, 2001, movingobjectposition.field_72308_g.func_180425_c(), Item.func_150891_b(this.getItem()));
                }
                else if (!this.isArrow() && !this.sticksToWalls()) {
                    int[] intArr = { Item.func_150891_b(this.getItem()) };
                    if (this.getItem().func_77614_k()) {
                        intArr = new int[] { Item.func_150891_b(this.getItem()), this.getItemDisplay().func_77960_j() };
                    }
                    for (int i = 0; i < 8; ++i) {
                        this.field_70170_p.func_175688_a(EnumParticleTypes.ITEM_CRACK, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70146_Z.nextGaussian() * 0.15, this.field_70146_Z.nextGaussian() * 0.2, this.field_70146_Z.nextGaussian() * 0.15, intArr);
                    }
                }
                if (this.punch > 0) {
                    final float f3 = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
                    if (f3 > 0.0f) {
                        movingobjectposition.field_72308_g.func_70024_g(this.field_70159_w * this.punch * 0.6000000238418579 / f3, 0.1, this.field_70179_y * this.punch * 0.6000000238418579 / f3);
                    }
                }
                if (this.effect != 0 && movingobjectposition.field_72308_g instanceof EntityLivingBase) {
                    if (this.effect != 1) {
                        final Potion p = PotionEffectType.getMCType(this.effect);
                        ((EntityLivingBase)movingobjectposition.field_72308_g).func_70690_d(new PotionEffect(p, this.duration * 20, this.amplify));
                    }
                    else {
                        movingobjectposition.field_72308_g.func_70015_d(this.duration);
                    }
                }
            }
            else if (this.hasGravity() && (this.isArrow() || this.sticksToWalls())) {
                this.field_70159_w *= -0.10000000149011612;
                this.field_70181_x *= -0.10000000149011612;
                this.field_70179_y *= -0.10000000149011612;
                this.field_70177_z += 180.0f;
                this.field_70126_B += 180.0f;
                this.field_70195_i = 0;
            }
        }
        else if (this.isArrow() || this.sticksToWalls()) {
            this.tilePos = movingobjectposition.func_178782_a();
            final IBlockState state = this.field_70170_p.func_180495_p(this.tilePos);
            this.inTile = state.func_177230_c();
            this.inData = this.inTile.func_176201_c(state);
            this.field_70159_w = (float)(movingobjectposition.field_72307_f.field_72450_a - this.field_70165_t);
            this.field_70181_x = (float)(movingobjectposition.field_72307_f.field_72448_b - this.field_70163_u);
            this.field_70179_y = (float)(movingobjectposition.field_72307_f.field_72449_c - this.field_70161_v);
            final float f4 = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y);
            this.field_70165_t -= this.field_70159_w / f4 * 0.05000000074505806;
            this.field_70163_u -= this.field_70181_x / f4 * 0.05000000074505806;
            this.field_70161_v -= this.field_70179_y / f4 * 0.05000000074505806;
            this.field_174854_a = true;
            this.arrowShake = 7;
            if (!this.hasGravity()) {
                this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.Gravity, (Object)true);
            }
            if (this.inTile != null) {
                this.inTile.func_180634_a(this.field_70170_p, this.tilePos, state, (Entity)this);
            }
        }
        else if (this.isBlock()) {
            this.field_70170_p.func_180498_a((EntityPlayer)null, 2001, this.func_180425_c(), Item.func_150891_b(this.getItem()));
        }
        else {
            int[] intArr2 = { Item.func_150891_b(this.getItem()) };
            if (this.getItem().func_77614_k()) {
                intArr2 = new int[] { Item.func_150891_b(this.getItem()), this.getItemDisplay().func_77960_j() };
            }
            for (int j = 0; j < 8; ++j) {
                this.field_70170_p.func_175688_a(EnumParticleTypes.ITEM_CRACK, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70146_Z.nextGaussian() * 0.15, this.field_70146_Z.nextGaussian() * 0.2, this.field_70146_Z.nextGaussian() * 0.15, intArr2);
            }
        }
        if (this.explosiveRadius > 0) {
            final boolean terraindamage = this.field_70170_p.func_82736_K().func_82766_b("mobGriefing") && this.explosiveDamage;
            this.field_70170_p.func_72885_a((Entity)((this.func_85052_h() == null) ? this : this.func_85052_h()), this.field_70165_t, this.field_70163_u, this.field_70161_v, (float)this.explosiveRadius, this.effect == 1, terraindamage);
            if (this.effect != 0) {
                final AxisAlignedBB axisalignedbb = this.func_174813_aQ().func_72314_b((double)(this.explosiveRadius * 2), (double)(this.explosiveRadius * 2), (double)(this.explosiveRadius * 2));
                final List<EntityLivingBase> list1 = this.field_70170_p.func_72872_a((Class)EntityLivingBase.class, axisalignedbb);
                for (final EntityLivingBase entity : list1) {
                    if (this.effect != 1) {
                        final Potion p2 = PotionEffectType.getMCType(this.effect);
                        if (p2 == null) {
                            continue;
                        }
                        entity.func_70690_d(new PotionEffect(p2, this.duration * 20, this.amplify));
                    }
                    else {
                        entity.func_70015_d(this.duration);
                    }
                }
                this.field_70170_p.func_180498_a((EntityPlayer)null, 2002, this.func_180425_c(), this.getPotionColor(this.effect));
            }
            this.func_70106_y();
        }
        if (!this.field_70170_p.field_72995_K && !this.isArrow() && !this.sticksToWalls()) {
            this.func_70106_y();
        }
    }
    
    private void blockParticles() {
    }
    
    public void func_70014_b(final NBTTagCompound par1NBTTagCompound) {
        par1NBTTagCompound.func_74777_a("xTile", (short)this.tilePos.func_177958_n());
        par1NBTTagCompound.func_74777_a("yTile", (short)this.tilePos.func_177956_o());
        par1NBTTagCompound.func_74777_a("zTile", (short)this.tilePos.func_177952_p());
        par1NBTTagCompound.func_74774_a("inTile", (byte)Block.func_149682_b(this.inTile));
        par1NBTTagCompound.func_74774_a("inData", (byte)this.inData);
        par1NBTTagCompound.func_74774_a("shake", (byte)this.field_70191_b);
        par1NBTTagCompound.func_74757_a("inGround", this.field_174854_a);
        par1NBTTagCompound.func_74757_a("isArrow", this.isArrow());
        par1NBTTagCompound.func_74782_a("direction", (NBTBase)this.func_70087_a(new double[] { this.field_70159_w, this.field_70181_x, this.field_70179_y }));
        par1NBTTagCompound.func_74757_a("canBePickedUp", this.canBePickedUp);
        if ((this.throwerName == null || this.throwerName.length() == 0) && this.thrower != null && this.thrower instanceof EntityPlayer) {
            this.throwerName = this.thrower.func_110124_au().toString();
        }
        par1NBTTagCompound.func_74778_a("ownerName", (this.throwerName == null) ? "" : this.throwerName);
        par1NBTTagCompound.func_74782_a("Item", (NBTBase)this.getItemDisplay().func_77955_b(new NBTTagCompound()));
        par1NBTTagCompound.func_74776_a("damagev2", this.damage);
        par1NBTTagCompound.func_74768_a("punch", this.punch);
        par1NBTTagCompound.func_74768_a("size", (int)this.field_70180_af.func_187225_a((DataParameter)EntityProjectile.Size));
        par1NBTTagCompound.func_74768_a("velocity", (int)this.field_70180_af.func_187225_a((DataParameter)EntityProjectile.Velocity));
        par1NBTTagCompound.func_74768_a("explosiveRadius", this.explosiveRadius);
        par1NBTTagCompound.func_74768_a("effectDuration", this.duration);
        par1NBTTagCompound.func_74757_a("gravity", this.hasGravity());
        par1NBTTagCompound.func_74757_a("accelerate", this.accelerate);
        par1NBTTagCompound.func_74757_a("glows", (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityProjectile.Glows));
        par1NBTTagCompound.func_74768_a("PotionEffect", this.effect);
        par1NBTTagCompound.func_74768_a("trailenum", (int)this.field_70180_af.func_187225_a((DataParameter)EntityProjectile.Particle));
        par1NBTTagCompound.func_74757_a("Render3D", (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityProjectile.Is3d));
        par1NBTTagCompound.func_74757_a("Spins", (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityProjectile.Rotating));
        par1NBTTagCompound.func_74757_a("Sticks", (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityProjectile.Sticks));
        par1NBTTagCompound.func_74768_a("accuracy", this.accuracy);
    }
    
    public void func_70037_a(final NBTTagCompound compound) {
        this.tilePos = new BlockPos((int)compound.func_74765_d("xTile"), (int)compound.func_74765_d("yTile"), (int)compound.func_74765_d("zTile"));
        this.inTile = Block.func_149729_e(compound.func_74771_c("inTile") & 0xFF);
        this.inData = (compound.func_74771_c("inData") & 0xFF);
        this.field_70191_b = (compound.func_74771_c("shake") & 0xFF);
        this.field_174854_a = (compound.func_74771_c("inGround") == 1);
        this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.Arrow, (Object)compound.func_74767_n("isArrow"));
        this.throwerName = compound.func_74779_i("ownerName");
        this.canBePickedUp = compound.func_74767_n("canBePickedUp");
        this.damage = compound.func_74760_g("damagev2");
        this.punch = compound.func_74762_e("punch");
        this.explosiveRadius = compound.func_74762_e("explosiveRadius");
        this.duration = compound.func_74762_e("effectDuration");
        this.accelerate = compound.func_74767_n("accelerate");
        this.effect = compound.func_74762_e("PotionEffect");
        this.accuracy = compound.func_74762_e("accuracy");
        this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.Particle, (Object)compound.func_74762_e("trailenum"));
        this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.Size, (Object)compound.func_74762_e("size"));
        this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.Glows, (Object)compound.func_74767_n("glows"));
        this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.Velocity, (Object)compound.func_74762_e("velocity"));
        this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.Gravity, (Object)compound.func_74767_n("gravity"));
        this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.Is3d, (Object)compound.func_74767_n("Render3D"));
        this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.Rotating, (Object)compound.func_74767_n("Spins"));
        this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.Sticks, (Object)compound.func_74767_n("Sticks"));
        if (this.throwerName != null && this.throwerName.length() == 0) {
            this.throwerName = null;
        }
        if (compound.func_74764_b("direction")) {
            final NBTTagList nbttaglist = compound.func_150295_c("direction", 6);
            this.field_70159_w = nbttaglist.func_150309_d(0);
            this.field_70181_x = nbttaglist.func_150309_d(1);
            this.field_70179_y = nbttaglist.func_150309_d(2);
        }
        final NBTTagCompound var2 = compound.func_74775_l("Item");
        final ItemStack item = new ItemStack(var2);
        if (item.func_190926_b()) {
            this.func_70106_y();
        }
        else {
            this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.ItemStackThrown, (Object)item);
        }
    }
    
    public EntityLivingBase func_85052_h() {
        if (this.throwerName == null || this.throwerName.isEmpty()) {
            return null;
        }
        try {
            final UUID uuid = UUID.fromString(this.throwerName);
            if (this.thrower == null && uuid != null) {
                this.thrower = (EntityLivingBase)this.field_70170_p.func_152378_a(uuid);
            }
        }
        catch (final IllegalArgumentException ex) {}
        return this.thrower;
    }
    
    private int getPotionColor(final int p) {
        switch (p) {
            case 2: {
                return 32660;
            }
            case 3: {
                return 32660;
            }
            case 4: {
                return 32696;
            }
            case 5: {
                return 32698;
            }
            case 6: {
                return 32732;
            }
            case 7: {
                return 15;
            }
            case 8: {
                return 32732;
            }
            default: {
                return 0;
            }
        }
    }
    
    public void getStatProperties(final DataRanged stats) {
        this.damage = (float)stats.getStrength();
        this.punch = stats.getKnockback();
        this.accelerate = stats.getAccelerate();
        this.explosiveRadius = stats.getExplodeSize();
        this.effect = stats.getEffectType();
        this.duration = stats.getEffectTime();
        this.amplify = stats.getEffectStrength();
        this.setParticleEffect(stats.getParticle());
        this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.Size, (Object)stats.getSize());
        this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.Glows, (Object)stats.getGlows());
        this.setSpeed(stats.getSpeed());
        this.setHasGravity(stats.getHasGravity());
        this.setIs3D(stats.getRender3D());
        this.setRotating(stats.getSpins());
        this.setStickInWall(stats.getSticks());
    }
    
    public void setParticleEffect(final int type) {
        this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.Particle, (Object)type);
    }
    
    public void setHasGravity(final boolean bo) {
        this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.Gravity, (Object)bo);
    }
    
    public void setIs3D(final boolean bo) {
        this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.Is3d, (Object)bo);
    }
    
    public void setStickInWall(final boolean bo) {
        this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.Sticks, (Object)bo);
    }
    
    public ItemStack getItemDisplay() {
        return (ItemStack)this.field_70180_af.func_187225_a((DataParameter)EntityProjectile.ItemStackThrown);
    }
    
    public float func_70013_c() {
        return this.field_70180_af.func_187225_a((DataParameter)EntityProjectile.Glows) ? 1.0f : super.func_70013_c();
    }
    
    @SideOnly(Side.CLIENT)
    public int func_70070_b() {
        return this.field_70180_af.func_187225_a((DataParameter)EntityProjectile.Glows) ? 15728880 : super.func_70070_b();
    }
    
    public boolean hasGravity() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityProjectile.Gravity);
    }
    
    public void setSpeed(final int speed) {
        this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.Velocity, (Object)speed);
    }
    
    public float getSpeed() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityProjectile.Velocity) / 10.0f;
    }
    
    public boolean isArrow() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityProjectile.Arrow);
    }
    
    public void setRotating(final boolean bo) {
        this.field_70180_af.func_187227_b((DataParameter)EntityProjectile.Rotating, (Object)bo);
    }
    
    public boolean isRotating() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityProjectile.Rotating);
    }
    
    public boolean glows() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityProjectile.Glows);
    }
    
    public boolean is3D() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityProjectile.Is3d) || this.isBlock();
    }
    
    public boolean sticksToWalls() {
        return this.is3D() && (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityProjectile.Sticks);
    }
    
    public void func_70100_b_(final EntityPlayer par1EntityPlayer) {
        if (this.field_70170_p.field_72995_K || !this.canBePickedUp || !this.field_174854_a || this.arrowShake > 0) {
            return;
        }
        if (par1EntityPlayer.field_71071_by.func_70441_a(this.getItemDisplay())) {
            this.field_174854_a = false;
            this.func_184185_a(SoundEvents.field_187638_cR, 0.2f, ((this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.7f + 1.0f) * 2.0f);
            par1EntityPlayer.func_71001_a((Entity)this, 1);
            this.func_70106_y();
        }
    }
    
    protected boolean func_70041_e_() {
        return false;
    }
    
    public ITextComponent func_145748_c_() {
        if (!this.getItemDisplay().func_190926_b()) {
            return (ITextComponent)new TextComponentTranslation(this.getItemDisplay().func_82833_r(), new Object[0]);
        }
        return super.func_145748_c_();
    }
    
    static {
        Gravity = EntityDataManager.func_187226_a((Class)EntityProjectile.class, DataSerializers.field_187198_h);
        Arrow = EntityDataManager.func_187226_a((Class)EntityProjectile.class, DataSerializers.field_187198_h);
        Is3d = EntityDataManager.func_187226_a((Class)EntityProjectile.class, DataSerializers.field_187198_h);
        Glows = EntityDataManager.func_187226_a((Class)EntityProjectile.class, DataSerializers.field_187198_h);
        Rotating = EntityDataManager.func_187226_a((Class)EntityProjectile.class, DataSerializers.field_187198_h);
        Sticks = EntityDataManager.func_187226_a((Class)EntityProjectile.class, DataSerializers.field_187198_h);
        ItemStackThrown = EntityDataManager.func_187226_a((Class)EntityProjectile.class, DataSerializers.field_187196_f);
        Velocity = EntityDataManager.func_187226_a((Class)EntityProjectile.class, DataSerializers.field_187192_b);
        Size = EntityDataManager.func_187226_a((Class)EntityProjectile.class, DataSerializers.field_187192_b);
        Particle = EntityDataManager.func_187226_a((Class)EntityProjectile.class, DataSerializers.field_187192_b);
    }
    
    public interface IProjectileCallback
    {
        boolean onImpact(final EntityProjectile p0, final BlockPos p1, final Entity p2);
    }
}
