// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon.page;

import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import java.util.Arrays;
import vazkii.botania.client.core.helper.RenderHelper;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.text.TextFormatting;
import vazkii.botania.client.core.handler.HUDHandler;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.internal.IGuiLexiconEntry;
import java.util.Iterator;
import vazkii.botania.api.lexicon.LexiconRecipeMappings;
import vazkii.botania.api.lexicon.LexiconEntry;
import java.util.Collections;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.recipe.RecipeManaInfusion;
import java.util.List;
import net.minecraft.util.ResourceLocation;

public class PageManaInfusionRecipe extends PageRecipe
{
    private static final ResourceLocation manaInfusionOverlay;
    private final List<RecipeManaInfusion> recipes;
    private int ticksElapsed;
    private int recipeAt;
    private final ItemStack renderStack;
    
    public PageManaInfusionRecipe(final String unlocalizedName, final List<RecipeManaInfusion> recipes) {
        super(unlocalizedName);
        this.ticksElapsed = 0;
        this.recipeAt = 0;
        this.recipes = recipes;
        ItemNBTHelper.setBoolean(this.renderStack = new ItemStack(ModBlocks.pool, 1, 0), "RenderFull", true);
    }
    
    public PageManaInfusionRecipe(final String unlocalizedName, final RecipeManaInfusion recipe) {
        this(unlocalizedName, Collections.singletonList(recipe));
    }
    
    @Override
    public void onPageAdded(final LexiconEntry entry, final int index) {
        for (final RecipeManaInfusion recipe : this.recipes) {
            LexiconRecipeMappings.map(recipe.getOutput(), entry, index);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderRecipe(final IGuiLexiconEntry gui, final int mx, final int my) {
        final RecipeManaInfusion recipe = this.recipes.get(this.recipeAt);
        final TextureManager render = Minecraft.func_71410_x().field_71446_o;
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        Object input = recipe.getInput();
        if (input instanceof String) {
            input = OreDictionary.getOres((String)input).get(0);
        }
        this.renderItemAtGridPos(gui, 1, 1, (ItemStack)input, false);
        this.renderStack.func_77964_b((recipe.getOutput().func_77973_b() == Item.func_150898_a(ModBlocks.pool)) ? 2 : 0);
        this.renderItemAtGridPos(gui, 2, 1, this.renderStack, false);
        this.renderItemAtGridPos(gui, 3, 1, recipe.getOutput(), false);
        if (recipe.getCatalyst() != null) {
            final Block block = recipe.getCatalyst().func_177230_c();
            if (Item.func_150898_a(block) != Items.field_190931_a) {
                this.renderItemAtGridPos(gui, 1, 2, new ItemStack(block, 1, block.func_176201_c(recipe.getCatalyst())), false);
            }
        }
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        final String manaUsage = I18n.func_135052_a("botaniamisc.manaUsage", new Object[0]);
        font.func_78276_b(manaUsage, gui.getLeft() + gui.getWidth() / 2 - font.func_78256_a(manaUsage) / 2, gui.getTop() + 105, 1711276032);
        int ratio = 10;
        final int x = gui.getLeft() + gui.getWidth() / 2 - 50;
        final int y = gui.getTop() + 115;
        if (mx > x + 1 && mx <= x + 101 && my > y - 14 && my <= y + 11) {
            ratio = 1;
        }
        HUDHandler.renderManaBar(x, y, 255, 0.75f, recipe.getManaToConsume(), 1000000 / ratio);
        final String ratioString = I18n.func_135052_a("botaniamisc.ratio", new Object[] { ratio });
        final String dropString = I18n.func_135052_a("botaniamisc.drop", new Object[0]) + " " + TextFormatting.BOLD + "(?)";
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
        font.func_78276_b(ratioString, x + 50 - font.func_78256_a(ratioString) / 2, y + 5, -1728053248);
        font.func_78264_a(unicode);
        GlStateManager.func_179084_k();
        render.func_110577_a(PageManaInfusionRecipe.manaInfusionOverlay);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ((GuiScreen)gui).func_73729_b(gui.getLeft(), gui.getTop(), 0, 0, gui.getWidth(), gui.getHeight());
        GlStateManager.func_179084_k();
        if (hoveringOverDrop) {
            final String key = RenderHelper.getKeyDisplayString("key.drop");
            final String tip0 = I18n.func_135052_a("botaniamisc.dropTip0", new Object[] { TextFormatting.GREEN + key + TextFormatting.WHITE });
            final String tip2 = I18n.func_135052_a("botaniamisc.dropTip1", new Object[] { TextFormatting.GREEN + key + TextFormatting.WHITE });
            RenderHelper.renderTooltip(mx, my, Arrays.asList(tip0, tip2));
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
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
    
    @Override
    public List<ItemStack> getDisplayedRecipes() {
        final ArrayList<ItemStack> list = new ArrayList<ItemStack>();
        for (final RecipeManaInfusion r : this.recipes) {
            list.add(r.getOutput());
        }
        return list;
    }
    
    static {
        manaInfusionOverlay = new ResourceLocation("botania:textures/gui/manaInfusionOverlay.png");
    }
}
