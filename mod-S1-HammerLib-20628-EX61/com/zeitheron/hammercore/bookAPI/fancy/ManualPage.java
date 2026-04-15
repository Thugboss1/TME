// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.bookAPI.fancy;

import net.minecraft.client.resources.I18n;
import net.minecraft.item.crafting.FurnaceRecipes;
import com.zeitheron.hammercore.utils.InterItemStack;
import java.util.Collection;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.crafting.CraftingManager;
import java.util.ArrayList;
import net.minecraft.item.crafting.IRecipe;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class ManualPage
{
    public PageType type;
    public String text;
    public String research;
    public ResourceLocation image;
    private Object recipe;
    public ItemStack recipeOutput;
    public final List<ItemStack> allOutputs;
    
    public static List<IRecipe> findRecipesFor(final ItemStack out) {
        final List<IRecipe> recipes = new ArrayList<IRecipe>();
        CraftingManager.field_193380_a.forEach(recipe -> {
            if (recipe.func_77571_b().func_77969_a(out)) {
                recipes.add(recipe);
            }
            return;
        });
        return recipes;
    }
    
    @SideOnly(Side.CLIENT)
    public void addPage(final HCFontRenderer fr, final int maxWidth, final int maxHeight, final List<ManualPage> pages) {
        pages.add(this);
    }
    
    public Object getRecipe() {
        if (this.type == PageType.NORMAL_CRAFTING) {
            if (this.recipe instanceof ItemStack[]) {
                final List<IRecipe> rs = new ArrayList<IRecipe>();
                for (final ItemStack r : (ItemStack[])this.recipe) {
                    rs.addAll(findRecipesFor(r));
                }
                return rs.toArray(new IRecipe[0]);
            }
            if (this.recipe instanceof ItemStack) {
                return findRecipesFor((ItemStack)this.recipe).toArray(new IRecipe[0]);
            }
        }
        if (this.type == PageType.SMELTING && InterItemStack.isStackNull(this.recipeOutput) && this.recipe instanceof ItemStack) {
            this.recipeOutput = FurnaceRecipes.func_77602_a().func_151395_a((ItemStack)this.recipe);
        }
        return this.recipe;
    }
    
    public ManualPage setRecipe(final Object recipe) {
        this.recipe = recipe;
        return this;
    }
    
    public ManualPage(final Object recipe, final PageType page) {
        this.type = PageType.TEXT;
        this.allOutputs = new ArrayList<ItemStack>();
        this.type = page;
        this.recipe = recipe;
    }
    
    public ManualPage(final String text) {
        this.type = PageType.TEXT;
        this.allOutputs = new ArrayList<ItemStack>();
        this.text = null;
        this.research = null;
        this.image = null;
        this.recipe = null;
        this.recipeOutput = null;
        this.type = PageType.TEXT;
        this.text = text;
    }
    
    public ManualPage(final String text, final ItemStack output) {
        this.type = PageType.TEXT;
        this.allOutputs = new ArrayList<ItemStack>();
        this.text = null;
        this.research = null;
        this.image = null;
        this.recipe = null;
        this.recipeOutput = output.func_77946_l();
        this.allOutputs.add(output.func_77946_l());
        this.type = PageType.TEXT;
        this.text = text;
    }
    
    public ManualPage(final String research, final String text) {
        this.type = PageType.TEXT;
        this.allOutputs = new ArrayList<ItemStack>();
        this.text = null;
        this.research = null;
        this.image = null;
        this.recipe = null;
        this.recipeOutput = null;
        this.type = PageType.TEXT_CONCEALED;
        this.research = research;
        this.text = text;
    }
    
    public ManualPage(final List recipe) {
        this.type = PageType.TEXT;
        this.allOutputs = new ArrayList<ItemStack>();
        this.text = null;
        this.research = null;
        this.image = null;
        this.recipe = null;
        this.recipeOutput = null;
        this.type = PageType.COMPOUND_CRAFTING;
        this.recipe = recipe;
    }
    
    public ManualPage(final ItemStack input) {
        this.type = PageType.TEXT;
        this.allOutputs = new ArrayList<ItemStack>();
        this.text = null;
        this.research = null;
        this.image = null;
        this.recipe = null;
        this.recipeOutput = null;
        this.type = PageType.SMELTING;
        this.recipe = input;
        this.recipeOutput = FurnaceRecipes.func_77602_a().func_151395_a(input).func_77946_l();
    }
    
    public ManualPage(final ResourceLocation image, final String caption) {
        this.type = PageType.TEXT;
        this.allOutputs = new ArrayList<ItemStack>();
        this.text = null;
        this.research = null;
        this.image = null;
        this.recipe = null;
        this.recipeOutput = null;
        this.type = PageType.IMAGE;
        this.image = image;
        this.text = caption;
    }
    
    public ManualPage(final PageType type, final ItemStack item) {
        this.type = PageType.TEXT;
        this.allOutputs = new ArrayList<ItemStack>();
        if (type == PageType.NORMAL_CRAFTING) {
            this.text = null;
            this.research = null;
            this.image = null;
            this.type = type;
            this.recipe = item;
            this.allOutputs.add(item.func_77946_l());
            this.recipeOutput = item;
        }
        else if (type == PageType.SMELTING) {
            this.text = null;
            this.research = null;
            this.image = null;
            this.recipe = null;
            this.recipeOutput = null;
            this.type = type;
            this.recipe = item;
            this.recipeOutput = FurnaceRecipes.func_77602_a().func_151395_a(item).func_77946_l();
            this.allOutputs.add(this.recipeOutput.func_77946_l());
        }
    }
    
    public ManualPage addClickthroughAssociation(final ItemStack... associations) {
        for (final ItemStack a : associations) {
            this.allOutputs.add(a);
        }
        return this;
    }
    
    public String getTranslatedText() {
        String ret = "";
        if (this.text != null) {
            ret = I18n.func_135052_a(this.text, new Object[0]);
            if (ret.isEmpty()) {
                ret = this.text;
            }
        }
        return ret;
    }
    
    public static class PageType
    {
        public static final PageType TEXT;
        public static final PageType TEXT_CONCEALED;
        public static final PageType IMAGE;
        public static final PageType NORMAL_CRAFTING;
        public static final PageType COMPOUND_CRAFTING;
        public static final PageType SMELTING;
        private final String v1;
        private Object render;
        private final String renderClass;
        
        private PageType(final String var1) {
            this(var1, null);
        }
        
        public PageType(final String var1, final String renderClass) {
            this.v1 = var1;
            this.renderClass = renderClass;
        }
        
        public String getV1() {
            return this.v1;
        }
        
        @SideOnly(Side.CLIENT)
        public IManualPageRender getRender() {
            if (this.renderClass == null || this.renderClass.isEmpty()) {
                return null;
            }
            if (this.render == null) {
                try {
                    this.render = Class.forName(this.renderClass).newInstance();
                }
                catch (final Throwable err) {
                    System.err.println("Unable to construct IManualPageRender");
                    err.printStackTrace();
                    this.render = new Object();
                }
            }
            return (IManualPageRender)this.render;
        }
        
        static {
            TEXT = new PageType("TEXT");
            TEXT_CONCEALED = new PageType("TEXT_CONCEALED");
            IMAGE = new PageType("IMAGE");
            NORMAL_CRAFTING = new PageType("NORMAL_CRAFTING");
            COMPOUND_CRAFTING = new PageType("COMPOUND_CRAFTING");
            SMELTING = new PageType("SMELTING");
        }
    }
}
