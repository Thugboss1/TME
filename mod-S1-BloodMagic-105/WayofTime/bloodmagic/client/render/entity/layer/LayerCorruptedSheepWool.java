// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity.layer;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.EnumDyeColor;
import WayofTime.bloodmagic.client.render.model.ModelCorruptedSheep;
import WayofTime.bloodmagic.client.render.entity.RenderCorruptedSheep;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.entity.mob.EntityCorruptedSheep;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

@SideOnly(Side.CLIENT)
public class LayerCorruptedSheepWool implements LayerRenderer<EntityCorruptedSheep>
{
    private static final ResourceLocation TEXTURE;
    private final RenderCorruptedSheep sheepRenderer;
    private final ModelCorruptedSheep sheepModel;
    
    public LayerCorruptedSheepWool(final RenderCorruptedSheep renderCorruptedSheep) {
        this.sheepModel = new ModelCorruptedSheep(1.0f);
        this.sheepRenderer = renderCorruptedSheep;
    }
    
    public void doRenderLayer(final EntityCorruptedSheep entitylivingbaseIn, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (!entitylivingbaseIn.getSheared() && !entitylivingbaseIn.func_82150_aj()) {
            this.sheepRenderer.func_110776_a(LayerCorruptedSheepWool.TEXTURE);
            if (entitylivingbaseIn.func_145818_k_() && "jeb_".equals(entitylivingbaseIn.func_95999_t())) {
                final int i1 = 25;
                final int j = entitylivingbaseIn.field_70173_aa / 25 + entitylivingbaseIn.func_145782_y();
                final int k = EnumDyeColor.values().length;
                final int l = j % k;
                final int m = (j + 1) % k;
                final float f = (entitylivingbaseIn.field_70173_aa % 25 + partialTicks) / 25.0f;
                final float[] afloat1 = EntityCorruptedSheep.getDyeRgb(EnumDyeColor.func_176764_b(l));
                final float[] afloat2 = EntityCorruptedSheep.getDyeRgb(EnumDyeColor.func_176764_b(m));
                GlStateManager.func_179124_c(afloat1[0] * (1.0f - f) + afloat2[0] * f, afloat1[1] * (1.0f - f) + afloat2[1] * f, afloat1[2] * (1.0f - f) + afloat2[2] * f);
            }
            else {
                final float[] afloat3 = EntityCorruptedSheep.getDyeRgb(entitylivingbaseIn.getFleeceColor());
                GlStateManager.func_179124_c(afloat3[0], afloat3[1], afloat3[2]);
            }
            this.sheepModel.func_178686_a(this.sheepRenderer.func_177087_b());
            this.sheepModel.func_78086_a((EntityLivingBase)entitylivingbaseIn, limbSwing, limbSwingAmount, partialTicks);
            this.sheepModel.func_78088_a((Entity)entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
        }
    }
    
    public boolean func_177142_b() {
        return true;
    }
    
    static {
        TEXTURE = new ResourceLocation("textures/entity/sheep/sheep_fur.png");
    }
}
