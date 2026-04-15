// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon.page;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.internal.IGuiLexiconEntry;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.lexicon.LexiconPage;

public class PageImage extends LexiconPage
{
    final ResourceLocation resource;
    
    public PageImage(final String unlocalizedName, final String resource) {
        super(unlocalizedName);
        this.resource = new ResourceLocation(resource);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderScreen(final IGuiLexiconEntry gui, final int mx, final int my) {
        final TextureManager render = Minecraft.func_71410_x().field_71446_o;
        render.func_110577_a(this.resource);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ((GuiScreen)gui).func_73729_b(gui.getLeft(), gui.getTop(), 0, 0, gui.getWidth(), gui.getHeight());
        GlStateManager.func_179084_k();
        final int width = gui.getWidth() - 30;
        final int height = gui.getHeight();
        final int x = gui.getLeft() + 16;
        final int y = gui.getTop() + height - 40;
        PageText.renderText(x, y, width, height, this.getUnlocalizedName());
    }
}
