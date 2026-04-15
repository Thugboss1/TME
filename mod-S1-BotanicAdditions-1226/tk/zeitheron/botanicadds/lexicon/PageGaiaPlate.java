// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.lexicon;

import net.minecraft.util.NonNullList;
import net.minecraftforge.oredict.OreDictionary;
import vazkii.botania.client.core.handler.ClientTickHandler;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.block.Block;
import vazkii.botania.common.lexicon.page.PageText;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import tk.zeitheron.botanicadds.init.BlocksBA;
import vazkii.botania.api.internal.IGuiLexiconEntry;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;
import java.util.Iterator;
import vazkii.botania.api.lexicon.LexiconRecipeMappings;
import vazkii.botania.api.lexicon.LexiconEntry;
import java.util.Collections;
import tk.zeitheron.botanicadds.api.GaiaPlateRecipes;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.common.lexicon.page.PageRecipe;

public class PageGaiaPlate extends PageRecipe
{
    private static final ResourceLocation terrasteelOverlay;
    final List<GaiaPlateRecipes.RecipeGaiaPlate> recipes;
    int ticksElapsed;
    int recipeAt;
    
    public PageGaiaPlate(final String unlocalizedName, final List<GaiaPlateRecipes.RecipeGaiaPlate> recipes) {
        super(unlocalizedName);
        this.ticksElapsed = 0;
        this.recipeAt = 0;
        this.recipes = recipes;
    }
    
    public PageGaiaPlate(final String unlocalizedName, final GaiaPlateRecipes.RecipeGaiaPlate recipe) {
        this(unlocalizedName, Collections.singletonList(recipe));
    }
    
    public void onPageAdded(final LexiconEntry entry, final int index) {
        for (final GaiaPlateRecipes.RecipeGaiaPlate recipe : this.recipes) {
            LexiconRecipeMappings.map(recipe.getOutput(), entry, index);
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
        for (final GaiaPlateRecipes.RecipeGaiaPlate r : this.recipes) {
            list.add(r.getOutput());
        }
        return list;
    }
    
    @SideOnly(Side.CLIENT)
    public void renderRecipe(final IGuiLexiconEntry gui, final int mx, final int my) {
        final GaiaPlateRecipes.RecipeGaiaPlate recipe = this.recipes.get(this.recipeAt);
        final Block block1 = BlocksBA.DREAMROCK;
        final Block block2 = BlocksBA.ELVEN_LAPIS_BLOCK;
        final Block block3 = BlocksBA.GAIA_PLATE;
        GlStateManager.func_179109_b(0.0f, 0.0f, -10.0f);
        this.renderItem(gui, (double)(gui.getLeft() + gui.getWidth() / 2 - 8), (double)(gui.getTop() + 103), new ItemStack(block1), false);
        GlStateManager.func_179109_b(0.0f, 0.0f, 5.0f);
        this.renderItem(gui, (double)(gui.getLeft() + gui.getWidth() / 2 - 8 + 7), (double)(gui.getTop() + 106), new ItemStack(block2), false);
        this.renderItem(gui, (double)(gui.getLeft() + gui.getWidth() / 2 - 8 - 6), (double)(gui.getTop() + 106), new ItemStack(block2), false);
        GlStateManager.func_179109_b(0.0f, 0.0f, 5.0f);
        this.renderItem(gui, (double)(gui.getLeft() + gui.getWidth() / 2 - 8), (double)(gui.getTop() + 110), new ItemStack(block1), false);
        this.renderItem(gui, (double)(gui.getLeft() + gui.getWidth() / 2 - 8 + 14), (double)(gui.getTop() + 110), new ItemStack(block1), false);
        this.renderItem(gui, (double)(gui.getLeft() + gui.getWidth() / 2 - 8 - 13), (double)(gui.getTop() + 110), new ItemStack(block1), false);
        GlStateManager.func_179109_b(0.0f, 0.0f, 5.0f);
        this.renderItem(gui, (double)(gui.getLeft() + gui.getWidth() / 2 - 8 - 6), (double)(gui.getTop() + 114), new ItemStack(block2), false);
        this.renderItem(gui, (double)(gui.getLeft() + gui.getWidth() / 2 - 8 + 7), (double)(gui.getTop() + 114), new ItemStack(block2), false);
        GlStateManager.func_179109_b(0.0f, 0.0f, 5.0f);
        this.renderItem(gui, (double)(gui.getLeft() + gui.getWidth() / 2 - 8 + 1), (double)(gui.getTop() + 117), new ItemStack(block1), false);
        GlStateManager.func_179109_b(0.0f, 0.0f, 5.0f);
        this.renderItem(gui, (double)(gui.getLeft() + gui.getWidth() / 2 - 8), (double)(gui.getTop() + 102), new ItemStack(block3), false);
        GlStateManager.func_179109_b(0.0f, 0.0f, -10.0f);
        this.renderItem(gui, (double)(gui.getLeft() + gui.getWidth() / 2 - 8), (double)(gui.getTop() + 30), recipe.getOutput(), false);
        this.renderItem(gui, (double)(gui.getLeft() + gui.getWidth() / 2 - 8), (double)(gui.getTop() + 80), this.convert(recipe.getInputs().get(0)), false);
        this.renderItem(gui, (double)(gui.getLeft() + gui.getWidth() / 2 - 8 - 20), (double)(gui.getTop() + 86), this.convert(recipe.getInputs().get(1)), false);
        this.renderItem(gui, (double)(gui.getLeft() + gui.getWidth() / 2 - 8 + 19), (double)(gui.getTop() + 86), this.convert(recipe.getInputs().get(2)), false);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(PageGaiaPlate.terrasteelOverlay);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ((GuiScreen)gui).func_73729_b(gui.getLeft(), gui.getTop(), 0, 0, gui.getWidth(), gui.getHeight());
        GlStateManager.func_179084_k();
        final int width = gui.getWidth() - 30;
        final int height = gui.getHeight();
        final int x = gui.getLeft() + 16;
        final int y = gui.getTop() + height - 52;
        PageText.renderText(x, y, width, height, I18n.func_135052_a("botanicadds.text.pools", new Object[] { recipe.getMana() / 1000000.0f }) + "");
    }
    
    private ItemStack convert(Object input) {
        final float currentDegree = ConfigHandler.lexiconRotatingItems ? (GuiScreen.func_146272_n() ? ((float)this.ticksElapsed) : (this.ticksElapsed + ClientTickHandler.partialTicks)) : 0.0f;
        if (input instanceof String) {
            final NonNullList<ItemStack> list = (NonNullList<ItemStack>)OreDictionary.getOres((String)input);
            final int size = list.size();
            input = list.get(size - (int)(currentDegree / 40.0f) % size - 1);
            input = list.get(0);
        }
        return (ItemStack)input;
    }
    
    static {
        terrasteelOverlay = new ResourceLocation("botania:textures/gui/terrasteelOverlay.png");
    }
}
