// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render;

import appeng.util.ReadableNumberConverter;
import net.minecraft.client.gui.FontRenderer;
import appeng.api.storage.data.IAEItemStack;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.EnumFacing;
import appeng.util.IWideReadableNumberConverter;

public class TesrRenderHelper
{
    private static final IWideReadableNumberConverter NUMBER_CONVERTER;
    
    public static void moveToFace(final EnumFacing face) {
        GlStateManager.func_179137_b(face.func_82601_c() * 0.5, face.func_96559_d() * 0.5, face.func_82599_e() * 0.5);
    }
    
    public static void rotateToFace(final EnumFacing face, final byte spin) {
        switch (face) {
            case UP: {
                GlStateManager.func_179152_a(1.0f, -1.0f, 1.0f);
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179114_b(spin * 90.0f, 0.0f, 0.0f, 1.0f);
                break;
            }
            case DOWN: {
                GlStateManager.func_179152_a(1.0f, -1.0f, 1.0f);
                GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179114_b(spin * -90.0f, 0.0f, 0.0f, 1.0f);
                break;
            }
            case EAST: {
                GlStateManager.func_179152_a(-1.0f, -1.0f, -1.0f);
                GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
            case WEST: {
                GlStateManager.func_179152_a(-1.0f, -1.0f, -1.0f);
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
            case NORTH: {
                GlStateManager.func_179152_a(-1.0f, -1.0f, -1.0f);
                break;
            }
            case SOUTH: {
                GlStateManager.func_179152_a(-1.0f, -1.0f, -1.0f);
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
        }
    }
    
    public static void renderItem2d(final ItemStack itemStack, final float scale) {
        if (!itemStack.func_190926_b()) {
            OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0f, 240.0f);
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a(scale / 32.0f, scale / 32.0f, 1.0E-4f);
            GlStateManager.func_179109_b(-8.0f, -11.0f, 0.0f);
            final RenderItem renderItem = Minecraft.func_71410_x().func_175599_af();
            renderItem.func_180450_b(itemStack, 0, 0);
            GlStateManager.func_179121_F();
        }
    }
    
    public static void renderItem2dWithAmount(final IAEItemStack itemStack, final float itemScale, final float spacing) {
        final ItemStack renderStack = itemStack.asItemStackRepresentation();
        renderItem2d(renderStack, itemScale);
        final long stackSize = itemStack.getStackSize();
        final String renderedStackSize = TesrRenderHelper.NUMBER_CONVERTER.toWideReadableForm(stackSize);
        final FontRenderer fr = Minecraft.func_71410_x().field_71466_p;
        final int width = fr.func_78256_a(renderedStackSize);
        GlStateManager.func_179109_b(0.0f, spacing, 0.0f);
        GlStateManager.func_179152_a(0.016129032f, 0.016129032f, 0.016129032f);
        GlStateManager.func_179109_b(-0.5f * width, 0.0f, 0.5f);
        fr.func_78276_b(renderedStackSize, 0, 0, 0);
    }
    
    static {
        NUMBER_CONVERTER = ReadableNumberConverter.INSTANCE;
    }
}
