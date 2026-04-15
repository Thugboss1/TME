// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.patches.jei;

import pl.asie.foamfix.util.MethodHandleHelper;
import net.minecraftforge.fml.common.Loader;
import java.lang.invoke.MethodHandle;

public class SearchTreeJEIPatchGlue
{
    public static MethodHandle GET_INGREDIENT_LIST_UNCACHED;
    public static Object src;
    private static boolean initialized;
    
    public static boolean isValid() {
        if (!SearchTreeJEIPatchGlue.initialized) {
            if (Loader.isModLoaded("jei")) {
                try {
                    SearchTreeJEIPatchGlue.GET_INGREDIENT_LIST_UNCACHED = MethodHandleHelper.findMethod(Class.forName("mezz.jei.ingredients.IngredientFilter"), "getIngredientListUncached", "getIngredientListUncached", String.class);
                }
                catch (final Exception e) {
                    SearchTreeJEIPatchGlue.GET_INGREDIENT_LIST_UNCACHED = null;
                }
            }
            SearchTreeJEIPatchGlue.initialized = true;
        }
        return SearchTreeJEIPatchGlue.GET_INGREDIENT_LIST_UNCACHED != null;
    }
}
