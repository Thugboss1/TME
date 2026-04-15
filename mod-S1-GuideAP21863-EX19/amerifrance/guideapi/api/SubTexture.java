// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.api;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class SubTexture
{
    private static final ResourceLocation RECIPE_ELEMENTS;
    private static final ResourceLocation OTHER_ELEMENTS;
    public static final SubTexture CRAFTING_GRID;
    public static final SubTexture FURNACE_GRID;
    public static final SubTexture POTION_GRID;
    public static final SubTexture SINGLE_SLOT;
    public static final SubTexture MAGNIFYING_GLASS;
    public static final SubTexture LARGE_BUTTON;
    public static final SubTexture LARGE_BUTTON_HOVER;
    public static final SubTexture LARGE_BUTTON_PRESS;
    public static final SubTexture SMALL_BUTTON_BLANK;
    public static final SubTexture SMALL_BUTTON_BLANK_HOVER;
    public static final SubTexture SMALL_BUTTON_BLANK_PRESS;
    public static final SubTexture SMALL_BUTTON_CRAFT;
    public static final SubTexture SMALL_BUTTON_CRAFT_HOVER;
    public static final SubTexture SMALL_BUTTON_CRAFT_PRESS;
    public static final SubTexture SMALL_BUTTON_FURNACE;
    public static final SubTexture SMALL_BUTTON_FURNACE_HOVER;
    public static final SubTexture SMALL_BUTTON_FURNACE_PRESS;
    public static final SubTexture SMALL_BUTTON_POTION;
    public static final SubTexture SMALL_BUTTON_POTION_HOVER;
    public static final SubTexture SMALL_BUTTON_POTION_PRESS;
    private final ResourceLocation textureLocation;
    private final int xPos;
    private final int yPos;
    private final int width;
    private final int height;
    
    public SubTexture(final ResourceLocation textureLocation, final int xPos, final int yPos, final int width, final int height) {
        this.textureLocation = textureLocation;
        this.xPos = xPos;
        this.yPos = yPos;
        this.width = width;
        this.height = height;
    }
    
    @SideOnly(Side.CLIENT)
    public void draw(final int drawX, final int drawY, final double zLevel) {
        final float someMagicValueFromMojang = 0.00390625f;
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.textureLocation);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        vertexbuffer.func_181662_b((double)drawX, (double)(drawY + this.height), zLevel).func_187315_a((double)(this.xPos * 0.00390625f), (double)((this.yPos + this.height) * 0.00390625f)).func_181675_d();
        vertexbuffer.func_181662_b((double)(drawX + this.width), (double)(drawY + this.height), zLevel).func_187315_a((double)((this.xPos + this.width) * 0.00390625f), (double)((this.yPos + this.height) * 0.00390625f)).func_181675_d();
        vertexbuffer.func_181662_b((double)(drawX + this.width), (double)drawY, zLevel).func_187315_a((double)((this.xPos + this.width) * 0.00390625f), (double)(this.yPos * 0.00390625f)).func_181675_d();
        vertexbuffer.func_181662_b((double)drawX, (double)drawY, zLevel).func_187315_a((double)(this.xPos * 0.00390625f), (double)(this.yPos * 0.00390625f)).func_181675_d();
        tessellator.func_78381_a();
    }
    
    @SideOnly(Side.CLIENT)
    public void draw(final int drawX, final int drawY) {
        this.draw(drawX, drawY, 0.1);
    }
    
    public ResourceLocation getTextureLocation() {
        return this.textureLocation;
    }
    
    public int getDrawX() {
        return this.xPos;
    }
    
    public int getDrawY() {
        return this.yPos;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    static {
        RECIPE_ELEMENTS = new ResourceLocation("guideapi", "textures/gui/recipe_elements.png");
        OTHER_ELEMENTS = new ResourceLocation("guideapi", "textures/gui/book_colored.png");
        CRAFTING_GRID = new SubTexture(SubTexture.RECIPE_ELEMENTS, 0, 48, 102, 56);
        FURNACE_GRID = new SubTexture(SubTexture.RECIPE_ELEMENTS, 0, 104, 68, 28);
        POTION_GRID = new SubTexture(SubTexture.RECIPE_ELEMENTS, 0, 132, 68, 81);
        SINGLE_SLOT = new SubTexture(SubTexture.RECIPE_ELEMENTS, 0, 28, 20, 20);
        MAGNIFYING_GLASS = new SubTexture(SubTexture.OTHER_ELEMENTS, 0, 241, 15, 15);
        LARGE_BUTTON = new SubTexture(SubTexture.RECIPE_ELEMENTS, 0, 0, 55, 18);
        LARGE_BUTTON_HOVER = new SubTexture(SubTexture.RECIPE_ELEMENTS, 55, 0, 55, 18);
        LARGE_BUTTON_PRESS = new SubTexture(SubTexture.RECIPE_ELEMENTS, 110, 0, 55, 18);
        SMALL_BUTTON_BLANK = new SubTexture(SubTexture.RECIPE_ELEMENTS, 0, 0, 10, 10);
        SMALL_BUTTON_BLANK_HOVER = new SubTexture(SubTexture.RECIPE_ELEMENTS, 40, 0, 10, 10);
        SMALL_BUTTON_BLANK_PRESS = new SubTexture(SubTexture.RECIPE_ELEMENTS, 80, 0, 10, 10);
        SMALL_BUTTON_CRAFT = new SubTexture(SubTexture.RECIPE_ELEMENTS, 10, 0, 10, 10);
        SMALL_BUTTON_CRAFT_HOVER = new SubTexture(SubTexture.RECIPE_ELEMENTS, 50, 0, 10, 10);
        SMALL_BUTTON_CRAFT_PRESS = new SubTexture(SubTexture.RECIPE_ELEMENTS, 90, 0, 10, 10);
        SMALL_BUTTON_FURNACE = new SubTexture(SubTexture.RECIPE_ELEMENTS, 20, 0, 10, 10);
        SMALL_BUTTON_FURNACE_HOVER = new SubTexture(SubTexture.RECIPE_ELEMENTS, 60, 0, 10, 10);
        SMALL_BUTTON_FURNACE_PRESS = new SubTexture(SubTexture.RECIPE_ELEMENTS, 100, 0, 10, 10);
        SMALL_BUTTON_POTION = new SubTexture(SubTexture.RECIPE_ELEMENTS, 30, 0, 10, 10);
        SMALL_BUTTON_POTION_HOVER = new SubTexture(SubTexture.RECIPE_ELEMENTS, 70, 0, 10, 10);
        SMALL_BUTTON_POTION_PRESS = new SubTexture(SubTexture.RECIPE_ELEMENTS, 110, 0, 10, 10);
    }
}
