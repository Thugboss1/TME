// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;

public final class RenderHelper
{
    public static final double RENDER_OFFSET = 0.001953125;
    public static final ResourceLocation MC_BLOCK_SHEET;
    public static final ResourceLocation MC_FONT_DEFAULT;
    public static final ResourceLocation MC_FONT_ALTERNATE;
    public static final ResourceLocation MC_ITEM_GLINT;
    
    private RenderHelper() {
    }
    
    public static TextureManager engine() {
        return Minecraft.func_71410_x().field_71446_o;
    }
    
    public static TextureMap textureMap() {
        return Minecraft.func_71410_x().func_147117_R();
    }
    
    public static Tessellator tessellator() {
        return Tessellator.func_178181_a();
    }
    
    public static RenderItem renderItem() {
        return Minecraft.func_71410_x().func_175599_af();
    }
    
    public static void setGLColorFromInt(final int color) {
        final float red = (color >> 16 & 0xFF) / 255.0f;
        final float green = (color >> 8 & 0xFF) / 255.0f;
        final float blue = (color & 0xFF) / 255.0f;
        GlStateManager.func_179131_c(red, green, blue, 1.0f);
    }
    
    public static void resetColor() {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public static void renderIcon(final TextureAtlasSprite icon, final double z) {
        final BufferBuilder buffer = Tessellator.func_178181_a().func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(0.0, 16.0, z).func_187315_a((double)icon.func_94209_e(), (double)icon.func_94210_h());
        buffer.func_181662_b(16.0, 16.0, z).func_187315_a((double)icon.func_94212_f(), (double)icon.func_94210_h());
        buffer.func_181662_b(16.0, 0.0, z).func_187315_a((double)icon.func_94212_f(), (double)icon.func_94206_g());
        buffer.func_181662_b(0.0, 0.0, z).func_187315_a((double)icon.func_94209_e(), (double)icon.func_94206_g());
        Tessellator.func_178181_a().func_78381_a();
    }
    
    public static void renderIcon(final double x, final double y, final double z, final TextureAtlasSprite icon, final int width, final int height) {
        final BufferBuilder buffer = Tessellator.func_178181_a().func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(x, y + height, z).func_187315_a((double)icon.func_94209_e(), (double)icon.func_94210_h());
        buffer.func_181662_b(x + width, y + height, z).func_187315_a((double)icon.func_94212_f(), (double)icon.func_94210_h());
        buffer.func_181662_b(x + width, y, z).func_187315_a((double)icon.func_94212_f(), (double)icon.func_94206_g());
        buffer.func_181662_b(x, y, z).func_187315_a((double)icon.func_94209_e(), (double)icon.func_94206_g());
        Tessellator.func_178181_a().func_78381_a();
    }
    
    public static TextureAtlasSprite getFluidTexture(Fluid fluid) {
        if (fluid == null) {
            fluid = FluidRegistry.LAVA;
        }
        return getTexture(fluid.getStill());
    }
    
    public static TextureAtlasSprite getFluidTexture(FluidStack fluid) {
        if (fluid == null || fluid.getFluid().getStill(fluid) == null) {
            fluid = new FluidStack(FluidRegistry.LAVA, 1);
        }
        return getTexture(fluid.getFluid().getStill(fluid));
    }
    
    public static void bindTexture(final ResourceLocation texture) {
        engine().func_110577_a(texture);
    }
    
    public static void setBlockTextureSheet() {
        bindTexture(RenderHelper.MC_BLOCK_SHEET);
    }
    
    public static void setDefaultFontTextureSheet() {
        bindTexture(RenderHelper.MC_FONT_DEFAULT);
    }
    
    public static TextureAtlasSprite getTexture(final String location) {
        return textureMap().func_110572_b(location);
    }
    
    public static TextureAtlasSprite getTexture(final ResourceLocation location) {
        return getTexture(location.toString());
    }
    
    public static void setSGAFontTextureSheet() {
        bindTexture(RenderHelper.MC_FONT_ALTERNATE);
    }
    
    public static void enableGUIStandardItemLighting() {
        net.minecraft.client.renderer.RenderHelper.func_74520_c();
    }
    
    public static void enableStandardItemLighting() {
        net.minecraft.client.renderer.RenderHelper.func_74519_b();
    }
    
    static {
        MC_BLOCK_SHEET = new ResourceLocation("textures/atlas/blocks.png");
        MC_FONT_DEFAULT = new ResourceLocation("textures/font/ascii.png");
        MC_FONT_ALTERNATE = new ResourceLocation("textures/font/ascii_sga.png");
        MC_ITEM_GLINT = new ResourceLocation("textures/misc/enchanted_item_glint.png");
    }
}
