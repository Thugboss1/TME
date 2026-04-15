// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import java.util.regex.Pattern;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.item.ItemStack;

public final class ItemsRemainingRenderHandler
{
    private static final int maxTicks = 30;
    private static final int leaveTicks = 20;
    private static ItemStack stack;
    private static String customString;
    private static int ticks;
    private static int count;
    
    @SideOnly(Side.CLIENT)
    public static void render(final ScaledResolution resolution, final float partTicks) {
        if (ItemsRemainingRenderHandler.ticks > 0 && !ItemsRemainingRenderHandler.stack.func_190926_b()) {
            final int pos = 30 - ItemsRemainingRenderHandler.ticks;
            final Minecraft mc = Minecraft.func_71410_x();
            final int x = resolution.func_78326_a() / 2 + 10 + Math.max(0, pos - 20);
            final int y = resolution.func_78328_b() / 2;
            final int start = 10;
            final float alpha = (ItemsRemainingRenderHandler.ticks + partTicks > start) ? 1.0f : ((ItemsRemainingRenderHandler.ticks + partTicks) / start);
            GlStateManager.func_179118_c();
            GlStateManager.func_179147_l();
            GlStateManager.func_179091_B();
            GlStateManager.func_179112_b(770, 771);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, alpha);
            RenderHelper.func_74520_c();
            final int xp = x + (int)(16.0f * (1.0f - alpha));
            GlStateManager.func_179109_b((float)xp, (float)y, 0.0f);
            GlStateManager.func_179152_a(alpha, 1.0f, 1.0f);
            mc.func_175599_af().func_180450_b(ItemsRemainingRenderHandler.stack, 0, 0);
            GlStateManager.func_179152_a(1.0f / alpha, 1.0f, 1.0f);
            GlStateManager.func_179109_b((float)(-xp), (float)(-y), 0.0f);
            RenderHelper.func_74518_a();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179147_l();
            String text = "";
            if (ItemsRemainingRenderHandler.customString == null) {
                if (!ItemsRemainingRenderHandler.stack.func_190926_b()) {
                    text = TextFormatting.GREEN + ItemsRemainingRenderHandler.stack.func_82833_r();
                    if (ItemsRemainingRenderHandler.count >= 0) {
                        final int max = ItemsRemainingRenderHandler.stack.func_77976_d();
                        final int stacks = ItemsRemainingRenderHandler.count / max;
                        final int rem = ItemsRemainingRenderHandler.count % max;
                        if (stacks == 0) {
                            text = "" + ItemsRemainingRenderHandler.count;
                        }
                        else {
                            text = ItemsRemainingRenderHandler.count + " (" + TextFormatting.AQUA + stacks + TextFormatting.RESET + "*" + TextFormatting.GRAY + max + TextFormatting.RESET + "+" + TextFormatting.YELLOW + rem + TextFormatting.RESET + ")";
                        }
                    }
                    else if (ItemsRemainingRenderHandler.count == -1) {
                        text = "\u221e";
                    }
                }
            }
            else {
                text = ItemsRemainingRenderHandler.customString;
            }
            final int color = 0xFFFFFF | (int)(alpha * 255.0f) << 24;
            mc.field_71466_p.func_175063_a(text, (float)(x + 20), (float)(y + 6), color);
            GlStateManager.func_179084_k();
            GlStateManager.func_179141_d();
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void tick() {
        if (ItemsRemainingRenderHandler.ticks > 0) {
            --ItemsRemainingRenderHandler.ticks;
        }
    }
    
    public static void set(final ItemStack stack, final String str) {
        set(stack, 0, str);
    }
    
    public static void set(final ItemStack stack, final int count) {
        set(stack, count, null);
    }
    
    public static void set(final ItemStack stack, final int count, final String str) {
        ItemsRemainingRenderHandler.stack = stack;
        ItemsRemainingRenderHandler.count = count;
        ItemsRemainingRenderHandler.customString = str;
        ItemsRemainingRenderHandler.ticks = (stack.func_190926_b() ? 0 : 30);
    }
    
    public static void set(final EntityPlayer player, final ItemStack displayStack, final Pattern pattern) {
        int count = 0;
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack stack = player.field_71071_by.func_70301_a(i);
            if (!stack.func_190926_b() && pattern.matcher(stack.func_77977_a()).find()) {
                count += stack.func_190916_E();
            }
        }
        set(displayStack, count);
    }
    
    static {
        ItemsRemainingRenderHandler.stack = ItemStack.field_190927_a;
    }
}
