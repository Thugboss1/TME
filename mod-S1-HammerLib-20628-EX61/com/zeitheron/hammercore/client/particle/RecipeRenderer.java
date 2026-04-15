// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.particle;

import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraft.item.crafting.IRecipe;

public class RecipeRenderer
{
    public static void selectAndRender(final IRecipe recipe) {
        if (recipe instanceof ShapedOreRecipe) {
            render((ShapedOreRecipe)recipe);
        }
        if (recipe instanceof ShapelessOreRecipe) {
            render((ShapelessOreRecipe)recipe);
        }
        if (recipe instanceof ShapedRecipes) {
            render((ShapedRecipes)recipe);
        }
        if (recipe instanceof ShapelessRecipes) {
            render((ShapelessRecipes)recipe);
        }
    }
    
    public static void render(final ShapedOreRecipe recipe) {
        renderPattern((Ingredient[])recipe.func_192400_c().toArray());
    }
    
    public static void render(final ShapedRecipes recipe) {
        renderPattern((Ingredient[])recipe.field_77574_d.toArray());
    }
    
    public static void render(final ShapelessOreRecipe recipe) {
        renderPattern((Ingredient[])recipe.func_192400_c().toArray());
    }
    
    public static void render(final ShapelessRecipes recipe) {
        renderPattern((Ingredient[])recipe.field_77579_b.toArray());
    }
    
    public static void renderPattern(final Ingredient[] recipe) {
        GL11.glPushMatrix();
        if (recipe.length <= 4) {
            for (int i = 0; i < Math.min(recipe.length, 4); ++i) {
                final int x = i % 2;
                final int y = i / 2;
                final Ingredient o = recipe[i];
                final ItemStack[] ss = o.func_193365_a();
                GL11.glPushMatrix();
                GlStateManager.func_179140_f();
                RenderHelper.func_74520_c();
                if (ss != null) {
                    Minecraft.func_71410_x().func_175599_af().func_180450_b(ss[getInRange(500, 0, ss.length)], x * 18, y * 18);
                }
                GL11.glPopMatrix();
            }
        }
        if (recipe.length >= 9) {
            for (int i = 0; i < Math.min(recipe.length, 9); ++i) {
                final int x = i % 3;
                final int y = i / 3;
                final Object o2 = recipe[i];
                GL11.glPushMatrix();
                GlStateManager.func_179140_f();
                RenderHelper.func_74520_c();
                if (o2 instanceof ItemStack) {
                    Minecraft.func_71410_x().func_175599_af().func_180450_b((ItemStack)o2, x * 18, y * 18);
                }
                else if (o2 instanceof ItemStack[]) {
                    final ItemStack[] ss = (ItemStack[])o2;
                    Minecraft.func_71410_x().func_175599_af().func_180450_b(ss[getInRange(500, 0, ss.length)], x * 18, y * 18);
                }
                else if (o2 instanceof List && ((List)o2).size() > 0 && ((List)o2).get(0) instanceof ItemStack) {
                    final List<ItemStack> ss2 = (List<ItemStack>)o2;
                    Minecraft.func_71410_x().func_175599_af().func_180450_b((ItemStack)ss2.get(getInRange(500, 0, ss2.size())), x * 18, y * 18);
                }
                GL11.glPopMatrix();
            }
        }
        GL11.glPopMatrix();
    }
    
    public static int getInRange(final int delayMillis, final int min, final int max) {
        final int sys = (int)(System.currentTimeMillis() % (max * delayMillis)) / delayMillis;
        return sys;
    }
}
