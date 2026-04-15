// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon.page;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.FontRenderer;
import vazkii.botania.api.brew.Brew;
import net.minecraftforge.oredict.OreDictionary;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.core.helper.PlayerHelper;
import vazkii.botania.api.lexicon.ILexicon;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.internal.IGuiLexiconEntry;
import vazkii.botania.api.recipe.RecipeBrew;
import vazkii.botania.api.lexicon.ITwoNamedPage;

public class PageBrew extends PageRecipe implements ITwoNamedPage
{
    final RecipeBrew recipe;
    String text;
    
    public PageBrew(final RecipeBrew recipe, final String unlocalizedName, final String bottomText) {
        super(bottomText);
        this.recipe = recipe;
        this.text = unlocalizedName;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderRecipe(final IGuiLexiconEntry gui, final int mx, final int my) {
        final int width = gui.getWidth() - 30;
        final int height = gui.getHeight();
        final int x = gui.getLeft() + 16;
        int y = gui.getTop() + 12;
        final Brew brew = this.recipe.getBrew();
        final FontRenderer renderer = Minecraft.func_71410_x().field_71466_p;
        final boolean unicode = renderer.func_82883_a();
        renderer.func_78264_a(true);
        final String s = TextFormatting.BOLD + I18n.func_135052_a("botaniamisc.brewOf", new Object[] { I18n.func_135052_a(brew.getUnlocalizedName(), new Object[0]) });
        renderer.func_78276_b(s, gui.getLeft() + gui.getWidth() / 2 - renderer.func_78256_a(s) / 2, y, 2236962);
        renderer.func_78264_a(unicode);
        PageText.renderText(x, y + 22, width, height, this.text);
        final ItemStack book = PlayerHelper.getFirstHeldItemClass((EntityPlayer)Minecraft.func_71410_x().field_71439_g, ILexicon.class);
        if (book != null && ((ILexicon)book.func_77973_b()).isKnowledgeUnlocked(book, BotaniaAPI.elvenKnowledge)) {
            this.renderItemAtLinePos(gui, 20, 2, y + 12, this.recipe.getOutput(new ItemStack(ModItems.vial)));
            this.renderItemAtLinePos(gui, 20, 3, y + 12, this.recipe.getOutput(new ItemStack(ModItems.vial, 1, 1)));
        }
        else {
            this.renderItemAtLinePos(gui, 0, -1, y + 12, this.recipe.getOutput(new ItemStack(ModItems.vial)));
        }
        int i = 0;
        y = gui.getTop() + gui.getHeight() - 54;
        final List<Object> inputs = new ArrayList<Object>(this.recipe.getInputs());
        final int offset = gui.getWidth() / 2 - inputs.size() * 9;
        for (Object input : inputs) {
            if (input instanceof String) {
                input = OreDictionary.getOres((String)input).get(0);
            }
            this.renderItemAtLinePos(gui, offset, i, y, (ItemStack)input);
            ++i;
        }
        super.renderRecipe(gui, mx, my);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderItemAtLinePos(final IGuiLexiconEntry gui, final int offset, final int pos, final int yPos, ItemStack stack) {
        if (stack.func_190926_b()) {
            return;
        }
        stack = stack.func_77946_l();
        if (stack.func_77952_i() == 32767) {
            stack.func_77964_b(0);
        }
        final int xPos = gui.getLeft() + ((pos == -1) ? (gui.getWidth() / 2 - 8) : (pos * 18)) + offset;
        final ItemStack stack2 = stack.func_77946_l();
        if (stack2.func_77952_i() == -1) {
            stack2.func_77964_b(0);
        }
        this.renderItem(gui, xPos, yPos, stack2, false);
    }
    
    @Override
    public List<ItemStack> getDisplayedRecipes() {
        final ArrayList<ItemStack> list = new ArrayList<ItemStack>();
        list.add(this.recipe.getOutput(new ItemStack(ModItems.vial)));
        return list;
    }
    
    @Override
    public void setSecondUnlocalizedName(final String name) {
        this.text = name;
    }
    
    @Override
    public String getSecondUnlocalizedName() {
        return this.text;
    }
}
