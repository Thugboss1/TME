// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.model.ModelBase;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.model.ModelFreeRunners;
import mekanism.client.model.ModelScubaTank;
import mekanism.client.model.ModelGasMask;
import mekanism.client.model.ModelArmoredJetpack;
import mekanism.client.model.ModelJetpack;
import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBiped;

@SideOnly(Side.CLIENT)
public class ModelCustomArmor extends ModelBiped
{
    public static ModelCustomArmor INSTANCE;
    public static GlowArmor GLOW_BIG;
    public static GlowArmor GLOW_SMALL;
    public static Minecraft mc;
    public ArmorModel modelType;
    
    public ModelCustomArmor() {
        this.resetPart(this.field_78116_c, 0.0f, 0.0f, 0.0f);
        this.resetPart(this.field_78115_e, 0.0f, 0.0f, 0.0f);
        this.resetPart(this.field_178723_h, 5.0f, 2.0f, 0.0f);
        this.resetPart(this.field_178724_i, -5.0f, 2.0f, 0.0f);
        this.resetPart(this.field_178721_j, 0.0f, 0.0f, 0.0f);
        this.resetPart(this.field_178722_k, 0.0f, 0.0f, 0.0f);
        this.field_178720_f.field_78804_l.clear();
    }
    
    public static boolean useModel(final ArmorModel type, final ModelRenderer partRender, final ModelCustomArmor biped) {
        if (type.armorSlot == 0) {
            return partRender == biped.field_78116_c;
        }
        if (type.armorSlot == 1) {
            return partRender == biped.field_78115_e;
        }
        return type.armorSlot == 3 && (partRender == biped.field_178722_k || partRender == biped.field_178721_j);
    }
    
    public static ModelBiped getGlow(final EntityEquipmentSlot index) {
        final ModelBiped biped = (index != EntityEquipmentSlot.LEGS) ? ModelCustomArmor.GLOW_BIG : ModelCustomArmor.GLOW_SMALL;
        biped.field_78116_c.field_78806_j = (index == EntityEquipmentSlot.HEAD);
        biped.field_178720_f.field_78806_j = (index == EntityEquipmentSlot.HEAD);
        biped.field_78115_e.field_78806_j = (index == EntityEquipmentSlot.CHEST || index == EntityEquipmentSlot.LEGS);
        biped.field_178723_h.field_78806_j = (index == EntityEquipmentSlot.CHEST);
        biped.field_178724_i.field_78806_j = (index == EntityEquipmentSlot.CHEST);
        biped.field_178721_j.field_78806_j = (index == EntityEquipmentSlot.LEGS || index == EntityEquipmentSlot.FEET);
        biped.field_178722_k.field_78806_j = (index == EntityEquipmentSlot.LEGS || index == EntityEquipmentSlot.FEET);
        return biped;
    }
    
    public void init(final Entity entity, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float size) {
        this.reset();
        this.field_78117_n = entity.func_70093_af();
        this.field_78093_q = entity.func_184218_aH();
        if (entity instanceof EntityLivingBase) {
            this.field_78091_s = ((EntityLivingBase)entity).func_70631_g_();
        }
        if (this.modelType.armorSlot == 0) {
            this.field_78116_c.field_78807_k = false;
            this.field_78116_c.field_78806_j = true;
        }
        else if (this.modelType.armorSlot == 1) {
            this.field_78115_e.field_78807_k = false;
            this.field_78115_e.field_78806_j = true;
        }
        else if (this.modelType.armorSlot == 3) {
            this.field_178722_k.field_78807_k = false;
            this.field_178722_k.field_78806_j = true;
            this.field_178721_j.field_78807_k = false;
            this.field_178721_j.field_78806_j = true;
        }
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, size, entity);
    }
    
    public void reset() {
        this.field_78116_c.field_78807_k = true;
        this.field_78115_e.field_78807_k = true;
        this.field_178723_h.field_78807_k = true;
        this.field_178724_i.field_78807_k = true;
        this.field_178721_j.field_78807_k = true;
        this.field_178722_k.field_78807_k = true;
        this.field_78116_c.field_78806_j = false;
        this.field_78115_e.field_78806_j = false;
        this.field_178723_h.field_78806_j = false;
        this.field_178724_i.field_78806_j = false;
        this.field_178721_j.field_78806_j = false;
        this.field_178722_k.field_78806_j = false;
    }
    
    public void resetPart(final ModelRenderer renderer, final float x, final float y, final float z) {
        renderer.field_78804_l.clear();
        final ModelCustom model = new ModelCustom(this, renderer);
        renderer.func_78792_a((ModelRenderer)model);
        this.setOffset(renderer, x, y, z);
    }
    
    public void setOffset(final ModelRenderer renderer, final float x, final float y, final float z) {
        renderer.field_82906_o = x;
        renderer.field_82908_p = y;
        renderer.field_82907_q = z;
    }
    
    public void func_78088_a(@Nonnull final Entity entity, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        this.init(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
        super.func_78088_a(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
    }
    
    static {
        ModelCustomArmor.INSTANCE = new ModelCustomArmor();
        ModelCustomArmor.GLOW_BIG = new GlowArmor(1.0f);
        ModelCustomArmor.GLOW_SMALL = new GlowArmor(0.5f);
        ModelCustomArmor.mc = Minecraft.func_71410_x();
    }
    
    public enum ArmorModel
    {
        JETPACK(1, MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "Jetpack.png")), 
        ARMOREDJETPACK(1, MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "Jetpack.png")), 
        SCUBATANK(1, MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "ScubaSet.png")), 
        GASMASK(0, MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "ScubaSet.png")), 
        FREERUNNERS(3, MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "FreeRunners.png"));
        
        public static ModelJetpack jetpackModel;
        public static ModelArmoredJetpack armoredJetpackModel;
        public static ModelGasMask gasMaskModel;
        public static ModelScubaTank scubaTankModel;
        public static ModelFreeRunners freeRunnersModel;
        public int armorSlot;
        public ResourceLocation resource;
        
        private ArmorModel(final int i, final ResourceLocation r) {
            this.armorSlot = i;
            this.resource = r;
        }
        
        static {
            ArmorModel.jetpackModel = new ModelJetpack();
            ArmorModel.armoredJetpackModel = new ModelArmoredJetpack();
            ArmorModel.gasMaskModel = new ModelGasMask();
            ArmorModel.scubaTankModel = new ModelScubaTank();
            ArmorModel.freeRunnersModel = new ModelFreeRunners();
        }
    }
    
    public static class GlowArmor extends ModelBiped
    {
        public GlowArmor(final float size) {
            super(size);
        }
        
        public void func_78088_a(@Nonnull final Entity entity, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
            this.field_78117_n = entity.func_70093_af();
            this.field_78093_q = entity.func_184218_aH();
            if (entity instanceof EntityLivingBase) {
                this.field_78091_s = ((EntityLivingBase)entity).func_70631_g_();
            }
            this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
            final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow();
            super.func_78088_a(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
            MekanismRenderer.disableGlow(glowInfo);
        }
    }
    
    public class ModelCustom extends ModelRenderer
    {
        public ModelCustomArmor biped;
        public ModelRenderer partRender;
        
        public ModelCustom(final ModelCustomArmor base, final ModelRenderer renderer) {
            super((ModelBase)base);
            this.biped = base;
            this.partRender = renderer;
        }
        
        public void func_78785_a(final float size) {
            if (ModelCustomArmor.this.modelType != null) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b(0.0f, 0.0f, 0.06f);
                ModelCustomArmor.mc.field_71446_o.func_110577_a(ModelCustomArmor.this.modelType.resource);
                if (ModelCustomArmor.useModel(this.biped.modelType, this.partRender, this.biped)) {
                    if (this.biped.modelType == ArmorModel.JETPACK) {
                        ArmorModel.jetpackModel.render(0.0625f);
                    }
                    else if (this.biped.modelType == ArmorModel.ARMOREDJETPACK) {
                        ArmorModel.armoredJetpackModel.render(0.0625f);
                    }
                    else if (this.biped.modelType == ArmorModel.SCUBATANK) {
                        ArmorModel.scubaTankModel.render(0.0625f);
                    }
                    else if (this.biped.modelType == ArmorModel.GASMASK) {
                        GlStateManager.func_179109_b(0.0f, 0.0f, -0.05f);
                        ArmorModel.gasMaskModel.render(0.0625f);
                    }
                    else if (this.biped.modelType == ArmorModel.FREERUNNERS) {
                        GlStateManager.func_179152_a(1.02f, 1.02f, 1.02f);
                        if (this.partRender == this.biped.field_178722_k) {
                            GlStateManager.func_179109_b(-0.1375f, -0.75f, -0.0625f);
                            ArmorModel.freeRunnersModel.renderLeft(0.0625f);
                        }
                        else if (this.partRender == this.biped.field_178721_j) {
                            GlStateManager.func_179109_b(0.1375f, -0.75f, -0.0625f);
                            ArmorModel.freeRunnersModel.renderRight(0.0625f);
                        }
                    }
                }
                GlStateManager.func_179121_F();
            }
        }
    }
}
