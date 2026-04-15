// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.client.jei;

import pl.asie.foamfix.coremod.patches.jei.SearchTreeJEIPatchGlue;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class SearchTreeJEIPlugin implements IModPlugin
{
    public void onRuntimeAvailable(final IJeiRuntime jeiRuntime) {
        SearchTreeJEIPatchGlue.src = jeiRuntime.getIngredientFilter();
    }
}
