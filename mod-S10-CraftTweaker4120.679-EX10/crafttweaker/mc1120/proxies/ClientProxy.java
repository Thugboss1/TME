// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.proxies;

import java.util.Iterator;
import crafttweaker.IAction;
import crafttweaker.mc1120.game.MCGame;
import net.minecraftforge.client.resource.VanillaResourceType;
import java.util.function.Predicate;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.util.SearchTreeManager;
import net.minecraft.client.util.SearchTree;
import crafttweaker.CraftTweakerAPI;
import net.minecraft.client.util.RecipeBookClient;
import crafttweaker.mc1120.CraftTweaker;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IReloadableResourceManager;
import crafttweaker.mc1120.events.ClientEventHandler;
import net.minecraftforge.common.MinecraftForge;

public class ClientProxy extends CommonProxy
{
    @Override
    public void registerEvents() {
        super.registerEvents();
        MinecraftForge.EVENT_BUS.register((Object)new ClientEventHandler());
    }
    
    @Override
    public void registerReloadListener() {
        super.registerReloadListener();
        final IReloadableResourceManager manager = (IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L();
        manager.func_110542_a((IResourceManagerReloadListener)((resourceManager, resourcePredicate) -> {
            if (resourcePredicate.test(VanillaResourceType.LANGUAGES)) {
                for (final IAction action : MCGame.TRANSLATION_ACTIONS) {
                    CraftTweakerAPI.apply(action);
                }
            }
        }));
    }
    
    @Override
    public void fixRecipeBook() {
        if (Loader.isModLoaded("norecipebook")) {
            return;
        }
        final Minecraft minecraft = Minecraft.func_71410_x();
        if (!CraftTweaker.alreadyChangedThePlayer) {
            CraftTweaker.alreadyChangedThePlayer = true;
            RecipeBookClient.rebuildTable();
            if (CraftTweakerAPI.ENABLE_SEARCH_TREE_RECALCULATION) {
                try {
                    minecraft.func_193986_ar();
                    ((SearchTree)minecraft.getSearchTreeManager().func_194010_a(SearchTreeManager.field_194011_a)).func_194040_a();
                    ((SearchTree)minecraft.getSearchTreeManager().func_194010_a(SearchTreeManager.field_194012_b)).func_194040_a();
                }
                catch (final Exception ex) {
                    CraftTweakerAPI.logError("Error repopulating the SearchTree Managers. If this problem occurs more often you can disable it with '#disable_search_tree' in any CrT script.", ex);
                }
            }
            CraftTweakerAPI.logInfo("Fixed the RecipeBook");
        }
    }
}
