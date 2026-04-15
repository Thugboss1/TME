// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap.components;

import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.fml.relauncher.Side;
import appeng.bootstrap.IBootstrapComponent;

@FunctionalInterface
public interface IRecipeRegistrationComponent extends IBootstrapComponent
{
    void recipeRegistration(final Side p0, final IForgeRegistry<IRecipe> p1);
}
