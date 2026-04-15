// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon.page;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import vazkii.botania.client.core.handler.MultiblockRenderHandler;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.internal.IGuiLexiconEntry;
import net.minecraft.util.EnumFacing;
import vazkii.botania.api.lexicon.multiblock.Multiblock;
import vazkii.botania.api.lexicon.multiblock.MultiblockSet;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.lexicon.LexiconPage;

public class PageMultiblock extends LexiconPage
{
    private static final ResourceLocation multiblockOverlay;
    GuiButton button;
    final MultiblockSet set;
    final Multiblock mb;
    int ticksElapsed;
    
    public PageMultiblock(final String unlocalizedName, final MultiblockSet set) {
        super(unlocalizedName);
        this.mb = set.getForFacing(EnumFacing.SOUTH);
        this.set = set;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderScreen(final IGuiLexiconEntry gui, final int mx, final int my) {
        final TextureManager render = Minecraft.func_71410_x().field_71446_o;
        render.func_110577_a(PageMultiblock.multiblockOverlay);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179118_c();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ((GuiScreen)gui).func_73729_b(gui.getLeft(), gui.getTop(), 0, 0, gui.getWidth(), gui.getHeight());
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        final float maxX = 90.0f;
        final float maxY = 60.0f;
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(gui.getLeft() + gui.getWidth() / 2), (float)(gui.getTop() + 90), gui.getZLevel() + 100.0f);
        final float diag = (float)Math.sqrt(this.mb.getXSize() * this.mb.getXSize() + this.mb.getZSize() * this.mb.getZSize());
        final float height = (float)this.mb.getYSize();
        final float scaleX = 90.0f / diag;
        final float scaleY = 60.0f / height;
        final float scale = -Math.min(scaleY, scaleX);
        GlStateManager.func_179152_a(scale, scale, scale);
        GlStateManager.func_179114_b(-20.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(gui.getElapsedTicks(), 0.0f, 1.0f, 0.0f);
        MultiblockRenderHandler.renderMultiblockOnPage(this.mb);
        GlStateManager.func_179121_F();
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        final boolean unicode = font.func_82883_a();
        final String s = TextFormatting.BOLD + I18n.func_135052_a(this.getUnlocalizedName(), new Object[0]);
        font.func_78264_a(true);
        font.func_78276_b(s, gui.getLeft() + gui.getWidth() / 2 - font.func_78256_a(s) / 2, gui.getTop() + 16, 0);
        font.func_78264_a(unicode);
        GlStateManager.func_179091_B();
        RenderHelper.func_74520_c();
        final int x = gui.getLeft() + 15;
        final int y = gui.getTop() + 25;
        Minecraft.func_71410_x().func_175599_af().func_175042_a(new ItemStack(Blocks.field_150417_aV), x, y);
        RenderHelper.func_74518_a();
        GlStateManager.func_179101_C();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, 0.0f, 200.0f);
        if (mx >= x && mx < x + 16 && my >= y && my < y + 16) {
            final List<String> mats = new ArrayList<String>();
            mats.add(I18n.func_135052_a("botaniamisc.materialsRequired", new Object[0]));
            for (final ItemStack stack : this.mb.materials) {
                String size = "" + stack.func_190916_E();
                if (size.length() < 2) {
                    size = "0" + size;
                }
                mats.add(" " + TextFormatting.AQUA + size + " " + TextFormatting.GRAY + stack.func_82833_r());
            }
            vazkii.botania.client.core.helper.RenderHelper.renderTooltip(mx, my, mats);
        }
        GlStateManager.func_179121_F();
    }
    
    @Override
    public void onOpened(final IGuiLexiconEntry gui) {
        this.button = new GuiButton(101, gui.getLeft() + 30, gui.getTop() + gui.getHeight() - 50, gui.getWidth() - 60, 20, this.getButtonStr());
        gui.getButtonList().add(this.button);
    }
    
    @SideOnly(Side.CLIENT)
    private String getButtonStr() {
        return I18n.func_135052_a((MultiblockRenderHandler.currentMultiblock == this.set) ? "botaniamisc.unvisualize" : "botaniamisc.visualize", new Object[0]);
    }
    
    @Override
    public void onClosed(final IGuiLexiconEntry gui) {
        gui.getButtonList().remove(this.button);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onActionPerformed(final IGuiLexiconEntry gui, final GuiButton button) {
        if (button == this.button) {
            if (MultiblockRenderHandler.currentMultiblock == this.set) {
                MultiblockRenderHandler.setMultiblock(null);
            }
            else {
                MultiblockRenderHandler.setMultiblock(this.set);
            }
            button.field_146126_j = this.getButtonStr();
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void updateScreen() {
        ++this.ticksElapsed;
    }
    
    static {
        multiblockOverlay = new ResourceLocation("botania:textures/gui/multiblockOverlay.png");
    }
}
