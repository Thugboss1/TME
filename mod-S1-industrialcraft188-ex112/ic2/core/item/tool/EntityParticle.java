// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.tool;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import ic2.core.util.StackUtil;
import net.minecraft.init.Blocks;
import ic2.core.ExplosionIC2;
import ic2.core.IC2;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.RayTraceResult;
import java.util.ArrayList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.nbt.NBTTagCompound;
import ic2.core.util.Quaternion;
import ic2.core.util.Util;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import ic2.core.util.Vector3;
import net.minecraftforge.fml.common.registry.IThrowableEntity;
import net.minecraft.entity.Entity;

public class EntityParticle extends Entity implements IThrowableEntity
{
    private double coreSize;
    private double influenceSize;
    private int lifeTime;
    private Entity owner;
    private Vector3[] radialTestVectors;
    
    public EntityParticle(final World world) {
        super(world);
        this.field_70145_X = true;
        this.lifeTime = 6000;
    }
    
    public EntityParticle(final World world, final EntityLivingBase owner1, final float speed, final double coreSize1, final double influenceSize1) {
        this(world);
        this.coreSize = coreSize1;
        this.influenceSize = influenceSize1;
        this.owner = (Entity)owner1;
        final Vector3 eyePos = Util.getEyePosition(this.owner);
        this.func_70107_b(eyePos.x, eyePos.y, eyePos.z);
        final Vector3 motion = new Vector3(owner1.func_70040_Z());
        final Vector3 ortho = motion.copy().cross(Vector3.UP).scaleTo(influenceSize1);
        final double stepAngle = Math.atan(0.5 / influenceSize1) * 2.0;
        final int steps = (int)Math.ceil(6.283185307179586 / stepAngle);
        final Quaternion q = new Quaternion().setFromAxisAngle(motion, stepAngle);
        (this.radialTestVectors = new Vector3[steps])[0] = ortho.copy();
        for (int i = 1; i < steps; ++i) {
            q.rotate(ortho);
            this.radialTestVectors[i] = ortho.copy();
        }
        motion.scale(speed);
        this.field_70159_w = motion.x;
        this.field_70181_x = motion.y;
        this.field_70179_y = motion.z;
    }
    
    protected void func_70088_a() {
    }
    
    protected void func_70037_a(final NBTTagCompound nbttagcompound) {
    }
    
    protected void func_70014_b(final NBTTagCompound nbttagcompound) {
    }
    
    public Entity getThrower() {
        return this.owner;
    }
    
    public void setThrower(final Entity entity) {
        this.owner = entity;
    }
    
    public void func_70071_h_() {
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        this.field_70165_t += this.field_70159_w;
        this.field_70163_u += this.field_70181_x;
        this.field_70161_v += this.field_70179_y;
        final Vector3 start = new Vector3(this.field_70169_q, this.field_70167_r, this.field_70166_s);
        final Vector3 end = new Vector3(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        final World world = this.func_130014_f_();
        RayTraceResult hit = world.func_72901_a(start.toVec3(), end.toVec3(), true);
        if (hit != null) {
            end.set(hit.field_72307_f);
            this.field_70165_t = hit.field_72307_f.field_72450_a;
            this.field_70163_u = hit.field_72307_f.field_72448_b;
            this.field_70161_v = hit.field_72307_f.field_72449_c;
        }
        final List<Entity> entitiesToCheck = world.func_72839_b((Entity)this, new AxisAlignedBB(this.field_70169_q, this.field_70167_r, this.field_70166_s, this.field_70165_t, this.field_70163_u, this.field_70161_v).func_186662_g(this.influenceSize));
        final List<RayTraceResult> entitiesInfluences = new ArrayList<RayTraceResult>();
        double minDistanceSq = start.distanceSquared(end);
        for (final Entity entity : entitiesToCheck) {
            if (entity != this.owner && entity.func_70067_L()) {
                final RayTraceResult entityInfluence = entity.func_174813_aQ().func_186662_g(this.influenceSize).func_72327_a(start.toVec3(), end.toVec3());
                if (entityInfluence == null) {
                    continue;
                }
                entitiesInfluences.add(entityInfluence);
                final RayTraceResult entityHit = entity.func_174813_aQ().func_186662_g(this.coreSize).func_72327_a(start.toVec3(), end.toVec3());
                if (entityHit == null) {
                    continue;
                }
                final double distanceSq = start.distanceSquared(entityHit.field_72307_f);
                if (distanceSq >= minDistanceSq) {
                    continue;
                }
                hit = entityHit;
                minDistanceSq = distanceSq;
            }
        }
        final double maxInfluenceDistance = Math.sqrt(minDistanceSq) + this.influenceSize;
        for (final RayTraceResult entityInfluence2 : entitiesInfluences) {
            if (start.distance(entityInfluence2.field_72307_f) <= maxInfluenceDistance) {
                this.onInfluence(entityInfluence2);
            }
        }
        if (this.radialTestVectors != null) {
            final Vector3 vForward = end.copy().sub(start);
            final double len = vForward.length();
            vForward.scale(1.0 / len);
            final Vector3 origin = new Vector3(start);
            final Vector3 tmp = new Vector3();
            for (int d = 0; d < len; ++d) {
                for (final Vector3 radialTestVector : this.radialTestVectors) {
                    origin.copy(tmp).add(radialTestVector);
                    final RayTraceResult influence = world.func_72901_a(origin.toVec3(), tmp.toVec3(), true);
                    if (influence != null) {
                        this.onInfluence(influence);
                    }
                }
                origin.add(vForward);
            }
        }
        if (hit != null) {
            this.onImpact(hit);
            this.func_70106_y();
        }
        else {
            --this.lifeTime;
            if (this.lifeTime <= 0) {
                this.func_70106_y();
            }
        }
    }
    
    protected void onImpact(final RayTraceResult hit) {
        if (!IC2.platform.isSimulating()) {
            return;
        }
        System.out.println("hit " + hit.field_72313_a + " " + hit.field_72307_f + " sim=" + IC2.platform.isSimulating());
        if (hit.field_72313_a != RayTraceResult.Type.BLOCK || IC2.platform.isSimulating()) {}
        final ExplosionIC2 explosion = new ExplosionIC2(this.func_130014_f_(), this.owner, hit.field_72307_f.field_72450_a, hit.field_72307_f.field_72448_b, hit.field_72307_f.field_72449_c, 18.0f, 0.95f, ExplosionIC2.Type.Heat);
        explosion.doExplosion();
    }
    
    protected void onInfluence(final RayTraceResult hit) {
        if (!IC2.platform.isSimulating()) {
            return;
        }
        System.out.println("influenced " + hit.field_72313_a + " " + hit.field_72307_f + " sim=" + IC2.platform.isSimulating());
        if (hit.field_72313_a == RayTraceResult.Type.BLOCK && IC2.platform.isSimulating()) {
            final World world = this.func_130014_f_();
            final IBlockState state = world.func_180495_p(hit.func_178782_a());
            final Block block = state.func_177230_c();
            if (block == Blocks.field_150355_j || block == Blocks.field_150358_i) {
                world.func_175698_g(hit.func_178782_a());
            }
            else {
                final List<ItemStack> drops = StackUtil.getDrops((IBlockAccess)world, hit.func_178782_a(), state, null, 0, true);
                if (drops.size() == 1 && StackUtil.getSize(drops.get(0)) == 1) {
                    final ItemStack existing = drops.get(0);
                    final ItemStack smelted = FurnaceRecipes.func_77602_a().func_151395_a(existing);
                    if (smelted != null && smelted.func_77973_b() instanceof ItemBlock) {
                        world.func_175656_a(hit.func_178782_a(), ((ItemBlock)smelted.func_77973_b()).func_179223_d().func_176223_P());
                    }
                    else if (block.isFlammable((IBlockAccess)world, hit.func_178782_a(), hit.field_178784_b)) {
                        world.func_175656_a(hit.func_178782_a().func_177972_a(hit.field_178784_b.func_176734_d()), Blocks.field_150480_ab.func_176223_P());
                    }
                }
            }
        }
    }
}
