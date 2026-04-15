// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.collection.immutable.StringOps;
import net.minecraftforge.fml.common.FMLCommonHandler;
import scala.math.Ordering;
import scala.runtime.BoxesRunTime;
import scala.runtime.BoxedUnit;
import scala.Function1;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import net.bdew.lib.Misc$;
import scala.collection.immutable.List;
import scala.collection.Seq;
import scala.Predef$;
import net.bdew.lib.BdLib$;
import java.io.File;

public final class RecipesHelper$
{
    public static final RecipesHelper$ MODULE$;
    
    static {
        new RecipesHelper$();
    }
    
    public void loadConfigs(final String modName, final String listResource, final File configDir, final String resBaseName, final RecipeLoader loader) {
        BdLib$.MODULE$.logInfo("Loading internal config files for mod %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { modName }));
        final List internals = Misc$.MODULE$.withAutoClose(new BufferedReader(new InputStreamReader(this.getClass().getResourceAsStream(listResource))), (scala.Function1<BufferedReader, List>)new RecipesHelper$$anonfun.RecipesHelper$$anonfun$1());
        final File overrideDir = new File(configDir, "overrides");
        if (overrideDir.exists()) {
            final BoxedUnit unit = BoxedUnit.UNIT;
        }
        else {
            BoxesRunTime.boxToBoolean(overrideDir.mkdir());
        }
        internals.foreach((Function1)new RecipesHelper$$anonfun$loadConfigs.RecipesHelper$$anonfun$loadConfigs$1(modName, resBaseName, loader, overrideDir));
        BdLib$.MODULE$.logInfo("Loading user config files for mod %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { modName }));
        Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])configDir.list()).sorted((Ordering)Ordering.Ordering$String$.MODULE$)).withFilter((Function1)new RecipesHelper$$anonfun$loadConfigs.RecipesHelper$$anonfun$loadConfigs$2()).foreach((Function1)new RecipesHelper$$anonfun$loadConfigs.RecipesHelper$$anonfun$loadConfigs$3(modName, configDir, loader));
        BdLib$.MODULE$.logInfo("Config loading for mod %s finished", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { modName }));
    }
    
    public void tryLoadConfig(final Reader reader, final String path, final String modName, final RecipeLoader loader) {
        BdLib$.MODULE$.logInfo("Loading config: %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { path }));
        try {
            try {
                loader.load(reader);
            }
            finally {
                final Throwable t;
                FMLCommonHandler.instance().raiseException(t, new StringOps(Predef$.MODULE$.augmentString("%s config loading failed in file %s: %s")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { modName, path, t.getMessage() })), true);
            }
        }
        finally {
            reader.close();
        }
        reader.close();
    }
    
    private RecipesHelper$() {
        MODULE$ = this;
    }
}
