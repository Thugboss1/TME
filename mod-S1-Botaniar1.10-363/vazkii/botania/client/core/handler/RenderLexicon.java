// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import net.minecraft.client.gui.FontRenderer;
import vazkii.botania.common.lexicon.page.PageText;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.entity.Entity;
import vazkii.botania.client.gui.lexicon.GuiLexicon;
import vazkii.botania.common.item.ItemLexicon;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EnumHandSide;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import vazkii.botania.common.Botania;
import net.minecraft.client.entity.AbstractClientPlayer;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderSpecificHandEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.model.ModelBook;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "botania")
public class RenderLexicon
{
    private static final ModelBook model;
    private static final ResourceLocation texture;
    private static final ResourceLocation elvenTexture;
    private static final String[] QUOTES;
    static int quote;
    
    @SubscribeEvent
    public static void renderItem(final RenderSpecificHandEvent evt) {
        final Minecraft mc = Minecraft.func_71410_x();
        if (!ConfigHandler.lexicon3dModel || mc.field_71474_y.field_74320_O != 0 || mc.field_71439_g.func_184586_b(evt.getHand()).func_190926_b() || mc.field_71439_g.func_184586_b(evt.getHand()).func_77973_b() != ModItems.lexicon) {
            return;
        }
        evt.setCanceled(true);
        try {
            renderItemInFirstPerson((AbstractClientPlayer)mc.field_71439_g, evt.getPartialTicks(), evt.getInterpolatedPitch(), evt.getHand(), evt.getSwingProgress(), evt.getItemStack(), evt.getEquipProgress());
        }
        catch (final Throwable throwable) {
            Botania.LOGGER.warn("Failed to render lexicon");
        }
    }
    
    private static void renderItemInFirstPerson(final AbstractClientPlayer player, final float partialTicks, final float interpPitch, final EnumHand hand, final float swingProgress, final ItemStack stack, final float equipProgress) throws Throwable {
        final boolean flag = hand == EnumHand.MAIN_HAND;
        final EnumHandSide enumhandside = flag ? player.func_184591_cq() : player.func_184591_cq().func_188468_a();
        GlStateManager.func_179094_E();
        final boolean flag2 = enumhandside == EnumHandSide.RIGHT;
        final float f = -0.4f * MathHelper.func_76126_a(MathHelper.func_76129_c(swingProgress) * 3.1415927f);
        final float f2 = 0.2f * MathHelper.func_76126_a(MathHelper.func_76129_c(swingProgress) * 6.2831855f);
        final float f3 = -0.2f * MathHelper.func_76126_a(swingProgress * 3.1415927f);
        final int i = flag2 ? 1 : -1;
        GlStateManager.func_179109_b(i * f, f2, f3);
        transformSideFirstPerson(enumhandside, equipProgress);
        transformFirstPerson(enumhandside, swingProgress);
        doRender(enumhandside, partialTicks, stack);
        GlStateManager.func_179121_F();
    }
    
    private static void doRender(final EnumHandSide side, final float partialTicks, final ItemStack stack) {
        final Minecraft mc = Minecraft.func_71410_x();
        GlStateManager.func_179094_E();
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        mc.field_71446_o.func_110577_a(((ItemLexicon)ModItems.lexicon).isElvenItem(stack) ? RenderLexicon.elvenTexture : RenderLexicon.texture);
        float ticks = (float)ClientTickHandler.ticksWithLexicaOpen;
        if (ticks > 0.0f && ticks < 10.0f) {
            if (Minecraft.func_71410_x().field_71462_r instanceof GuiLexicon) {
                ticks += partialTicks;
            }
            else {
                ticks -= partialTicks;
            }
        }
        GlStateManager.func_179109_b(0.3f + 0.02f * ticks, 0.475f + 0.01f * ticks, -0.2f - ((side == EnumHandSide.RIGHT) ? 0.035f : 0.01f) * ticks);
        GlStateManager.func_179114_b(87.5f + ticks * ((side == EnumHandSide.RIGHT) ? 8 : 12), 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(ticks * 2.85f, 0.0f, 0.0f, 1.0f);
        final float opening = ticks / 12.0f;
        float pageFlipTicks = (float)ClientTickHandler.pageFlipTicks;
        if (pageFlipTicks > 0.0f) {
            pageFlipTicks -= ClientTickHandler.partialTicks;
        }
        final float pageFlip = pageFlipTicks / 5.0f;
        RenderLexicon.model.func_78088_a((Entity)null, 0.0f, 0.0f, pageFlip, opening, 0.0f, 0.0625f);
        if (ticks < 3.0f) {
            final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
            GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179109_b(-0.3f, -0.24f, -0.07f);
            GlStateManager.func_179152_a(0.003f, 0.003f, -0.003f);
            final String title = ItemLexicon.getTitle(stack);
            font.func_78276_b(font.func_78269_a(title, 80), 0, 0, 14063360);
            GlStateManager.func_179109_b(0.0f, 10.0f, 0.0f);
            GlStateManager.func_179152_a(0.6f, 0.6f, 0.6f);
            font.func_78276_b(TextFormatting.ITALIC + "" + TextFormatting.BOLD + I18n.func_135052_a("botaniamisc.edition", new Object[] { ItemLexicon.getEdition() }), 0, 0, 10514688);
            if (RenderLexicon.quote == -1) {
                RenderLexicon.quote = mc.field_71441_e.field_73012_v.nextInt(RenderLexicon.QUOTES.length);
            }
            final String quoteStr = RenderLexicon.QUOTES[RenderLexicon.quote];
            GlStateManager.func_179109_b(-5.0f, 15.0f, 0.0f);
            PageText.renderText(0, 0, 140, 100, 0, false, 7995282, quoteStr);
            GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
            GlStateManager.func_179109_b(8.0f, 110.0f, 0.0f);
            font.func_78276_b(I18n.func_135052_a("botaniamisc.lexiconcover0", new Object[0]), 0, 0, 7995282);
            GlStateManager.func_179109_b(0.0f, 10.0f, 0.0f);
            font.func_78276_b(TextFormatting.UNDERLINE + "" + TextFormatting.ITALIC + I18n.func_135052_a("botaniamisc.lexiconcover1", new Object[0]), 0, 0, 7995282);
            GlStateManager.func_179109_b(0.0f, -30.0f, 0.0f);
            final String authorTitle = I18n.func_135052_a("botaniamisc.lexiconcover2", new Object[0]);
            final int len = font.func_78256_a(authorTitle);
            font.func_78276_b(authorTitle, 58 - len / 2, -8, 14063360);
        }
        GlStateManager.func_179121_F();
    }
    
    private static void transformSideFirstPerson(final EnumHandSide p_187459_1_, final float p_187459_2_) {
        final int i = (p_187459_1_ == EnumHandSide.RIGHT) ? 1 : -1;
        GlStateManager.func_179109_b(i * 0.56f, -0.44f + p_187459_2_ * -0.8f, -0.72f);
    }
    
    private static void transformFirstPerson(final EnumHandSide p_187453_1_, final float p_187453_2_) {
        final int i = (p_187453_1_ == EnumHandSide.RIGHT) ? 1 : -1;
        GlStateManager.func_179109_b((p_187453_1_ == EnumHandSide.RIGHT) ? 0.2f : 0.52f, -0.125f, (p_187453_1_ == EnumHandSide.RIGHT) ? 0.6f : 0.25f);
        GlStateManager.func_179114_b((p_187453_1_ == EnumHandSide.RIGHT) ? 60.0f : 120.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(30.0f, 0.0f, 0.0f, -1.0f);
        final float f = MathHelper.func_76126_a(p_187453_2_ * p_187453_2_ * 3.1415927f);
        GlStateManager.func_179114_b(i * (45.0f + f * -20.0f), 0.0f, 1.0f, 0.0f);
        final float f2 = MathHelper.func_76126_a(MathHelper.func_76129_c(p_187453_2_) * 3.1415927f);
        GlStateManager.func_179114_b(i * f2 * -20.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b(f2 * -80.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(i * -45.0f, 0.0f, 1.0f, 0.0f);
    }
    
    static {
        model = new ModelBook();
        texture = new ResourceLocation("botania:textures/model/lexicon_default.png");
        elvenTexture = new ResourceLocation("botania:textures/model/lexicon_elven.png");
        QUOTES = new String[] { "\"Neat!\" - Direwolf20", "\"It's pretty ledge.\" - Haighyorkie", "\"I don't really like it.\" - CrustyMustard", "\"It's a very thinky mod.\" - AdamG3691", "\"You must craft the tiny potato.\" - TheFractangle", "\"Vazkii did a thing.\" - cpw" };
        RenderLexicon.quote = -1;
    }
}
