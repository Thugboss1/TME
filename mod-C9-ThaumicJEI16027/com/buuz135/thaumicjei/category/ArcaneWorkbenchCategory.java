// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.thaumicjei.category;

import com.buuz135.thaumicjei.util.ResearchUtils;
import net.minecraft.init.Blocks;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import net.minecraft.util.text.TextFormatting;
import java.util.Iterator;
import net.minecraft.item.crafting.Ingredient;
import java.util.ArrayList;
import thaumcraft.api.crafting.IArcaneRecipe;
import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.Arrays;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.common.items.resources.ItemCrystalEssence;
import thaumcraft.api.items.ItemsTC;
import java.util.List;
import mezz.jei.api.ingredients.VanillaTypes;
import thaumcraft.api.crafting.ShapedArcaneRecipe;
import thaumcraft.api.crafting.ShapelessArcaneRecipe;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.gui.Gui;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import com.buuz135.thaumicjei.drawable.ItemStackDrawable;
import com.buuz135.thaumicjei.drawable.AlphaDrawable;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.recipe.IRecipeCategory;

public class ArcaneWorkbenchCategory implements IRecipeCategory<ArcaneWorkbenchWrapper>
{
    public static final String UUID = "THAUMCRAFT_ARCANE_WORKBENCH";
    private IGuiHelper helper;
    
    public ArcaneWorkbenchCategory(final IGuiHelper helper) {
        this.helper = helper;
    }
    
    public String getUid() {
        return "THAUMCRAFT_ARCANE_WORKBENCH";
    }
    
    public String getTitle() {
        return new ItemStack(Block.func_149684_b(new ResourceLocation("thaumcraft", "arcane_workbench").toString())).func_82833_r();
    }
    
    public String getModName() {
        return "ThaumicJEI";
    }
    
    public IDrawable getBackground() {
        return (IDrawable)new AlphaDrawable(new ResourceLocation("thaumcraft", "textures/gui/gui_researchbook_overlay.png"), 225, 31, 102, 102, 36, 0, 30, 30);
    }
    
    @Nullable
    public IDrawable getIcon() {
        return (IDrawable)new ItemStackDrawable(new ItemStack(Block.func_149684_b(new ResourceLocation("thaumcraft", "arcane_workbench").toString())));
    }
    
    public void drawExtras(final Minecraft minecraft) {
        minecraft.field_71446_o.func_110577_a(new ResourceLocation("thaumcraft", "textures/gui/gui_researchbook_overlay.png"));
        GL11.glEnable(3042);
        Gui.func_146110_a(65, 0, 40.0f, 6.0f, 32, 32, 512.0f, 512.0f);
        Gui.func_146110_a(12, 4, 135.0f, 152.0f, 23, 23, 512.0f, 512.0f);
        GL11.glDisable(3042);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final ArcaneWorkbenchWrapper recipeWrapper, final IIngredients ingredients) {
        if (recipeWrapper.getRecipe() instanceof ShapelessArcaneRecipe) {
            recipeLayout.setShapeless();
        }
        recipeLayout.getItemStacks().init(0, false, 72, 7);
        int sizeX = 3;
        int sizeY = 3;
        if (recipeWrapper.getRecipe() instanceof ShapedArcaneRecipe) {
            sizeX = ((ShapedArcaneRecipe)recipeWrapper.getRecipe()).getRecipeWidth();
            sizeY = ((ShapedArcaneRecipe)recipeWrapper.getRecipe()).getRecipeHeight();
        }
        int slot = 1;
        for (int y = 0; y < sizeY; ++y) {
            for (int x = 0; x < sizeX; ++x) {
                if (ingredients.getInputs(VanillaTypes.ITEM).size() >= slot) {
                    recipeLayout.getItemStacks().init(slot, true, 12 + x * 30 + 30, 48 + y * 30);
                    if (ingredients.getInputs(VanillaTypes.ITEM).get(slot - 1) != null) {
                        recipeLayout.getItemStacks().set(slot, (List)ingredients.getInputs(VanillaTypes.ITEM).get(slot - 1));
                    }
                    ++slot;
                }
            }
        }
        int crystalAmount = 0;
        if (recipeWrapper.getRecipe().getCrystals() != null) {
            for (final Aspect aspect : recipeWrapper.getRecipe().getCrystals().getAspectsSortedByAmount()) {
                final ItemStack crystal = new ItemStack(ItemsTC.crystalEssence);
                ((ItemCrystalEssence)ItemsTC.crystalEssence).setAspects(crystal, new AspectList().add(aspect, 1));
                crystal.func_190920_e(recipeWrapper.getRecipe().getCrystals().getAmount(aspect));
                recipeLayout.getItemStacks().init(slot + crystalAmount, false, 141, 6 + 22 * crystalAmount);
                recipeLayout.getItemStacks().set(slot + crystalAmount, crystal);
                ++crystalAmount;
            }
        }
        recipeLayout.getItemStacks().set(0, (List)ingredients.getOutputs(VanillaTypes.ITEM).get(0));
    }
    
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        return Arrays.asList(new String[0]);
    }
    
    public static class ArcaneWorkbenchWrapper implements IHasResearch, IRecipeWrapper
    {
        private final IArcaneRecipe recipe;
        
        public ArcaneWorkbenchWrapper(final IArcaneRecipe recipe) {
            this.recipe = recipe;
        }
        
        public void getIngredients(final IIngredients ingredients) {
            final List<List<ItemStack>> lists = new ArrayList<List<ItemStack>>();
            List<Ingredient> input = new ArrayList<Ingredient>();
            ItemStack output = null;
            if (this.recipe instanceof ShapedArcaneRecipe || this.recipe instanceof ShapelessArcaneRecipe) {
                input = (List<Ingredient>)this.recipe.func_192400_c();
                output = this.recipe.func_77571_b();
            }
            for (final Ingredient ingredient : input) {
                lists.add(Arrays.asList(ingredient.func_193365_a()));
            }
            ingredients.setInputLists(VanillaTypes.ITEM, (List)lists);
            ingredients.setOutput(VanillaTypes.ITEM, (Object)output);
        }
        
        public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
            minecraft.field_71466_p.func_78276_b(TextFormatting.DARK_GRAY + String.valueOf(this.recipe.getVis()), 50 - minecraft.field_71466_p.func_78256_a(String.valueOf(this.recipe.getVis())) / 2, 12, 0);
            if (!ThaumcraftCapabilities.knowsResearch((EntityPlayer)Minecraft.func_71410_x().field_71439_g, this.getResearch())) {
                minecraft.func_175599_af().func_175042_a(new ItemStack(Blocks.field_180401_cv), 15, 8);
            }
        }
        
        @Nullable
        public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
            if (mouseX > 34 && mouseX < 60 && mouseY > 4 && mouseY < 28) {
                return Arrays.asList("Vis Cost");
            }
            if (!ThaumcraftCapabilities.knowsResearch((EntityPlayer)Minecraft.func_71410_x().field_71439_g, this.getResearch()) && mouseX > 10 && mouseX < 34 && mouseY > 4 && mouseY < 28) {
                return ResearchUtils.generateMissingResearchList(this.getResearch());
            }
            return null;
        }
        
        public boolean handleClick(final Minecraft minecraft, final int mouseX, final int mouseY, final int mouseButton) {
            return false;
        }
        
        public IArcaneRecipe getRecipe() {
            return this.recipe;
        }
        
        @Override
        public String[] getResearch() {
            return new String[] { this.recipe.getResearch() };
        }
    }
}
