// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import org.lwjgl.opengl.GL11;
import net.minecraft.client.resources.I18n;
import java.awt.Color;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.text.TextFormatting;
import vazkii.botania.common.item.ModItems;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.item.ItemLexicon;
import vazkii.botania.common.Botania;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.gui.GuiScreen;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.api.lexicon.ILexicon;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.lexicon.LexiconRecipeMappings;
import vazkii.botania.api.mana.IManaTooltipDisplay;
import vazkii.botania.common.item.equipment.tool.terrasteel.ItemTerraPick;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "botania")
public final class TooltipAdditionDisplayHandler
{
    private static float lexiconLookupTime;
    
    @SubscribeEvent
    public static void onToolTipRender(final RenderTooltipEvent.PostText evt) {
        if (evt.getStack().func_190926_b()) {
            return;
        }
        final ItemStack stack = evt.getStack();
        final Minecraft mc = Minecraft.func_71410_x();
        final int width = evt.getWidth();
        final int height = 3;
        final int tooltipX = evt.getX();
        final int tooltipY = evt.getY() - 4;
        final FontRenderer font = evt.getFontRenderer();
        if (stack.func_77973_b() instanceof ItemTerraPick) {
            drawTerraPick(stack, tooltipX, tooltipY, width, height, font);
        }
        else if (stack.func_77973_b() instanceof IManaTooltipDisplay) {
            drawManaBar(stack, (IManaTooltipDisplay)stack.func_77973_b(), tooltipX, tooltipY, width, height);
        }
        final LexiconRecipeMappings.EntryData data = LexiconRecipeMappings.getDataForStack(stack);
        if (mc.field_71439_g != null && data != null) {
            int lexSlot = -1;
            ItemStack lexiconStack = ItemStack.field_190927_a;
            for (int i = 0; i < InventoryPlayer.func_70451_h(); ++i) {
                final ItemStack stackAt = mc.field_71439_g.field_71071_by.func_70301_a(i);
                if (!stackAt.func_190926_b() && stackAt.func_77973_b() instanceof ILexicon && ((ILexicon)stackAt.func_77973_b()).isKnowledgeUnlocked(stackAt, data.entry.getKnowledgeType())) {
                    lexiconStack = stackAt;
                    lexSlot = i;
                    break;
                }
            }
            if (lexSlot > -1) {
                final int x = tooltipX - 34;
                GlStateManager.func_179097_i();
                Gui.func_73734_a(x - 4, tooltipY - 4, x + 20, tooltipY + 26, 1140850688);
                Gui.func_73734_a(x - 6, tooltipY - 6, x + 22, tooltipY + 28, 1140850688);
                Label_0629: {
                    Label_0625: {
                        if (ConfigHandler.useShiftForQuickLookup) {
                            if (!GuiScreen.func_146272_n()) {
                                break Label_0625;
                            }
                        }
                        else if (!GuiScreen.func_146271_m()) {
                            break Label_0625;
                        }
                        TooltipAdditionDisplayHandler.lexiconLookupTime += ClientTickHandler.delta;
                        final int cx = x + 8;
                        final int cy = tooltipY + 8;
                        final float r = 12.0f;
                        final float time = 20.0f;
                        final float angles = TooltipAdditionDisplayHandler.lexiconLookupTime / time * 360.0f;
                        GlStateManager.func_179140_f();
                        GlStateManager.func_179090_x();
                        GlStateManager.func_179103_j(7425);
                        GlStateManager.func_179147_l();
                        GlStateManager.func_179112_b(770, 771);
                        final BufferBuilder buf = Tessellator.func_178181_a().func_178180_c();
                        buf.func_181668_a(6, DefaultVertexFormats.field_181706_f);
                        final float a = 0.5f + 0.2f * ((float)Math.cos((ClientTickHandler.ticksInGame + ClientTickHandler.partialTicks) / 10.0) * 0.5f + 0.5f);
                        buf.func_181662_b((double)cx, (double)cy, 0.0).func_181666_a(0.0f, 0.5f, 0.0f, a).func_181675_d();
                        for (float j = angles; j > 0.0f; --j) {
                            final double rad = (j - 90.0f) / 180.0f * 3.141592653589793;
                            buf.func_181662_b(cx + Math.cos(rad) * r, cy + Math.sin(rad) * r, 0.0).func_181666_a(0.0f, 1.0f, 0.0f, 1.0f).func_181675_d();
                        }
                        buf.func_181662_b((double)cx, (double)cy, 0.0).func_181666_a(0.0f, 1.0f, 0.0f, 0.0f).func_181675_d();
                        Tessellator.func_178181_a().func_78381_a();
                        GlStateManager.func_179084_k();
                        GlStateManager.func_179098_w();
                        GlStateManager.func_179103_j(7424);
                        if (TooltipAdditionDisplayHandler.lexiconLookupTime >= time) {
                            mc.field_71439_g.field_71071_by.field_70461_c = lexSlot;
                            Botania.proxy.setEntryToOpen(data.entry);
                            Botania.proxy.setLexiconStack(lexiconStack);
                            mc.field_71439_g.func_71053_j();
                            ItemLexicon.openBook((EntityPlayer)mc.field_71439_g, lexiconStack, (World)mc.field_71441_e, false);
                        }
                        break Label_0629;
                    }
                    TooltipAdditionDisplayHandler.lexiconLookupTime = 0.0f;
                }
                mc.func_175599_af().func_175042_a(new ItemStack(ModItems.lexicon), x, tooltipY);
                GlStateManager.func_179140_f();
                font.func_175063_a("?", (float)(x + 10), (float)(tooltipY + 8), -1);
                GlStateManager.func_179152_a(0.5f, 0.5f, 1.0f);
                final boolean mac = Minecraft.field_142025_a;
                mc.field_71466_p.func_175063_a(TextFormatting.BOLD + (ConfigHandler.useShiftForQuickLookup ? "Shift" : (mac ? "Cmd" : "Ctrl")), (float)((x + 10) * 2 - 16), (float)((tooltipY + 8) * 2 + 20), -1);
                GlStateManager.func_179152_a(2.0f, 2.0f, 1.0f);
                GlStateManager.func_179126_j();
            }
            else {
                TooltipAdditionDisplayHandler.lexiconLookupTime = 0.0f;
            }
        }
        else {
            TooltipAdditionDisplayHandler.lexiconLookupTime = 0.0f;
        }
    }
    
    private static void drawTerraPick(final ItemStack stack, final int mouseX, final int mouseY, final int width, final int height, final FontRenderer font) {
        final int level = ItemTerraPick.getLevel(stack);
        final int max = ItemTerraPick.LEVELS[Math.min(ItemTerraPick.LEVELS.length - 1, level + 1)];
        final boolean ss = level >= ItemTerraPick.LEVELS.length - 1;
        final int curr = ItemTerraPick.getMana_(stack);
        final float percent = (level == 0) ? 0.0f : (curr / (float)max);
        final int rainbowWidth = Math.min(width - (ss ? 0 : 1), (int)(width * percent));
        final float huePer = (width == 0) ? 0.0f : (1.0f / width);
        final float hueOff = (ClientTickHandler.ticksInGame + ClientTickHandler.partialTicks) * 0.01f;
        GlStateManager.func_179097_i();
        Gui.func_73734_a(mouseX - 1, mouseY - height - 1, mouseX + width + 1, mouseY, -16777216);
        for (int i = 0; i < rainbowWidth; ++i) {
            Gui.func_73734_a(mouseX + i, mouseY - height, mouseX + i + 1, mouseY, Color.HSBtoRGB(hueOff + huePer * i, 1.0f, 1.0f));
        }
        Gui.func_73734_a(mouseX + rainbowWidth, mouseY - height, mouseX + width, mouseY, -11184811);
        String rank = I18n.func_135052_a("botania.rank" + level, new Object[0]).replaceAll("&", "§");
        GL11.glPushAttrib(64);
        GlStateManager.func_179140_f();
        font.func_175063_a(rank, (float)mouseX, (float)(mouseY - 12), 16777215);
        if (!ss) {
            rank = I18n.func_135052_a("botania.rank" + (level + 1), new Object[0]).replaceAll("&", "§");
            font.func_175063_a(rank, (float)(mouseX + width - font.func_78256_a(rank)), (float)(mouseY - 12), 16777215);
        }
        GlStateManager.func_179145_e();
        GlStateManager.func_179126_j();
        GL11.glPopAttrib();
    }
    
    private static void drawManaBar(final ItemStack stack, final IManaTooltipDisplay display, final int mouseX, final int mouseY, final int width, final int height) {
        final float fraction = display.getManaFractionForDisplay(stack);
        final int manaBarWidth = (int)Math.ceil(width * fraction);
        GlStateManager.func_179097_i();
        Gui.func_73734_a(mouseX - 1, mouseY - height - 1, mouseX + width + 1, mouseY, -16777216);
        Gui.func_73734_a(mouseX, mouseY - height, mouseX + manaBarWidth, mouseY, Color.HSBtoRGB(0.528f, ((float)Math.sin((ClientTickHandler.ticksInGame + ClientTickHandler.partialTicks) * 0.2) + 1.0f) * 0.3f + 0.4f, 1.0f));
        Gui.func_73734_a(mouseX + manaBarWidth, mouseY - height, mouseX + width, mouseY, -11184811);
    }
    
    static {
        TooltipAdditionDisplayHandler.lexiconLookupTime = 0.0f;
    }
}
