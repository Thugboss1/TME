// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.alchemyArray;

import java.util.UUID;
import com.mojang.authlib.GameProfile;
import WayofTime.bloodmagic.fakePlayer.FakePlayerBM;
import WayofTime.bloodmagic.tile.TileAlchemyArray;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.world.IBlockAccess;
import net.minecraft.pathfinding.NodeProcessor;
import net.minecraft.pathfinding.PathFinder;
import net.minecraft.pathfinding.WalkNodeProcessor;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.pathfinding.Path;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.world.World;
import java.util.Iterator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import java.util.HashSet;
import net.minecraft.entity.EntityLiving;
import java.util.Set;
import net.minecraftforge.common.util.FakePlayer;

public class AlchemyArrayEffectAttractor extends AlchemyArrayEffect
{
    private FakePlayer target;
    private Set<EntityLiving> tracking;
    private int counter;
    private int maxMobsAttracted;
    private int cooldown;
    
    public AlchemyArrayEffectAttractor(final String key) {
        super(key);
        this.tracking = new HashSet<EntityLiving>();
        this.counter = 0;
        this.maxMobsAttracted = 10000;
        this.cooldown = 50;
    }
    
    @Override
    public boolean update(final TileEntity tile, final int ticksActive) {
        if (tile.func_145831_w().field_72995_K) {
            return false;
        }
        final BlockPos pos = tile.func_174877_v();
        ++this.counter;
        if (this.counter < 10) {
            for (final EntityLiving ent : this.tracking) {
                this.onEntityTick(pos, ent);
            }
            return false;
        }
        this.counter = 0;
        final World world = tile.func_145831_w();
        final Set<EntityLiving> trackingThisTick = new HashSet<EntityLiving>();
        final List<EntityLiving> entsInBounds = world.func_72872_a((Class)EntityLiving.class, this.getBounds(pos));
        for (final EntityLiving ent2 : entsInBounds) {
            if (!ent2.field_70128_L) {
                final double x = pos.func_177958_n() + 0.5 - ent2.field_70165_t;
                final double y = pos.func_177956_o() + 1.0 - ent2.field_70163_u;
                final double z = pos.func_177952_p() + 0.5 - ent2.field_70161_v;
                final double distance = Math.sqrt(x * x + y * y + z * z);
                if (distance < 2.0 && this.tracking.contains(ent2)) {
                    this.setEntityCooldown(pos, ent2, this.cooldown);
                    this.removeAssignedAITask(pos, ent2);
                }
                else if (!this.canEntityBeTracked(pos, ent2)) {
                    this.decrementEntityCooldown(pos, ent2);
                }
                else if (this.tracking.contains(ent2)) {
                    trackingThisTick.add(ent2);
                    this.onEntityTick(pos, ent2);
                }
                else {
                    if (this.tracking.size() >= this.maxMobsAttracted || !this.trackMob(pos, ent2)) {
                        continue;
                    }
                    trackingThisTick.add(ent2);
                    this.onTracked(ent2);
                }
            }
        }
        for (final EntityLiving e : this.tracking) {
            if (!trackingThisTick.contains(e)) {
                this.onUntracked(e);
            }
        }
        this.tracking.clear();
        this.tracking = trackingThisTick;
        return false;
    }
    
    public boolean canEntityBeTracked(final BlockPos pos, final EntityLiving entity) {
        return this.getEntityCooldown(pos, entity) <= 0;
    }
    
    private String getPosKey(final BlockPos pos) {
        return "BMAttractor:" + pos;
    }
    
    public int getEntityCooldown(final BlockPos pos, final EntityLiving entity) {
        return entity.getEntityData().func_74762_e(this.getPosKey(pos));
    }
    
    public void setEntityCooldown(final BlockPos pos, final EntityLiving entity, final int cooldown) {
        entity.getEntityData().func_74768_a(this.getPosKey(pos), cooldown);
    }
    
    public void decrementEntityCooldown(final BlockPos pos, final EntityLiving entity) {
        final int cooldown = this.getEntityCooldown(pos, entity);
        if (cooldown > 0) {
            this.setEntityCooldown(pos, entity, cooldown - 1);
        }
    }
    
    public AxisAlignedBB getBounds(final BlockPos pos) {
        return new AxisAlignedBB(pos).func_72321_a((double)this.getRange(), (double)this.getRange(), (double)this.getRange());
    }
    
    public float getRange() {
        return 10.0f;
    }
    
    private void onUntracked(final EntityLiving e) {
        if (e instanceof EntityEnderman) {
            e.getEntityData().func_74757_a("BM:tracked", false);
        }
    }
    
    private void onTracked(final EntityLiving e) {
        if (e instanceof EntityEnderman) {
            e.getEntityData().func_74757_a("BM:tracked", true);
        }
    }
    
    private void onEntityTick(final BlockPos pos, final EntityLiving ent) {
        if (ent instanceof EntitySlime) {
            ent.func_70625_a((Entity)this.getTarget(ent.func_130014_f_(), pos), 10.0f, 20.0f);
        }
        else if (ent instanceof EntitySilverfish) {
            if (this.counter < 10) {
                return;
            }
            final EntitySilverfish sf = (EntitySilverfish)ent;
            final Path pathentity = this.getPathEntityToEntity((Entity)ent, (Entity)this.getTarget(ent.func_130014_f_(), pos), this.getRange());
            sf.func_70661_as().func_75484_a(pathentity, (double)sf.func_70689_ay());
        }
        else if (ent instanceof EntityBlaze) {
            final double x = pos.func_177958_n() + 0.5 - ent.field_70165_t;
            final double y = pos.func_177956_o() + 1.0 - ent.field_70163_u;
            final double z = pos.func_177952_p() + 0.5 - ent.field_70161_v;
            final double distance = Math.sqrt(x * x + y * y + z * z);
            if (distance > 1.25) {
                final double speed = 0.01;
                ent.field_70159_w += x / distance * speed;
                if (y > 0.0) {
                    ent.field_70181_x += (0.3 - ent.field_70181_x) * 0.3;
                }
                ent.field_70179_y += z / distance * speed;
            }
        }
        else if (ent instanceof EntityPigZombie || ent instanceof EntitySpider) {
            this.forceMove(pos, ent);
        }
        else if (ent instanceof EntityEnderman) {
            ent.func_70624_b((EntityLivingBase)this.getTarget(ent.func_130014_f_(), pos));
        }
    }
    
    private void forceMove(final BlockPos pos, final EntityLiving ent) {
        final double x = pos.func_177958_n() + 0.5 - ent.field_70165_t;
        final double y = pos.func_177956_o() + 1.0 - ent.field_70163_u;
        final double z = pos.func_177952_p() + 0.5 - ent.field_70161_v;
        final double distance = Math.sqrt(x * x + y * y + z * z);
        if (distance > 2.0) {
            final EntityMob mod = (EntityMob)ent;
            mod.func_70625_a((Entity)this.getTarget(ent.func_130014_f_(), pos), 180.0f, 0.0f);
            mod.func_70605_aq().func_188488_a(0.0f, 0.3f);
            if (mod.field_70163_u < pos.func_177956_o()) {
                mod.func_70637_d(true);
            }
            else {
                mod.func_70637_d(false);
            }
        }
    }
    
    public Path getPathEntityToEntity(final Entity entity, final Entity targetEntity, final float range) {
        final int targX = MathHelper.func_76128_c(targetEntity.field_70165_t);
        final int targY = MathHelper.func_76128_c(targetEntity.field_70163_u + 1.0);
        final int targZ = MathHelper.func_76128_c(targetEntity.field_70161_v);
        final PathFinder pf = new PathFinder((NodeProcessor)new WalkNodeProcessor());
        return pf.func_186336_a((IBlockAccess)targetEntity.func_130014_f_(), (EntityLiving)entity, new BlockPos(targX, targY, targZ), range);
    }
    
    private boolean trackMob(final BlockPos pos, final EntityLiving ent) {
        if (this.useSetTarget(ent)) {
            ent.func_70624_b((EntityLivingBase)this.getTarget(ent.func_130014_f_(), pos));
            return true;
        }
        if (this.useSpecialCase(ent)) {
            return this.applySpecialCase(pos, ent);
        }
        return this.attractUsingAITask(pos, ent);
    }
    
    private boolean useSetTarget(final EntityLiving ent) {
        return ent instanceof EntityPigZombie || ent instanceof EntitySpider || ent instanceof EntitySilverfish;
    }
    
    public void removeAssignedAITask(final BlockPos pos, final EntityLiving ent) {
        final Set<EntityAITasks.EntityAITaskEntry> entries = ent.field_70714_bg.field_75782_a;
        EntityAIBase remove = null;
        for (final EntityAITasks.EntityAITaskEntry entry : entries) {
            if (entry.field_75733_a instanceof AttractTask) {
                final AttractTask at = (AttractTask)entry.field_75733_a;
                if (!at.coord.equals((Object)pos)) {
                    continue;
                }
                remove = entry.field_75733_a;
            }
        }
        if (remove != null) {
            ent.field_70714_bg.func_85156_a(remove);
        }
    }
    
    private boolean attractUsingAITask(final BlockPos pos, final EntityLiving ent) {
        this.tracking.add(ent);
        final Set<EntityAITasks.EntityAITaskEntry> entries = ent.field_70714_bg.field_75782_a;
        EntityAIBase remove = null;
        for (final EntityAITasks.EntityAITaskEntry entry : entries) {
            if (entry.field_75733_a instanceof AttractTask) {
                final AttractTask at = (AttractTask)entry.field_75733_a;
                if (!at.coord.equals((Object)pos) && at.func_75250_a()) {
                    return false;
                }
                remove = entry.field_75733_a;
            }
        }
        if (remove != null) {
            ent.field_70714_bg.func_85156_a(remove);
        }
        this.cancelCurrentTasks(ent);
        ent.field_70714_bg.func_75776_a(0, (EntityAIBase)new AttractTask(ent, this.getTarget(ent.func_130014_f_(), pos), pos));
        return true;
    }
    
    private void cancelCurrentTasks(final EntityLiving ent) {
        final Iterator<EntityAITasks.EntityAITaskEntry> iterator = ent.field_70714_bg.field_75782_a.iterator();
        final List<EntityAITasks.EntityAITaskEntry> currentTasks = new ArrayList<EntityAITasks.EntityAITaskEntry>();
        while (iterator.hasNext()) {
            final EntityAITasks.EntityAITaskEntry entityaitaskentry = iterator.next();
            if (entityaitaskentry != null) {
                if (entityaitaskentry.field_75733_a instanceof AttractTask) {
                    continue;
                }
                currentTasks.add(entityaitaskentry);
            }
        }
        for (final EntityAITasks.EntityAITaskEntry task : currentTasks) {
            ent.field_70714_bg.func_85156_a(task.field_75733_a);
            ent.field_70714_bg.func_75776_a(task.field_75731_b, task.field_75733_a);
        }
    }
    
    private boolean applySpecialCase(final BlockPos pos, final EntityLiving ent) {
        if (ent instanceof EntitySlime) {
            ent.func_70625_a((Entity)this.getTarget(ent.func_130014_f_(), pos), 10.0f, 20.0f);
            return true;
        }
        if (ent instanceof EntitySilverfish) {
            final EntitySilverfish es = (EntitySilverfish)ent;
            final Path pathentity = this.getPathEntityToEntity((Entity)ent, (Entity)this.getTarget(ent.func_130014_f_(), pos), this.getRange());
            es.func_70661_as().func_75484_a(pathentity, (double)es.func_70689_ay());
            return true;
        }
        return ent instanceof EntityBlaze;
    }
    
    private boolean useSpecialCase(final EntityLiving ent) {
        return ent instanceof EntitySlime || ent instanceof EntitySilverfish || ent instanceof EntityBlaze;
    }
    
    public FakePlayer getTarget(final World world, final BlockPos pos) {
        if (this.target == null) {
            this.target = new Target(world, pos);
        }
        return this.target;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public AlchemyArrayEffect getNewCopy() {
        return new AlchemyArrayEffectAttractor(this.key);
    }
    
    private static class AttractTask extends EntityAIBase
    {
        private EntityLiving mob;
        private BlockPos coord;
        private FakePlayer target;
        private int updatesSincePathing;
        private boolean started;
        
        private AttractTask(final EntityLiving mob, final FakePlayer target, final BlockPos coord) {
            this.started = false;
            this.mob = mob;
            this.coord = coord;
            this.target = target;
        }
        
        public boolean func_75250_a() {
            boolean res = false;
            final TileEntity te = this.mob.func_130014_f_().func_175625_s(this.coord);
            if (te instanceof TileAlchemyArray) {
                res = true;
            }
            return res;
        }
        
        public void func_75251_c() {
            this.started = false;
            this.updatesSincePathing = 0;
        }
        
        public boolean func_75252_g() {
            return true;
        }
        
        public void func_75246_d() {
            if (!this.started || this.updatesSincePathing > 20) {
                this.started = true;
                final int speed = 1;
                final boolean res = this.mob.func_70661_as().func_75497_a((Entity)this.target, (double)speed);
                if (!res) {
                    this.mob.func_70661_as().func_75492_a(this.target.field_70165_t, this.target.field_70163_u + 1.0, this.target.field_70161_v, (double)speed);
                }
                this.updatesSincePathing = 0;
            }
            else {
                ++this.updatesSincePathing;
            }
        }
    }
    
    private class Target extends FakePlayerBM
    {
        public Target(final World world, final BlockPos pos) {
            super(world, pos, new GameProfile((UUID)null, "bloodmagicArrayAttractor:" + pos));
            ++this.field_70163_u;
        }
    }
}
