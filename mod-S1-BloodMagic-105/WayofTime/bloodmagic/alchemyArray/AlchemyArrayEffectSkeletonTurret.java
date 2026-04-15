// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.alchemyArray;

import net.minecraft.entity.Entity;
import WayofTime.bloodmagic.tile.TileAlchemyArray;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.ai.EntityAITasks;
import java.util.ArrayList;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Iterator;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntityMob;
import com.google.common.base.Predicate;

public class AlchemyArrayEffectSkeletonTurret extends AlchemyArrayEffect
{
    public static Predicate<EntityMob> checkSkeleton;
    private EntitySkeleton turret;
    
    public AlchemyArrayEffectSkeletonTurret(final String key) {
        super(key);
    }
    
    @Override
    public boolean update(final TileEntity tile, final int ticksActive) {
        final BlockPos pos = tile.func_174877_v();
        if (this.turret != null && !this.turret.field_70128_L) {
            final double x = pos.func_177958_n() + 0.5 - this.turret.field_70165_t;
            final double y = pos.func_177956_o() + 1.0 - this.turret.field_70163_u;
            final double z = pos.func_177952_p() + 0.5 - this.turret.field_70161_v;
            final double distance = Math.sqrt(x * x + y * y + z * z);
            if (distance < 2.0) {
                return false;
            }
        }
        final World world = tile.func_145831_w();
        final List<EntitySkeleton> skeletonsInRange = world.func_72872_a((Class)EntitySkeleton.class, this.getBounds(pos));
        for (final EntitySkeleton entity : skeletonsInRange) {
            if (!entity.field_70128_L) {
                this.modifyAITargetTasks(entity);
                this.turret = entity;
                break;
            }
        }
        return false;
    }
    
    public AxisAlignedBB getBounds(final BlockPos pos) {
        return new AxisAlignedBB(pos).func_72321_a((double)this.getRange(), (double)this.getRange(), (double)this.getRange());
    }
    
    public float getRange() {
        return 0.0f;
    }
    
    private boolean modifyAITargetTasks(final EntitySkeleton entity) {
        this.cancelCurrentTargetTasks((EntityLiving)entity);
        entity.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)entity, (Class)EntityMob.class, 10, true, false, (Predicate)AlchemyArrayEffectSkeletonTurret.checkSkeleton));
        entity.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.0);
        entity.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(1.0);
        return true;
    }
    
    private void cancelCurrentTargetTasks(final EntityLiving entity) {
        final Iterator<EntityAITasks.EntityAITaskEntry> iterator = entity.field_70715_bh.field_75782_a.iterator();
        final List<EntityAITasks.EntityAITaskEntry> currentTasks = new ArrayList<EntityAITasks.EntityAITaskEntry>();
        while (iterator.hasNext()) {
            final EntityAITasks.EntityAITaskEntry entityaitaskentry = iterator.next();
            if (entityaitaskentry != null) {
                currentTasks.add(entityaitaskentry);
            }
        }
        for (final EntityAITasks.EntityAITaskEntry task : currentTasks) {
            entity.field_70715_bh.func_85156_a(task.field_75733_a);
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public AlchemyArrayEffect getNewCopy() {
        return new AlchemyArrayEffectSkeletonTurret(this.key);
    }
    
    static {
        AlchemyArrayEffectSkeletonTurret.checkSkeleton = (Predicate<EntityMob>)(input -> !(input instanceof EntitySkeleton));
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
}
