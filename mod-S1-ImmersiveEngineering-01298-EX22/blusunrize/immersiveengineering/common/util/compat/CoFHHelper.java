// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import java.lang.reflect.Field;
import blusunrize.immersiveengineering.api.tool.AssemblerHandler;
import java.util.function.Function;

public class CoFHHelper extends IECompatModule
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
        try {
            final Class c_ingredientClass = Class.forName("cofh.core.util.crafting.FluidIngredientFactory$FluidIngredient");
            final Field f_fluid = c_ingredientClass.getDeclaredField("fluid");
            f_fluid.setAccessible(true);
            AssemblerHandler.registerSpecialQueryConverters(new Function<Object, AssemblerHandler.RecipeQuery>() {
                @Override
                public AssemblerHandler.RecipeQuery apply(final Object o) {
                    if (c_ingredientClass.isAssignableFrom(o.getClass())) {
                        try {
                            return new AssemblerHandler.RecipeQuery(f_fluid.get(o), 10000);
                        }
                        catch (final Exception ex) {}
                    }
                    return null;
                }
            });
        }
        catch (final Exception ex) {}
    }
    
    @Override
    public void postInit() {
    }
}
