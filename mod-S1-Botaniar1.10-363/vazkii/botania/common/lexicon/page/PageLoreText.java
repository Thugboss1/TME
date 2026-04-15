// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon.page;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.internal.IGuiLexiconEntry;
import net.minecraft.util.ResourceLocation;

public class PageLoreText extends PageText
{
    private static final ResourceLocation paperOverlay;
    
    public PageLoreText(final String unlocalizedName) {
        super(unlocalizedName);
    }
    
    @Override
    public void renderScreen(final IGuiLexiconEntry gui, final int mx, final int my) {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(PageLoreText.paperOverlay);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ((GuiScreen)gui).func_73729_b(gui.getLeft(), gui.getTop(), 0, 0, gui.getWidth(), gui.getHeight());
        GlStateManager.func_179084_k();
        super.renderScreen(gui, mx, my);
    }
    
    static {
        paperOverlay = new ResourceLocation("botania:textures/gui/paper.png");
    }
}
