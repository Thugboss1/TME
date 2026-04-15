// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.render;

import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.EnumFacing;
import forestry.core.render.ForestryResource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelAnalyzer extends ModelBase
{
    private final ModelRenderer pedestal;
    private final ModelRenderer cover;
    private final ModelRenderer tower1;
    private final ModelRenderer tower2;
    private final ResourceLocation[] textures;
    
    public ModelAnalyzer(final String gfxBase) {
        this.textures = new ResourceLocation[] { new ForestryResource(gfxBase + "pedestal.png"), new ForestryResource(gfxBase + "tower1.png"), new ForestryResource(gfxBase + "tower2.png") };
        (this.pedestal = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-8.0f, -8.0f, -8.0f, 16, 1, 16);
        this.pedestal.func_78793_a(8.0f, 8.0f, 8.0f);
        (this.cover = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-8.0f, -8.0f, -8.0f, 16, 1, 16);
        this.cover.func_78793_a(8.0f, 8.0f, 8.0f);
        (this.tower1 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-8.0f, -7.0f, -7.0f, 2, 14, 14);
        this.tower1.func_78793_a(8.0f, 8.0f, 8.0f);
        (this.tower2 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(6.0f, -7.0f, -7.0f, 2, 14, 14);
        this.tower2.func_78793_a(8.0f, 8.0f, 8.0f);
    }
    
    public void render(final EnumFacing orientation, final float posX, final float posY, final float posZ) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(posX, posY, posZ);
        final float[] angle = { 0.0f, 0.0f, 0.0f };
        switch (orientation) {
            case EAST: {
                angle[1] = 1.5707964f;
                break;
            }
            case WEST: {
                angle[1] = -1.5707964f;
                break;
            }
            case SOUTH: {
                break;
            }
            default: {
                angle[1] = 3.1415927f;
                break;
            }
        }
        final float factor = 0.0625f;
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        textureManager.func_110577_a(this.textures[0]);
        this.pedestal.field_78795_f = angle[0];
        this.pedestal.field_78796_g = angle[1];
        this.pedestal.field_78808_h = angle[2];
        this.pedestal.func_78785_a(factor);
        this.cover.field_78795_f = angle[0];
        this.cover.field_78796_g = angle[1];
        this.cover.field_78808_h = 3.1415927f;
        this.cover.func_78785_a(factor);
        this.tower1.field_78795_f = angle[0];
        this.tower1.field_78796_g = angle[1];
        this.tower1.field_78808_h = angle[2];
        textureManager.func_110577_a(this.textures[1]);
        this.tower1.func_78785_a(factor);
        this.tower2.field_78795_f = angle[0];
        this.tower2.field_78796_g = angle[1];
        this.tower2.field_78808_h = angle[2];
        textureManager.func_110577_a(this.textures[2]);
        this.tower2.func_78785_a(factor);
        GlStateManager.func_179121_F();
    }
}
