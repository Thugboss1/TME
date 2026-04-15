// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon.page;

import vazkii.botania.api.recipe.RecipePetals;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.FontRenderer;
import vazkii.botania.client.core.handler.HUDHandler;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.internal.IGuiLexiconEntry;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.item.ItemStack;
import java.util.List;
import vazkii.botania.api.recipe.RecipeRuneAltar;

public class PageRuneRecipe extends PagePetalRecipe<RecipeRuneAltar>
{
    public PageRuneRecipe(final String unlocalizedName, final List<RecipeRuneAltar> recipes) {
        super(unlocalizedName, recipes);
    }
    
    public PageRuneRecipe(final String unlocalizedName, final RecipeRuneAltar recipes) {
        super(unlocalizedName, recipes);
    }
    
    @Override
    ItemStack getMiddleStack() {
        return new ItemStack(ModBlocks.runeAltar);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderManaBar(final IGuiLexiconEntry gui, final RecipeRuneAltar recipe, final int mx, final int my) {
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        final String manaUsage = I18n.func_135052_a("botaniamisc.manaUsage", new Object[0]);
        font.func_78276_b(manaUsage, gui.getLeft() + gui.getWidth() / 2 - font.func_78256_a(manaUsage) / 2, gui.getTop() + 110, 1711276032);
        int ratio = 10;
        final int x = gui.getLeft() + gui.getWidth() / 2 - 50;
        final int y = gui.getTop() + 120;
        if (mx > x + 1 && mx <= x + 101 && my > y - 14 && my <= y + 11) {
            ratio = 1;
        }
        HUDHandler.renderManaBar(x, y, 255, 0.75f, recipe.getManaUsage(), 1000000 / ratio);
        final String ratioString = I18n.func_135052_a("botaniamisc.ratio", new Object[] { ratio });
        final String stopStr = I18n.func_135052_a("botaniamisc.shiftToStopSpin", new Object[0]);
        final boolean unicode = font.func_82883_a();
        font.func_78264_a(true);
        font.func_78276_b(stopStr, x + 50 - font.func_78256_a(stopStr) / 2, y + 15, -1728053248);
        font.func_78276_b(ratioString, x + 50 - font.func_78256_a(ratioString) / 2, y + 5, -1728053248);
        font.func_78264_a(unicode);
        GlStateManager.func_179084_k();
    }
}
