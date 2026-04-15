// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.FontRenderer;

public class FontUtils
{
    public static FontRenderer fontRenderer;
    public static final String[] prefixes;
    
    public static void drawCenteredString(final String s, final int xCenter, final int y, final int colour) {
        FontUtils.fontRenderer.func_78276_b(s, xCenter - FontUtils.fontRenderer.func_78256_a(s) / 2, y, colour);
    }
    
    public static void drawRightString(final String s, final int xRight, final int y, final int colour) {
        FontUtils.fontRenderer.func_78276_b(s, xRight - FontUtils.fontRenderer.func_78256_a(s), y, colour);
    }
    
    public static void drawItemQuantity(final int x, final int y, @Nonnull final ItemStack item, String quantity, final int mode) {
        if (item.func_190926_b() || (quantity == null && item.func_190916_E() <= 1)) {
            return;
        }
        if (quantity == null) {
            switch (mode) {
                case 2: {
                    int q = item.func_190916_E();
                    String postfix = "";
                    for (int p = 0; p < 3 && q > 1000; q /= 1000, postfix = FontUtils.prefixes[p], ++p) {}
                    quantity = Integer.toString(q) + postfix;
                    break;
                }
                case 1: {
                    quantity = "";
                    if (item.func_190916_E() / 64 > 0) {
                        quantity = quantity + item.func_190916_E() / 64 + "s";
                    }
                    if (item.func_190916_E() % 64 > 0) {
                        quantity += item.func_190916_E() % 64;
                        break;
                    }
                    break;
                }
                default: {
                    quantity = Integer.toString(item.func_190916_E());
                    break;
                }
            }
        }
        final double scale = (quantity.length() > 2) ? 0.5 : 1.0;
        final double sheight = 8.0 * scale;
        final double swidth = FontUtils.fontRenderer.func_78256_a(quantity) * scale;
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 16 - swidth, y + 16 - sheight, 0.0);
        GlStateManager.func_179139_a(scale, scale, 1.0);
        FontUtils.fontRenderer.func_175063_a(quantity, 0.0f, 0.0f, 16777215);
        GlStateManager.func_179121_F();
        GlStateManager.func_179145_e();
        GlStateManager.func_179126_j();
    }
    
    static {
        FontUtils.fontRenderer = Minecraft.func_71410_x().field_71466_p;
        prefixes = new String[] { "K", "M", "G" };
    }
}
