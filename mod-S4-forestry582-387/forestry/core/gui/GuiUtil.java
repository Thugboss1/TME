// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import java.util.Iterator;
import java.util.Collection;
import java.util.List;
import net.minecraftforge.fml.client.config.GuiUtils;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import forestry.core.gui.tooltips.ToolTip;
import javax.annotation.Nullable;
import forestry.core.gui.tooltips.IToolTipProvider;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiUtil
{
    public static void drawItemStack(final GuiForestry gui, final ItemStack stack, final int xPos, final int yPos) {
        drawItemStack(gui.getFontRenderer(), stack, xPos, yPos);
    }
    
    public static void drawItemStack(final FontRenderer fontRenderer, final ItemStack stack, final int xPos, final int yPos) {
        FontRenderer font = null;
        if (!stack.func_190926_b()) {
            font = stack.func_77973_b().getFontRenderer(stack);
        }
        if (font == null) {
            font = fontRenderer;
        }
        final RenderItem itemRender = Minecraft.func_71410_x().func_175599_af();
        itemRender.func_180450_b(stack, xPos, yPos);
        itemRender.func_180453_a(font, stack, xPos, yPos, (String)null);
    }
    
    public static void drawToolTips(final IGuiSizable gui, @Nullable final IToolTipProvider provider, final ToolTip toolTips, final int mouseX, final int mouseY) {
        final List<String> lines = toolTips.getLines();
        if (!lines.isEmpty()) {
            GlStateManager.func_179094_E();
            if (provider == null || provider.isRelativeToGui()) {
                GlStateManager.func_179109_b((float)(-gui.getGuiLeft()), (float)(-gui.getGuiTop()), 0.0f);
            }
            final ScaledResolution scaledresolution = new ScaledResolution(gui.getMC());
            GuiUtils.drawHoveringText((List)lines, mouseX, mouseY, scaledresolution.func_78326_a(), scaledresolution.func_78328_b(), -1, gui.getMC().field_71466_p);
            GlStateManager.func_179121_F();
        }
    }
    
    public static void drawToolTips(final IGuiSizable gui, final Collection<?> objects, final int mouseX, final int mouseY) {
        for (final Object obj : objects) {
            if (!(obj instanceof IToolTipProvider)) {
                continue;
            }
            final IToolTipProvider provider = (IToolTipProvider)obj;
            if (!provider.isToolTipVisible()) {
                continue;
            }
            int mX = mouseX;
            int mY = mouseY;
            if (provider.isRelativeToGui()) {
                mX -= gui.getGuiLeft();
                mY -= gui.getGuiTop();
            }
            final ToolTip tips = provider.getToolTip(mX, mY);
            if (tips == null) {
                continue;
            }
            final boolean mouseOver = provider.isMouseOver(mX, mY);
            tips.onTick(mouseOver);
            if (!mouseOver || !tips.isReady()) {
                continue;
            }
            tips.refresh();
            drawToolTips(gui, provider, tips, mouseX, mouseY);
        }
    }
}
