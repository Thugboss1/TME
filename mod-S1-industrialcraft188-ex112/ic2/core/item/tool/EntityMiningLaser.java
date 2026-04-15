// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.tool;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.crafting.FurnaceRecipes;
import ic2.core.util.StackUtil;
import net.minecraft.world.Explosion;
import ic2.core.block.MaterialIC2TNT;
import net.minecraft.block.material.Material;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import ic2.core.ref.BlockName;
import net.minecraft.init.Blocks;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.event.world.BlockEvent;
import ic2.core.Ic2Player;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.MultiPartEntityPart;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EntityDamageSourceIndirect;
import ic2.core.ExplosionIC2;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import ic2.api.event.LaserEvent;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import ic2.core.IC2;
import ic2.core.util.Vector3;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.common.registry.IThrowableEntity;
import net.minecraft.entity.Entity;

public class EntityMiningLaser extends Entity implements IThrowableEntity
{
    public float range;
    public float power;
    public int blockBreaks;
    public boolean explosive;
    public static final double laserSpeed = 1.0;
    public EntityLivingBase owner;
    public boolean headingSet;
    public boolean smelt;
    private int ticksInAir;
    
    public EntityMiningLaser(final World world) {
        super(world);
        this.range = 0.0f;
        this.power = 0.0f;
        this.blockBreaks = 0;
        this.explosive = false;
        this.headingSet = false;
        this.smelt = false;
        this.ticksInAir = 0;
        this.func_70105_a(0.8f, 0.8f);
    }
    
    public EntityMiningLaser(final World world, final Vector3 start, final Vector3 dir, final EntityLivingBase owner, final float range, final float power, final int blockBreaks, final boolean explosive) {
        super(world);
        this.range = 0.0f;
        this.power = 0.0f;
        this.blockBreaks = 0;
        this.explosive = false;
        this.headingSet = false;
        this.smelt = false;
        this.ticksInAir = 0;
        this.owner = owner;
        this.func_70105_a(0.8f, 0.8f);
        this.func_70107_b(start.x, start.y, start.z);
        this.setLaserHeading(dir.x, dir.y, dir.z, 1.0);
        this.range = range;
        this.power = power;
        this.blockBreaks = blockBreaks;
        this.explosive = explosive;
    }
    
    protected void func_70088_a() {
    }
    
    public void setLaserHeading(final double motionX, final double motionY, final double motionZ, final double speed) {
        final double currentSpeed = Math.sqrt(motionX * motionX + motionY * motionY + motionZ * motionZ);
        this.field_70159_w = motionX / currentSpeed * speed;
        this.field_70181_x = motionY / currentSpeed * speed;
        this.field_70179_y = motionZ / currentSpeed * speed;
        final float n = (float)Math.toDegrees(Math.atan2(motionX, motionZ));
        this.field_70177_z = n;
        this.field_70126_B = n;
        final float n2 = (float)Math.toDegrees(Math.atan2(motionY, Math.sqrt(motionX * motionX + motionZ * motionZ)));
        this.field_70125_A = n2;
        this.field_70127_C = n2;
        this.headingSet = true;
    }
    
    public void func_70016_h(final double motionX, final double motionY, final double motionZ) {
        this.setLaserHeading(motionX, motionY, motionZ, 1.0);
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (IC2.platform.isSimulating() && (this.range < 1.0f || this.power <= 0.0f || this.blockBreaks <= 0)) {
            if (this.explosive) {
                this.explode();
            }
            this.func_70106_y();
            return;
        }
        ++this.ticksInAir;
        Vec3d oldPosition = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        Vec3d newPosition = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
        final World world = this.func_130014_f_();
        RayTraceResult result = world.func_147447_a(oldPosition, newPosition, false, true, false);
        oldPosition = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        if (result != null) {
            newPosition = new Vec3d(result.field_72307_f.field_72450_a, result.field_72307_f.field_72448_b, result.field_72307_f.field_72449_c);
        }
        else {
            newPosition = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
        }
        Entity hitEntity = null;
        final List<Entity> list = world.func_72839_b((Entity)this, this.func_174813_aQ().func_72321_a(this.field_70159_w, this.field_70181_x, this.field_70179_y).func_186662_g(1.0));
        double distance = 0.0;
        for (final Entity entity : list) {
            if (entity.func_70067_L()) {
                if (entity == this.owner && this.ticksInAir < 5) {
                    continue;
                }
                final AxisAlignedBB hitBox = entity.func_174813_aQ().func_186662_g(0.3);
                final RayTraceResult intercept = hitBox.func_72327_a(oldPosition, newPosition);
                if (intercept == null) {
                    continue;
                }
                final double newDistance = oldPosition.func_72438_d(intercept.field_72307_f);
                if (newDistance >= distance && distance != 0.0) {
                    continue;
                }
                hitEntity = entity;
                distance = newDistance;
            }
        }
        final RayTraceResult blockHit = result;
        if (hitEntity != null) {
            result = new RayTraceResult(hitEntity);
        }
        if (result != null && result.field_72313_a != RayTraceResult.Type.MISS && !world.field_72995_K) {
            if (this.explosive) {
                this.explode();
                this.func_70106_y();
                return;
            }
            switch (result.field_72313_a) {
                case ENTITY: {
                    if (this.hitEntity(result.field_72308_g)) {
                        break;
                    }
                    if (blockHit == null) {
                        this.power -= 0.5f;
                        break;
                    }
                    result = blockHit;
                }
                case BLOCK: {
                    if (!this.hitBlock(result.func_178782_a(), result.field_178784_b)) {
                        this.power -= 0.5f;
                        break;
                    }
                    break;
                }
                default: {
                    throw new RuntimeException("invalid hit type: " + result.field_72313_a);
                }
            }
        }
        else {
            this.power -= 0.5f;
        }
        this.func_70107_b(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
        this.range -= (float)Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y);
        if (this.func_70090_H()) {
            this.func_70106_y();
        }
    }
    
    private void explode() {
        final World world = this.func_130014_f_();
        final LaserEvent.LaserExplodesEvent event = new LaserEvent.LaserExplodesEvent(world, this, this.owner, this.range, this.power, this.blockBreaks, this.explosive, this.smelt, 5.0f, 0.85f, 0.55f);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            this.func_70106_y();
            return;
        }
        this.copyDataFromEvent(event);
        final ExplosionIC2 explosion = new ExplosionIC2(world, this, this.field_70165_t, this.field_70163_u, this.field_70161_v, event.explosionPower, event.explosionDropRate);
        explosion.doExplosion();
    }
    
    private boolean hitEntity(Entity entity) {
        final LaserEvent.LaserHitsEntityEvent event = new LaserEvent.LaserHitsEntityEvent(this.func_130014_f_(), this, this.owner, this.range, this.power, this.blockBreaks, this.explosive, this.smelt, entity);
        if (!MinecraftForge.EVENT_BUS.post((Event)event)) {
            this.copyDataFromEvent(event);
            entity = event.hitEntity;
            final int damage = (int)this.power;
            if (damage > 0) {
                entity.func_70015_d(damage * (this.smelt ? 2 : 1));
                if (entity.func_70097_a(new EntityDamageSourceIndirect("arrow", (Entity)this, (Entity)this.owner).func_76349_b(), (float)damage) && ((this.owner instanceof EntityPlayer && entity instanceof EntityDragon && ((EntityDragon)entity).func_110143_aJ() <= 0.0f) || (entity instanceof MultiPartEntityPart && ((MultiPartEntityPart)entity).field_70259_a instanceof EntityDragon && ((EntityLivingBase)((MultiPartEntityPart)entity).field_70259_a).func_110143_aJ() <= 0.0f))) {
                    IC2.achievements.issueAchievement((EntityPlayer)this.owner, "killDragonMiningLaser");
                }
            }
            this.func_70106_y();
            return true;
        }
        if (event.passThrough) {
            return false;
        }
        this.func_70106_y();
        return true;
    }
    
    private boolean hitBlock(final BlockPos pos, final EnumFacing side) {
        final World world = this.func_130014_f_();
        final LaserEvent.LaserHitsBlockEvent event = new LaserEvent.LaserHitsBlockEvent(world, this, this.owner, this.range, this.power, this.blockBreaks, this.explosive, this.smelt, pos, side, 0.9f, true, true);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            this.func_70106_y();
            return true;
        }
        this.copyDataFromEvent(event);
        final IBlockState state = world.func_180495_p(event.pos);
        final Block block = state.func_177230_c();
        final EntityPlayer playerOwner = (this.owner instanceof EntityPlayer) ? this.owner : Ic2Player.get(world);
        if (MinecraftForge.EVENT_BUS.post((Event)new BlockEvent.BreakEvent(world, pos, state, playerOwner))) {
            this.func_70106_y();
            return true;
        }
        if (block.isAir(state, (IBlockAccess)world, event.pos) || block == Blocks.field_150359_w || block == Blocks.field_150410_aZ || block == BlockName.glass.getInstance()) {
            return false;
        }
        if (world.field_72995_K) {
            return true;
        }
        final float hardness = state.func_185887_b(world, event.pos);
        if (hardness < 0.0f) {
            this.func_70106_y();
            return true;
        }
        this.power -= hardness / 1.5f;
        if (this.power < 0.0f) {
            return true;
        }
        final List<ItemStack> replacements = new ArrayList<ItemStack>();
        if (state.func_185904_a() == Material.field_151590_u || state.func_185904_a() == MaterialIC2TNT.instance) {
            block.func_180652_a(world, event.pos, new Explosion(world, (Entity)this, event.pos.func_177958_n() + 0.5, event.pos.func_177956_o() + 0.5, event.pos.func_177952_p() + 0.5, 1.0f, false, true));
        }
        else if (this.smelt) {
            if (state.func_185904_a() == Material.field_151575_d) {
                event.dropBlock = false;
            }
            else {
                for (final ItemStack isa : StackUtil.getDrops((IBlockAccess)world, event.pos, state, block, 0)) {
                    final ItemStack is = FurnaceRecipes.func_77602_a().func_151395_a(isa);
                    if (!StackUtil.isEmpty(is)) {
                        replacements.add(is);
                    }
                }
                event.dropBlock = replacements.isEmpty();
            }
        }
        if (event.removeBlock) {
            if (event.dropBlock) {
                block.func_180653_a(world, event.pos, state, event.dropChance, 0);
            }
            world.func_175698_g(event.pos);
            for (final ItemStack replacement : replacements) {
                if (!StackUtil.placeBlock(replacement, world, event.pos)) {
                    StackUtil.dropAsEntity(world, event.pos, replacement);
                }
                this.power = 0.0f;
            }
            if (world.field_73012_v.nextInt(10) == 0 && state.func_185904_a().func_76217_h()) {
                world.func_175656_a(event.pos, Blocks.field_150480_ab.func_176223_P());
            }
        }
        --this.blockBreaks;
        return true;
    }
    
    public void func_70014_b(final NBTTagCompound nbttagcompound) {
    }
    
    public void func_70037_a(final NBTTagCompound nbttagcompound) {
    }
    
    void copyDataFromEvent(final LaserEvent event) {
        this.owner = event.owner;
        this.range = event.range;
        this.power = event.power;
        this.blockBreaks = event.blockBreaks;
        this.explosive = event.explosive;
        this.smelt = event.smelt;
    }
    
    public Entity getThrower() {
        return (Entity)this.owner;
    }
    
    public void setThrower(final Entity entity) {
        if (entity instanceof EntityLivingBase) {
            this.owner = (EntityLivingBase)entity;
        }
    }
}
