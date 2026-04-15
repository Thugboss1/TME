// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.lexicon.page;

import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import vazkii.botania.client.core.helper.RenderHelper;
import java.util.Arrays;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.renderer.GlStateManager;
import com.meteor.extrabotany.common.item.ModItems;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.internal.IGuiLexiconEntry;
import java.util.Iterator;
import vazkii.botania.api.lexicon.LexiconRecipeMappings;
import vazkii.botania.api.lexicon.LexiconEntry;
import java.util.Collections;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import com.meteor.extrabotany.common.block.ModBlocks;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.common.crafting.recipe.RecipePedestal;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.common.lexicon.page.PageRecipe;

public class PagePedestalRecipe extends PageRecipe
{
    private static final ResourceLocation hammerOverlay;
    private final List<RecipePedestal> recipes;
    private int ticksElapsed;
    private int recipeAt;
    private final ItemStack renderStack;
    
    public PagePedestalRecipe(final String unlocalizedName, final List<RecipePedestal> recipes) {
        super(unlocalizedName);
        this.ticksElapsed = 0;
        this.recipeAt = 0;
        this.recipes = recipes;
        ItemNBTHelper.setBoolean(this.renderStack = new ItemStack(ModBlocks.pedestal), "RenderFull", true);
    }
    
    public PagePedestalRecipe(final String unlocalizedName, final RecipePedestal recipe) {
        this(unlocalizedName, Collections.singletonList(recipe));
    }
    
    public void onPageAdded(final LexiconEntry entry, final int index) {
        for (final RecipePedestal recipe : this.recipes) {
            LexiconRecipeMappings.map(recipe.getOutput(), entry, index);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void renderRecipe(final IGuiLexiconEntry gui, final int mx, final int my) {
        final RecipePedestal recipe = this.recipes.get(this.recipeAt);
        final TextureManager render = Minecraft.func_71410_x().field_71446_o;
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        this.renderItemAtGridPos(gui, 1, 1, recipe.getInput(), false);
        this.renderItemAtGridPos(gui, 2, 1, this.renderStack, false);
        this.renderItemAtGridPos(gui, 2, 2, new ItemStack(ModItems.hammermanasteel), false);
        this.renderItemAtGridPos(gui, 3, 1, recipe.getOutput(), false);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        final int x = gui.getLeft() + gui.getWidth() / 2 - 50;
        final int y = gui.getTop() + 115;
        final String dropString = I18n.func_135052_a("extrabotanymisc.hammer", new Object[0]) + " " + TextFormatting.BOLD + "(?)";
        boolean hoveringOverDrop = false;
        final boolean unicode = font.func_82883_a();
        font.func_78264_a(true);
        final int dw = font.func_78256_a(dropString);
        final int dx = x + 35 - dw / 2;
        final int dy = gui.getTop() + 30;
        if (mx > dx && mx <= dx + dw && my > dy && my <= dy + 10) {
            hoveringOverDrop = true;
        }
        font.func_78276_b(dropString, dx, dy, 1996488704);
        font.func_78264_a(unicode);
        GlStateManager.func_179084_k();
        render.func_110577_a(PagePedestalRecipe.hammerOverlay);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ((GuiScreen)gui).func_73729_b(gui.getLeft(), gui.getTop(), 0, 0, gui.getWidth(), gui.getHeight());
        GlStateManager.func_179084_k();
        if (hoveringOverDrop) {
            final String tip0 = I18n.func_135052_a("extrabotanymisc.hammerTip", new Object[0]);
            RenderHelper.renderTooltip(mx, my, (List)Arrays.asList(tip0));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void updateScreen() {
        if (GuiScreen.func_146272_n()) {
            return;
        }
        if (this.ticksElapsed % 20 == 0) {
            ++this.recipeAt;
            if (this.recipeAt == this.recipes.size()) {
                this.recipeAt = 0;
            }
        }
        ++this.ticksElapsed;
    }
    
    public List<ItemStack> getDisplayedRecipes() {
        final ArrayList<ItemStack> list = new ArrayList<ItemStack>();
        for (final RecipePedestal r : this.recipes) {
            list.add(r.getOutput());
        }
        return list;
    }
    
    static {
        hammerOverlay = new ResourceLocation("extrabotany:textures/gui/pedestalOverlay.png");
    }
}
