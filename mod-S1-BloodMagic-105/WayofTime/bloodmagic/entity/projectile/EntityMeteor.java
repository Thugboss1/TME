// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.projectile;

import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import WayofTime.bloodmagic.meteor.MeteorRegistry;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.registry.IThrowableEntity;
import net.minecraft.entity.projectile.EntityThrowable;

public class EntityMeteor extends EntityThrowable implements IThrowableEntity
{
    public ItemStack meteorStack;
    protected int field_70195_i;
    protected int maxTicksInAir;
    protected double radiusModifier;
    protected double explosionModifier;
    protected double fillerChance;
    
    public EntityMeteor(final World world) {
        super(world);
        this.meteorStack = ItemStack.field_190927_a;
        this.field_70195_i = 0;
        this.maxTicksInAir = 600;
        this.radiusModifier = 1.0;
        this.explosionModifier = 1.0;
        this.fillerChance = 0.0;
    }
    
    public EntityMeteor(final World world, final double x, final double y, final double z, final double velX, final double velY, final double velZ, final double radiusModifier, final double explosionModifier, final double fillerChance) {
        super(world);
        this.meteorStack = ItemStack.field_190927_a;
        this.field_70195_i = 0;
        this.maxTicksInAir = 600;
        this.radiusModifier = 1.0;
        this.explosionModifier = 1.0;
        this.fillerChance = 0.0;
        this.func_70105_a(1.0f, 1.0f);
        this.func_70107_b(x, y, z);
        this.field_70159_w = velX;
        this.field_70181_x = velY;
        this.field_70179_y = velZ;
        this.radiusModifier = radiusModifier;
        this.explosionModifier = explosionModifier;
        this.fillerChance = fillerChance;
    }
    
    protected float func_70185_h() {
        return 0.03f;
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.field_70173_aa > this.maxTicksInAir) {
            this.func_70106_y();
        }
    }
    
    protected void func_70184_a(final RayTraceResult mop) {
        if (mop.field_72313_a == RayTraceResult.Type.ENTITY && mop.field_72308_g != null) {
            this.onImpact(mop.field_72308_g);
        }
        else if (mop.field_72313_a == RayTraceResult.Type.BLOCK) {
            this.generateMeteor(mop.func_178782_a());
        }
        this.func_70106_y();
    }
    
    protected void onImpact(final Entity mop) {
        if (mop instanceof EntityLivingBase) {
            this.doDamage(100, mop);
        }
        this.generateMeteor(mop.func_180425_c());
        this.func_70106_y();
    }
    
    protected void doDamage(final int i, final Entity mop) {
        mop.func_70097_a(this.getDamageSource(), (float)i);
    }
    
    public void generateMeteor(final BlockPos pos) {
        MeteorRegistry.generateMeteorForItem(this.meteorStack, this.func_130014_f_(), pos, Blocks.field_150348_b.func_176223_P(), this.radiusModifier, this.explosionModifier, this.fillerChance);
    }
    
    public DamageSource getDamageSource() {
        return DamageSource.field_82728_o;
    }
    
    public void func_70014_b(final NBTTagCompound nbt) {
        super.func_70014_b(nbt);
        nbt.func_74768_a("projectileTicksInAir", this.field_70195_i);
        nbt.func_74768_a("projectileMaxTicksInAir", this.maxTicksInAir);
        nbt.func_74780_a("radiusModifier", this.radiusModifier);
        nbt.func_74780_a("explosionModifier", this.explosionModifier);
        nbt.func_74780_a("fillerChance", this.fillerChance);
        if (!this.meteorStack.func_190926_b()) {
            this.meteorStack.func_77955_b(nbt);
        }
        else {
            nbt.func_74757_a("noItem", true);
        }
    }
    
    public void func_70037_a(final NBTTagCompound nbt) {
        super.func_70037_a(nbt);
        this.field_70195_i = nbt.func_74762_e("projectileTicksInAir");
        this.maxTicksInAir = nbt.func_74762_e("projectileMaxTicksInAir");
        this.radiusModifier = nbt.func_74769_h("radiusModifier");
        this.explosionModifier = nbt.func_74769_h("explosionModifier");
        this.fillerChance = nbt.func_74769_h("fillerChance");
        if (!nbt.func_74764_b("noItem")) {
            this.meteorStack = new ItemStack(nbt);
        }
        else {
            this.meteorStack = ItemStack.field_190927_a;
        }
    }
    
    protected boolean func_70041_e_() {
        return false;
    }
    
    public boolean func_70067_L() {
        return false;
    }
    
    public void setThrower(final Entity entity) {
    }
    
    public void setMeteorStack(final ItemStack meteorStack) {
        this.meteorStack = meteorStack;
    }
}
