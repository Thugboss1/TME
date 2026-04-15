// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.entity;

import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.util.math.MathHelper;
import net.minecraft.init.SoundEvents;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.MoverType;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.entity.item.EntityItem;

public class EntityPersistentItem extends EntityItem
{
    public EntityPersistentItem(final World par1World, final double par2, final double par4, final double par6) {
        super(par1World, par2, par4, par6);
        this.field_70178_ae = true;
        this.lifespan = 72000;
    }
    
    public EntityPersistentItem(final World par1World, final double par2, final double par4, final double par6, final ItemStack par8ItemStack) {
        this(par1World, par2, par4, par6);
        this.func_92058_a(par8ItemStack);
        this.lifespan = 72000;
    }
    
    public EntityPersistentItem(final World par1World) {
        super(par1World);
        this.field_70178_ae = true;
        this.lifespan = 72000;
    }
    
    public EntityPersistentItem(final World world, final Entity original, final ItemStack stack) {
        this(world, original.field_70165_t, original.field_70163_u, original.field_70161_v);
        if (original instanceof EntityItem) {
            this.field_145804_b = ((EntityItem)original).field_145804_b;
        }
        else {
            this.func_174869_p();
        }
        this.field_70159_w = original.field_70159_w;
        this.field_70181_x = original.field_70181_x;
        this.field_70179_y = original.field_70179_y;
        this.func_92058_a(stack);
        this.lifespan = 72000;
    }
    
    public boolean func_70097_a(final DamageSource par1DamageSource, final float par2) {
        if (par1DamageSource.func_76355_l().equals("outOfWorld")) {
            this.func_70106_y();
            return true;
        }
        return false;
    }
    
    public boolean func_70112_a(final double p_70112_1_) {
        double d1 = this.func_174813_aQ().func_72320_b();
        d1 *= 256.0;
        return p_70112_1_ < d1 * d1;
    }
    
    public void func_70071_h_() {
        if (this.field_70292_b + 10 >= this.lifespan) {
            this.field_70292_b = 0;
        }
        final ItemStack stack = (ItemStack)this.func_184212_Q().func_187225_a(EntityPersistentItem.field_184533_c);
        if (!stack.func_190926_b() && stack.func_77973_b().onEntityItemUpdate((EntityItem)this)) {
            return;
        }
        if (stack.func_190926_b()) {
            this.func_70106_y();
        }
        else {
            super.func_70030_z();
            if (this.field_145804_b > 0 && this.field_145804_b != 32767) {
                --this.field_145804_b;
            }
            this.field_70169_q = this.field_70165_t;
            this.field_70167_r = this.field_70163_u;
            this.field_70166_s = this.field_70161_v;
            this.field_70181_x -= 0.03999999910593033;
            this.field_70145_X = this.func_145771_j(this.field_70165_t, (this.func_174813_aQ().field_72338_b + this.func_174813_aQ().field_72337_e) / 2.0, this.field_70161_v);
            this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
            final boolean flag = (int)this.field_70169_q != (int)this.field_70165_t || (int)this.field_70167_r != (int)this.field_70163_u || (int)this.field_70166_s != (int)this.field_70161_v;
            if (flag || this.field_70173_aa % 25 == 0) {
                if (this.field_70170_p.func_180495_p(new BlockPos((Entity)this)).func_185904_a() == Material.field_151587_i) {
                    this.field_70181_x = 0.2;
                    this.field_70159_w = (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.2f;
                    this.field_70179_y = (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.2f;
                    this.func_184185_a(SoundEvents.field_187658_bx, 0.4f, 2.0f + this.field_70146_Z.nextFloat() * 0.4f);
                }
                if (!this.field_70170_p.field_72995_K) {
                    this.func_85054_d();
                }
            }
            float f = 0.98f;
            if (this.field_70122_E) {
                f = this.field_70170_p.func_180495_p(new BlockPos(MathHelper.func_76128_c(this.field_70165_t), MathHelper.func_76128_c(this.func_174813_aQ().field_72338_b) - 1, MathHelper.func_76128_c(this.field_70161_v))).func_177230_c().field_149765_K * 0.98f;
            }
            this.field_70159_w *= f;
            this.field_70181_x *= 0.9800000190734863;
            this.field_70179_y *= f;
            if (this.field_70122_E) {
                this.field_70181_x *= -0.5;
            }
            if (this.field_70292_b != -32768) {
                ++this.field_70292_b;
            }
            this.func_70072_I();
            final ItemStack item = (ItemStack)this.func_184212_Q().func_187225_a(EntityPersistentItem.field_184533_c);
            if (!this.field_70170_p.field_72995_K && this.field_70292_b >= this.lifespan) {
                final int hook = ForgeEventFactory.onItemExpire((EntityItem)this, item);
                if (hook < 0) {
                    this.func_70106_y();
                }
                else {
                    this.lifespan += hook;
                }
            }
            if (!item.func_190926_b() && item.func_190916_E() <= 0) {
                this.func_70106_y();
            }
        }
    }
}
