// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon.page;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.function.Function;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureManager;
import vazkii.botania.client.core.helper.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.internal.IGuiLexiconEntry;
import vazkii.botania.api.lexicon.LexiconRecipeMappings;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.crafting.IRecipe;
import vazkii.botania.api.lexicon.LexiconEntry;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.ResourceLocation;

public class PageCraftingRecipe extends PageRecipe
{
    private static final ResourceLocation craftingOverlay;
    final List<ResourceLocation> recipes;
    int ticksElapsed;
    int recipeAt;
    boolean oreDictRecipe;
    boolean shapelessRecipe;
    
    public PageCraftingRecipe(final String unlocalizedName, final List<ResourceLocation> recipes) {
        super(unlocalizedName);
        this.ticksElapsed = 0;
        this.recipeAt = 0;
        this.recipes = recipes;
        for (final ResourceLocation res : recipes) {
            if (res == null) {
                throw new IllegalArgumentException("Null recipes arent allowed");
            }
        }
    }
    
    public PageCraftingRecipe(final String unlocalizedName, final ResourceLocation recipe) {
        this(unlocalizedName, Collections.singletonList(recipe));
    }
    
    @Override
    public void onPageAdded(final LexiconEntry entry, final int index) {
        for (final ResourceLocation name : this.recipes) {
            final IRecipe recipe = (IRecipe)ForgeRegistries.RECIPES.getValue(name);
            if (recipe != null && !recipe.func_77571_b().func_190926_b()) {
                LexiconRecipeMappings.map(recipe.func_77571_b(), entry, index);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderRecipe(final IGuiLexiconEntry gui, final int mx, final int my) {
        final boolean b = false;
        this.shapelessRecipe = b;
        this.oreDictRecipe = b;
        final IRecipe recipe = (IRecipe)ForgeRegistries.RECIPES.getValue((ResourceLocation)this.recipes.get(this.recipeAt));
        this.renderCraftingRecipe(gui, recipe);
        final TextureManager render = Minecraft.func_71410_x().field_71446_o;
        render.func_110577_a(PageCraftingRecipe.craftingOverlay);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ((GuiScreen)gui).func_73729_b(gui.getLeft(), gui.getTop(), 0, 0, gui.getWidth(), gui.getHeight());
        final int iconX = gui.getLeft() + 115;
        int iconY = gui.getTop() + 12;
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        if (this.shapelessRecipe) {
            ((GuiScreen)gui).func_73729_b(iconX, iconY, 240, 0, 16, 16);
            if (mx >= iconX && my >= iconY && mx < iconX + 16 && my < iconY + 16) {
                RenderHelper.renderTooltip(mx, my, Collections.singletonList(I18n.func_135052_a("botaniamisc.shapeless", new Object[0])));
            }
            iconY += 20;
        }
        render.func_110577_a(PageCraftingRecipe.craftingOverlay);
        GlStateManager.func_179147_l();
        if (this.oreDictRecipe) {
            ((GuiScreen)gui).func_73729_b(iconX, iconY, 240, 16, 16, 16);
            if (mx >= iconX && my >= iconY && mx < iconX + 16 && my < iconY + 16) {
                RenderHelper.renderTooltip(mx, my, Collections.singletonList(I18n.func_135052_a("botaniamisc.oredict", new Object[0])));
            }
        }
        GlStateManager.func_179084_k();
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
    
    @SideOnly(Side.CLIENT)
    public void renderCraftingRecipe(final IGuiLexiconEntry gui, final IRecipe recipe) {
        if (recipe == null) {
            return;
        }
        Label_0346: {
            if (recipe instanceof ShapedRecipes || recipe instanceof ShapedOreRecipe) {
                this.oreDictRecipe = (recipe instanceof ShapedOreRecipe);
                final int width = (int)(this.oreDictRecipe ? ReflectionHelper.getPrivateValue((Class)ShapedOreRecipe.class, (Object)recipe, new String[] { "width" }) : ((ShapedRecipes)recipe).func_192403_f());
                for (int height = (int)(this.oreDictRecipe ? ReflectionHelper.getPrivateValue((Class)ShapedOreRecipe.class, (Object)recipe, new String[] { "height" }) : ((ShapedRecipes)recipe).func_192404_g()), y = 0; y < height; ++y) {
                    for (int x = 0; x < width; ++x) {
                        final Ingredient input = (Ingredient)recipe.func_192400_c().get(y * width + x);
                        final ItemStack[] stacks = input.func_193365_a();
                        if (stacks.length > 0) {
                            this.renderItemAtGridPos(gui, 1 + x, 1 + y, stacks[this.ticksElapsed / 40 % stacks.length], true);
                        }
                    }
                }
            }
            else if (recipe instanceof ShapelessRecipes || recipe instanceof ShapelessOreRecipe) {
                this.shapelessRecipe = true;
                this.oreDictRecipe = (recipe instanceof ShapelessOreRecipe);
                for (int y2 = 0; y2 < 3; ++y2) {
                    for (int x2 = 0; x2 < 3; ++x2) {
                        final int index = y2 * 3 + x2;
                        if (index >= recipe.func_192400_c().size()) {
                            break Label_0346;
                        }
                        final Ingredient input2 = (Ingredient)recipe.func_192400_c().get(index);
                        if (input2 != Ingredient.field_193370_a) {
                            final ItemStack[] stacks2 = input2.func_193365_a();
                            this.renderItemAtGridPos(gui, 1 + x2, 1 + y2, stacks2[this.ticksElapsed / 40 % stacks2.length], true);
                        }
                    }
                }
            }
        }
        this.renderItemAtGridPos(gui, 2, 0, recipe.func_77571_b(), false);
    }
    
    @Override
    public List<ItemStack> getDisplayedRecipes() {
        return this.recipes.stream().map((Function<? super Object, ?>)ForgeRegistries.RECIPES::getValue).filter(Objects::nonNull).map((Function<? super Object, ?>)IRecipe::func_77571_b).filter(s -> !s.func_190926_b()).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toList());
    }
    
    static {
        craftingOverlay = new ResourceLocation("botania:textures/gui/craftingOverlay.png");
    }
}
