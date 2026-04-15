// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.item;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import thecodex6824.thaumicaugmentation.client.renderer.texture.TATextures;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import thecodex6824.thaumicaugmentation.client.shader.TAShaders;
import thecodex6824.thaumicaugmentation.client.shader.TAShaderManager;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.client.model.BuiltInRendererModel;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;

public class RenderItemBlockStarfieldGlass extends TileEntityItemStackRenderer
{
    protected IBakedModel glassBlock;
    protected BuiltInRendererModel.BakedModel glassItem;
    
    public void func_179022_a(final ItemStack stack) {
        if (this.glassBlock == null || this.glassItem == null) {
            this.glassBlock = Minecraft.func_71410_x().func_175602_ab().func_184389_a(TABlocks.STARFIELD_GLASS.func_176223_P());
            final IBakedModel model = Minecraft.func_71410_x().func_175599_af().func_184393_a(stack, (World)null, (EntityLivingBase)null);
            if (!(model instanceof BuiltInRendererModel.BakedModel)) {
                throw new IllegalArgumentException("Item model doesn't belong to us");
            }
            this.glassItem = (BuiltInRendererModel.BakedModel)model;
        }
        GlStateManager.func_179140_f();
        switch (stack.func_77960_j()) {
            case 0: {
                if (TAShaderManager.shouldUseShaders()) {
                    TAShaderManager.enableShader(TAShaders.FLUX_RIFT, (this.glassItem.getLastTransformType() == ItemCameraTransforms.TransformType.GUI) ? TAShaders.SHADER_CALLBACK_CONSTANT_SPHERE_ZOOMED_5 : TAShaders.SHADER_CALLBACK_CONSTANT_SPHERE);
                }
                else {
                    GlStateManager.func_179131_c(0.1f, 0.4f, 0.5f, 1.0f);
                }
                Minecraft.func_71410_x().field_71446_o.func_110577_a(TATextures.RIFT);
                break;
            }
            case 1: {
                if (TAShaderManager.shouldUseShaders()) {
                    TAShaderManager.enableShader(TAShaders.FRACTURE, (this.glassItem.getLastTransformType() == ItemCameraTransforms.TransformType.GUI) ? TAShaders.SHADER_CALLBACK_CONSTANT_SPHERE_ZOOMED_5 : TAShaders.SHADER_CALLBACK_CONSTANT_SPHERE);
                }
                Minecraft.func_71410_x().field_71446_o.func_110577_a(TATextures.EMPTINESS_SKY);
                break;
            }
            case 2: {
                if (TAShaderManager.shouldUseShaders()) {
                    TAShaderManager.enableShader(TAShaders.MIRROR, (this.glassItem.getLastTransformType() == ItemCameraTransforms.TransformType.GUI) ? TAShaders.SHADER_CALLBACK_CONSTANT_SPHERE_ZOOMED_5 : TAShaders.SHADER_CALLBACK_CONSTANT_SPHERE);
                }
                Minecraft.func_71410_x().field_71446_o.func_110577_a(TATextures.MIRROR);
                break;
            }
            default: {
                Minecraft.func_71410_x().field_71446_o.func_110577_a(TATextures.RIFT);
                break;
            }
        }
        if (this.glassItem.getLastTransformType() == ItemCameraTransforms.TransformType.FIXED) {
            GlStateManager.func_179129_p();
        }
        final Tessellator t = Tessellator.func_178181_a();
        final BufferBuilder buffer = t.func_178180_c();
        buffer.func_181668_a(5, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(0.001, 0.999, 0.999).func_187315_a(0.0, 0.0).func_181675_d();
        buffer.func_181662_b(0.999, 0.999, 0.999).func_187315_a(1.0, 0.0).func_181675_d();
        buffer.func_181662_b(0.001, 0.001, 0.999).func_187315_a(0.0, 1.0).func_181675_d();
        buffer.func_181662_b(0.999, 0.001, 0.999).func_187315_a(1.0, 1.0).func_181675_d();
        buffer.func_181662_b(0.999, 0.001, 0.001).func_187315_a(1.0, 0.0).func_181675_d();
        buffer.func_181662_b(0.999, 0.999, 0.999).func_187315_a(0.0, 1.0).func_181675_d();
        buffer.func_181662_b(0.999, 0.999, 0.001).func_187315_a(0.0, 0.0).func_181675_d();
        buffer.func_181662_b(0.001, 0.999, 0.999).func_187315_a(1.0, 1.0).func_181675_d();
        buffer.func_181662_b(0.001, 0.999, 0.001).func_187315_a(1.0, 0.0).func_181675_d();
        buffer.func_181662_b(0.001, 0.001, 0.999).func_187315_a(0.0, 1.0).func_181675_d();
        buffer.func_181662_b(0.001, 0.001, 0.001).func_187315_a(0.0, 0.0).func_181675_d();
        buffer.func_181662_b(0.999, 0.001, 0.001).func_187315_a(1.0, 0.0).func_181675_d();
        buffer.func_181662_b(0.001, 0.999, 0.001).func_187315_a(0.0, 1.0).func_181675_d();
        buffer.func_181662_b(0.999, 0.999, 0.001).func_187315_a(1.0, 1.0).func_181675_d();
        t.func_78381_a();
        if (this.glassItem.getLastTransformType() == ItemCameraTransforms.TransformType.FIXED) {
            GlStateManager.func_179089_o();
        }
        if (TAShaderManager.shouldUseShaders()) {
            TAShaderManager.disableShader();
        }
        else {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        GlStateManager.func_179145_e();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(0.5, 0.5, 0.5);
        Minecraft.func_71410_x().func_175599_af().func_180454_a(stack, this.glassBlock.func_188617_f().handleItemState(this.glassBlock, stack, (World)null, (EntityLivingBase)null));
        GlStateManager.func_179121_F();
    }
}
