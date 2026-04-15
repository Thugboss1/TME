// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import java.net.URL;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import java.io.FileReader;
import scala.collection.Seq;
import net.bdew.lib.Misc$;
import scala.Predef$;
import java.io.Reader;
import net.bdew.lib.recipes.RecipeLoader;
import net.bdew.lib.recipes.RecipesHelper$;
import scala.collection.mutable.StringBuilder;
import java.io.FileWriter;
import java.io.File;
import net.bdew.gendustry.Gendustry$;
import net.bdew.gendustry.api.IConfigLoader;

public final class TuningLoader$ implements IConfigLoader
{
    public static final TuningLoader$ MODULE$;
    private final Loader loader;
    
    static {
        new TuningLoader$();
    }
    
    public Loader loader() {
        return this.loader;
    }
    
    public void loadDelayed() {
        this.loader().processRecipeStatements();
    }
    
    public void loadConfigFiles() {
        if (!Gendustry$.MODULE$.configDir().exists()) {
            Gendustry$.MODULE$.configDir().mkdir();
            final String nl = System.getProperty("line.separator");
            final FileWriter f = new FileWriter(new File(Gendustry$.MODULE$.configDir(), "readme.txt"));
            f.write(new StringBuilder().append((Object)"Any .cfg files in this directory will be loaded after the internal configuration, in alphabetic order").append((Object)nl).toString());
            f.write(new StringBuilder().append((Object)"Files in 'overrides' directory with matching names cab be used to override internal configuration").append((Object)nl).toString());
            f.close();
        }
        RecipesHelper$.MODULE$.loadConfigs("Gendustry", "/assets/gendustry/config/files.lst", Gendustry$.MODULE$.configDir(), "/assets/gendustry/config/", (RecipeLoader)this.loader());
    }
    
    @Override
    public boolean loadConfig(final Reader reader) {
        Gendustry$.MODULE$.logInfo("Loading config submitted by mod %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { Misc$.MODULE$.getActiveModId() }));
        boolean b = false;
        try {
            this.loader().load(reader);
            true;
        }
        finally {
            final Throwable t;
            Gendustry$.MODULE$.logErrorException("Error loading config submitted by mod %s", t, (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { Misc$.MODULE$.getActiveModId() }));
            b = false;
        }
        return b;
    }
    
    @Override
    public boolean loadConfig(final File file) {
        Gendustry$.MODULE$.logInfo("Loading config %s submitted by mod %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { file.getAbsolutePath(), Misc$.MODULE$.getActiveModId() }));
        boolean b = false;
        try {
            BoxesRunTime.unboxToBoolean(Misc$.MODULE$.withAutoClose((AutoCloseable)new FileReader(file), (Function1)new TuningLoader$$anonfun$loadConfig.TuningLoader$$anonfun$loadConfig$1()));
        }
        finally {
            final Throwable t;
            Gendustry$.MODULE$.logErrorException("Error loading config %s submitted by mod %s", t, (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { file.getAbsolutePath(), Misc$.MODULE$.getActiveModId() }));
            b = false;
        }
        return b;
    }
    
    @Override
    public boolean loadConfig(final String resourceName) {
        final URL res = this.getClass().getResource(resourceName);
        if (res == null) {
            Gendustry$.MODULE$.logError("Unable to load resource %s submitted by mod %s - resource not found", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { resourceName, Misc$.MODULE$.getActiveModId() }));
            return false;
        }
        Gendustry$.MODULE$.logInfo("Loading config %s submitted by mod %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { res.toString(), Misc$.MODULE$.getActiveModId() }));
        boolean b = false;
        try {
            BoxesRunTime.unboxToBoolean(Misc$.MODULE$.withAutoClose((AutoCloseable)this.getClass().getResourceAsStream(resourceName), (Function1)new TuningLoader$$anonfun$loadConfig.TuningLoader$$anonfun$loadConfig$2()));
        }
        finally {
            final Throwable t;
            Gendustry$.MODULE$.logErrorException("Error loading config %s submitted by mod %s", t, (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { this.getClass().getResource(resourceName).toString(), Misc$.MODULE$.getActiveModId() }));
            b = false;
        }
        return b;
    }
    
    private TuningLoader$() {
        MODULE$ = this;
        this.loader = new Loader();
    }
}
