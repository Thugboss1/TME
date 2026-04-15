// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.runtime;

import crafttweaker.util.IEventHandler;
import java.io.Reader;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import java.util.Map;
import java.util.Set;
import crafttweaker.zenscript.CrTGlobalEnvironment;
import java.util.Collections;
import stanhebben.zenscript.parser.ParseException;
import java.io.IOException;
import stanhebben.zenscript.ZenParsedFile;
import stanhebben.zenscript.ZenTokener;
import crafttweaker.runtime.events.CrTLoadingScriptEventPost;
import crafttweaker.preprocessor.CrTScriptLoadEvent;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.BufferedInputStream;
import crafttweaker.runtime.events.CrTLoadingScriptEventPre;
import stanhebben.zenscript.ZenModule;
import java.util.HashMap;
import crafttweaker.zenscript.GlobalRegistry;
import crafttweaker.zenscript.CrtStoringErrorLogger;
import java.util.HashSet;
import crafttweaker.runtime.events.CrTLoadingStartedEvent;
import crafttweaker.util.SuppressErrorFlag;
import java.util.Iterator;
import java.util.Comparator;
import crafttweaker.preprocessor.IPreprocessor;
import java.util.Collection;
import crafttweaker.socket.SingleError;
import crafttweaker.CraftTweakerAPI;
import java.util.ArrayList;
import crafttweaker.preprocessor.PreprocessorManager;
import crafttweaker.api.network.NetworkSide;
import crafttweaker.runtime.events.CrTScriptLoadingEvent;
import crafttweaker.runtime.events.CrTLoaderLoadingEvent;
import crafttweaker.util.EventList;
import crafttweaker.IAction;
import java.util.List;

public class CrTTweaker implements ITweaker
{
    private static final String defaultLoaderName = "crafttweaker";
    private static boolean DEBUG;
    private final List<IAction> actions;
    private final List<ScriptLoader> loaders;
    private final EventList<CrTLoaderLoadingEvent.Started> CRT_LOADING_STARTED_EVENT_EVENT_LIST;
    private final EventList<CrTLoaderLoadingEvent.Finished> CRT_LOADING_FINISHED_EVENT_EVENT_LIST;
    private final EventList<CrTLoaderLoadingEvent.Aborted> CRT_LOADING_ABORTED_EVENT_EVENT_LIST;
    private final EventList<CrTScriptLoadingEvent.Pre> CRT_LOADING_SCRIPT_PRE_EVENT_LIST;
    private final EventList<CrTScriptLoadingEvent.Post> CRT_LOADING_SCRIPT_POST_EVENT_LIST;
    private NetworkSide networkSide;
    private PreprocessorManager preprocessorManager;
    private IScriptProvider scriptProvider;
    
    public CrTTweaker() {
        this.actions = new ArrayList<IAction>();
        this.loaders = new ArrayList<ScriptLoader>();
        this.CRT_LOADING_STARTED_EVENT_EVENT_LIST = new EventList<CrTLoaderLoadingEvent.Started>();
        this.CRT_LOADING_FINISHED_EVENT_EVENT_LIST = new EventList<CrTLoaderLoadingEvent.Finished>();
        this.CRT_LOADING_ABORTED_EVENT_EVENT_LIST = new EventList<CrTLoaderLoadingEvent.Aborted>();
        this.CRT_LOADING_SCRIPT_PRE_EVENT_LIST = new EventList<CrTScriptLoadingEvent.Pre>();
        this.CRT_LOADING_SCRIPT_POST_EVENT_LIST = new EventList<CrTScriptLoadingEvent.Post>();
        this.networkSide = NetworkSide.INVALID_SIDE;
        PreprocessorManager.registerOwnPreprocessors(this.preprocessorManager = new PreprocessorManager());
    }
    
    @Override
    public void apply(final IAction action) {
        if (!action.validate()) {
            CraftTweakerAPI.logError("Action could not be applied", new UnsupportedOperationException(action.describeInvalid()));
            return;
        }
        final String describe = action.describe();
        if (describe != null && !describe.isEmpty()) {
            CraftTweakerAPI.logInfo(describe);
        }
        action.apply();
        this.actions.add(action);
    }
    
    @Override
    public void setScriptProvider(final IScriptProvider provider) {
        this.scriptProvider = provider;
    }
    
    @Override
    public void load() {
        this.loadScript(false, "crafttweaker");
    }
    
    @Override
    public boolean loadScript(final boolean isSyntaxCommand, final String loaderName) {
        return this.loadScript(isSyntaxCommand, loaderName, null, false);
    }
    
    private List<ScriptFile> loadPreprocessor(final boolean isSyntaxCommand) {
        final List<ScriptFile> scriptFiles = this.collectScriptFiles(isSyntaxCommand);
        for (final ScriptFile scriptFile : scriptFiles) {
            scriptFile.addAll(this.preprocessorManager.checkFileForPreprocessors(scriptFile));
        }
        scriptFiles.sort(PreprocessorManager.SCRIPT_FILE_COMPARATOR);
        return scriptFiles;
    }
    
    public boolean loadScript(final boolean isSyntaxCommand, final List<SingleError> parseExceptions, final boolean isLinter, final String... loaderNames) {
        return this.loadScript(isSyntaxCommand, this.getOrAddLoader(loaderNames).removeDelay(loaderNames), parseExceptions, isLinter);
    }
    
    public boolean loadScript(final boolean isSyntaxCommand, final String loaderName, final List<SingleError> parseExceptions, final boolean isLinter) {
        return this.loadScript(isSyntaxCommand, parseExceptions, isLinter, loaderName);
    }
    
    @Override
    public void loadScript(final boolean isSyntaxCommand, final ScriptLoader loader) {
        this.loadScript(isSyntaxCommand, loader, null, false);
    }
    
    private boolean loadScript(final boolean isSyntaxCommand, final ScriptLoader loader, final List<SingleError> parseExceptions, final boolean isLinter) {
        if (isSyntaxCommand) {
            CraftTweakerAPI.setSuppressErrorFlag(SuppressErrorFlag.FORCED);
        }
        if (loader == null) {
            CraftTweakerAPI.logError("Error when trying to load with a null loader");
            return false;
        }
        CraftTweakerAPI.logInfo("Loading scripts for loader with names " + loader.toString());
        if (loader.isLoaded() && !isSyntaxCommand) {
            CraftTweakerAPI.logDefault("Skipping loading for loader " + loader + " since it's already been loaded");
            return false;
        }
        if (loader.isDelayed() && !isSyntaxCommand) {
            CraftTweakerAPI.logDefault("Skipping loading for loader " + loader + " since its execution is being delayed by another mod.");
            return false;
        }
        if (loader.getLoaderStage() == ScriptLoader.LoaderStage.INVALIDATED) {
            CraftTweakerAPI.logWarning("Skipping loading for loader " + loader + " since it's become invalidated");
            return false;
        }
        loader.setLoaderStage(ScriptLoader.LoaderStage.LOADING);
        if (!isLinter) {
            this.CRT_LOADING_STARTED_EVENT_EVENT_LIST.publish(new CrTLoadingStartedEvent(loader, isSyntaxCommand, this.networkSide));
        }
        this.preprocessorManager.clean();
        final Set<String> executed = new HashSet<String>();
        boolean loadSuccessful = true;
        final List<ScriptFile> scriptFiles = this.loadPreprocessor(isSyntaxCommand);
        ((CrtStoringErrorLogger)GlobalRegistry.getErrors()).clear();
        final Map<String, byte[]> classes = new HashMap<String, byte[]>();
        final IEnvironmentGlobal environmentGlobal = GlobalRegistry.makeGlobalEnvironment(classes, loader.getMainName());
        final long totalTime = System.currentTimeMillis();
        for (final ScriptFile scriptFile : scriptFiles) {
            final String loaderName = loader.getMainName();
            if (!loader.canExecute(scriptFile.getLoaderNames())) {
                if (isSyntaxCommand) {
                    continue;
                }
                CraftTweakerAPI.logDefault(this.getTweakerDescriptor(loaderName) + ": Skipping file " + scriptFile + " as we are currently loading with a different loader");
            }
            else {
                environmentGlobal.getClassNameGenerator().setPrefix(scriptFile.loaderNamesConcatCapitalized());
                if (!scriptFile.shouldBeLoadedOn(this.networkSide)) {
                    CraftTweakerAPI.logDefault(this.getTweakerDescriptor(loaderName) + ": Skipping file " + scriptFile + " as we are on the wrong side of the Network");
                }
                else {
                    if (executed.contains(scriptFile.getEffectiveName())) {
                        continue;
                    }
                    executed.add(scriptFile.getEffectiveName());
                    CraftTweakerAPI.logDefault(this.getTweakerDescriptor(loaderName) + ": Loading Script: " + scriptFile);
                    ZenParsedFile zenParsedFile = null;
                    final String filename = scriptFile.getEffectiveName();
                    final String className = ZenModule.extractClassName(filename);
                    if (!isLinter) {
                        this.CRT_LOADING_SCRIPT_PRE_EVENT_LIST.publish(new CrTLoadingScriptEventPre(filename));
                    }
                    ZenTokener parser = null;
                    try (final Reader reader = new InputStreamReader(new BufferedInputStream(scriptFile.open()), StandardCharsets.UTF_8)) {
                        this.preprocessorManager.postLoadEvent(new CrTScriptLoadEvent(scriptFile));
                        if (scriptFile.isParsingBlocked()) {
                            if (!isLinter) {
                                this.CRT_LOADING_SCRIPT_POST_EVENT_LIST.publish(new CrTLoadingScriptEventPost(filename));
                            }
                            continue;
                        }
                        parser = new ZenTokener(reader, environmentGlobal.getEnvironment(), filename, scriptFile.areBracketErrorsIgnored());
                        zenParsedFile = new ZenParsedFile(filename, className, parser, environmentGlobal);
                    }
                    catch (final IOException ex) {
                        CraftTweakerAPI.logError(this.getTweakerDescriptor(loaderName) + ": Could not load script " + scriptFile + ": " + ex.getMessage());
                        loadSuccessful = false;
                    }
                    catch (final ParseException ex2) {
                        CraftTweakerAPI.logError(this.getTweakerDescriptor(loaderName) + ": Error parsing " + ex2.getFile().getFileName() + ":" + ex2.getLine() + " -- " + ex2.getExplanation());
                        loadSuccessful = false;
                        if (parseExceptions != null) {
                            parseExceptions.add(new SingleError(ex2.getFile().getFileName(), ex2.getLine(), ex2.getLineOffset(), ex2.getExplanation(), SingleError.Level.ERROR));
                        }
                    }
                    catch (final Exception ex3) {
                        CraftTweakerAPI.logError(this.getTweakerDescriptor(loaderName) + ": Error loading " + scriptFile + ": " + ex3.toString(), ex3);
                        if (parser != null && parseExceptions != null) {
                            parseExceptions.add(new SingleError(parser.getFile().getFileName(), parser.getLine(), parser.getLineOffset(), "Generic ERROR", SingleError.Level.ERROR));
                        }
                        loadSuccessful = false;
                    }
                    try {
                        if (zenParsedFile == null || scriptFile.isCompileBlocked() || !loadSuccessful) {
                            if (isLinter) {
                                continue;
                            }
                            this.CRT_LOADING_SCRIPT_POST_EVENT_LIST.publish(new CrTLoadingScriptEventPost(filename));
                            continue;
                        }
                        ZenModule.compileScripts(className, Collections.singletonList(zenParsedFile), environmentGlobal, scriptFile.isDebugEnabled() || CrTTweaker.DEBUG);
                        if (scriptFile.isExecutionBlocked() || isSyntaxCommand || isLinter) {
                            if (isLinter) {
                                continue;
                            }
                            this.CRT_LOADING_SCRIPT_POST_EVENT_LIST.publish(new CrTLoadingScriptEventPost(filename));
                            continue;
                        }
                        final ZenModule module = new ZenModule(classes, CraftTweakerAPI.class.getClassLoader());
                        final Runnable runnable = module.getMain();
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                    catch (final Throwable ex4) {
                        CraftTweakerAPI.logError("[" + loaderName + "]: Error executing " + scriptFile + ": " + ex4.getMessage(), ex4);
                    }
                    if (isLinter) {
                        continue;
                    }
                    this.CRT_LOADING_SCRIPT_POST_EVENT_LIST.publish(new CrTLoadingScriptEventPost(filename));
                }
            }
        }
        if (parseExceptions != null) {
            final CrtStoringErrorLogger logger = (CrtStoringErrorLogger)GlobalRegistry.getErrors();
            parseExceptions.addAll(logger.getErrors());
            final CrTGlobalEnvironment global = (CrTGlobalEnvironment)environmentGlobal;
            parseExceptions.addAll(global.getErrors());
        }
        loader.setLoaderStage(loadSuccessful ? ScriptLoader.LoaderStage.LOADED_SUCCESSFUL : ScriptLoader.LoaderStage.ERROR);
        if (!isLinter) {
            this.CRT_LOADING_FINISHED_EVENT_EVENT_LIST.publish(new CrTLoaderLoadingEvent.Finished(loader, this.networkSide, isSyntaxCommand));
        }
        CraftTweakerAPI.logDefault("Completed script loading in: " + (System.currentTimeMillis() - totalTime) + "ms");
        return loadSuccessful;
    }
    
    protected List<ScriptFile> collectScriptFiles(final boolean isSyntaxCommand) {
        final List<ScriptFile> fileList = new ArrayList<ScriptFile>();
        final HashSet<String> collected = new HashSet<String>();
        final Iterator<IScriptIterator> scripts = this.scriptProvider.getScripts();
        while (scripts.hasNext()) {
            final IScriptIterator script = scripts.next();
            if (!collected.contains(script.getGroupName())) {
                collected.add(script.getGroupName());
                while (script.next()) {
                    fileList.add(new ScriptFile(this, script.copyCurrent(), isSyntaxCommand));
                }
            }
        }
        return fileList;
    }
    
    private String getTweakerDescriptor(final String loaderName) {
        return "[" + loaderName + " | " + this.networkSide + "]";
    }
    
    @Override
    public List<IAction> getActions() {
        return this.actions;
    }
    
    @Override
    public void enableDebug() {
        CrTTweaker.DEBUG = true;
    }
    
    @Override
    public PreprocessorManager getPreprocessorManager() {
        return this.preprocessorManager;
    }
    
    @Override
    public NetworkSide getNetworkSide() {
        return this.networkSide;
    }
    
    @Override
    public void setNetworkSide(final NetworkSide networkSide) {
        this.networkSide = networkSide;
    }
    
    @Override
    public void registerLoadStartedEvent(final IEventHandler<CrTLoaderLoadingEvent.Started> eventHandler) {
        this.CRT_LOADING_STARTED_EVENT_EVENT_LIST.add(eventHandler);
    }
    
    @Override
    public void registerLoadFinishedEvent(final IEventHandler<CrTLoaderLoadingEvent.Finished> eventHandler) {
        this.CRT_LOADING_FINISHED_EVENT_EVENT_LIST.add(eventHandler);
    }
    
    @Override
    public void registerLoadAbortedEvent(final IEventHandler<CrTLoaderLoadingEvent.Aborted> eventHandler) {
        this.CRT_LOADING_ABORTED_EVENT_EVENT_LIST.add(eventHandler);
    }
    
    @Override
    public void registerScriptLoadPreEvent(final IEventHandler<CrTScriptLoadingEvent.Pre> eventHandler) {
        this.CRT_LOADING_SCRIPT_PRE_EVENT_LIST.add(eventHandler);
    }
    
    @Override
    public void registerScriptLoadPostEvent(final IEventHandler<CrTScriptLoadingEvent.Post> eventHandler) {
        this.CRT_LOADING_SCRIPT_POST_EVENT_LIST.add(eventHandler);
    }
    
    private ScriptLoader getLoader(final String... names) {
        for (final ScriptLoader loader : this.loaders) {
            if (loader.canExecute(names)) {
                return loader;
            }
        }
        return null;
    }
    
    private ScriptLoader getOrAddLoader(final String... names) {
        final ScriptLoader loader = this.getLoader(names);
        if (loader != null) {
            return loader;
        }
        return this.getOrCreateLoader(names);
    }
    
    @Override
    public List<ScriptLoader> getLoaders() {
        return this.loaders;
    }
    
    @Override
    public ScriptLoader getOrCreateLoader(final String... nameAndAliases) {
        final Iterator<ScriptLoader> it = this.loaders.iterator();
        ScriptLoader mergeLoader = null;
        while (it.hasNext()) {
            final ScriptLoader loader = it.next();
            if (loader.canExecute(nameAndAliases)) {
                loader.addAliases(nameAndAliases);
                if (mergeLoader == null) {
                    mergeLoader = loader;
                }
                else {
                    mergeLoader.addAliases((String[])loader.getNames().toArray(new String[0]));
                    mergeLoader.setMainName(loader.getMainName());
                    if (loader.getLoaderStage() != ScriptLoader.LoaderStage.NOT_LOADED && loader.getLoaderStage() != ScriptLoader.LoaderStage.INVALIDATED) {
                        mergeLoader.setLoaderStage(loader.getLoaderStage());
                    }
                    loader.setLoaderStage(ScriptLoader.LoaderStage.INVALIDATED);
                    it.remove();
                }
            }
        }
        if (mergeLoader == null) {
            mergeLoader = new ScriptLoader(nameAndAliases);
            this.loaders.add(mergeLoader);
        }
        CraftTweakerAPI.logDefault("Current loaders after merging: " + this.loaders);
        return mergeLoader;
    }
    
    public void resetLoaderStats() {
        for (final ScriptLoader loader : this.loaders) {
            loader.setLoaderStage(ScriptLoader.LoaderStage.NOT_LOADED);
        }
    }
    
    static {
        CrTTweaker.DEBUG = false;
    }
}
