// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.layer;

import noppes.npcs.entity.EntityCustomNpc;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import noppes.npcs.ModelPartConfig;
import noppes.npcs.ModelPartData;
import net.minecraft.client.renderer.GlStateManager;
import noppes.npcs.constants.EnumParts;
import noppes.npcs.client.model.part.tails.ModelFeatherTail;
import noppes.npcs.client.model.part.tails.ModelRodentTail;
import noppes.npcs.client.model.part.tails.ModelTailFin;
import noppes.npcs.client.model.part.tails.ModelSquirrelTail;
import noppes.npcs.client.model.part.tails.ModelDragonTail;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import noppes.npcs.client.model.part.tails.ModelCanineTail;
import net.minecraft.client.model.ModelRenderer;
import noppes.npcs.client.model.part.legs.ModelMermaidLegs;
import noppes.npcs.client.model.part.legs.ModelDigitigradeLegs;
import noppes.npcs.client.model.part.legs.ModelNagaLegs;
import noppes.npcs.client.model.part.legs.ModelHorseLegs;
import noppes.npcs.client.model.part.legs.ModelSpiderLegs;

public class LayerLegs extends LayerInterface implements LayerPreRender
{
    private ModelSpiderLegs spiderLegs;
    private ModelHorseLegs horseLegs;
    private ModelNagaLegs naga;
    private ModelDigitigradeLegs digitigrade;
    private ModelMermaidLegs mermaid;
    private ModelRenderer tail;
    private ModelCanineTail fox;
    private ModelRenderer dragon;
    private ModelRenderer squirrel;
    private ModelRenderer horse;
    private ModelRenderer fin;
    private ModelRenderer rodent;
    private ModelRenderer feathers;
    float rotationPointZ;
    float rotationPointY;
    
    public LayerLegs(final RenderLiving render) {
        super(render);
        this.createParts();
    }
    
    private void createParts() {
        this.spiderLegs = new ModelSpiderLegs(this.model);
        this.horseLegs = new ModelHorseLegs(this.model);
        this.naga = new ModelNagaLegs((ModelBase)this.model);
        this.mermaid = new ModelMermaidLegs((ModelBase)this.model);
        this.digitigrade = new ModelDigitigradeLegs(this.model);
        this.fox = new ModelCanineTail(this.model);
        (this.tail = new ModelRenderer((ModelBase)this.model, 56, 21)).func_78789_a(-1.0f, 0.0f, 0.0f, 2, 9, 2);
        this.tail.func_78793_a(0.0f, 0.0f, 1.0f);
        this.setRotation(this.tail, 0.8714253f, 0.0f, 0.0f);
        (this.horse = new ModelRenderer((ModelBase)this.model)).func_78787_b(32, 32);
        this.horse.func_78793_a(0.0f, -1.0f, 1.0f);
        final ModelRenderer tailBase = new ModelRenderer((ModelBase)this.model, 0, 26);
        tailBase.func_78787_b(32, 32);
        tailBase.func_78789_a(-1.0f, -1.0f, 0.0f, 2, 2, 3);
        this.setRotation(tailBase, -1.134464f, 0.0f, 0.0f);
        this.horse.func_78792_a(tailBase);
        final ModelRenderer tailMiddle = new ModelRenderer((ModelBase)this.model, 0, 13);
        tailMiddle.func_78787_b(32, 32);
        tailMiddle.func_78789_a(-1.5f, -2.0f, 3.0f, 3, 4, 7);
        this.setRotation(tailMiddle, -1.134464f, 0.0f, 0.0f);
        this.horse.func_78792_a(tailMiddle);
        final ModelRenderer tailTip = new ModelRenderer((ModelBase)this.model, 0, 0);
        tailTip.func_78787_b(32, 32);
        tailTip.func_78789_a(-1.5f, -4.5f, 9.0f, 3, 4, 7);
        this.setRotation(tailTip, -1.40215f, 0.0f, 0.0f);
        this.horse.func_78792_a(tailTip);
        this.horse.field_78795_f = 0.5f;
        this.dragon = new ModelDragonTail(this.model);
        this.squirrel = new ModelSquirrelTail(this.model);
        this.fin = new ModelTailFin(this.model);
        this.rodent = new ModelRodentTail(this.model);
        this.feathers = new ModelFeatherTail(this.model);
    }
    
    @Override
    public void render(final float par2, final float par3, final float par4, final float par5, final float par6, final float par7) {
        this.renderLegs(par7);
        this.renderTails(par7);
    }
    
    private void renderTails(final float par7) {
        final ModelPartData data = this.playerdata.getPartData(EnumParts.TAIL);
        if (data == null) {
            return;
        }
        GlStateManager.func_179094_E();
        final ModelPartConfig config = this.playerdata.getPartConfig(EnumParts.LEG_LEFT);
        GlStateManager.func_179109_b(config.transX * par7, config.transY + this.rotationPointY * par7, config.transZ * par7 + this.rotationPointZ * par7);
        GlStateManager.func_179109_b(0.0f, 0.0f, (config.scaleZ - 1.0f) * 5.0f * par7);
        GlStateManager.func_179152_a(config.scaleX, config.scaleY, config.scaleZ);
        this.preRender(data);
        if (data.type == 0) {
            if (data.pattern == 1) {
                this.tail.field_78800_c = -0.5f;
                final ModelRenderer tail = this.tail;
                tail.field_78796_g -= (float)0.2;
                this.tail.func_78785_a(par7);
                final ModelRenderer tail2 = this.tail;
                ++tail2.field_78800_c;
                final ModelRenderer tail3 = this.tail;
                tail3.field_78796_g += (float)0.4;
                this.tail.func_78785_a(par7);
                this.tail.field_78800_c = 0.0f;
            }
            else {
                this.tail.func_78785_a(par7);
            }
        }
        else if (data.type == 1) {
            this.dragon.func_78785_a(par7);
        }
        else if (data.type == 2) {
            this.horse.func_78785_a(par7);
        }
        else if (data.type == 3) {
            this.squirrel.func_78785_a(par7);
        }
        else if (data.type == 4) {
            this.fin.func_78785_a(par7);
        }
        else if (data.type == 5) {
            this.rodent.func_78785_a(par7);
        }
        else if (data.type == 6) {
            this.feathers.func_78785_a(par7);
        }
        else if (data.type == 7) {
            this.fox.func_78785_a(par7);
        }
        GlStateManager.func_179121_F();
    }
    
    private void renderLegs(final float par7) {
        final ModelPartData data = this.playerdata.getPartData(EnumParts.LEGS);
        if (data.type <= 0) {
            return;
        }
        GlStateManager.func_179094_E();
        final ModelPartConfig config = this.playerdata.getPartConfig(EnumParts.LEG_LEFT);
        this.preRender(data);
        if (data.type == 1) {
            GlStateManager.func_179109_b(0.0f, config.transY * 2.0f, config.transZ * par7 + 0.04f);
            GlStateManager.func_179152_a(config.scaleX, config.scaleY, config.scaleZ);
            this.naga.func_78785_a(par7);
        }
        else if (data.type == 2) {
            GlStateManager.func_179137_b(0.0, config.transY * 1.76f - 0.1 * config.scaleY, (double)(config.transZ * par7));
            GlStateManager.func_179152_a(1.06f, 1.06f, 1.06f);
            GlStateManager.func_179152_a(config.scaleX, config.scaleY, config.scaleZ);
            this.spiderLegs.func_78785_a(par7);
        }
        else if (data.type == 3) {
            if (config.scaleY >= 1.0f) {
                GlStateManager.func_179109_b(0.0f, config.transY * 1.76f, config.transZ * par7);
            }
            else {
                GlStateManager.func_179109_b(0.0f, config.transY * 1.86f, config.transZ * par7);
            }
            GlStateManager.func_179152_a(0.79f, 0.9f - config.scaleY / 10.0f, 0.79f);
            GlStateManager.func_179152_a(config.scaleX, config.scaleY, config.scaleZ);
            this.horseLegs.func_78785_a(par7);
        }
        else if (data.type == 4) {
            GlStateManager.func_179109_b(0.0f, config.transY * 1.86f, config.transZ * par7);
            GlStateManager.func_179152_a(config.scaleX, config.scaleY, config.scaleZ);
            this.mermaid.func_78785_a(par7);
        }
        else if (data.type == 5) {
            GlStateManager.func_179109_b(0.0f, config.transY * 1.86f, config.transZ * par7);
            GlStateManager.func_179152_a(config.scaleX, config.scaleY, config.scaleZ);
            this.digitigrade.func_78785_a(par7);
        }
        GlStateManager.func_179121_F();
    }
    
    @Override
    public void rotate(final float par1, final float par2, final float par3, final float par4, final float par5, final float par6) {
        this.rotateLegs(par1, par2, par3, par4, par5, par6);
        this.rotateTail(par1, par2, par3, par4, par5, par6);
    }
    
    public void rotateLegs(final float par1, final float par2, final float par3, final float par4, final float par5, final float par6) {
        final ModelPartData part = this.playerdata.getPartData(EnumParts.LEGS);
        if (part.type == 2) {
            this.spiderLegs.setRotationAngles(this.playerdata, par1, par2, par3, par4, par5, par6, (Entity)this.npc);
        }
        else if (part.type == 3) {
            this.horseLegs.setRotationAngles(this.playerdata, par1, par2, par3, par4, par5, par6, (Entity)this.npc);
        }
        else if (part.type == 1) {
            this.naga.isRiding = this.model.field_78093_q;
            this.naga.isSleeping = this.npc.func_70608_bn();
            this.naga.isCrawling = (this.npc.currentAnimation == 7);
            this.naga.isSneaking = this.model.field_78117_n;
            this.naga.setRotationAngles(par1, par2, par3, par4, par5, par6, (Entity)this.npc);
        }
        else if (part.type == 4) {
            this.mermaid.setRotationAngles(par1, par2, par3, par4, par5, par6, (Entity)this.npc);
        }
        else if (part.type == 5) {
            this.digitigrade.setRotationAngles(par1, par2, par3, par4, par5, par6, (Entity)this.npc);
        }
    }
    
    public void rotateTail(final float par1, final float par2, final float par3, final float par4, final float par5, final float par6) {
        final ModelPartData part = this.playerdata.getPartData(EnumParts.LEGS);
        final ModelPartData partTail = this.playerdata.getPartData(EnumParts.TAIL);
        final ModelPartConfig config = this.playerdata.getPartConfig(EnumParts.LEG_LEFT);
        final float rotateAngleY = MathHelper.func_76134_b(par1 * 0.6662f) * 0.2f * par2;
        float rotateAngleX = MathHelper.func_76126_a(par3 * 0.067f) * 0.05f;
        this.rotationPointZ = 0.0f;
        this.rotationPointY = 11.0f;
        if (part.type == 2) {
            this.rotationPointY = 12.0f + (config.scaleY - 1.0f) * 3.0f;
            this.rotationPointZ = 15.0f + (config.scaleZ - 1.0f) * 10.0f;
            if (this.npc.func_70608_bn() || this.npc.currentAnimation == 7) {
                this.rotationPointY = 12.0f + 16.0f * config.scaleZ;
                this.rotationPointZ = 1.0f * config.scaleY;
                rotateAngleX = -0.7853982f;
            }
        }
        else if (part.type == 3) {
            this.rotationPointY = 10.0f;
            this.rotationPointZ = 16.0f + (config.scaleZ - 1.0f) * 12.0f;
        }
        else {
            this.rotationPointZ = (1.0f - config.scaleZ) * 1.0f;
        }
        if (partTail != null) {
            if (partTail.type == 2) {
                rotateAngleX += 0.5;
            }
            if (partTail.type == 0) {
                rotateAngleX += 0.87f;
            }
            if (partTail.type == 7) {
                this.fox.setRotationAngles(par1, par2, par3, par4, par5, par6, (Entity)this.npc);
            }
        }
        this.rotationPointZ += this.model.field_178721_j.field_78798_e + 0.5f;
        final ModelCanineTail fox = this.fox;
        final ModelRenderer tail = this.tail;
        final ModelRenderer feathers = this.feathers;
        final ModelRenderer dragon = this.dragon;
        final ModelRenderer squirrel = this.squirrel;
        final ModelRenderer horse = this.horse;
        final ModelRenderer fin = this.fin;
        final ModelRenderer rodent = this.rodent;
        final float n = rotateAngleX;
        rodent.field_78795_f = n;
        fin.field_78795_f = n;
        horse.field_78795_f = n;
        squirrel.field_78795_f = n;
        dragon.field_78795_f = n;
        feathers.field_78795_f = n;
        tail.field_78795_f = n;
        fox.field_78795_f = n;
        final ModelCanineTail fox2 = this.fox;
        final ModelRenderer tail2 = this.tail;
        final ModelRenderer feathers2 = this.feathers;
        final ModelRenderer dragon2 = this.dragon;
        final ModelRenderer squirrel2 = this.squirrel;
        final ModelRenderer horse2 = this.horse;
        final ModelRenderer fin2 = this.fin;
        final ModelRenderer rodent2 = this.rodent;
        final float n2 = rotateAngleY;
        rodent2.field_78796_g = n2;
        fin2.field_78796_g = n2;
        horse2.field_78796_g = n2;
        squirrel2.field_78796_g = n2;
        dragon2.field_78796_g = n2;
        feathers2.field_78796_g = n2;
        tail2.field_78796_g = n2;
        fox2.field_78796_g = n2;
    }
    
    @Override
    public void preRender(final EntityCustomNpc player) {
        this.npc = player;
        this.playerdata = player.modelData;
        final ModelPartData data = this.playerdata.getPartData(EnumParts.LEGS);
        final ModelRenderer field_178722_k = this.model.field_178722_k;
        final ModelRenderer field_178721_j = this.model.field_178721_j;
        final boolean b = data == null || data.type != 0;
        field_178721_j.field_78807_k = b;
        field_178722_k.field_78807_k = b;
    }
}
