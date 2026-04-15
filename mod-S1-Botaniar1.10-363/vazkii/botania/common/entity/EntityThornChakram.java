// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockBush;
import javax.annotation.Nonnull;
import net.minecraft.util.math.RayTraceResult;
import vazkii.botania.common.item.ModItems;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.entity.Entity;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.projectile.EntityThrowable;

public class EntityThornChakram extends EntityThrowable
{
    private static final DataParameter<Integer> BOUNCES;
    private static final DataParameter<Boolean> FLARE;
    private static final DataParameter<Integer> RETURN_TO;
    private static final int MAX_BOUNCES = 16;
    private boolean bounced;
    private ItemStack stack;
    
    public EntityThornChakram(final World world) {
        super(world);
        this.bounced = false;
        this.stack = ItemStack.field_190927_a;
    }
    
    public EntityThornChakram(final World world, final EntityLivingBase e, final ItemStack stack) {
        super(world, e);
        this.bounced = false;
        this.stack = ItemStack.field_190927_a;
        this.stack = stack.func_77946_l();
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityThornChakram.BOUNCES, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityThornChakram.FLARE, (Object)false);
        this.field_70180_af.func_187214_a((DataParameter)EntityThornChakram.RETURN_TO, (Object)(-1));
    }
    
    public boolean func_180427_aV() {
        return true;
    }
    
    public void func_70071_h_() {
        final double mx = this.field_70159_w;
        final double my = this.field_70181_x;
        final double mz = this.field_70179_y;
        super.func_70071_h_();
        if (!this.bounced) {
            this.field_70159_w = mx;
            this.field_70181_x = my;
            this.field_70179_y = mz;
        }
        this.bounced = false;
        if (this.isReturning()) {
            final Entity thrower = (Entity)this.func_85052_h();
            if (thrower != null) {
                final Vector3 motion = Vector3.fromEntityCenter(thrower).subtract(Vector3.fromEntityCenter((Entity)this)).normalize();
                this.field_70159_w = motion.x;
                this.field_70181_x = motion.y;
                this.field_70179_y = motion.z;
            }
        }
        if (this.field_70170_p.field_72995_K && this.isFire()) {
            final double r = 0.1;
            final double m = 0.1;
            for (int i = 0; i < 3; ++i) {
                this.field_70170_p.func_175688_a(EnumParticleTypes.FLAME, this.field_70165_t + r * (Math.random() - 0.5), this.field_70163_u + r * (Math.random() - 0.5), this.field_70161_v + r * (Math.random() - 0.5), m * (Math.random() - 0.5), m * (Math.random() - 0.5), m * (Math.random() - 0.5), new int[0]);
            }
        }
        if (!this.field_70170_p.field_72995_K && (this.getTimesBounced() >= 16 || this.field_70173_aa > 60)) {
            final EntityLivingBase thrower2 = this.func_85052_h();
            if (thrower2 == null) {
                this.dropAndKill();
            }
            else {
                this.setEntityToReturnTo(thrower2.func_145782_y());
                if (this.func_70068_e((Entity)thrower2) < 2.0) {
                    this.dropAndKill();
                }
            }
        }
    }
    
    private void dropAndKill() {
        final ItemStack stack = this.getItemStack();
        final EntityItem item = new EntityItem(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, stack);
        this.field_70170_p.func_72838_d((Entity)item);
        this.func_70106_y();
    }
    
    private ItemStack getItemStack() {
        return this.stack.func_190926_b() ? new ItemStack(ModItems.thornChakram, 1, (int)(this.isFire() ? 1 : 0)) : this.stack.func_77946_l();
    }
    
    protected void func_70184_a(@Nonnull final RayTraceResult pos) {
        if (this.isReturning()) {
            return;
        }
        switch (pos.field_72313_a) {
            case BLOCK: {
                final Block block = this.field_70170_p.func_180495_p(pos.func_178782_a()).func_177230_c();
                if (block instanceof BlockBush || block instanceof BlockLeaves) {
                    return;
                }
                final int bounces = this.getTimesBounced();
                if (bounces < 16) {
                    final Vector3 currentMovementVec = new Vector3(this.field_70159_w, this.field_70181_x, this.field_70179_y);
                    final EnumFacing dir = pos.field_178784_b;
                    final Vector3 normalVector = new Vector3(dir.func_82601_c(), dir.func_96559_d(), dir.func_82599_e()).normalize();
                    final Vector3 movementVec = normalVector.multiply(-2.0 * currentMovementVec.dotProduct(normalVector)).add(currentMovementVec);
                    this.field_70159_w = movementVec.x;
                    this.field_70181_x = movementVec.y;
                    this.field_70179_y = movementVec.z;
                    this.bounced = true;
                    if (!this.field_70170_p.field_72995_K) {
                        this.setTimesBounced(this.getTimesBounced() + 1);
                    }
                    break;
                }
                break;
            }
            case ENTITY: {
                if (!this.field_70170_p.field_72995_K && pos.field_72308_g != null && pos.field_72308_g instanceof EntityLivingBase && pos.field_72308_g != this.func_85052_h()) {
                    final EntityLivingBase thrower = this.func_85052_h();
                    pos.field_72308_g.func_70097_a((thrower != null) ? ((thrower instanceof EntityPlayer) ? DamageSource.func_76356_a((Entity)this, (Entity)thrower) : DamageSource.func_76358_a(thrower)) : DamageSource.field_76377_j, 12.0f);
                    if (this.isFire()) {
                        pos.field_72308_g.func_70015_d(5);
                    }
                    else if (this.field_70170_p.field_73012_v.nextInt(3) == 0) {
                        ((EntityLivingBase)pos.field_72308_g).func_70690_d(new PotionEffect(MobEffects.field_76436_u, 60, 0));
                    }
                    break;
                }
                break;
            }
        }
    }
    
    protected float func_70185_h() {
        return 0.0f;
    }
    
    private int getTimesBounced() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityThornChakram.BOUNCES);
    }
    
    private void setTimesBounced(final int times) {
        this.field_70180_af.func_187227_b((DataParameter)EntityThornChakram.BOUNCES, (Object)times);
    }
    
    public boolean isFire() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityThornChakram.FLARE);
    }
    
    public void setFire(final boolean fire) {
        this.field_70180_af.func_187227_b((DataParameter)EntityThornChakram.FLARE, (Object)fire);
    }
    
    private boolean isReturning() {
        return this.getEntityToReturnTo() > -1;
    }
    
    private int getEntityToReturnTo() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityThornChakram.RETURN_TO);
    }
    
    private void setEntityToReturnTo(final int entityID) {
        this.field_70180_af.func_187227_b((DataParameter)EntityThornChakram.RETURN_TO, (Object)entityID);
    }
    
    public void func_70014_b(final NBTTagCompound compound) {
        super.func_70014_b(compound);
        if (!this.stack.func_190926_b()) {
            compound.func_74782_a("fly_stack", (NBTBase)this.stack.func_77955_b(new NBTTagCompound()));
        }
        compound.func_74757_a("flare", this.isFire());
    }
    
    public void func_70037_a(final NBTTagCompound compound) {
        super.func_70037_a(compound);
        if (compound.func_74764_b("fly_stack")) {
            this.stack = new ItemStack(compound.func_74775_l("fly_stack"));
        }
        this.setFire(compound.func_74767_n("flare"));
    }
    
    static {
        BOUNCES = EntityDataManager.func_187226_a((Class)EntityThornChakram.class, DataSerializers.field_187192_b);
        FLARE = EntityDataManager.func_187226_a((Class)EntityThornChakram.class, DataSerializers.field_187198_h);
        RETURN_TO = EntityDataManager.func_187226_a((Class)EntityThornChakram.class, DataSerializers.field_187192_b);
    }
}
