// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model;

import java.util.Random;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumHandSide;
import noppes.npcs.ModelPartConfig;
import java.util.Iterator;
import noppes.npcs.ModelData;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.Minecraft;
import noppes.npcs.roles.JobPuppet;
import noppes.npcs.client.model.animation.AniPoint;
import noppes.npcs.client.model.animation.AniNo;
import noppes.npcs.client.model.animation.AniYes;
import noppes.npcs.client.model.animation.AniBow;
import noppes.npcs.client.model.animation.AniDancing;
import noppes.npcs.client.model.animation.AniWaving;
import noppes.npcs.client.model.animation.AniCrawling;
import noppes.npcs.client.model.animation.AniHug;
import noppes.npcs.entity.EntityCustomNpc;
import net.minecraft.entity.Entity;
import java.util.ArrayList;
import net.minecraft.client.model.ModelBase;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraft.client.model.ModelRenderer;
import java.util.HashMap;
import java.util.List;
import noppes.npcs.constants.EnumParts;
import java.util.Map;
import net.minecraft.client.model.ModelBiped;

public class ModelBipedAlt extends ModelBiped
{
    private Map<EnumParts, List<ModelScaleRenderer>> map;
    
    public ModelBipedAlt(final float scale) {
        super(scale);
        this.map = new HashMap<EnumParts, List<ModelScaleRenderer>>();
        this.field_178724_i = this.createScale(this.field_178724_i, EnumParts.ARM_LEFT);
        this.field_178723_h = this.createScale(this.field_178723_h, EnumParts.ARM_RIGHT);
        this.field_178722_k = this.createScale(this.field_178722_k, EnumParts.LEG_LEFT);
        this.field_178721_j = this.createScale(this.field_178721_j, EnumParts.LEG_RIGHT);
        this.field_78116_c = this.createScale(this.field_78116_c, EnumParts.HEAD);
        this.field_178720_f = this.createScale(this.field_178720_f, EnumParts.HEAD);
        this.field_78115_e = this.createScale(this.field_78115_e, EnumParts.BODY);
    }
    
    private ModelScaleRenderer createScale(final ModelRenderer renderer, final EnumParts part) {
        final int textureX = (int)ObfuscationReflectionHelper.getPrivateValue((Class)ModelRenderer.class, (Object)renderer, 2);
        final int textureY = (int)ObfuscationReflectionHelper.getPrivateValue((Class)ModelRenderer.class, (Object)renderer, 3);
        final ModelScaleRenderer model = new ModelScaleRenderer((ModelBase)this, textureX, textureY, part);
        model.field_78799_b = renderer.field_78799_b;
        model.field_78801_a = renderer.field_78801_a;
        model.field_78805_m = renderer.field_78805_m;
        model.field_78804_l = renderer.field_78804_l;
        func_178685_a(renderer, (ModelRenderer)model);
        List<ModelScaleRenderer> list = this.map.get(part);
        if (list == null) {
            this.map.put(part, list = new ArrayList<ModelScaleRenderer>());
        }
        list.add(model);
        return model;
    }
    
    public void func_78087_a(final float par1, final float par2, final float par3, final float par4, final float par5, final float par6, final Entity entity) {
        final EntityCustomNpc player = (EntityCustomNpc)entity;
        final ModelData playerdata = player.modelData;
        for (final EnumParts part : this.map.keySet()) {
            final ModelPartConfig config = playerdata.getPartConfig(part);
            for (final ModelScaleRenderer model : this.map.get(part)) {
                model.config = config;
            }
        }
        if (!this.field_78093_q) {
            this.field_78093_q = (player.currentAnimation == 1);
        }
        if (this.field_78117_n && (player.currentAnimation == 7 || player.func_70608_bn())) {
            this.field_78117_n = false;
        }
        if (player.currentAnimation == 6) {
            this.field_187076_m = ModelBiped.ArmPose.BOW_AND_ARROW;
        }
        this.field_78117_n = player.func_70093_af();
        final ModelRenderer field_78115_e = this.field_78115_e;
        final ModelRenderer field_78115_e2 = this.field_78115_e;
        final ModelRenderer field_78115_e3 = this.field_78115_e;
        final float field_78800_c = 0.0f;
        field_78115_e3.field_78798_e = field_78800_c;
        field_78115_e2.field_78797_d = field_78800_c;
        field_78115_e.field_78800_c = field_78800_c;
        final ModelRenderer field_78115_e4 = this.field_78115_e;
        final ModelRenderer field_78115_e5 = this.field_78115_e;
        final ModelRenderer field_78115_e6 = this.field_78115_e;
        final float field_78795_f = 0.0f;
        field_78115_e6.field_78808_h = field_78795_f;
        field_78115_e5.field_78796_g = field_78795_f;
        field_78115_e4.field_78795_f = field_78795_f;
        final ModelRenderer field_178720_f = this.field_178720_f;
        final ModelRenderer field_78116_c = this.field_78116_c;
        final float n = 0.0f;
        field_78116_c.field_78795_f = n;
        field_178720_f.field_78795_f = n;
        final ModelRenderer field_178720_f2 = this.field_178720_f;
        final ModelRenderer field_78116_c2 = this.field_78116_c;
        final float n2 = 0.0f;
        field_78116_c2.field_78808_h = n2;
        field_178720_f2.field_78808_h = n2;
        final ModelRenderer field_178720_f3 = this.field_178720_f;
        final ModelRenderer field_78116_c3 = this.field_78116_c;
        final float n3 = 0.0f;
        field_78116_c3.field_78800_c = n3;
        field_178720_f3.field_78800_c = n3;
        final ModelRenderer field_178720_f4 = this.field_178720_f;
        final ModelRenderer field_78116_c4 = this.field_78116_c;
        final float n4 = 0.0f;
        field_78116_c4.field_78797_d = n4;
        field_178720_f4.field_78797_d = n4;
        final ModelRenderer field_178720_f5 = this.field_178720_f;
        final ModelRenderer field_78116_c5 = this.field_78116_c;
        final float n5 = 0.0f;
        field_78116_c5.field_78798_e = n5;
        field_178720_f5.field_78798_e = n5;
        this.field_178722_k.field_78795_f = 0.0f;
        this.field_178722_k.field_78796_g = 0.0f;
        this.field_178722_k.field_78808_h = 0.0f;
        this.field_178721_j.field_78795_f = 0.0f;
        this.field_178721_j.field_78796_g = 0.0f;
        this.field_178721_j.field_78808_h = 0.0f;
        this.field_178724_i.field_78800_c = 0.0f;
        this.field_178724_i.field_78797_d = 2.0f;
        this.field_178724_i.field_78798_e = 0.0f;
        this.field_178723_h.field_78800_c = 0.0f;
        this.field_178723_h.field_78797_d = 2.0f;
        this.field_178723_h.field_78798_e = 0.0f;
        super.func_78087_a(par1, par2, par3, par4, par5, par6, entity);
        if (player.func_70608_bn()) {
            if (this.field_78116_c.field_78795_f < 0.0f) {
                this.field_78116_c.field_78795_f = 0.0f;
                this.field_178720_f.field_78795_f = 0.0f;
            }
        }
        else if (player.currentAnimation == 9) {
            final ModelRenderer field_178720_f6 = this.field_178720_f;
            final ModelRenderer field_78116_c6 = this.field_78116_c;
            final float n6 = 0.7f;
            field_78116_c6.field_78795_f = n6;
            field_178720_f6.field_78795_f = n6;
        }
        else if (player.currentAnimation == 3) {
            AniHug.setRotationAngles(par1, par2, par3, par4, par5, par6, entity, this);
        }
        else if (player.currentAnimation == 7) {
            AniCrawling.setRotationAngles(par1, par2, par3, par4, par5, par6, entity, this);
        }
        else if (player.currentAnimation == 10) {
            AniWaving.setRotationAngles(par1, par2, par3, par4, par5, par6, entity, this);
        }
        else if (player.currentAnimation == 5) {
            AniDancing.setRotationAngles(par1, par2, par3, par4, par5, par6, entity, this);
        }
        else if (player.currentAnimation == 11) {
            AniBow.setRotationAngles(par1, par2, par3, par4, par5, par6, entity, this);
        }
        else if (player.currentAnimation == 13) {
            AniYes.setRotationAngles(par1, par2, par3, par4, par5, par6, entity, this);
        }
        else if (player.currentAnimation == 12) {
            AniNo.setRotationAngles(par1, par2, par3, par4, par5, par6, entity, this);
        }
        else if (player.currentAnimation == 8) {
            AniPoint.setRotationAngles(par1, par2, par3, par4, par5, par6, entity, this);
        }
        else if (this.field_78117_n) {
            this.field_78115_e.field_78795_f = 0.5f / playerdata.getPartConfig(EnumParts.BODY).scaleY;
        }
        if (player.advanced.job == 9) {
            final JobPuppet job = (JobPuppet)player.jobInterface;
            if (job.isActive()) {
                final float pi = 3.1415927f;
                final float partialTicks = Minecraft.func_71410_x().func_184121_ak();
                if (!job.head.disabled) {
                    final ModelRenderer field_178720_f7 = this.field_178720_f;
                    final ModelRenderer field_78116_c7 = this.field_78116_c;
                    final float n7 = job.getRotationX(job.head, job.head2, partialTicks) * pi;
                    field_78116_c7.field_78795_f = n7;
                    field_178720_f7.field_78795_f = n7;
                    final ModelRenderer field_178720_f8 = this.field_178720_f;
                    final ModelRenderer field_78116_c8 = this.field_78116_c;
                    final float n8 = job.getRotationY(job.head, job.head2, partialTicks) * pi;
                    field_78116_c8.field_78796_g = n8;
                    field_178720_f8.field_78796_g = n8;
                    final ModelRenderer field_178720_f9 = this.field_178720_f;
                    final ModelRenderer field_78116_c9 = this.field_78116_c;
                    final float n9 = job.getRotationZ(job.head, job.head2, partialTicks) * pi;
                    field_78116_c9.field_78808_h = n9;
                    field_178720_f9.field_78808_h = n9;
                }
                if (!job.body.disabled) {
                    this.field_78115_e.field_78795_f = job.getRotationX(job.body, job.body2, partialTicks) * pi;
                    this.field_78115_e.field_78796_g = job.getRotationY(job.body, job.body2, partialTicks) * pi;
                    this.field_78115_e.field_78808_h = job.getRotationZ(job.body, job.body2, partialTicks) * pi;
                }
                if (!job.larm.disabled) {
                    this.field_178724_i.field_78795_f = job.getRotationX(job.larm, job.larm2, partialTicks) * pi;
                    this.field_178724_i.field_78796_g = job.getRotationY(job.larm, job.larm2, partialTicks) * pi;
                    this.field_178724_i.field_78808_h = job.getRotationZ(job.larm, job.larm2, partialTicks) * pi;
                    if (player.display.getHasLivingAnimation()) {
                        final ModelRenderer field_178724_i = this.field_178724_i;
                        field_178724_i.field_78808_h -= MathHelper.func_76134_b(par3 * 0.09f) * 0.05f + 0.05f;
                        final ModelRenderer field_178724_i2 = this.field_178724_i;
                        field_178724_i2.field_78795_f -= MathHelper.func_76126_a(par3 * 0.067f) * 0.05f;
                    }
                }
                if (!job.rarm.disabled) {
                    this.field_178723_h.field_78795_f = job.getRotationX(job.rarm, job.rarm2, partialTicks) * pi;
                    this.field_178723_h.field_78796_g = job.getRotationY(job.rarm, job.rarm2, partialTicks) * pi;
                    this.field_178723_h.field_78808_h = job.getRotationZ(job.rarm, job.rarm2, partialTicks) * pi;
                    if (player.display.getHasLivingAnimation()) {
                        final ModelRenderer field_178723_h = this.field_178723_h;
                        field_178723_h.field_78808_h += MathHelper.func_76134_b(par3 * 0.09f) * 0.05f + 0.05f;
                        final ModelRenderer field_178723_h2 = this.field_178723_h;
                        field_178723_h2.field_78795_f += MathHelper.func_76126_a(par3 * 0.067f) * 0.05f;
                    }
                }
                if (!job.rleg.disabled) {
                    this.field_178721_j.field_78795_f = job.getRotationX(job.rleg, job.rleg2, partialTicks) * pi;
                    this.field_178721_j.field_78796_g = job.getRotationY(job.rleg, job.rleg2, partialTicks) * pi;
                    this.field_178721_j.field_78808_h = job.getRotationZ(job.rleg, job.rleg2, partialTicks) * pi;
                }
                if (!job.lleg.disabled) {
                    this.field_178722_k.field_78795_f = job.getRotationX(job.lleg, job.lleg2, partialTicks) * pi;
                    this.field_178722_k.field_78796_g = job.getRotationY(job.lleg, job.lleg2, partialTicks) * pi;
                    this.field_178722_k.field_78808_h = job.getRotationZ(job.lleg, job.lleg2, partialTicks) * pi;
                }
            }
        }
    }
    
    protected EnumHandSide func_187072_a(final Entity entityIn) {
        if (!(entityIn instanceof EntityLivingBase) || !((EntityLivingBase)entityIn).field_82175_bq) {
            return super.func_187072_a(entityIn);
        }
        final EntityLivingBase living = (EntityLivingBase)entityIn;
        if (living.field_184622_au == EnumHand.MAIN_HAND) {
            return EnumHandSide.RIGHT;
        }
        return EnumHandSide.LEFT;
    }
    
    public ModelRenderer func_85181_a(final Random random) {
        switch (random.nextInt(5)) {
            case 0: {
                return this.field_78116_c;
            }
            case 1: {
                return this.field_78115_e;
            }
            case 2: {
                return this.field_178724_i;
            }
            case 3: {
                return this.field_178723_h;
            }
            case 4: {
                return this.field_178722_k;
            }
            case 5: {
                return this.field_178721_j;
            }
            default: {
                return this.field_78116_c;
            }
        }
    }
}
