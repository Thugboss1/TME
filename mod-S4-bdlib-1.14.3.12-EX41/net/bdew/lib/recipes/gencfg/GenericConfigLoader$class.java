// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes.gencfg;

import net.bdew.lib.recipes.ConfigStatement;
import scala.Function1;
import scala.collection.immutable.List;
import scala.runtime.BoxedUnit;
import scala.collection.Seq;
import scala.Predef$;
import net.bdew.lib.BdLib$;

public abstract class GenericConfigLoader$class
{
    public static void processConfigStatement(final GenericConfigLoader $this, final ConfigSection section, final CfgEntry s) {
        if (s instanceof CfgVal) {
            final CfgVal cfgVal = (CfgVal)s;
            final String id = cfgVal.id();
            final ConfigEntry v = cfgVal.value();
            BdLib$.MODULE$.logDebug("Config: %s%s = %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { section.pfx(), id, v }));
            section.set(id, v);
            final BoxedUnit unit = BoxedUnit.UNIT;
        }
        else if (s instanceof CfgSection) {
            final CfgSection cfgSection = (CfgSection)s;
            final String id2 = cfgSection.id();
            final List st = cfgSection.vals();
            $this.processConfigBlock(section.getOrAddSection(id2), (List<CfgEntry>)st);
            final BoxedUnit unit2 = BoxedUnit.UNIT;
        }
        else {
            BdLib$.MODULE$.logError("Can't process %s - this is a programing bug!", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { s }));
            final BoxedUnit unit3 = BoxedUnit.UNIT;
        }
    }
    
    public static void processConfigBlock(final GenericConfigLoader $this, final ConfigSection view, final List block) {
        block.foreach((Function1)new GenericConfigLoader$$anonfun$processConfigBlock.GenericConfigLoader$$anonfun$processConfigBlock$1($this, view));
    }
    
    public static void processConfigStatement(final GenericConfigLoader $this, final ConfigStatement s) {
        if (s instanceof CsCfgSection) {
            final CsCfgSection csCfgSection = (CsCfgSection)s;
            final String id = csCfgSection.id();
            final List st = csCfgSection.vals();
            $this.processConfigBlock($this.cfgStore().getOrAddSection(id), (List<CfgEntry>)st);
            final BoxedUnit unit = BoxedUnit.UNIT;
        }
        else {
            $this.net$bdew$lib$recipes$gencfg$GenericConfigLoader$$super$processConfigStatement(s);
            final BoxedUnit unit2 = BoxedUnit.UNIT;
        }
    }
    
    public static void $init$(final GenericConfigLoader $this) {
    }
}
