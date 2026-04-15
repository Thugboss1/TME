// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.entity;

import java.util.Objects;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import vazkii.botania.api.mana.IPingable;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import vazkii.botania.api.mana.IThrottledPacket;
import vazkii.botania.api.mana.IManaCollector;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.api.mana.IManaReceiver;
import vazkii.botania.api.mana.IClientManaHandler;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockBush;
import vazkii.botania.api.mana.IManaTrigger;
import vazkii.botania.api.mana.IManaCollisionGhost;
import javax.annotation.Nonnull;
import java.util.Random;
import vazkii.botania.common.core.helper.Vector3;
import vazkii.botania.common.Botania;
import java.awt.Color;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.api.mana.ILensEffect;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.MathHelper;
import vazkii.botania.api.mana.IManaSpreader;
import java.util.ArrayList;
import java.util.HashSet;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import java.util.List;
import java.util.UUID;
import java.util.Set;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.network.datasync.DataParameter;
import vazkii.botania.api.internal.IManaBurst;
import net.minecraft.entity.projectile.EntityThrowable;

public class EntityManaBurst extends EntityThrowable implements IManaBurst
{
    private static final String TAG_TICKS_EXISTED = "ticksExisted";
    private static final String TAG_COLOR = "color";
    private static final String TAG_MANA = "mana";
    private static final String TAG_STARTING_MANA = "startingMana";
    private static final String TAG_MIN_MANA_LOSS = "minManaLoss";
    private static final String TAG_TICK_MANA_LOSS = "manaLossTick";
    private static final String TAG_SPREADER_X = "spreaderX";
    private static final String TAG_SPREADER_Y = "spreaderY";
    private static final String TAG_SPREADER_Z = "spreaderZ";
    private static final String TAG_GRAVITY = "gravity";
    private static final String TAG_LENS_STACK = "lensStack";
    private static final String TAG_LAST_MOTION_X = "lastMotionX";
    private static final String TAG_LAST_MOTION_Y = "lastMotionY";
    private static final String TAG_LAST_MOTION_Z = "lastMotionZ";
    private static final String TAG_HAS_SHOOTER = "hasShooter";
    private static final String TAG_SHOOTER_UUID_MOST = "shooterUUIDMost";
    private static final String TAG_SHOOTER_UUID_LEAST = "shooterUUIDLeast";
    private static final DataParameter<Integer> COLOR;
    private static final DataParameter<Integer> MANA;
    private static final DataParameter<Integer> START_MANA;
    private static final DataParameter<Integer> MIN_MANA_LOSS;
    private static final DataParameter<Float> MANA_LOSS_PER_TICK;
    private static final DataParameter<Float> GRAVITY;
    private static final DataParameter<BlockPos> SOURCE_COORDS;
    private static final DataParameter<ItemStack> SOURCE_LENS;
    float accumulatedManaLoss;
    boolean fake;
    final Set<BlockPos> alreadyCollidedAt;
    boolean fullManaLastTick;
    UUID shooterIdentity;
    int _ticksExisted;
    boolean scanBeam;
    public final List<PositionProperties> propsList;
    private TileEntity collidedTile;
    private boolean noParticles;
    
    public EntityManaBurst(final World world) {
        super(world);
        this.accumulatedManaLoss = 0.0f;
        this.fake = false;
        this.alreadyCollidedAt = new HashSet<BlockPos>();
        this.fullManaLastTick = true;
        this.shooterIdentity = null;
        this._ticksExisted = 0;
        this.scanBeam = false;
        this.propsList = new ArrayList<PositionProperties>();
        this.collidedTile = null;
        this.noParticles = false;
        this.func_70105_a(0.0f, 0.0f);
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityManaBurst.COLOR, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityManaBurst.MANA, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityManaBurst.START_MANA, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityManaBurst.MIN_MANA_LOSS, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityManaBurst.MANA_LOSS_PER_TICK, (Object)0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntityManaBurst.GRAVITY, (Object)0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntityManaBurst.SOURCE_COORDS, (Object)BlockPos.field_177992_a);
        this.field_70180_af.func_187214_a((DataParameter)EntityManaBurst.SOURCE_LENS, (Object)ItemStack.field_190927_a);
    }
    
    public EntityManaBurst(final IManaSpreader spreader, final boolean fake) {
        this(((TileEntity)spreader).func_145831_w());
        final TileEntity tile = (TileEntity)spreader;
        this.fake = fake;
        this.setBurstSourceCoords(tile.func_174877_v());
        this.func_70012_b(tile.func_174877_v().func_177958_n() + 0.5, tile.func_174877_v().func_177956_o() + 0.5, tile.func_174877_v().func_177952_p() + 0.5, 0.0f, 0.0f);
        this.field_70177_z = -(spreader.getRotationX() + 90.0f);
        this.field_70125_A = spreader.getRotationY();
        final float f = 0.4f;
        final double mx = MathHelper.func_76126_a(this.field_70177_z / 180.0f * 3.1415927f) * MathHelper.func_76134_b(this.field_70125_A / 180.0f * 3.1415927f) * f / 2.0;
        final double mz = -(MathHelper.func_76134_b(this.field_70177_z / 180.0f * 3.1415927f) * MathHelper.func_76134_b(this.field_70125_A / 180.0f * 3.1415927f) * f) / 2.0;
        final double my = MathHelper.func_76126_a(this.field_70125_A / 180.0f * 3.1415927f) * f / 2.0;
        this.setMotion(mx, my, mz);
    }
    
    public EntityManaBurst(final EntityPlayer player, final EnumHand hand) {
        this(player.field_70170_p);
        this.setBurstSourceCoords(new BlockPos(0, -1, 0));
        this.func_70012_b(player.field_70165_t, player.field_70163_u + player.func_70047_e(), player.field_70161_v, player.field_70177_z + 180.0f, -player.field_70125_A);
        this.field_70165_t -= ((hand == EnumHand.OFF_HAND) ? -1 : 1) * MathHelper.func_76134_b((this.field_70177_z + 180.0f) / 180.0f * 3.1415927f) * 0.16f;
        this.field_70163_u -= 0.10000000149011612;
        this.field_70161_v -= ((hand == EnumHand.OFF_HAND) ? -1 : 1) * MathHelper.func_76126_a((this.field_70177_z + 180.0f) / 180.0f * 3.1415927f) * 0.16f;
        this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        final float f = 0.4f;
        final double mx = MathHelper.func_76126_a(this.field_70177_z / 180.0f * 3.1415927f) * MathHelper.func_76134_b(this.field_70125_A / 180.0f * 3.1415927f) * f / 2.0;
        final double mz = -(MathHelper.func_76134_b(this.field_70177_z / 180.0f * 3.1415927f) * MathHelper.func_76134_b(this.field_70125_A / 180.0f * 3.1415927f) * f) / 2.0;
        final double my = MathHelper.func_76126_a(this.field_70125_A / 180.0f * 3.1415927f) * f / 2.0;
        this.setMotion(mx, my, mz);
    }
    
    private void superUpdate() {
        this.field_70142_S = this.field_70165_t;
        this.field_70137_T = this.field_70163_u;
        this.field_70136_U = this.field_70161_v;
        if (!this.field_70170_p.field_72995_K) {
            this.func_70052_a(6, this.func_184202_aL());
        }
        this.func_70030_z();
        if (this.field_70191_b > 0) {
            --this.field_70191_b;
        }
        Vec3d vec3d = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        Vec3d vec3d2 = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
        RayTraceResult raytraceresult = this.field_70170_p.func_72933_a(vec3d, vec3d2);
        vec3d = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        vec3d2 = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
        if (raytraceresult != null) {
            vec3d2 = new Vec3d(raytraceresult.field_72307_f.field_72450_a, raytraceresult.field_72307_f.field_72448_b, raytraceresult.field_72307_f.field_72449_c);
        }
        if (!this.scanBeam && !this.field_70170_p.field_72995_K) {
            Entity entity = null;
            final List<Entity> list = this.field_70170_p.func_72839_b((Entity)this, this.func_174813_aQ().func_72317_d(this.field_70159_w, this.field_70181_x, this.field_70179_y).func_186662_g(1.0));
            double d0 = 0.0;
            for (int i = 0; i < list.size(); ++i) {
                final Entity entity2 = list.get(i);
                if (entity2.func_70067_L()) {
                    if (entity2 != this.field_184539_c) {
                        if (this.field_70173_aa < 2 && this.field_184539_c == null) {
                            this.field_184539_c = entity2;
                        }
                        else {
                            final AxisAlignedBB axisalignedbb = entity2.func_174813_aQ().func_186662_g(0.30000001192092896);
                            final RayTraceResult raytraceresult2 = axisalignedbb.func_72327_a(vec3d, vec3d2);
                            if (raytraceresult2 != null) {
                                final double d2 = vec3d.func_72436_e(raytraceresult2.field_72307_f);
                                if (d2 < d0 || d0 == 0.0) {
                                    entity = entity2;
                                    d0 = d2;
                                }
                            }
                        }
                    }
                }
            }
            if (this.field_184539_c != null) {}
            if (entity != null) {
                raytraceresult = new RayTraceResult(entity);
            }
        }
        if (raytraceresult != null) {
            if (raytraceresult.field_72313_a == RayTraceResult.Type.BLOCK && this.field_70170_p.func_180495_p(raytraceresult.func_178782_a()).func_177230_c() == Blocks.field_150427_aO) {
                this.func_181015_d(raytraceresult.func_178782_a());
            }
            else {
                this.func_70184_a(raytraceresult);
            }
        }
        this.field_70165_t += this.field_70159_w;
        this.field_70163_u += this.field_70181_x;
        this.field_70161_v += this.field_70179_y;
        final float f = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
        this.field_70177_z = (float)(MathHelper.func_181159_b(this.field_70159_w, this.field_70179_y) * 57.29577951308232);
        this.field_70125_A = (float)(MathHelper.func_181159_b(this.field_70181_x, (double)f) * 57.29577951308232);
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
        this.field_70125_A = this.field_70127_C + (this.field_70125_A - this.field_70127_C) * 0.2f;
        this.field_70177_z = this.field_70126_B + (this.field_70177_z - this.field_70126_B) * 0.2f;
        final float f2 = this.func_70185_h();
        this.field_70181_x -= f2;
        this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
    }
    
    public void func_70071_h_() {
        this.setTicksExisted(this.getTicksExisted() + 1);
        this.superUpdate();
        if (!this.fake && !this.field_70128_L && !this.scanBeam) {
            this.ping();
        }
        final ILensEffect lens = this.getLensInstance();
        if (lens != null) {
            lens.updateBurst(this, this.getSourceLens());
        }
        final int mana = this.getMana();
        if (this.getTicksExisted() >= this.getMinManaLoss()) {
            this.accumulatedManaLoss += this.getManaLossPerTick();
            final int loss = (int)this.accumulatedManaLoss;
            this.setMana(mana - loss);
            this.accumulatedManaLoss -= loss;
            if (this.getMana() <= 0) {
                this.func_70106_y();
            }
        }
        this.particles();
        this.setMotion(this.field_70159_w, this.field_70181_x, this.field_70179_y);
        this.fullManaLastTick = (this.getMana() == this.getStartingMana());
        if (this.scanBeam) {
            final PositionProperties props = new PositionProperties((Entity)this);
            if (this.propsList.isEmpty()) {
                this.propsList.add(props);
            }
            else {
                final PositionProperties lastProps = this.propsList.get(this.propsList.size() - 1);
                if (!props.coordsEqual(lastProps)) {
                    this.propsList.add(props);
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180426_a(final double x, final double y, final double z, final float yaw, final float pitch, final int posRotationIncrements, final boolean teleport) {
        this.func_70107_b(x, y, z);
        this.func_70101_b(yaw, pitch);
    }
    
    public boolean func_70072_I() {
        return false;
    }
    
    public boolean func_180799_ab() {
        return false;
    }
    
    public TileEntity getCollidedTile(final boolean noParticles) {
        this.noParticles = noParticles;
        for (int iterations = 0; !this.field_70128_L && iterations < ConfigHandler.spreaderTraceTime; ++iterations) {
            this.func_70071_h_();
        }
        if (this.fake) {
            this.incrementFakeParticleTick();
        }
        return this.collidedTile;
    }
    
    public void func_70014_b(final NBTTagCompound par1nbtTagCompound) {
        super.func_70014_b(par1nbtTagCompound);
        par1nbtTagCompound.func_74768_a("ticksExisted", this.getTicksExisted());
        par1nbtTagCompound.func_74768_a("color", this.getColor());
        par1nbtTagCompound.func_74768_a("mana", this.getMana());
        par1nbtTagCompound.func_74768_a("startingMana", this.getStartingMana());
        par1nbtTagCompound.func_74768_a("minManaLoss", this.getMinManaLoss());
        par1nbtTagCompound.func_74776_a("manaLossTick", this.getManaLossPerTick());
        par1nbtTagCompound.func_74776_a("gravity", this.getGravity());
        final ItemStack stack = this.getSourceLens();
        NBTTagCompound lensCmp = new NBTTagCompound();
        if (!stack.func_190926_b()) {
            lensCmp = stack.func_77955_b(lensCmp);
        }
        par1nbtTagCompound.func_74782_a("lensStack", (NBTBase)lensCmp);
        final BlockPos coords = this.getBurstSourceBlockPos();
        par1nbtTagCompound.func_74768_a("spreaderX", coords.func_177958_n());
        par1nbtTagCompound.func_74768_a("spreaderY", coords.func_177956_o());
        par1nbtTagCompound.func_74768_a("spreaderZ", coords.func_177952_p());
        par1nbtTagCompound.func_74780_a("lastMotionX", this.field_70159_w);
        par1nbtTagCompound.func_74780_a("lastMotionY", this.field_70181_x);
        par1nbtTagCompound.func_74780_a("lastMotionZ", this.field_70179_y);
        final UUID identity = this.getShooterUUID();
        final boolean hasShooter = identity != null;
        par1nbtTagCompound.func_74757_a("hasShooter", hasShooter);
        if (hasShooter) {
            par1nbtTagCompound.func_74772_a("shooterUUIDMost", identity.getMostSignificantBits());
            par1nbtTagCompound.func_74772_a("shooterUUIDLeast", identity.getLeastSignificantBits());
        }
    }
    
    public void func_70037_a(final NBTTagCompound par1nbtTagCompound) {
        super.func_70037_a(par1nbtTagCompound);
        this.setTicksExisted(par1nbtTagCompound.func_74762_e("ticksExisted"));
        this.setColor(par1nbtTagCompound.func_74762_e("color"));
        this.setMana(par1nbtTagCompound.func_74762_e("mana"));
        this.setStartingMana(par1nbtTagCompound.func_74762_e("startingMana"));
        this.setMinManaLoss(par1nbtTagCompound.func_74762_e("minManaLoss"));
        this.setManaLossPerTick(par1nbtTagCompound.func_74760_g("manaLossTick"));
        this.setGravity(par1nbtTagCompound.func_74760_g("gravity"));
        final NBTTagCompound lensCmp = par1nbtTagCompound.func_74775_l("lensStack");
        final ItemStack stack = new ItemStack(lensCmp);
        if (!stack.func_190926_b()) {
            this.setSourceLens(stack);
        }
        else {
            this.setSourceLens(ItemStack.field_190927_a);
        }
        final int x = par1nbtTagCompound.func_74762_e("spreaderX");
        final int y = par1nbtTagCompound.func_74762_e("spreaderY");
        final int z = par1nbtTagCompound.func_74762_e("spreaderZ");
        this.setBurstSourceCoords(new BlockPos(x, y, z));
        final double lastMotionX = par1nbtTagCompound.func_74769_h("lastMotionX");
        final double lastMotionY = par1nbtTagCompound.func_74769_h("lastMotionY");
        final double lastMotionZ = par1nbtTagCompound.func_74769_h("lastMotionZ");
        this.setMotion(lastMotionX, lastMotionY, lastMotionZ);
        final boolean hasShooter = par1nbtTagCompound.func_74767_n("hasShooter");
        if (hasShooter) {
            final long most = par1nbtTagCompound.func_74763_f("shooterUUIDMost");
            final long least = par1nbtTagCompound.func_74763_f("shooterUUIDLeast");
            final UUID identity = this.getShooterUUID();
            if (identity == null || most != identity.getMostSignificantBits() || least != identity.getLeastSignificantBits()) {
                this.shooterIdentity = new UUID(most, least);
            }
        }
    }
    
    public void particles() {
        if (this.field_70128_L || !this.field_70170_p.field_72995_K) {
            return;
        }
        final ILensEffect lens = this.getLensInstance();
        if (lens != null && !lens.doParticles(this, this.getSourceLens())) {
            return;
        }
        final Color color = new Color(this.getColor());
        float r = color.getRed() / 255.0f;
        float g = color.getGreen() / 255.0f;
        float b = color.getBlue() / 255.0f;
        float size;
        final float osize = size = this.getParticleSize();
        if (this.fake) {
            if (this.getMana() == this.getStartingMana()) {
                size = 2.0f;
            }
            else if (this.fullManaLastTick) {
                size = 4.0f;
            }
            if (!this.noParticles && this.shouldDoFakeParticles()) {
                Botania.proxy.sparkleFX(this.field_70165_t, this.field_70163_u, this.field_70161_v, r, g, b, 0.4f * size, 1, true);
            }
        }
        else {
            final boolean monocle = Botania.proxy.isClientPlayerWearingMonocle();
            if (monocle) {
                Botania.proxy.setWispFXDepthTest(false);
            }
            if (ConfigHandler.subtlePowerSystem) {
                Botania.proxy.wispFX(this.field_70165_t, this.field_70163_u, this.field_70161_v, r, g, b, 0.1f * size, (float)(Math.random() - 0.5) * 0.02f, (float)(Math.random() - 0.5) * 0.02f, (float)(Math.random() - 0.5) * 0.01f);
            }
            else {
                final float or = r;
                final float og = g;
                final float ob = b;
                final double luminance = 0.2126 * r + 0.7152 * g + 0.0722 * b;
                final double savedPosX = this.field_70165_t;
                final double savedPosY = this.field_70163_u;
                final double savedPosZ = this.field_70161_v;
                Vector3 currentPos = Vector3.fromEntity((Entity)this);
                final Vector3 oldPos = new Vector3(this.field_70169_q, this.field_70167_r, this.field_70166_s);
                Vector3 diffVec = oldPos.subtract(currentPos);
                final Vector3 diffVecNorm = diffVec.normalize();
                final double distance = 0.095;
                do {
                    if (luminance < 0.1) {
                        r = or + (float)Math.random() * 0.125f;
                        g = og + (float)Math.random() * 0.125f;
                        b = ob + (float)Math.random() * 0.125f;
                    }
                    size = osize + ((float)Math.random() - 0.5f) * 0.065f + (float)Math.sin(new Random(this.field_96093_i.getMostSignificantBits()).nextInt(9001)) * 0.4f;
                    Botania.proxy.wispFX(this.field_70165_t, this.field_70163_u, this.field_70161_v, r, g, b, 0.2f * size, (float)(-this.field_70159_w) * 0.01f, (float)(-this.field_70181_x) * 0.01f, (float)(-this.field_70179_y) * 0.01f);
                    this.field_70165_t += diffVecNorm.x * distance;
                    this.field_70163_u += diffVecNorm.y * distance;
                    this.field_70161_v += diffVecNorm.z * distance;
                    currentPos = Vector3.fromEntity((Entity)this);
                    diffVec = oldPos.subtract(currentPos);
                    if (this.getEntityData().func_74764_b("orbit")) {
                        break;
                    }
                } while (Math.abs(diffVec.mag()) > distance);
                Botania.proxy.wispFX(this.field_70165_t, this.field_70163_u, this.field_70161_v, or, og, ob, 0.1f * size, (float)(Math.random() - 0.5) * 0.06f, (float)(Math.random() - 0.5) * 0.06f, (float)(Math.random() - 0.5) * 0.06f);
                this.field_70165_t = savedPosX;
                this.field_70163_u = savedPosY;
                this.field_70161_v = savedPosZ;
            }
            if (monocle) {
                Botania.proxy.setWispFXDepthTest(true);
            }
        }
    }
    
    public float getParticleSize() {
        return this.getMana() / (float)this.getStartingMana();
    }
    
    protected void func_70184_a(@Nonnull final RayTraceResult rtr) {
        boolean collided = false;
        boolean dead = false;
        if (rtr.field_72308_g == null) {
            final TileEntity tile = this.field_70170_p.func_175625_s(rtr.func_178782_a());
            final IBlockState state = this.field_70170_p.func_180495_p(rtr.func_178782_a());
            final Block block = state.func_177230_c();
            if ((block instanceof IManaCollisionGhost && ((IManaCollisionGhost)block).isGhost(state, this.field_70170_p, rtr.func_178782_a()) && !(block instanceof IManaTrigger)) || block instanceof BlockBush || block instanceof BlockLeaves) {
                return;
            }
            if (BotaniaAPI.internalHandler.isBuildcraftPipe(tile)) {
                return;
            }
            final BlockPos coords = this.getBurstSourceBlockPos();
            if (tile != null && !tile.func_174877_v().equals((Object)coords)) {
                this.collidedTile = tile;
            }
            if (tile == null || !tile.func_174877_v().equals((Object)coords)) {
                if (!this.fake && !this.noParticles && (!this.field_70170_p.field_72995_K || tile instanceof IClientManaHandler) && tile != null && tile instanceof IManaReceiver && ((IManaReceiver)tile).canRecieveManaFromBursts()) {
                    this.onRecieverImpact((IManaReceiver)tile, tile.func_174877_v());
                }
                if (block instanceof IManaTrigger) {
                    ((IManaTrigger)block).onBurstCollision(this, this.field_70170_p, rtr.func_178782_a());
                }
                final boolean ghost = block instanceof IManaCollisionGhost;
                dead = !ghost;
                if (ghost) {
                    return;
                }
            }
            collided = true;
        }
        final ILensEffect lens = this.getLensInstance();
        if (lens != null) {
            dead = lens.collideBurst(this, rtr, this.collidedTile != null && this.collidedTile instanceof IManaReceiver && ((IManaReceiver)this.collidedTile).canRecieveManaFromBursts(), dead, this.getSourceLens());
        }
        if (collided && !this.hasAlreadyCollidedAt(rtr.func_178782_a())) {
            this.alreadyCollidedAt.add(rtr.func_178782_a());
        }
        if (dead && !this.field_70128_L) {
            if (!this.fake) {
                final Color color = new Color(this.getColor());
                final float r = color.getRed() / 255.0f;
                final float g = color.getGreen() / 255.0f;
                final float b = color.getBlue() / 255.0f;
                final int mana = this.getMana();
                final int maxMana = this.getStartingMana();
                final float size = mana / (float)maxMana;
                if (!ConfigHandler.subtlePowerSystem) {
                    for (int i = 0; i < 4; ++i) {
                        Botania.proxy.wispFX(this.field_70165_t, this.field_70163_u, this.field_70161_v, r, g, b, 0.15f * size, (float)(Math.random() - 0.5) * 0.04f, (float)(Math.random() - 0.5) * 0.04f, (float)(Math.random() - 0.5) * 0.04f);
                    }
                }
                Botania.proxy.sparkleFX((float)this.field_70165_t, (float)this.field_70163_u, (float)this.field_70161_v, r, g, b, 4.0f, 2);
            }
            this.func_70106_y();
        }
    }
    
    private void onRecieverImpact(final IManaReceiver tile, final BlockPos pos) {
        final ILensEffect lens = this.getLensInstance();
        int mana = this.getMana();
        if (lens != null) {
            final ItemStack stack = this.getSourceLens();
            mana = lens.getManaToTransfer(this, this, stack, tile);
        }
        if (tile instanceof IManaCollector) {
            mana *= (int)((IManaCollector)tile).getManaYieldMultiplier(this);
        }
        tile.recieveMana(mana);
        if (tile instanceof IThrottledPacket) {
            ((IThrottledPacket)tile).markDispatchable();
        }
        else {
            VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_70170_p, pos);
        }
    }
    
    public void func_70106_y() {
        super.func_70106_y();
        if (!this.fake) {
            final TileEntity tile = this.getShooter();
            if (tile != null && tile instanceof IManaSpreader) {
                ((IManaSpreader)tile).setCanShoot(true);
            }
        }
        else {
            this.setDeathTicksForFakeParticle();
        }
    }
    
    private TileEntity getShooter() {
        return this.field_70170_p.func_175625_s(this.getBurstSourceBlockPos());
    }
    
    protected float func_70185_h() {
        return this.getGravity();
    }
    
    public boolean isFake() {
        return this.fake;
    }
    
    public void setFake(final boolean fake) {
        this.fake = fake;
    }
    
    public void setScanBeam() {
        this.scanBeam = true;
    }
    
    public int getColor() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityManaBurst.COLOR);
    }
    
    public void setColor(final int color) {
        this.field_70180_af.func_187227_b((DataParameter)EntityManaBurst.COLOR, (Object)color);
    }
    
    public int getMana() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityManaBurst.MANA);
    }
    
    public void setMana(final int mana) {
        this.field_70180_af.func_187227_b((DataParameter)EntityManaBurst.MANA, (Object)mana);
    }
    
    public int getStartingMana() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityManaBurst.START_MANA);
    }
    
    public void setStartingMana(final int mana) {
        this.field_70180_af.func_187227_b((DataParameter)EntityManaBurst.START_MANA, (Object)mana);
    }
    
    public int getMinManaLoss() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityManaBurst.MIN_MANA_LOSS);
    }
    
    public void setMinManaLoss(final int minManaLoss) {
        this.field_70180_af.func_187227_b((DataParameter)EntityManaBurst.MIN_MANA_LOSS, (Object)minManaLoss);
    }
    
    public float getManaLossPerTick() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntityManaBurst.MANA_LOSS_PER_TICK);
    }
    
    public void setManaLossPerTick(final float mana) {
        this.field_70180_af.func_187227_b((DataParameter)EntityManaBurst.MANA_LOSS_PER_TICK, (Object)mana);
    }
    
    public float getGravity() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntityManaBurst.GRAVITY);
    }
    
    public void setGravity(final float gravity) {
        this.field_70180_af.func_187227_b((DataParameter)EntityManaBurst.GRAVITY, (Object)gravity);
    }
    
    public BlockPos getBurstSourceBlockPos() {
        return (BlockPos)this.field_70180_af.func_187225_a((DataParameter)EntityManaBurst.SOURCE_COORDS);
    }
    
    public void setBurstSourceCoords(final BlockPos pos) {
        this.field_70180_af.func_187227_b((DataParameter)EntityManaBurst.SOURCE_COORDS, (Object)pos);
    }
    
    public ItemStack getSourceLens() {
        return (ItemStack)this.field_70180_af.func_187225_a((DataParameter)EntityManaBurst.SOURCE_LENS);
    }
    
    public void setSourceLens(final ItemStack lens) {
        this.field_70180_af.func_187227_b((DataParameter)EntityManaBurst.SOURCE_LENS, (Object)lens);
    }
    
    public int getTicksExisted() {
        return this._ticksExisted;
    }
    
    public void setTicksExisted(final int ticks) {
        this._ticksExisted = ticks;
    }
    
    private ILensEffect getLensInstance() {
        final ItemStack lens = this.getSourceLens();
        if (!lens.func_190926_b() && lens.func_77973_b() instanceof ILensEffect) {
            return (ILensEffect)lens.func_77973_b();
        }
        return null;
    }
    
    public void setMotion(final double x, final double y, final double z) {
        this.field_70159_w = x;
        this.field_70181_x = y;
        this.field_70179_y = z;
    }
    
    public boolean hasAlreadyCollidedAt(final BlockPos pos) {
        return this.alreadyCollidedAt.contains(pos);
    }
    
    public void setCollidedAt(final BlockPos pos) {
        if (!this.hasAlreadyCollidedAt(pos)) {
            this.alreadyCollidedAt.add(pos.func_185334_h());
        }
    }
    
    public void setShooterUUID(final UUID uuid) {
        this.shooterIdentity = uuid;
    }
    
    public UUID getShooterUUID() {
        return this.shooterIdentity;
    }
    
    public void ping() {
        final TileEntity tile = this.getShooter();
        if (tile != null && tile instanceof IPingable) {
            ((IPingable)tile).pingback(this, this.getShooterUUID());
        }
    }
    
    protected boolean shouldDoFakeParticles() {
        if (ConfigHandler.staticWandBeam) {
            return true;
        }
        final TileEntity tile = this.getShooter();
        return tile != null && tile instanceof IManaSpreader && ((this.getMana() != this.getStartingMana() && this.fullManaLastTick) || Math.abs(((IManaSpreader)tile).getBurstParticleTick() - this.getTicksExisted()) < 4);
    }
    
    private void incrementFakeParticleTick() {
        final TileEntity tile = this.getShooter();
        if (tile != null && tile instanceof IManaSpreader) {
            final IManaSpreader spreader = (IManaSpreader)tile;
            spreader.setBurstParticleTick(spreader.getBurstParticleTick() + 2);
            if (spreader.getLastBurstDeathTick() != -1 && spreader.getBurstParticleTick() > spreader.getLastBurstDeathTick()) {
                spreader.setBurstParticleTick(0);
            }
        }
    }
    
    private void setDeathTicksForFakeParticle() {
        final BlockPos coords = this.getBurstSourceBlockPos();
        final TileEntity tile = this.field_70170_p.func_175625_s(coords);
        if (tile != null && tile instanceof IManaSpreader) {
            ((IManaSpreader)tile).setLastBurstDeathTick(this.getTicksExisted());
        }
    }
    
    static {
        COLOR = EntityDataManager.func_187226_a((Class)EntityManaBurst.class, DataSerializers.field_187192_b);
        MANA = EntityDataManager.func_187226_a((Class)EntityManaBurst.class, DataSerializers.field_187192_b);
        START_MANA = EntityDataManager.func_187226_a((Class)EntityManaBurst.class, DataSerializers.field_187192_b);
        MIN_MANA_LOSS = EntityDataManager.func_187226_a((Class)EntityManaBurst.class, DataSerializers.field_187192_b);
        MANA_LOSS_PER_TICK = EntityDataManager.func_187226_a((Class)EntityManaBurst.class, DataSerializers.field_187193_c);
        GRAVITY = EntityDataManager.func_187226_a((Class)EntityManaBurst.class, DataSerializers.field_187193_c);
        SOURCE_COORDS = EntityDataManager.func_187226_a((Class)EntityManaBurst.class, DataSerializers.field_187200_j);
        SOURCE_LENS = EntityDataManager.func_187226_a((Class)EntityManaBurst.class, DataSerializers.field_187196_f);
    }
    
    public static class PositionProperties
    {
        public final BlockPos coords;
        public final IBlockState state;
        public boolean invalid;
        
        public PositionProperties(final Entity entity) {
            this.invalid = false;
            final int x = MathHelper.func_76128_c(entity.field_70165_t);
            final int y = MathHelper.func_76128_c(entity.field_70163_u);
            final int z = MathHelper.func_76128_c(entity.field_70161_v);
            this.coords = new BlockPos(x, y, z);
            this.state = entity.field_70170_p.func_180495_p(this.coords);
        }
        
        public boolean coordsEqual(final PositionProperties props) {
            return this.coords.equals((Object)props.coords);
        }
        
        public boolean contentsEqual(final World world) {
            if (!world.func_175667_e(this.coords)) {
                this.invalid = true;
                return false;
            }
            return world.func_180495_p(this.coords) == this.state;
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.coords, this.state);
        }
        
        @Override
        public boolean equals(final Object o) {
            return o instanceof PositionProperties && ((PositionProperties)o).state == this.state && ((PositionProperties)o).coords.equals((Object)this.coords);
        }
    }
}
