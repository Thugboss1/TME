// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.network;

import net.bdew.lib.recipes.RecipeParser;
import scala.collection.immutable.List;
import net.bdew.lib.recipes.gencfg.GenericConfigLoader$class;
import net.bdew.lib.recipes.gencfg.CfgEntry;
import net.bdew.lib.recipes.ConfigStatement;
import net.bdew.lib.recipes.gencfg.ConfigSection;
import scala.collection.TraversableOnce;
import net.bdew.lib.recipes.RecipeLoader;
import net.bdew.lib.recipes.RecipesHelper$;
import scala.collection.mutable.StringBuilder;
import java.io.FileWriter;
import java.io.File;
import net.bdew.lib.BdLib$;
import net.bdew.lib.recipes.gencfg.GenericConfigLoader;

public final class NetworkSecurityLoader$
{
    public static final NetworkSecurityLoader$ MODULE$;
    private final GenericConfigLoader loader;
    
    static {
        new NetworkSecurityLoader$();
    }
    
    public GenericConfigLoader loader() {
        return this.loader;
    }
    
    public void loadConfigFiles() {
        if (!BdLib$.MODULE$.configDir().exists()) {
            BdLib$.MODULE$.configDir().mkdir();
            final String nl = System.getProperty("line.separator");
            final FileWriter f = new FileWriter(new File(BdLib$.MODULE$.configDir(), "readme.txt"));
            f.write(new StringBuilder().append((Object)"Any .cfg files in this directory will be loaded after the internal configuration, in alphabetic order").append((Object)nl).toString());
            f.write(new StringBuilder().append((Object)"Files in 'overrides' directory with matching names cab be used to override internal configuration").append((Object)nl).toString());
            f.close();
        }
        RecipesHelper$.MODULE$.loadConfigs("BdLib", "/assets/bdlib/config/files.lst", BdLib$.MODULE$.configDir(), "/assets/bdlib/config/", (RecipeLoader)this.loader());
        final ConfigSection section = NetworkSecurity$.MODULE$.getSection("messageWhitelist");
        SerializedMessageCodec$.MODULE$.validClassPrefixes().$plus$plus$eq((TraversableOnce)section.getStringList("prefix"));
        SerializedMessageCodec$.MODULE$.validClasses().$plus$plus$eq((TraversableOnce)section.getStringList("exact"));
        SerializedMessageCodec$.MODULE$.enforceFilter_$eq(section.getBoolean("enforce"));
        SerializedMessageCodec$.MODULE$.validClassCache().clear();
    }
    
    private NetworkSecurityLoader$() {
        MODULE$ = this;
        this.loader = new GenericConfigLoader() {
            private final ConfigSection cfgStore;
            
            @Override
            public void processConfigStatement(final ConfigSection section, final CfgEntry s) {
                GenericConfigLoader$class.processConfigStatement(this, section, s);
            }
            
            @Override
            public void processConfigBlock(final ConfigSection view, final List<CfgEntry> block) {
                GenericConfigLoader$class.processConfigBlock(this, view, block);
            }
            
            @Override
            public void processConfigStatement(final ConfigStatement s) {
                GenericConfigLoader$class.processConfigStatement(this, s);
            }
            
            @Override
            public ConfigSection cfgStore() {
                return this.cfgStore;
            }
            
            @Override
            public RecipeParser newParser() {
                return (RecipeParser)new NetworkSecurityLoader$$anon$2$$anon.NetworkSecurityLoader$$anon$2$$anon$1(this);
            }
            
            {
                GenericConfigLoader$class.$init$(this);
                this.cfgStore = NetworkSecurity$.MODULE$;
            }
        };
    }
}
