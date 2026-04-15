// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.model;

import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHandSide;
import de.teamlapen.vampirism.entity.hunter.EntityBasicHunter;
import de.teamlapen.vampirism.items.VampirismItemCrossbow;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ModelBasicHunter extends ModelBipedCloaked
{
    private ModelRenderer hatTop;
    private ModelRenderer hatRim;
    private ModelRenderer axeShaft;
    private ModelRenderer axeBlade1;
    private ModelRenderer axeBlade2;
    private ModelRenderer stake;
    private ModelRenderer stakeRight;
    private ModelRenderer secondHead;
    private ModelRenderer hatTop2;
    private ModelRenderer hatRim2;
    private ModelRenderer hatRim3;
    private boolean targetingLeft;
    private boolean targetingRight;
    private float xAngle;
    
    public ModelBasicHunter() {
        super(0.0f, 0.0f, 64, 64, 0, 32);
        this.targetingLeft = false;
        this.targetingRight = false;
        this.xAngle = 0.0f;
        this.field_178720_f.field_78807_k = true;
        (this.hatTop2 = new ModelRenderer((ModelBase)this, 0, 31)).func_78789_a(-4.0f, -12.0f, -4.0f, 8, 3, 8);
        this.hatTop2.func_78793_a(super.field_78116_c.field_78800_c, super.field_78116_c.field_78797_d, super.field_78116_c.field_78798_e);
        this.hatTop2.func_78787_b(128, 64);
        this.hatTop2.field_78809_i = true;
        (this.hatRim2 = new ModelRenderer((ModelBase)this, 0, 31)).func_78789_a(-8.0f, -9.0f, -8.0f, 16, 1, 16);
        this.hatRim2.func_78793_a(super.field_78116_c.field_78800_c, super.field_78116_c.field_78797_d, super.field_78116_c.field_78798_e);
        this.hatRim2.func_78787_b(128, 64);
        this.hatRim2.field_78809_i = true;
        (this.hatRim3 = new ModelRenderer((ModelBase)this, 0, 37)).func_78789_a(-5.0f, -6.0f, -5.0f, 10, 1, 10);
        this.hatRim3.func_78793_a(super.field_78116_c.field_78800_c, super.field_78116_c.field_78797_d, super.field_78116_c.field_78798_e);
        this.hatRim3.func_78787_b(128, 64);
        this.hatRim3.field_78809_i = true;
        (this.hatTop = new ModelRenderer((ModelBase)this, 0, 31)).func_78789_a(-4.0f, -14.0f, -4.0f, 8, 5, 8);
        this.hatTop.func_78793_a(super.field_78116_c.field_78800_c, super.field_78116_c.field_78797_d, super.field_78116_c.field_78798_e);
        this.hatTop.func_78787_b(128, 64);
        this.hatTop.field_78809_i = true;
        (this.hatRim = new ModelRenderer((ModelBase)this, 0, 35)).func_78789_a(-6.0f, -9.0f, -6.0f, 12, 1, 12);
        this.hatRim.func_78793_a(super.field_78116_c.field_78800_c, super.field_78116_c.field_78797_d, super.field_78116_c.field_78798_e);
        this.hatRim.func_78787_b(128, 64);
        this.hatRim.field_78809_i = true;
        (this.axeShaft = new ModelRenderer((ModelBase)this, 16, 48)).func_78789_a(-2.0f, 8.0f, -17.0f, 1, 1, 15);
        this.axeShaft.func_78793_a(super.field_178723_h.field_78800_c, super.field_178723_h.field_78797_d, super.field_178723_h.field_78798_e);
        this.axeShaft.func_78787_b(128, 64);
        this.axeShaft.field_78809_i = true;
        (this.axeBlade1 = new ModelRenderer((ModelBase)this, 0, 53)).func_78789_a(-2.0f, 4.0f, -16.0f, 1, 4, 7);
        this.axeBlade1.func_78793_a(super.field_178723_h.field_78800_c, super.field_178723_h.field_78797_d, super.field_178723_h.field_78798_e);
        this.axeBlade1.func_78787_b(128, 64);
        this.axeBlade1.field_78809_i = true;
        (this.axeBlade2 = new ModelRenderer((ModelBase)this, 0, 53)).func_78789_a(-2.0f, 9.0f, -16.0f, 1, 4, 7);
        this.axeBlade2.func_78793_a(super.field_178723_h.field_78800_c, super.field_178723_h.field_78797_d, super.field_178723_h.field_78798_e);
        this.axeBlade2.func_78787_b(128, 64);
        this.axeBlade2.field_78809_i = true;
        (this.stake = new ModelRenderer((ModelBase)this, 16, 48)).func_78789_a(1.0f, 8.0f, -8.0f, 1, 1, 6);
        this.stake.func_78793_a(super.field_178724_i.field_78800_c, super.field_178724_i.field_78797_d, super.field_178724_i.field_78798_e);
        this.stake.func_78787_b(128, 64);
        this.stake.field_78809_i = true;
        (this.stakeRight = new ModelRenderer((ModelBase)this, 16, 48)).func_78789_a(-2.0f, 8.0f, -8.0f, 1, 1, 6);
        this.stakeRight.func_78793_a(super.field_178723_h.field_78800_c, super.field_178723_h.field_78797_d, super.field_178723_h.field_78798_e);
        this.stakeRight.func_78787_b(128, 64);
        this.stakeRight.field_78809_i = true;
        (this.secondHead = new ModelRenderer((ModelBase)this, 0, 0)).func_78787_b(64, 32);
        this.secondHead.func_78790_a(-4.0f, -8.0f, -4.0f, 8, 8, 8, 0.0f);
        this.secondHead.func_78793_a(0.0f, 0.0f, 0.0f);
    }
    
    @Override
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
        this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
    }
    
    public void renderHat(final float f5, final int type) {
        if (type == -1 || type == 0) {
            this.hatTop.func_78785_a(f5);
            this.hatRim.func_78785_a(f5);
        }
        else if (type == 1) {
            this.hatTop2.func_78785_a(f5);
            this.hatRim2.func_78785_a(f5);
        }
        else if (type == 2 || type == 3 || type == 4) {
            this.hatRim3.func_78785_a(f5);
        }
    }
    
    public void renderSecondHead(final float f5) {
        this.secondHead.func_78785_a(f5);
    }
    
    public void renderWeapons(final float f5, final boolean onlyStake) {
        if (onlyStake) {
            this.stakeRight.func_78785_a(f5);
        }
        else {
            this.axeShaft.func_78785_a(f5);
            this.axeBlade1.func_78785_a(f5);
            this.axeBlade2.func_78785_a(f5);
            this.stake.func_78785_a(f5);
        }
    }
    
    public void func_78086_a(final EntityLivingBase entitylivingbaseIn, final float p_78086_2_, final float p_78086_3_, final float partialTickTime) {
        this.targetingRight = false;
        this.targetingLeft = false;
        final ItemStack itemStack = entitylivingbaseIn.func_184586_b(EnumHand.MAIN_HAND);
        if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof VampirismItemCrossbow && entitylivingbaseIn instanceof EntityBasicHunter && ((EntityBasicHunter)entitylivingbaseIn).isSwingingArms()) {
            if (entitylivingbaseIn.func_184591_cq() == EnumHandSide.RIGHT) {
                this.targetingRight = true;
            }
            else {
                this.targetingLeft = true;
            }
            this.xAngle = -((EntityBasicHunter)entitylivingbaseIn).getTargetAngle() - 1.0471976f;
        }
        super.func_78086_a(entitylivingbaseIn, p_78086_2_, p_78086_3_, partialTickTime);
    }
    
    @Override
    public void func_78087_a(final float f1, final float f2, final float f3, final float f4, final float f5, final float f6, final Entity e) {
        super.func_78087_a(f1, f2, f3, f4, f5, f6, e);
        this.hatRim.field_78795_f = super.field_78116_c.field_78795_f;
        this.hatRim.field_78796_g = super.field_78116_c.field_78796_g;
        this.hatRim.field_78808_h = super.field_78116_c.field_78808_h;
        this.hatTop.field_78795_f = super.field_78116_c.field_78795_f;
        this.hatTop.field_78796_g = super.field_78116_c.field_78796_g;
        this.hatTop.field_78808_h = super.field_78116_c.field_78808_h;
        this.hatRim2.field_78795_f = super.field_78116_c.field_78795_f;
        this.hatRim2.field_78796_g = super.field_78116_c.field_78796_g;
        this.hatRim2.field_78808_h = super.field_78116_c.field_78808_h;
        this.hatTop2.field_78795_f = super.field_78116_c.field_78795_f;
        this.hatTop2.field_78796_g = super.field_78116_c.field_78796_g;
        this.hatTop2.field_78808_h = super.field_78116_c.field_78808_h;
        this.hatRim3.field_78795_f = super.field_78116_c.field_78795_f;
        this.hatRim3.field_78796_g = super.field_78116_c.field_78796_g;
        this.hatRim3.field_78808_h = super.field_78116_c.field_78808_h;
        this.axeShaft.field_78795_f = super.field_178723_h.field_78795_f;
        this.axeShaft.field_78796_g = super.field_178723_h.field_78796_g;
        this.axeShaft.field_78808_h = super.field_178723_h.field_78808_h;
        this.axeBlade1.field_78795_f = super.field_178723_h.field_78795_f;
        this.axeBlade1.field_78796_g = super.field_178723_h.field_78796_g;
        this.axeBlade1.field_78808_h = super.field_178723_h.field_78808_h;
        this.axeBlade2.field_78795_f = super.field_178723_h.field_78795_f;
        this.axeBlade2.field_78796_g = super.field_178723_h.field_78796_g;
        this.axeBlade2.field_78808_h = super.field_178723_h.field_78808_h;
        this.stake.field_78795_f = super.field_178724_i.field_78795_f;
        this.stake.field_78796_g = super.field_178724_i.field_78796_g;
        this.stake.field_78808_h = super.field_178724_i.field_78808_h;
        this.stakeRight.field_78795_f = super.field_178723_h.field_78795_f;
        this.stakeRight.field_78796_g = super.field_178723_h.field_78796_g;
        this.stakeRight.field_78808_h = super.field_178723_h.field_78808_h;
        this.secondHead.field_78795_f = super.field_78116_c.field_78795_f;
        this.secondHead.field_78796_g = super.field_78116_c.field_78796_g;
        this.secondHead.field_78808_h = super.field_78116_c.field_78808_h;
        if (this.targetingRight) {
            this.field_178723_h.field_78796_g = -0.1f + this.field_78116_c.field_78796_g;
            this.field_178723_h.field_78795_f = this.xAngle;
            this.field_178724_i.field_78795_f = this.xAngle / 2.0f;
        }
        else if (this.targetingLeft) {
            this.field_178724_i.field_78796_g = 0.1f + this.field_78116_c.field_78796_g;
            this.field_178723_h.field_78795_f = this.xAngle / 2.0f;
            this.field_178724_i.field_78795_f = this.xAngle;
        }
    }
}
