// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.thaumicjei.category;

import thaumcraft.api.aspects.Aspect;
import com.buuz135.thaumicjei.util.ResearchUtils;
import net.minecraft.init.Blocks;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.nbt.NBTBase;
import java.util.Arrays;
import java.util.ArrayList;
import thaumcraft.api.crafting.InfusionRecipe;
import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.Iterator;
import mezz.jei.api.ingredients.IIngredientRenderer;
import com.buuz135.thaumicjei.ingredient.AspectIngredientRender;
import thaumcraft.api.aspects.AspectList;
import mezz.jei.api.recipe.IIngredientType;
import com.buuz135.thaumicjei.ThaumcraftJEIPlugin;
import net.minecraft.util.math.MathHelper;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import javax.annotation.Nullable;
import com.buuz135.thaumicjei.drawable.ItemStackDrawable;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.client.gui.Gui;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.Minecraft;
import com.buuz135.thaumicjei.drawable.AlphaDrawable;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.client.resources.I18n;
import mezz.jei.api.recipe.IRecipeCategory;

public class InfusionCategory implements IRecipeCategory<InfusionWrapper>
{
    public static final String UUID = "THAUMCRAFT_INFUSION";
    public static final int ASPECT_Y = 135;
    public static final int ASPECT_X = 46;
    public static final int SPACE = 22;
    
    public String getUid() {
        return "THAUMCRAFT_INFUSION";
    }
    
    public String getTitle() {
        return I18n.func_135052_a("thaumicjei.category.infusion.title", new Object[0]);
    }
    
    public String getModName() {
        return "ThaumicJEI";
    }
    
    public IDrawable getBackground() {
        return (IDrawable)new AlphaDrawable(new ResourceLocation("thaumcraft", "textures/gui/gui_researchbook_overlay.png"), 413, 154, 86, 86, 40, 44, 30, 30);
    }
    
    public void drawExtras(final Minecraft minecraft) {
        minecraft.field_71446_o.func_110577_a(new ResourceLocation("thaumcraft", "textures/gui/gui_researchbook_overlay.png"));
        GL11.glEnable(3042);
        Gui.func_146110_a(57, 0, 40.0f, 6.0f, 32, 32, 512.0f, 512.0f);
        GL11.glDisable(3042);
    }
    
    @Nullable
    public IDrawable getIcon() {
        return (IDrawable)new ItemStackDrawable(new ItemStack(Block.func_149684_b(new ResourceLocation("thaumcraft", "infusion_matrix").toString())));
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final InfusionWrapper recipeWrapper, final IIngredients ingredients) {
        recipeLayout.getItemStacks().init(0, false, 64, 7);
        recipeLayout.getItemStacks().set(0, (List)ingredients.getOutputs(VanillaTypes.ITEM).get(0));
        int slot = 1;
        float currentRotation = -90.0f;
        for (final List<ItemStack> stacks : ingredients.getInputs(VanillaTypes.ITEM)) {
            if (slot == 1) {
                recipeLayout.getItemStacks().init(slot, true, 64, 75);
            }
            else {
                recipeLayout.getItemStacks().init(slot, true, 30 + (int)(MathHelper.func_76134_b((float)(currentRotation / 180.0f * 3.141592653589793)) * 40.0f) + 34, (int)(MathHelper.func_76126_a(currentRotation / 180.0f * 3.1415927f) * 40.0f) + 75);
            }
            recipeLayout.getItemStacks().set(slot, (List)stacks);
            currentRotation += 360.0f / recipeWrapper.recipe.getComponents().size();
            ++slot;
        }
        final int center = ingredients.getInputs((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST).size() * 22 / 2;
        int x = 0;
        for (final List<AspectList> aspectList : ingredients.getInputs((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST)) {
            recipeLayout.getIngredientsGroup((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST).init(x + slot, true, (IIngredientRenderer)new AspectIngredientRender(), 76 - center + x * 22, 135, 16, 16, 0, 0);
            recipeLayout.getIngredientsGroup((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST).set(x + slot, (List)aspectList);
            ++x;
        }
    }
    
    public static class InfusionWrapper implements IHasResearch, IRecipeWrapper
    {
        private final InfusionRecipe recipe;
        
        public InfusionWrapper(final InfusionRecipe recipe) {
            this.recipe = recipe;
        }
        
        public void getIngredients(final IIngredients ingredients) {
            final List<List<ItemStack>> inputs = new ArrayList<List<ItemStack>>();
            inputs.add(Arrays.asList(this.recipe.getRecipeInput().func_193365_a()));
            if (this.recipe.recipeOutput instanceof ItemStack) {
                ingredients.setOutput(VanillaTypes.ITEM, (Object)((ItemStack)this.recipe.recipeOutput).func_77946_l());
            }
            else if (this.recipe.recipeOutput != null) {
                for (final ItemStack stack : inputs.get(0)) {
                    if (stack != null) {
                        final Object[] objects = (Object[])this.recipe.recipeOutput;
                        final ItemStack copied = stack.func_77946_l();
                        copied.func_77983_a((String)objects[0], (NBTBase)objects[1]);
                        ingredients.setOutput(VanillaTypes.ITEM, (Object)copied);
                    }
                }
            }
            for (final Ingredient comp : this.recipe.getComponents()) {
                inputs.add(Arrays.asList(comp.func_193365_a()));
            }
            ingredients.setInputLists(VanillaTypes.ITEM, (List)inputs);
            ingredients.setInputs((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST, (List)Arrays.stream(this.recipe.aspects.getAspectsSortedByAmount()).map(aspect -> new AspectList().add(aspect, this.recipe.aspects.getAmount(aspect))).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        }
        
        public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
            final int instability = Math.min(5, this.recipe.instability / 2);
            final String inst = TextFormatting.DARK_GRAY + new TextComponentTranslation("tc.inst", new Object[0]).func_150254_d() + new TextComponentTranslation("tc.inst." + instability, new Object[0]).func_150260_c();
            minecraft.field_71466_p.func_78276_b(inst, recipeWidth / 2 - minecraft.field_71466_p.func_78256_a(inst) / 2, 158, 0);
            if (!ThaumcraftCapabilities.knowsResearch((EntityPlayer)Minecraft.func_71410_x().field_71439_g, this.getResearch())) {
                minecraft.func_175599_af().func_175042_a(new ItemStack(Blocks.field_180401_cv), 92, 9);
            }
        }
        
        @Override
        public String[] getResearch() {
            return new String[] { this.recipe.research };
        }
        
        public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
            if (!ThaumcraftCapabilities.knowsResearch((EntityPlayer)Minecraft.func_71410_x().field_71439_g, this.getResearch()) && mouseX > 92 && mouseX < 108 && mouseY > 9 && mouseY < 25) {
                return ResearchUtils.generateMissingResearchList(this.getResearch());
            }
            return null;
        }
    }
}
