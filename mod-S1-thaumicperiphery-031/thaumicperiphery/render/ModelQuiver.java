// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery.render;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.model.TexturedQuad;
import net.minecraft.client.model.PositionTextureVertex;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.model.ModelBiped;

public class ModelQuiver extends ModelBiped
{
    private static final ResourceLocation QUIVER_TEXTURE;
    private static final ResourceLocation ARROW_TEXTURE;
    protected final ModelRendererQuiver quiver;
    protected final ModelRendererArrow[] arrows;
    
    public ModelQuiver() {
        this(0.0f);
    }
    
    public ModelQuiver(final float modelSize) {
        super(modelSize);
        this.quiver = new ModelRendererQuiver((ModelBase)this, 0, 0);
        this.arrows = new ModelRendererArrow[] { new ModelRendererArrow((ModelBase)this, 0.5f, 9.0f, 0.666f), new ModelRendererArrow((ModelBase)this, 1.5f, 9.0f, -0.666f), new ModelRendererArrow((ModelBase)this, -1.5f, 9.0f, 0.666f), new ModelRendererArrow((ModelBase)this, -0.5f, 9.0f, -0.666f) };
    }
    
    public void func_178719_a(final boolean visible) {
        super.func_178719_a(visible);
        this.quiver.field_78806_j = visible;
    }
    
    public void render(final EntityPlayer player, final float fill, final float scale) {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(ModelQuiver.QUIVER_TEXTURE);
        this.field_78115_e.func_78785_a(scale);
        this.quiver.func_78785_a(scale);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(ModelQuiver.ARROW_TEXTURE);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.6f);
        GlStateManager.func_179147_l();
        for (int numArrows = MathHelper.func_76123_f(fill * this.arrows.length), i = 0; i < numArrows; ++i) {
            this.arrows[i].func_78785_a(scale);
        }
        GlStateManager.func_179084_k();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    static {
        QUIVER_TEXTURE = new ResourceLocation("thaumicperiphery", "textures/model/magic_quiver.png");
        ARROW_TEXTURE = new ResourceLocation("thaumicperiphery", "textures/model/magic_arrow.png");
    }
    
    protected static class ModelRendererQuiver extends ModelRenderer
    {
        public ModelRendererQuiver(final ModelBase model, final int texOffX, final int texOffY) {
            super(model, texOffX, texOffY);
            this.func_78793_a(1.5f, 1.5f, 4.125f);
            this.field_78808_h = 0.3926875f;
            this.func_78789_a(-2.5f, -1.0f, -2.0f, 5, 8, 4);
            this.field_78804_l.add(new ModelBox(this, 0, 12, -2.5f, 7.0f, -2.0f, 5, 3, 4, 0.0f) {
                private PositionTextureVertex[] vertexPositions = { new PositionTextureVertex(2.5f, 7.0f, -2.0f, 0.0f, 8.0f), new PositionTextureVertex(1.5f, 10.0f, -1.0f, 8.0f, 8.0f), new PositionTextureVertex(-1.5f, 10.0f, -1.0f, 8.0f, 0.0f), new PositionTextureVertex(-2.5f, 7.0f, 2.0f, 0.0f, 0.0f), new PositionTextureVertex(2.5f, 7.0f, 2.0f, 0.0f, 8.0f), new PositionTextureVertex(1.5f, 10.0f, 1.0f, 8.0f, 8.0f), new PositionTextureVertex(-1.5f, 10.0f, 1.0f, 8.0f, 0.0f), new PositionTextureVertex(-2.5f, 7.0f, -2.0f, 0.0f, 0.0f) };
                private TexturedQuad[] quadList = { new TexturedQuad(new PositionTextureVertex[] { this.vertexPositions[4], this.vertexPositions[0], this.vertexPositions[1], this.vertexPositions[5] }, 9, 16, 13, 19, ModelRendererQuiver.this.field_78801_a, ModelRendererQuiver.this.field_78799_b), new TexturedQuad(new PositionTextureVertex[] { this.vertexPositions[7], this.vertexPositions[3], this.vertexPositions[6], this.vertexPositions[2] }, 0, 16, 4, 19, ModelRendererQuiver.this.field_78801_a, ModelRendererQuiver.this.field_78799_b), new TexturedQuad(new PositionTextureVertex[] { this.vertexPositions[1], this.vertexPositions[2], this.vertexPositions[6], this.vertexPositions[5] }, 9, 16, 14, 12, ModelRendererQuiver.this.field_78801_a, ModelRendererQuiver.this.field_78799_b), new TexturedQuad(new PositionTextureVertex[] { this.vertexPositions[0], this.vertexPositions[7], this.vertexPositions[2], this.vertexPositions[1] }, 4, 16, 9, 19, ModelRendererQuiver.this.field_78801_a, ModelRendererQuiver.this.field_78799_b), new TexturedQuad(new PositionTextureVertex[] { this.vertexPositions[3], this.vertexPositions[4], this.vertexPositions[5], this.vertexPositions[6] }, 13, 16, 18, 19, ModelRendererQuiver.this.field_78801_a, ModelRendererQuiver.this.field_78799_b) };
                
                @SideOnly(Side.CLIENT)
                public void func_178780_a(final BufferBuilder renderer, final float scale) {
                    for (final TexturedQuad texturedquad : this.quadList) {
                        texturedquad.func_178765_a(renderer, scale);
                    }
                }
            });
        }
    }
    
    protected static class ModelRendererArrow extends ModelRenderer
    {
        public ModelRendererArrow(final ModelBase model, final float x, final float y, final float z) {
            super(model, 0, 0);
            this.func_78793_a(1.5f, 1.5f, 4.125f);
            this.field_78808_h = 0.3926875f;
            this.field_78804_l.add(new ModelArrow(this, x, y, z));
        }
    }
    
    protected static class ModelArrow extends ModelBox
    {
        private static final float c;
        private static final float a;
        private final TexturedQuad[] quadList;
        
        public ModelArrow(final ModelRenderer renderer, final float x, final float y, final float z) {
            super(renderer, 0, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0.0f);
            this.quadList = new TexturedQuad[] { new TexturedQuad(new PositionTextureVertex[] { new PositionTextureVertex(x + ModelArrow.c, y - 16.0f, z + ModelArrow.c, 0.0f, 0.0f), new PositionTextureVertex(x - ModelArrow.c, y - 16.0f, z - ModelArrow.c, 0.0f, 0.15625f), new PositionTextureVertex(x - ModelArrow.c, y - 10.0f, z - ModelArrow.c, 0.1875f, 0.15625f), new PositionTextureVertex(x + ModelArrow.c, y - 10.0f, z + ModelArrow.c, 0.1875f, 0.0f) }), new TexturedQuad(new PositionTextureVertex[] { new PositionTextureVertex(x + ModelArrow.c, y - 16.0f, z - ModelArrow.c, 0.0f, 0.0f), new PositionTextureVertex(x - ModelArrow.c, y - 16.0f, z + ModelArrow.c, 0.0f, 0.15625f), new PositionTextureVertex(x - ModelArrow.c, y - 10.0f, z + ModelArrow.c, 0.1875f, 0.15625f), new PositionTextureVertex(x + ModelArrow.c, y - 10.0f, z - ModelArrow.c, 0.1875f, 0.0f) }), new TexturedQuad(new PositionTextureVertex[] { new PositionTextureVertex(x, y - 15.0f, z - ModelArrow.a, 0.0f, 8.0f), new PositionTextureVertex(x + ModelArrow.a, y - 15.0f, z, 0.0f, 0.0f), new PositionTextureVertex(x, y - 15.0f, z + ModelArrow.a, 0.8f, 0.0f), new PositionTextureVertex(x - ModelArrow.a, y - 15.0f, z, 8.0f, 8.0f) }, 0, 5, 5, 10, 32.0f, 32.0f) };
        }
        
        @SideOnly(Side.CLIENT)
        public void func_178780_a(final BufferBuilder renderer, final float scale) {
            for (final TexturedQuad texturedquad : this.quadList) {
                texturedquad.func_178765_a(renderer, scale);
            }
        }
        
        static {
            c = MathHelper.func_76129_c(3.125f);
            a = 2.0f * ModelArrow.c;
        }
    }
}
