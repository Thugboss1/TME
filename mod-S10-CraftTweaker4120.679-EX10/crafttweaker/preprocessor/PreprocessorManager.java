// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.preprocessor;

import java.io.Serializable;
import java.util.Comparator;
import crafttweaker.util.IEventHandler;
import java.util.Iterator;
import java.util.Map;
import java.io.IOException;
import crafttweaker.CraftTweakerAPI;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import crafttweaker.runtime.ScriptFile;
import java.util.List;
import java.util.HashMap;
import crafttweaker.util.EventList;

public class PreprocessorManager
{
    public static final ScriptFileComparator SCRIPT_FILE_COMPARATOR;
    private final EventList<CrTScriptLoadEvent> SCRIPT_LOAD_EVENT_EVENT_LIST;
    private HashMap<String, PreprocessorFactory<?>> registeredPreprocessorActions;
    public HashMap<String, List<IPreprocessor>> preprocessorActionsPerFile;
    
    public PreprocessorManager() {
        this.SCRIPT_LOAD_EVENT_EVENT_LIST = new EventList<CrTScriptLoadEvent>();
        this.registeredPreprocessorActions = new HashMap<String, PreprocessorFactory<?>>();
        this.preprocessorActionsPerFile = new HashMap<String, List<IPreprocessor>>();
    }
    
    public void registerPreprocessorAction(final String name, final PreprocessorFactory<?> preprocessorFactory) {
        this.registeredPreprocessorActions.put(name, preprocessorFactory);
    }
    
    public void clean() {
        this.preprocessorActionsPerFile.clear();
    }
    
    private IPreprocessor checkLine(final ScriptFile scriptFile, final String line, final int lineIndex) {
        String s = line.trim();
        if (s.toCharArray().length > 0 && s.toCharArray()[0] == '#') {
            s = s.substring(1);
            final String[] splits = s.split(" ");
            if (splits.length > 0) {
                final PreprocessorFactory<?> preprocessorFactory = this.registeredPreprocessorActions.get(splits[0]);
                if (preprocessorFactory != null) {
                    final IPreprocessor preprocessor = (IPreprocessor)preprocessorFactory.createPreprocessor(scriptFile.getName(), line, lineIndex);
                    preprocessor.executeActionOnFind(scriptFile);
                    this.addPreprocessorToFileMap(scriptFile.getName(), preprocessor);
                    return preprocessor;
                }
            }
        }
        return null;
    }
    
    private void addPreprocessorToFileMap(final String filename, final IPreprocessor preprocessor) {
        if (this.preprocessorActionsPerFile.containsKey(filename)) {
            this.preprocessorActionsPerFile.get(filename).add(preprocessor);
        }
        else {
            final List<IPreprocessor> l = new ArrayList<IPreprocessor>();
            l.add(preprocessor);
            this.preprocessorActionsPerFile.put(filename, l);
        }
    }
    
    public List<IPreprocessor> checkFileForPreprocessors(final ScriptFile scriptFile) {
        final List<IPreprocessor> preprocessorList = new ArrayList<IPreprocessor>();
        final String filename = scriptFile.getName();
        try {
            final BufferedReader reader = new BufferedReader(new InputStreamReader(scriptFile.open(), "UTF-8"));
            int lineIndex = -1;
            String line;
            while ((line = reader.readLine()) != null) {
                ++lineIndex;
                final IPreprocessor preprocessor = this.checkLine(scriptFile, line, lineIndex);
                if (preprocessor != null) {
                    preprocessorList.add(preprocessor);
                }
            }
            reader.close();
        }
        catch (final IOException e) {
            CraftTweakerAPI.logError("Could not read preprocessor functions in " + filename);
            e.printStackTrace();
        }
        this.executePostActions(scriptFile);
        return preprocessorList;
    }
    
    private void executePostActions(final ScriptFile scriptFile) {
        for (final Map.Entry<String, List<IPreprocessor>> stringListEntry : this.preprocessorActionsPerFile.entrySet()) {
            for (final IPreprocessor preprocessor : stringListEntry.getValue()) {
                preprocessor.executeActionOnFinish(scriptFile);
            }
        }
    }
    
    public static void registerOwnPreprocessors(final PreprocessorManager manager) {
        manager.registerPreprocessorAction("debug", DebugPreprocessor::new);
        manager.registerPreprocessorAction("ignoreBracketErrors", IgnoreBracketErrorPreprocessor::new);
        manager.registerPreprocessorAction("norun", NoRunPreprocessor::new);
        manager.registerPreprocessorAction("loader", LoaderPreprocessor::new);
        manager.registerPreprocessorAction("priority", PriorityPreprocessor::new);
        manager.registerPreprocessorAction("ikwid", IKWIDPreprocessor::new);
        manager.registerPreprocessorAction("profile", ProfilePreprocessor::new);
        manager.registerPreprocessorAction("disable_search_tree", SearchTreePreprocessor::new);
        manager.registerPreprocessorAction("nowarn", NoWarnPreprocessor::new);
        manager.registerPreprocessorAction("sideonly", SideOnlyPreprocessor::new);
    }
    
    public void registerLoadEventHandler(final IEventHandler<CrTScriptLoadEvent> handler) {
        this.SCRIPT_LOAD_EVENT_EVENT_LIST.add(handler);
    }
    
    public void postLoadEvent(final CrTScriptLoadEvent event) {
        this.SCRIPT_LOAD_EVENT_EVENT_LIST.publish(event);
    }
    
    static {
        SCRIPT_FILE_COMPARATOR = new ScriptFileComparator();
    }
    
    public static class ScriptFileComparator implements Comparator<ScriptFile>, Serializable
    {
        private static final long serialVersionUID = -4445491840364336642L;
        
        @Override
        public int compare(final ScriptFile o1, final ScriptFile o2) {
            final int compare = Integer.compare(o2.getPriority(), o1.getPriority());
            return (compare == 0) ? o1.getGroupName().compareToIgnoreCase(o2.getGroupName()) : compare;
        }
    }
}
