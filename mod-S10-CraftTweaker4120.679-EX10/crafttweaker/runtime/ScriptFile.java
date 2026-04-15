// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.runtime;

import java.util.Collection;
import java.io.IOException;
import java.io.InputStream;
import java.io.File;
import crafttweaker.runtime.providers.ScriptIteratorZip;
import java.util.ArrayList;
import crafttweaker.api.network.NetworkSide;
import crafttweaker.preprocessor.IPreprocessor;
import java.util.List;

public class ScriptFile
{
    private IScriptIterator script;
    private List<IPreprocessor> affectingPreprocessors;
    private ITweaker tweaker;
    private int priority;
    private static final String[] LOADER_NAMES_DEFAULT;
    private String[] loaderNames;
    private boolean isExecutionBlocked;
    private boolean isParsingBlocked;
    private boolean isCompileBlocked;
    private boolean isDebugEnabled;
    private boolean ignoreBracketErrors;
    private boolean isSyntaxCommand;
    private NetworkSide networkSide;
    
    public ScriptFile(final ITweaker tweaker, final IScriptIterator script, final boolean isSyntaxCommand) {
        this.affectingPreprocessors = new ArrayList<IPreprocessor>();
        this.priority = 0;
        this.loaderNames = ScriptFile.LOADER_NAMES_DEFAULT;
        this.isExecutionBlocked = false;
        this.isParsingBlocked = false;
        this.isCompileBlocked = false;
        this.isDebugEnabled = false;
        this.ignoreBracketErrors = false;
        this.tweaker = tweaker;
        this.script = script;
        this.isSyntaxCommand = isSyntaxCommand;
    }
    
    public IScriptIterator getScript() {
        return this.script;
    }
    
    public String getGroupName() {
        return this.script.getGroupName();
    }
    
    public String getName() {
        return this.script.getName();
    }
    
    public String getEffectiveName() {
        if (this.script instanceof ScriptIteratorZip) {
            final ScriptIteratorZip scriptIterator = (ScriptIteratorZip)this.script;
            return this.getGroupName() + File.separator + scriptIterator.getCurrentName().replace('/', File.separatorChar);
        }
        return this.getGroupName();
    }
    
    public InputStream open() throws IOException {
        return this.script.open();
    }
    
    public boolean add(final IPreprocessor preprocessor) {
        return this.affectingPreprocessors.add(preprocessor);
    }
    
    public boolean addAll(final Collection<? extends IPreprocessor> c) {
        return this.affectingPreprocessors.addAll(c);
    }
    
    public List<IPreprocessor> getAffectingPreprocessors() {
        return this.affectingPreprocessors;
    }
    
    public int getPriority() {
        return this.priority;
    }
    
    public void setPriority(final int priority) {
        this.priority = priority;
    }
    
    public String[] getLoaderNames() {
        if (this.loaderNames.length == 0) {
            return ScriptFile.LOADER_NAMES_DEFAULT;
        }
        return this.loaderNames;
    }
    
    public void setLoaderNames(final String... loaderNames) {
        this.loaderNames = loaderNames;
    }
    
    @Deprecated
    public String getLoaderName() {
        return this.getLoaderNames()[0];
    }
    
    @Deprecated
    public void setLoaderName(final String loaderName) {
        this.loaderNames = new String[] { loaderName };
    }
    
    public ITweaker getTweaker() {
        return this.tweaker;
    }
    
    public boolean isExecutionBlocked() {
        return this.isExecutionBlocked;
    }
    
    public void setExecutionBlocked(final boolean executionBlocked) {
        this.isExecutionBlocked = executionBlocked;
    }
    
    public boolean isParsingBlocked() {
        return this.isParsingBlocked;
    }
    
    public void setParsingBlocked(final boolean parsingBlocked) {
        this.isParsingBlocked = parsingBlocked;
    }
    
    public boolean isCompileBlocked() {
        return this.isCompileBlocked;
    }
    
    public void setCompileBlocked(final boolean compileBlocked) {
        this.isCompileBlocked = compileBlocked;
    }
    
    public boolean isSyntaxCommand() {
        return this.isSyntaxCommand;
    }
    
    @Override
    public String toString() {
        return "{[" + this.priority + ":" + this.loaderNamesToString() + "]: " + this.getEffectiveName() + ((this.networkSide == null) ? "" : ("[Side: " + this.networkSide + "]")) + "}";
    }
    
    private String loaderNamesToString() {
        final StringBuilder builder = new StringBuilder();
        for (final String name : this.getLoaderNames()) {
            builder.append('|').append(name);
        }
        return builder.substring(1);
    }
    
    public String loaderNamesConcatCapitalized() {
        final StringBuilder builder = new StringBuilder();
        for (final String name : this.getLoaderNames()) {
            builder.append(capitalize(name));
        }
        return builder.toString();
    }
    
    private static String capitalize(final String in) {
        if (in == null || in.length() < 1) {
            return "";
        }
        return Character.toUpperCase(in.charAt(0)) + in.substring(1);
    }
    
    public boolean areBracketErrorsIgnored() {
        return this.ignoreBracketErrors;
    }
    
    public void setIgnoreBracketErrors(final boolean ignoreBracketErrors) {
        this.ignoreBracketErrors = ignoreBracketErrors;
    }
    
    public boolean isDebugEnabled() {
        return this.isDebugEnabled;
    }
    
    public void setDebugEnabled(final boolean debugEnabled) {
        this.isDebugEnabled = debugEnabled;
    }
    
    public void setNetworkSide(final NetworkSide networkSide) {
        this.networkSide = networkSide;
    }
    
    public boolean shouldBeLoadedOn(final NetworkSide proposedSide) {
        return this.networkSide == null || this.networkSide.equals(proposedSide);
    }
    
    static {
        LOADER_NAMES_DEFAULT = new String[] { "crafttweaker" };
    }
}
