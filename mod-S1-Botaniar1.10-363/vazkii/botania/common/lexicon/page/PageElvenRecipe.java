// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon.page;

import java.util.Collection;
import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.internal.IGuiLexiconEntry;
import java.util.Iterator;
import vazkii.botania.api.lexicon.LexiconRecipeMappings;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.lexicon.LexiconEntry;
import java.util.Collections;
import vazkii.botania.api.recipe.RecipeElvenTrade;
import java.util.List;
import net.minecraft.util.ResourceLocation;

public class PageElvenRecipe extends PageRecipe
{
    private static final ResourceLocation elvenTradeOverlay;
    final List<RecipeElvenTrade> recipes;
    int ticksElapsed;
    int recipeAt;
    
    public PageElvenRecipe(final String unlocalizedName, final List<RecipeElvenTrade> recipes) {
        super(unlocalizedName);
        this.ticksElapsed = 0;
        this.recipeAt = 0;
        this.recipes = recipes;
    }
    
    public PageElvenRecipe(final String unlocalizedName, final RecipeElvenTrade recipe) {
        this(unlocalizedName, Collections.singletonList(recipe));
    }
    
    @Override
    public void onPageAdded(final LexiconEntry entry, final int index) {
        for (final RecipeElvenTrade recipe : this.recipes) {
            for (final ItemStack output : recipe.getOutputs()) {
                LexiconRecipeMappings.map(output, entry, index);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderRecipe(final IGuiLexiconEntry gui, final int mx, final int my) {
        final RecipeElvenTrade recipe = this.recipes.get(this.recipeAt);
        final TextureManager render = Minecraft.func_71410_x().field_71446_o;
        render.func_110577_a(PageElvenRecipe.elvenTradeOverlay);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ((GuiScreen)gui).func_73729_b(gui.getLeft(), gui.getTop(), 0, 0, gui.getWidth(), gui.getHeight());
        GlStateManager.func_179084_k();
        final List<ItemStack> outputs = recipe.getOutputs();
        for (int i = 0; i < outputs.size(); ++i) {
            this.renderItemAtOutputPos(gui, i % 2, i / 2, outputs.get(i));
        }
        final List<Object> inputs = recipe.getInputs();
        int j = 0;
        for (Object input : inputs) {
            final Object obj = input;
            if (input instanceof String) {
                input = OreDictionary.getOres((String)input).get(0);
            }
            this.renderItemAtInputPos(gui, j, (ItemStack)input);
            ++j;
        }
        final TextureAtlasSprite portalIcon = MiscellaneousIcons.INSTANCE.alfPortalTex;
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        ((GuiScreen)gui).func_175175_a(gui.getLeft() + 22, gui.getTop() + 36, portalIcon, 48, 48);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderItemAtInputPos(final IGuiLexiconEntry gui, final int x, ItemStack stack) {
        if (stack.func_190926_b()) {
            return;
        }
        stack = stack.func_77946_l();
        if (stack.func_77952_i() == 32767) {
            stack.func_77964_b(0);
        }
        final int xPos = gui.getLeft() + x * 20 + 45;
        final int yPos = gui.getTop() + 14;
        final ItemStack stack2 = stack.func_77946_l();
        if (stack2.func_77952_i() == -1) {
            stack2.func_77964_b(0);
        }
        this.renderItem(gui, xPos, yPos, stack2, false);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderItemAtOutputPos(final IGuiLexiconEntry gui, final int x, final int y, ItemStack stack) {
        if (stack.func_190926_b()) {
            return;
        }
        stack = stack.func_77946_l();
        if (stack.func_77952_i() == 32767) {
            stack.func_77964_b(0);
        }
        final int xPos = gui.getLeft() + x * 20 + 94;
        final int yPos = gui.getTop() + y * 20 + 52;
        final ItemStack stack2 = stack.func_77946_l();
        if (stack2.func_77952_i() == -1) {
            stack2.func_77964_b(0);
        }
        this.renderItem(gui, xPos, yPos, stack2, false);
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
        for (final RecipeElvenTrade r : this.recipes) {
            list.addAll(r.getOutputs());
        }
        return list;
    }
    
    static {
        elvenTradeOverlay = new ResourceLocation("botania:textures/gui/elvenTradeOverlay.png");
    }
}
