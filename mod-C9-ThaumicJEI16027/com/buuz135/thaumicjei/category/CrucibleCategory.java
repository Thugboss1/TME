// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.thaumicjei.category;

import thaumcraft.api.aspects.Aspect;
import com.buuz135.thaumicjei.util.ResearchUtils;
import net.minecraft.init.Blocks;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import thaumcraft.api.crafting.CrucibleRecipe;
import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraft.client.gui.Gui;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import mezz.jei.api.ingredients.IIngredientRenderer;
import com.buuz135.thaumicjei.ingredient.AspectIngredientRender;
import thaumcraft.api.aspects.AspectList;
import mezz.jei.api.recipe.IIngredientType;
import com.buuz135.thaumicjei.ThaumcraftJEIPlugin;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import javax.annotation.Nullable;
import com.buuz135.thaumicjei.drawable.ItemStackDrawable;
import com.buuz135.thaumicjei.drawable.AlphaDrawable;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.recipe.IRecipeCategory;

public class CrucibleCategory implements IRecipeCategory<CrucibleWrapper>
{
    public static final String UUID = "THAUMCRAFT_CRUCIBLE";
    public static final int ASPECT_Y = 66;
    public static final int ASPECT_X = 66;
    public static final int SPACE = 22;
    private final IGuiHelper helper;
    
    public CrucibleCategory(final IGuiHelper helper) {
        this.helper = helper;
    }
    
    public String getUid() {
        return "THAUMCRAFT_CRUCIBLE";
    }
    
    public String getTitle() {
        return new ItemStack(Block.func_149684_b(new ResourceLocation("thaumcraft", "crucible").toString())).func_82833_r();
    }
    
    public String getModName() {
        return "ThaumicJEI";
    }
    
    public IDrawable getBackground() {
        return (IDrawable)new AlphaDrawable(new ResourceLocation("thaumcraft", "textures/gui/gui_researchbook_overlay.png"), 2, 5, 109, 129, 0, 0, 10, 10);
    }
    
    @Nullable
    public IDrawable getIcon() {
        return (IDrawable)new ItemStackDrawable(new ItemStack(Block.func_149684_b(new ResourceLocation("thaumcraft", "crucible").toString())));
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final CrucibleWrapper recipeWrapper, final IIngredients ingredients) {
        recipeLayout.getItemStacks().init(0, false, 55, 8);
        recipeLayout.getItemStacks().set(0, (List)ingredients.getOutputs(VanillaTypes.ITEM).get(0));
        recipeLayout.getItemStacks().init(1, true, 2, 2);
        recipeLayout.getItemStacks().set(1, (List)ingredients.getInputs(VanillaTypes.ITEM).get(0));
        final int center = ingredients.getInputs((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST).size() * 22 / 2;
        int x = 0;
        for (final List<AspectList> aspectList : ingredients.getInputs((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST)) {
            recipeLayout.getIngredientsGroup((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST).init(x + 1, true, (IIngredientRenderer)new AspectIngredientRender(), 66 - center + x * 22, 66, 16, 16, 0, 0);
            recipeLayout.getIngredientsGroup((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST).set(x + 1, (List)aspectList);
            ++x;
        }
    }
    
    public void drawExtras(final Minecraft minecraft) {
        minecraft.field_71446_o.func_110577_a(new ResourceLocation("thaumcraft", "textures/gui/gui_researchbook_overlay.png"));
        GL11.glEnable(3042);
        Gui.func_146110_a(16, 6, 199.0f, 168.0f, 26, 26, 512.0f, 512.0f);
        GL11.glDisable(3042);
    }
    
    public static class CrucibleWrapper implements IHasResearch, IRecipeWrapper
    {
        private final CrucibleRecipe recipe;
        
        public CrucibleWrapper(final CrucibleRecipe recipe) {
            this.recipe = recipe;
        }
        
        public void getIngredients(final IIngredients ingredients) {
            ingredients.setInputs(VanillaTypes.ITEM, (List)Arrays.asList(this.recipe.getCatalyst().func_193365_a()));
            ingredients.setInputs((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST, (List)Arrays.stream(this.recipe.getAspects().getAspectsSortedByAmount()).map(aspect -> new AspectList().add(aspect, this.recipe.getAspects().getAmount(aspect))).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
            ingredients.setOutput(VanillaTypes.ITEM, (Object)this.recipe.getRecipeOutput());
        }
        
        public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
            if (!ThaumcraftCapabilities.knowsResearch((EntityPlayer)Minecraft.func_71410_x().field_71439_g, this.getResearch())) {
                minecraft.func_175599_af().func_175042_a(new ItemStack(Blocks.field_180401_cv), 22, 14);
            }
        }
        
        public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
            if (!ThaumcraftCapabilities.knowsResearch((EntityPlayer)Minecraft.func_71410_x().field_71439_g, this.getResearch()) && mouseX > 22 && mouseX < 40 && mouseY > 14 && mouseY < 30) {
                return ResearchUtils.generateMissingResearchList(this.getResearch());
            }
            return null;
        }
        
        @Override
        public String[] getResearch() {
            return new String[] { this.recipe.getResearch() };
        }
    }
}
