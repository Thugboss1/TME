// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon.page;

import java.util.ArrayList;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.resources.I18n;
import vazkii.botania.common.block.ModBlocks;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.NonNullList;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.gui.GuiScreen;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.internal.IGuiLexiconEntry;
import java.util.Iterator;
import vazkii.botania.api.lexicon.LexiconRecipeMappings;
import vazkii.botania.api.lexicon.LexiconEntry;
import java.util.Collections;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.recipe.RecipePetals;

public class PagePetalRecipe<T extends RecipePetals> extends PageRecipe
{
    private static final ResourceLocation petalOverlay;
    private final List<T> recipes;
    private int ticksElapsed;
    private int recipeAt;
    
    public PagePetalRecipe(final String unlocalizedName, final List<T> recipes) {
        super(unlocalizedName);
        this.ticksElapsed = 0;
        this.recipeAt = 0;
        this.recipes = recipes;
    }
    
    public PagePetalRecipe(final String unlocalizedName, final T recipe) {
        this(unlocalizedName, Collections.singletonList(recipe));
    }
    
    @Override
    public void onPageAdded(final LexiconEntry entry, final int index) {
        for (final T recipe : this.recipes) {
            LexiconRecipeMappings.map(recipe.getOutput(), entry, index);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderRecipe(final IGuiLexiconEntry gui, final int mx, final int my) {
        final T recipe = this.recipes.get(this.recipeAt);
        final TextureManager render = Minecraft.func_71410_x().field_71446_o;
        this.renderItemAtGridPos(gui, 3, 0, recipe.getOutput(), false);
        this.renderItemAtGridPos(gui, 2, 1, this.getMiddleStack(), false);
        final List<Object> inputs = recipe.getInputs();
        final int degreePerInput = (int)(360.0f / inputs.size());
        float currentDegree = ConfigHandler.lexiconRotatingItems ? (GuiScreen.func_146272_n() ? ((float)this.ticksElapsed) : (this.ticksElapsed + ClientTickHandler.partialTicks)) : 0.0f;
        final int inputIndex = this.ticksElapsed / 40;
        for (Object input : inputs) {
            final Object obj = input;
            if (input instanceof String) {
                final NonNullList<ItemStack> list = (NonNullList<ItemStack>)OreDictionary.getOres((String)input);
                final int size = list.size();
                input = list.get(size - inputIndex % size - 1);
            }
            this.renderItemAtAngle(gui, currentDegree, (ItemStack)input);
            currentDegree += degreePerInput;
        }
        this.renderManaBar(gui, recipe, mx, my);
        render.func_110577_a(PagePetalRecipe.petalOverlay);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ((GuiScreen)gui).func_73729_b(gui.getLeft(), gui.getTop(), 0, 0, gui.getWidth(), gui.getHeight());
        GlStateManager.func_179084_k();
    }
    
    ItemStack getMiddleStack() {
        return new ItemStack(ModBlocks.altar);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderManaBar(final IGuiLexiconEntry gui, final T recipe, final int mx, final int my) {
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        final int x = gui.getLeft() + gui.getWidth() / 2 - 50;
        final int y = gui.getTop() + 120;
        final boolean unicode = font.func_82883_a();
        font.func_78264_a(true);
        final String stopStr = I18n.func_135052_a("botaniamisc.shiftToStopSpin", new Object[0]);
        font.func_78276_b(stopStr, x + 50 - font.func_78256_a(stopStr) / 2, y + 15, -1728053248);
        font.func_78264_a(unicode);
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
    
    @Override
    public List<ItemStack> getDisplayedRecipes() {
        final ArrayList<ItemStack> list = new ArrayList<ItemStack>();
        for (final T r : this.recipes) {
            list.add(r.getOutput());
        }
        return list;
    }
    
    static {
        petalOverlay = new ResourceLocation("botania:textures/gui/petalOverlay.png");
    }
}
