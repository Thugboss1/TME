// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.jei.ingredients;

import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import mezz.jei.util.CommandUtilServer;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import java.util.Collections;
import java.awt.Color;
import javax.annotation.Nullable;
import java.util.Iterator;
import mezz.jei.api.ingredients.IIngredientHelper;

public class DebugIngredientHelper implements IIngredientHelper<DebugIngredient>
{
    @Nullable
    @Override
    public DebugIngredient getMatch(final Iterable<DebugIngredient> ingredients, final DebugIngredient ingredientToMatch) {
        for (final DebugIngredient debugIngredient : ingredients) {
            if (debugIngredient.getNumber() == ingredientToMatch.getNumber()) {
                return debugIngredient;
            }
        }
        return null;
    }
    
    @Override
    public String getDisplayName(final DebugIngredient ingredient) {
        return "JEI Debug Item #" + ingredient.getNumber();
    }
    
    @Override
    public String getUniqueId(final DebugIngredient ingredient) {
        return "JEI_debug_" + ingredient.getNumber();
    }
    
    @Override
    public String getWildcardId(final DebugIngredient ingredient) {
        return this.getUniqueId(ingredient);
    }
    
    @Override
    public String getModId(final DebugIngredient ingredient) {
        return "jei";
    }
    
    @Override
    public Iterable<Color> getColors(final DebugIngredient ingredient) {
        return (Iterable<Color>)Collections.emptyList();
    }
    
    @Override
    public String getResourceId(final DebugIngredient ingredient) {
        return "debug_" + ingredient.getNumber();
    }
    
    @Override
    public ItemStack getCheatItemStack(final DebugIngredient ingredient) {
        final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        if (player != null) {
            CommandUtilServer.writeChatMessage((EntityPlayer)player, "Debug ingredients cannot be cheated", TextFormatting.RED);
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public DebugIngredient copyIngredient(final DebugIngredient ingredient) {
        return ingredient.copy();
    }
    
    @Override
    public String getErrorInfo(@Nullable final DebugIngredient ingredient) {
        if (ingredient == null) {
            return "debug ingredient: null";
        }
        return this.getDisplayName(ingredient);
    }
}
