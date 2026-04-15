// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.command;

import net.minecraft.command.CommandException;
import com.brandon3055.brandonscore.lib.DelayedTask;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import java.util.function.Consumer;
import com.brandon3055.draconicevolution.integration.jei.DEJEIPlugin;
import com.brandon3055.draconicevolution.lib.RecipeManager;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandReloadFusion extends CommandBase
{
    public String func_71517_b() {
        return "de_reload_custom_fusion";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "Usage: /de_reload_custom_fusion";
    }
    
    public int func_82362_a() {
        return 3;
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        DelayedTask.run(0, () -> {
            RecipeManager.FUSION_REGISTRY.getRecipes().forEach(DEJEIPlugin.jeiRuntime.getRecipeRegistry()::removeRecipe);
            try {
                RecipeManager.reloadCustomFusionRecipes();
            }
            catch (final Exception e) {
                e.printStackTrace();
                sender.func_145747_a((ITextComponent)new TextComponentString(e.getMessage()));
            }
            RecipeManager.FUSION_REGISTRY.getRecipes().forEach(DEJEIPlugin.jeiRuntime.getRecipeRegistry()::addRecipe);
        });
    }
}
