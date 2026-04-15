// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.entities;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.world.Explosion;
import net.minecraft.util.EnumParticleTypes;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.common.util.IEExplosion;
import net.minecraft.entity.MoverType;
import net.minecraft.block.Block;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import com.google.common.base.Optional;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityTNTPrimed;

public class EntityIEExplosive extends EntityTNTPrimed
{
    float explosionPower;
    boolean explosionSmoke;
    boolean explosionFire;
    float explosionDropChance;
    public IBlockState block;
    String name;
    private static final DataParameter<Optional<IBlockState>> dataMarker_block;
    private static final DataParameter<Integer> dataMarker_fuse;
    
    public EntityIEExplosive(final World world) {
        super(world);
        this.explosionSmoke = true;
        this.explosionFire = false;
    }
    
    public EntityIEExplosive(final World world, final double x, final double y, final double z, final EntityLivingBase igniter, final IBlockState blockstate, final float explosionPower) {
        super(world, x, y, z, igniter);
        this.explosionSmoke = true;
        this.explosionFire = false;
        this.explosionPower = explosionPower;
        this.block = blockstate;
        this.explosionDropChance = 1.0f / explosionPower;
        this.setBlockSynced();
    }
    
    public EntityIEExplosive(final World world, final BlockPos pos, final EntityLivingBase igniter, final IBlockState blockstate, final float explosionPower) {
        this(world, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, igniter, blockstate, explosionPower);
    }
    
    public EntityIEExplosive setSmoking(final boolean smoke) {
        this.explosionSmoke = smoke;
        return this;
    }
    
    public EntityIEExplosive setFlaming(final boolean fire) {
        this.explosionFire = fire;
        return this;
    }
    
    public EntityIEExplosive setDropChance(final float chance) {
        this.explosionDropChance = chance;
        return this;
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityIEExplosive.dataMarker_block, (Object)Optional.absent());
        this.field_70180_af.func_187214_a((DataParameter)EntityIEExplosive.dataMarker_fuse, (Object)0);
    }
    
    public void setBlockSynced() {
        if (this.block != null) {
            this.field_70180_af.func_187227_b((DataParameter)EntityIEExplosive.dataMarker_block, (Object)Optional.of((Object)this.block));
            this.field_70180_af.func_187227_b((DataParameter)EntityIEExplosive.dataMarker_fuse, (Object)this.func_184536_l());
        }
    }
    
    public void getBlockSynced() {
        this.block = (IBlockState)((Optional)this.field_70180_af.func_187225_a((DataParameter)EntityIEExplosive.dataMarker_block)).orNull();
        this.func_184534_a((int)this.field_70180_af.func_187225_a((DataParameter)EntityIEExplosive.dataMarker_fuse));
    }
    
    public String func_70005_c_() {
        if (this.block != null && this.name == null) {
            final ItemStack s = new ItemStack(this.block.func_177230_c(), 1, this.block.func_177230_c().func_176201_c(this.block));
            if (!s.func_190926_b() && s.func_77973_b() != Items.field_190931_a) {
                this.name = s.func_82833_r();
            }
        }
        if (this.name != null) {
            return this.name;
        }
        return super.func_70005_c_();
    }
    
    protected void func_70014_b(final NBTTagCompound tagCompound) {
        super.func_70014_b(tagCompound);
        tagCompound.func_74776_a("explosionPower", this.explosionPower);
        tagCompound.func_74757_a("explosionSmoke", this.explosionSmoke);
        tagCompound.func_74757_a("explosionFire", this.explosionFire);
        if (this.block != null) {
            tagCompound.func_74768_a("block", Block.func_176210_f(this.block));
        }
    }
    
    protected void func_70037_a(final NBTTagCompound tagCompound) {
        super.func_70037_a(tagCompound);
        this.explosionPower = tagCompound.func_74760_g("explosionPower");
        this.explosionSmoke = tagCompound.func_74767_n("explosionSmoke");
        this.explosionFire = tagCompound.func_74767_n("explosionFire");
        if (tagCompound.func_74764_b("block")) {
            this.block = Block.func_176220_d(tagCompound.func_74762_e("block"));
        }
    }
    
    public void func_70071_h_() {
        if (this.field_70170_p.field_72995_K && this.block == null) {
            this.getBlockSynced();
        }
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        this.field_70181_x -= 0.03999999910593033;
        this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
        this.field_70159_w *= 0.9800000190734863;
        this.field_70181_x *= 0.9800000190734863;
        this.field_70179_y *= 0.9800000190734863;
        if (this.field_70122_E) {
            this.field_70159_w *= 0.699999988079071;
            this.field_70179_y *= 0.699999988079071;
            this.field_70181_x *= -0.5;
        }
        int newFuse = this.func_184536_l() - 1;
        this.func_184534_a(newFuse);
        if (newFuse-- <= 0) {
            this.func_70106_y();
            if (!this.field_70170_p.field_72995_K) {
                final Explosion explosion = new IEExplosion(this.field_70170_p, (Entity)this, this.field_70165_t, this.field_70163_u + this.field_70131_O / 16.0f, this.field_70161_v, this.explosionPower, this.explosionFire, this.explosionSmoke).setDropChance(this.explosionDropChance);
                if (!ForgeEventFactory.onExplosionStart(this.field_70170_p, explosion)) {
                    explosion.func_77278_a();
                    explosion.func_77279_a(true);
                }
            }
        }
        else {
            this.func_70072_I();
            this.field_70170_p.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, this.field_70165_t, this.field_70163_u + 0.5, this.field_70161_v, 0.0, 0.0, 0.0, new int[0]);
        }
    }
    
    static {
        dataMarker_block = EntityDataManager.func_187226_a((Class)EntityIEExplosive.class, DataSerializers.field_187197_g);
        dataMarker_fuse = EntityDataManager.func_187226_a((Class)EntityIEExplosive.class, DataSerializers.field_187192_b);
    }
}
