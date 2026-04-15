// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120;

import crafttweaker.mc1120.network.MessageCopyClipboard;
import net.minecraftforge.fml.relauncher.Side;
import crafttweaker.mc1120.network.MessageOpenBrowser;
import java.util.LinkedList;
import java.util.HashSet;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import net.minecraftforge.fml.common.event.FMLServerStoppedEvent;
import crafttweaker.mc1120.commands.CTChatCommand;
import crafttweaker.api.server.IServer;
import crafttweaker.mc1120.server.MCServer;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLServerAboutToStartEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import java.util.Iterator;
import crafttweaker.api.recipes.ICraftingRecipe;
import net.minecraftforge.fml.common.ProgressManager;
import net.minecraftforge.fml.common.eventhandler.Event;
import crafttweaker.mc1120.events.ActionApplyEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import crafttweaker.runtime.providers.ScriptProviderCascade;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import crafttweaker.mc1120.client.MCClient;
import crafttweaker.mc1120.util.CraftTweakerPlatformUtils;
import net.minecraftforge.fml.common.Loader;
import java.lang.annotation.Annotation;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import java.net.URLConnection;
import crafttweaker.mc1120.preprocessors.ZsLintPreprocessor;
import crafttweaker.preprocessor.PreprocessorFactory;
import crafttweaker.mc1120.preprocessors.ModLoadedPreprocessor;
import crafttweaker.api.network.NetworkSide;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.runtime.providers.ScriptProviderDirectory;
import crafttweaker.runtime.ILogger;
import crafttweaker.mc1120.logger.MCLogger;
import java.io.File;
import crafttweaker.api.recipes.IBrewingManager;
import crafttweaker.api.item.IItemUtils;
import crafttweaker.api.vanilla.IVanilla;
import crafttweaker.api.formatting.IFormatter;
import crafttweaker.api.mods.ILoadedMods;
import crafttweaker.api.game.IGame;
import crafttweaker.api.recipes.IFurnaceManager;
import crafttweaker.api.recipes.IRecipeManager;
import crafttweaker.api.oredict.IOreDict;
import crafttweaker.CrafttweakerImplementationAPI;
import crafttweaker.mc1120.brewing.MCBrewing;
import crafttweaker.mc1120.item.MCItemUtils;
import crafttweaker.mc1120.vanilla.MCVanilla;
import crafttweaker.mc1120.formatting.MCFormatter;
import crafttweaker.mc1120.mods.MCLoadedMods;
import crafttweaker.mc1120.game.MCGame;
import crafttweaker.mc1120.furnace.MCFurnaceManager;
import crafttweaker.mc1120.oredict.MCOreDict;
import java.io.IOException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.io.Reader;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.net.URL;
import net.minecraftforge.fml.common.event.FMLConstructionEvent;
import crafttweaker.runtime.IScriptProvider;
import crafttweaker.mc1120.recipes.MCRecipeManager;
import crafttweaker.IAction;
import java.util.List;
import java.util.Set;
import net.minecraftforge.fml.common.SidedProxy;
import crafttweaker.mc1120.proxies.CommonProxy;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "crafttweaker", version = "4.1.20", name = "Crafttweaker", acceptedMinecraftVersions = "[1.12]", updateJSON = "https://updates.blamejared.com/get?n=crafttweaker&gv=1.12.2", dependencies = "before:jei")
public class CraftTweaker
{
    public static final String MODID = "crafttweaker";
    public static final String NAME = "Crafttweaker";
    public static final Logger LOG;
    public static final SimpleNetworkWrapper NETWORK;
    public static MinecraftServer server;
    @Mod.Instance("crafttweaker")
    public static CraftTweaker INSTANCE;
    @SidedProxy(clientSide = "crafttweaker.mc1120.proxies.ClientProxy", serverSide = "crafttweaker.mc1120.proxies.CommonProxy")
    public static CommonProxy PROXY;
    private static Set<String> PATRON_LIST;
    public static List<IAction> LATE_ACTIONS;
    public MCRecipeManager recipes;
    private IScriptProvider scriptsGlobal;
    public static boolean alreadyChangedThePlayer;
    
    @Mod.EventHandler
    public void onConstruction(final FMLConstructionEvent event) {
        new Thread(() -> {
            try {
                final URL url = new URL("https://blamejared.com/patrons.txt");
                final URLConnection urlConnection = url.openConnection();
                urlConnection.setConnectTimeout(15000);
                urlConnection.setReadTimeout(15000);
                urlConnection.setRequestProperty("User-Agent", "CraftTweaker|1.12.2");
                new BufferedReader(new InputStreamReader(urlConnection.getInputStream()));
                final BufferedReader bufferedReader;
                final BufferedReader reader = bufferedReader;
                try {
                    CraftTweaker.PATRON_LIST = reader.lines().filter(s -> !s.isEmpty()).collect((Collector<? super String, ?, Set<String>>)Collectors.toSet());
                }
                catch (final Throwable t) {
                    throw t;
                }
                finally {
                    if (reader != null) {
                        final Throwable t2;
                        if (t2 != null) {
                            try {
                                reader.close();
                            }
                            catch (final Throwable t3) {
                                t2.addSuppressed(t3);
                            }
                        }
                        else {
                            reader.close();
                        }
                    }
                }
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
            return;
        }).start();
        CrafttweakerImplementationAPI.init(new MCOreDict(), this.recipes = new MCRecipeManager(), new MCFurnaceManager(), MCGame.INSTANCE, new MCLoadedMods(), new MCFormatter(), new MCVanilla(), new MCItemUtils(), new MCBrewing());
        CrafttweakerImplementationAPI.logger.addLogger(new MCLogger(new File("crafttweaker.log")));
        CrafttweakerImplementationAPI.platform = MCPlatformFunctions.INSTANCE;
        final File globalDir = new File("scripts");
        if (!globalDir.exists()) {
            globalDir.mkdirs();
        }
        CrafttweakerImplementationAPI.setScriptProvider(this.scriptsGlobal = new ScriptProviderDirectory(globalDir));
        if (event.getSide().isServer()) {
            CraftTweakerAPI.tweaker.setNetworkSide(NetworkSide.SIDE_SERVER);
        }
        else {
            CraftTweakerAPI.tweaker.setNetworkSide(NetworkSide.SIDE_CLIENT);
        }
        CraftTweakerAPI.tweaker.getPreprocessorManager().registerPreprocessorAction("modloaded", ModLoadedPreprocessor::new);
        CraftTweakerAPI.tweaker.getPreprocessorManager().registerPreprocessorAction("zslint", ZsLintPreprocessor::new);
    }
    
    @Mod.EventHandler
    public void onPreInitialization(final FMLPreInitializationEvent ev) {
        CraftTweaker.PROXY.registerEvents();
        ev.getAsmData().getAll(ZenRegister.class.getCanonicalName()).forEach(clazz -> {
            try {
                final Class<?> claz = Class.forName(clazz.getClassName(), false, CraftTweaker.class.getClassLoader());
                if (claz.isAnnotationPresent(ModOnly.class)) {
                    if (Loader.isModLoaded(claz.getAnnotation(ModOnly.class).value())) {
                        CraftTweakerAPI.registerClass(claz);
                    }
                }
                else {
                    CraftTweakerAPI.registerClass(claz);
                }
            }
            catch (final ClassNotFoundException e) {
                CraftTweaker.LOG.catching((Throwable)e);
            }
            return;
        });
        if (CraftTweakerPlatformUtils.isClient()) {
            CraftTweakerAPI.client = new MCClient();
        }
        if (!CraftTweaker.PATRON_LIST.isEmpty()) {
            final StringBuilder builder = new StringBuilder("Thank you to the Patreon supporters below and others who make CraftTweaker possible!").append("\n");
            final List<String> temp = new ArrayList<String>(CraftTweaker.PATRON_LIST);
            Collections.shuffle(temp);
            for (int i = 0; i < Math.min(20, temp.size()); ++i) {
                builder.append(temp.get(i)).append("\n");
            }
            builder.append("If you want to support the mod, checkout https://patreon.com/jaredlll08?s=crtmod").append("\n");
            CraftTweakerAPI.getLogger().logInfo(builder.toString());
        }
        final IScriptProvider cascaded = new ScriptProviderCascade(new IScriptProvider[] { this.scriptsGlobal });
        CrafttweakerImplementationAPI.setScriptProvider(cascaded);
        CraftTweakerAPI.tweaker.getOrCreateLoader("preinit").setMainName("preinit");
        CraftTweakerAPI.tweaker.loadScript(false, "preinit");
    }
    
    @Mod.EventHandler
    public void onPostInit(final FMLPostInitializationEvent ev) {
        MinecraftForge.EVENT_BUS.post((Event)new ActionApplyEvent.Pre());
        MCRecipeManager.refreshRecipes();
        this.applyActions(Collections.singletonList(MCRecipeManager.actionRemoveRecipesNoIngredients), "Applying remove recipes without ingredients action", "Failed to apply remove recipes without ingredient action");
        this.applyActions(MCRecipeManager.recipesToRemove, "Applying remove recipe actions", "Failed to apply remove recipe actions");
        MCRecipeManager.refreshRecipes();
        if (MCRecipeManager.ActionReplaceAllOccurences.INSTANCE.hasSubAction()) {
            MCRecipeManager.ActionReplaceAllOccurences.INSTANCE.describeSubActions();
            final List<ICraftingRecipe> recipes = CraftTweakerAPI.recipes.getAll();
            final ProgressManager.ProgressBar progressBar = ProgressManager.push("Applying replace all occurences action", recipes.size());
            for (final ICraftingRecipe recipe : recipes) {
                try {
                    progressBar.step(recipe.getFullResourceName());
                    MCRecipeManager.ActionReplaceAllOccurences.INSTANCE.setCurrentModifiedRecipe(recipe);
                    MCRecipeManager.ActionReplaceAllOccurences.INSTANCE.apply();
                }
                catch (final Exception e) {
                    CraftTweaker.LOG.catching((Throwable)e);
                    CraftTweakerAPI.logError("Failed to apply replace all occurences action at recipe " + recipe.getFullResourceName(), e);
                }
            }
            ProgressManager.pop(progressBar);
            MCRecipeManager.ActionReplaceAllOccurences.INSTANCE.removeOldRecipes();
        }
        this.applyActions(MCRecipeManager.recipesToAdd, "Applying add recipe actions", "Failed to apply add recipe actions");
        this.applyActions(MCFurnaceManager.recipesToRemove, "Applying remove furnace recipe actions", "Failed to apply remove furnace recipe actions");
        this.applyActions(MCFurnaceManager.recipesToAdd, "Applying add furnace recipe actions", "Failed to apply add furnace recipe actions");
        this.applyActions(CraftTweaker.LATE_ACTIONS, "Applying late actions", "Failed to apply late actions");
        MCRecipeManager.refreshRecipes();
        CraftTweaker.LATE_ACTIONS.clear();
        MCRecipeManager.ActionReplaceAllOccurences.INSTANCE.clear();
        MCRecipeManager.cleanUpRecipeList();
        MinecraftForge.EVENT_BUS.post((Event)new ActionApplyEvent.Post());
    }
    
    @Mod.EventHandler
    public void onFMLLoadComplete(final FMLLoadCompleteEvent event) {
        this.applyActions(MCBrewing.brewingActions, "Applying brewing recipe actions", "Failed to apply brewing recipe actions");
        MCBrewing.brewingActions.clear();
        CraftTweaker.PROXY.fixRecipeBook();
    }
    
    @Mod.EventHandler
    public void onInit(final FMLInitializationEvent ev) {
        CraftTweaker.PROXY.registerReloadListener();
    }
    
    @Mod.EventHandler
    public void onServerAboutToStart(final FMLServerAboutToStartEvent ev) {
        CraftTweaker.server = ev.getServer();
    }
    
    @Mod.EventHandler
    public void onServerStarting(final FMLServerStartingEvent ev) {
        CraftTweaker.server = ev.getServer();
        if (CraftTweakerPlatformUtils.isClient()) {
            CraftTweakerAPI.client = new MCClient();
        }
        final IScriptProvider cascaded = new ScriptProviderCascade(new IScriptProvider[] { this.scriptsGlobal });
        CrafttweakerImplementationAPI.setScriptProvider(cascaded);
        CrafttweakerImplementationAPI.onServerStart(new MCServer(ev.getServer()));
        CTChatCommand.register(ev);
    }
    
    @Mod.EventHandler
    public void onServerStopped(final FMLServerStoppedEvent ev) {
        CrafttweakerImplementationAPI.onServerStop();
        CrafttweakerImplementationAPI.setScriptProvider(this.scriptsGlobal);
        CraftTweaker.server = null;
    }
    
    public void applyActions(final List<? extends IAction> actions, final String applyingMessage, final String errorMessage) {
        if (!actions.isEmpty()) {
            final ProgressManager.ProgressBar progressBar = ProgressManager.push(applyingMessage, actions.size());
            actions.forEach(action -> {
                progressBar.step(action.describe());
                try {
                    CraftTweakerAPI.apply(action);
                }
                catch (final Exception e) {
                    CraftTweaker.LOG.catching((Throwable)e);
                    CraftTweakerAPI.logError(errorMessage + " at action " + action.describe(), e);
                }
                return;
            });
            ProgressManager.pop(progressBar);
        }
    }
    
    static {
        LOG = LogManager.getLogger("Crafttweaker");
        NETWORK = NetworkRegistry.INSTANCE.newSimpleChannel("crafttweaker");
        CraftTweaker.PATRON_LIST = new HashSet<String>();
        CraftTweaker.LATE_ACTIONS = new LinkedList<IAction>();
        int ID = 0;
        CraftTweaker.NETWORK.registerMessage((Class)MessageOpenBrowser.class, (Class)MessageOpenBrowser.class, ID++, Side.CLIENT);
        CraftTweaker.NETWORK.registerMessage((Class)MessageCopyClipboard.class, (Class)MessageCopyClipboard.class, ID, Side.CLIENT);
        CraftTweaker.alreadyChangedThePlayer = false;
    }
}
