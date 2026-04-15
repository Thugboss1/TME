// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.recipes;

import javax.annotation.Nullable;
import java.util.Collections;
import mezz.jei.util.Translator;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import mezz.jei.Internal;
import net.minecraftforge.fml.client.config.HoverChecker;
import mezz.jei.api.gui.IDrawable;

public class ShapelessIcon
{
    private static final int scale = 4;
    private final IDrawable icon;
    private final HoverChecker hoverChecker;
    
    public ShapelessIcon() {
        this.icon = Internal.getHelpers().getGuiHelper().getShapelessIcon();
        final int iconBottom = this.icon.getHeight() / 4;
        final int iconLeft = 116 - this.icon.getWidth() / 4;
        final int iconRight = iconLeft + this.icon.getWidth() / 4;
        this.hoverChecker = new HoverChecker(0, iconBottom, iconLeft, iconRight, 0);
    }
    
    public void draw(final Minecraft minecraft, final int recipeWidth) {
        final int shapelessIconX = recipeWidth - this.icon.getWidth() / 4;
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)shapelessIconX, 0.0f, 0.0f);
        GlStateManager.func_179139_a(0.25, 0.25, 1.0);
        this.icon.draw(minecraft);
        GlStateManager.func_179121_F();
    }
    
    @Nullable
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        if (this.hoverChecker.checkHover(mouseX, mouseY)) {
            return Collections.singletonList(Translator.translateToLocal("jei.tooltip.shapeless.recipe"));
        }
        return null;
    }
}
