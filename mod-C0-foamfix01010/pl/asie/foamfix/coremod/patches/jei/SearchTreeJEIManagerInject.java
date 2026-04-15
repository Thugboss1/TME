// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.patches.jei;

import java.lang.reflect.Field;
import pl.asie.foamfix.FoamFix;
import pl.asie.foamfix.client.jei.SearchTreeJEIItems;
import java.util.Map;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraft.client.util.SearchTreeManager;
import net.minecraft.client.Minecraft;
import pl.asie.foamfix.shared.FoamFixShared;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;

public class SearchTreeJEIManagerInject implements IResourceManagerReloadListener
{
    public void func_110549_a(final IResourceManager resourceManager) {
        if (FoamFixShared.config.clJeiCreativeSearch && this == Minecraft.func_71410_x().getSearchTreeManager() && SearchTreeJEIPatchGlue.isValid()) {
            try {
                final Field f = ReflectionHelper.findField((Class)SearchTreeManager.class, "trees", "field_194013_c");
                final Map m = (Map)f.get(Minecraft.func_71410_x().getSearchTreeManager());
                m.put(SearchTreeManager.field_194011_a, new SearchTreeJEIItems());
                FoamFix.logger.info("JEI search tree manager injection complete!");
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        this.onResourceManagerReload_foamfix_old(resourceManager);
    }
    
    public void onResourceManagerReload_foamfix_old(final IResourceManager resourceManager) {
        Minecraft.func_71410_x().getSearchTreeManager().func_110549_a(resourceManager);
    }
}
