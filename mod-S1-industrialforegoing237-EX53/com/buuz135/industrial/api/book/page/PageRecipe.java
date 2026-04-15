// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.book.page;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.gui.FontRenderer;
import com.buuz135.industrial.api.book.gui.GUIBookBase;
import com.buuz135.industrial.api.book.CategoryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import com.buuz135.industrial.api.book.IPage;

public class PageRecipe implements IPage
{
    public ResourceLocation recipeLocation;
    private IRecipe recipe;
    
    public PageRecipe(final ResourceLocation recipeLocation) {
        this.recipeLocation = recipeLocation;
        this.recipe = (IRecipe)ForgeRegistries.RECIPES.getValue(recipeLocation);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawScreenPre(final CategoryEntry entry, final GUIBookBase base, final int mouseX, final int mouseY, final float partialTicks, final FontRenderer renderer) {
        base.field_146297_k.func_110434_K().func_110577_a(GUIBookBase.BOOK_EXTRAS);
        base.func_73729_b(base.getGuiLeft() + 20, base.getGuiTop() + 64, 45, 1, 124, 62);
        int pos = 0;
        RenderHelper.func_74520_c();
        for (final Ingredient ingredient : this.recipe.func_192400_c()) {
            if (ingredient != null && ingredient.func_193365_a().length > 0) {
                base.field_146297_k.func_175599_af().func_175042_a(ingredient.func_193365_a()[0], base.getGuiLeft() + 25 + pos % 3 * 18, base.getGuiTop() + 69 + pos / 3 * 18);
            }
            ++pos;
        }
        base.field_146297_k.func_175599_af().func_175042_a(this.recipe.func_77571_b(), base.getGuiLeft() + 25 + 94, base.getGuiTop() + 69 + 18);
    }
    
    @Override
    public void drawScreen(final CategoryEntry entry, final GUIBookBase base, final int mouseX, final int mouseY, final float partialTicks, final FontRenderer renderer) {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawScreenPost(final CategoryEntry entry, final GUIBookBase base, final int mouseX, final int mouseY, final float partialTicks, final FontRenderer renderer) {
        for (int pos = 0; pos < 9; ++pos) {
            if (((Ingredient)this.recipe.func_192400_c().get(pos)).func_193365_a().length != 0) {
                if (mouseX >= base.getGuiLeft() + 25 + pos % 3 * 18 && mouseX <= base.getGuiLeft() + 25 + pos % 3 * 18 + 16 && mouseY >= base.getGuiTop() + 69 + pos / 3 * 18 && mouseY <= base.getGuiTop() + 69 + pos / 3 * 18 + 16) {
                    final ItemStack stack = ((Ingredient)this.recipe.func_192400_c().get(pos)).func_193365_a()[0];
                    base.func_146283_a(stack.func_82840_a((EntityPlayer)null, (ITooltipFlag)ITooltipFlag.TooltipFlags.NORMAL), mouseX, mouseY);
                }
            }
        }
        if (mouseX >= base.getGuiLeft() + 25 + 94 && mouseX <= base.getGuiLeft() + 25 + 94 + 18 && mouseY >= base.getGuiTop() + 69 + 18 && mouseY <= base.getGuiTop() + 69 + 18 + 18) {
            base.func_146283_a(this.recipe.func_77571_b().func_82840_a((EntityPlayer)null, (ITooltipFlag)ITooltipFlag.TooltipFlags.NORMAL), mouseX, mouseY);
        }
    }
}
