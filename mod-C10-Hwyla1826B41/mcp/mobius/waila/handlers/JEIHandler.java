// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.handlers;

import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.client.Minecraft;
import mezz.jei.api.recipe.IFocus;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.BlankModPlugin;

@JEIPlugin
public class JEIHandler extends BlankModPlugin
{
    private static IJeiRuntime runtime;
    
    public void onRuntimeAvailable(@Nonnull final IJeiRuntime jeiRuntime) {
        JEIHandler.runtime = jeiRuntime;
    }
    
    public static void displayRecipes(final ItemStack stack) {
        JEIHandler.runtime.getRecipesGui().show(JEIHandler.runtime.getRecipeRegistry().createFocus(IFocus.Mode.OUTPUT, (Object)stack));
        if (Minecraft.func_71410_x().field_71462_r != JEIHandler.runtime.getRecipesGui()) {
            Minecraft.func_71410_x().field_71439_g.func_146105_b(new TextComponentTranslation("client.msg.norecipe", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.RED)), true);
        }
    }
    
    public static void displayUses(final ItemStack stack) {
        JEIHandler.runtime.getRecipesGui().show(JEIHandler.runtime.getRecipeRegistry().createFocus(IFocus.Mode.INPUT, (Object)stack));
        if (Minecraft.func_71410_x().field_71462_r != JEIHandler.runtime.getRecipesGui()) {
            Minecraft.func_71410_x().field_71439_g.func_146105_b(new TextComponentTranslation("client.msg.nousage", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.RED)), true);
        }
    }
}
