// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.model.TexturedQuad;
import net.minecraft.client.model.PositionTextureVertex;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public class ModelPlaneRenderer extends ModelRenderer
{
    private int textureOffsetX;
    private int textureOffsetY;
    
    public ModelPlaneRenderer(final ModelBase modelbase, final int i, final int j) {
        super(modelbase, i, j);
        this.textureOffsetX = i;
        this.textureOffsetY = j;
    }
    
    public void addBackPlane(final float f, final float f1, final float f2, final int i, final int j) {
        this.addPlane(f, f1, f2, i, j, 0, 0.0f, EnumPlanePosition.BACK);
    }
    
    public void addSidePlane(final float f, final float f1, final float f2, final int j, final int k) {
        this.addPlane(f, f1, f2, 0, j, k, 0.0f, EnumPlanePosition.LEFT);
    }
    
    public void addTopPlane(final float f, final float f1, final float f2, final int i, final int k) {
        this.addPlane(f, f1, f2, i, 0, k, 0.0f, EnumPlanePosition.TOP);
    }
    
    public void addBackPlane(final float f, final float f1, final float f2, final int i, final int j, final float scale) {
        this.addPlane(f, f1, f2, i, j, 0, scale, EnumPlanePosition.BACK);
    }
    
    public void addSidePlane(final float f, final float f1, final float f2, final int j, final int k, final float scale) {
        this.addPlane(f, f1, f2, 0, j, k, scale, EnumPlanePosition.LEFT);
    }
    
    public void addTopPlane(final float f, final float f1, final float f2, final int i, final int k, final float scale) {
        this.addPlane(f, f1, f2, i, 0, k, scale, EnumPlanePosition.TOP);
    }
    
    public void addPlane(final float par1, final float par2, final float par3, final int par4, final int par5, final int par6, final float f3, final EnumPlanePosition pos) {
        this.field_78804_l.add(new ModelPlane(this, this.textureOffsetX, this.textureOffsetY, par1, par2, par3, par4, par5, par6, f3, pos));
    }
    
    public enum EnumPlanePosition
    {
        TOP, 
        BOTTOM, 
        RIGHT, 
        LEFT, 
        FRONT, 
        BACK;
    }
    
    public class ModelPlane extends ModelBox
    {
        private PositionTextureVertex[] vertexs;
        private TexturedQuad quad;
        
        public ModelPlane(final ModelRenderer par1ModelRenderer, final int textureOffsetX, final int textureOffsetY, float par4, float par5, float par6, final int par7, final int par8, final int par9, final float par10, final EnumPlanePosition position) {
            super(par1ModelRenderer, textureOffsetX, textureOffsetY, par4, par5, par6, par7, par8, par9, par10);
            this.vertexs = new PositionTextureVertex[8];
            float var11 = par4 + par7;
            float var12 = par5 + par8;
            float var13 = par6 + par9;
            par4 -= par10;
            par5 -= par10;
            par6 -= par10;
            var11 += par10;
            var12 += par10;
            var13 += par10;
            if (par1ModelRenderer.field_78809_i) {
                final float var14 = var11;
                var11 = par4;
                par4 = var14;
            }
            final PositionTextureVertex var15 = new PositionTextureVertex(par4, par5, par6, 0.0f, 0.0f);
            final PositionTextureVertex var16 = new PositionTextureVertex(var11, par5, par6, 0.0f, 8.0f);
            final PositionTextureVertex var17 = new PositionTextureVertex(var11, var12, par6, 8.0f, 8.0f);
            final PositionTextureVertex var18 = new PositionTextureVertex(par4, var12, par6, 8.0f, 0.0f);
            final PositionTextureVertex var19 = new PositionTextureVertex(par4, par5, var13, 0.0f, 0.0f);
            final PositionTextureVertex var20 = new PositionTextureVertex(var11, par5, var13, 0.0f, 8.0f);
            final PositionTextureVertex var21 = new PositionTextureVertex(var11, var12, var13, 8.0f, 8.0f);
            final PositionTextureVertex var22 = new PositionTextureVertex(par4, var12, var13, 8.0f, 0.0f);
            this.vertexs[0] = var15;
            this.vertexs[1] = var16;
            this.vertexs[2] = var17;
            this.vertexs[3] = var18;
            this.vertexs[4] = var19;
            this.vertexs[5] = var20;
            this.vertexs[6] = var21;
            this.vertexs[7] = var22;
            if (position == EnumPlanePosition.LEFT) {
                this.quad = new TexturedQuad(new PositionTextureVertex[] { var20, var16, var17, var21 }, textureOffsetX, textureOffsetY, textureOffsetX + par9, textureOffsetY + par8, par1ModelRenderer.field_78801_a, par1ModelRenderer.field_78799_b);
            }
            if (position == EnumPlanePosition.TOP) {
                this.quad = new TexturedQuad(new PositionTextureVertex[] { var20, var19, var15, var16 }, textureOffsetX, textureOffsetY, textureOffsetX + par7, textureOffsetY + par9, par1ModelRenderer.field_78801_a, par1ModelRenderer.field_78799_b);
            }
            if (position == EnumPlanePosition.BACK) {
                this.quad = new TexturedQuad(new PositionTextureVertex[] { var16, var15, var18, var17 }, textureOffsetX, textureOffsetY, textureOffsetX + par7, textureOffsetY + par8, par1ModelRenderer.field_78801_a, par1ModelRenderer.field_78799_b);
            }
            if (par1ModelRenderer.field_78809_i) {
                this.quad.func_78235_a();
            }
        }
        
        public void func_178780_a(final BufferBuilder par1Tessellator, final float par2) {
            this.quad.func_178765_a(par1Tessellator, par2);
        }
    }
}
