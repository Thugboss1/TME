// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.apiary.upgrades;

import scala.collection.mutable.Map$;
import scala.Function1;
import net.bdew.lib.recipes.gencfg.ConfigSection;
import java.util.Locale;
import net.bdew.gendustry.config.Tuning$;
import scala.collection.Seq;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import scala.sys.package$;
import scala.MatchError;
import net.bdew.gendustry.config.loader.EntryModifierDiv;
import net.bdew.gendustry.config.loader.EntryModifierMul;
import net.bdew.gendustry.config.loader.EntryModifierSub;
import net.bdew.gendustry.config.loader.EntryModifierAdd;
import scala.runtime.BoxedUnit;
import net.bdew.gendustry.api.ApiaryModifiers;
import scala.Function2;
import net.bdew.gendustry.config.loader.EntryModifier;
import scala.collection.mutable.Map;

public final class Upgrades$
{
    public static final Upgrades$ MODULE$;
    private final Map<Object, Upgrades.Upgrade> map;
    
    static {
        new Upgrades$();
    }
    
    public Map<Object, Upgrades.Upgrade> map() {
        return this.map;
    }
    
    public Function2<ApiaryModifiers, Object, BoxedUnit> makeNumMod(final String upg, final String n, final EntryModifier e) {
        Object o;
        if (e instanceof EntryModifierAdd) {
            final float v = ((EntryModifierAdd)e).v();
            o = new Upgrades$$anonfun.Upgrades$$anonfun$1(v);
        }
        else if (e instanceof EntryModifierSub) {
            final float v2 = ((EntryModifierSub)e).v();
            o = new Upgrades$$anonfun.Upgrades$$anonfun$2(v2);
        }
        else if (e instanceof EntryModifierMul) {
            final float v3 = ((EntryModifierMul)e).v();
            o = new Upgrades$$anonfun.Upgrades$$anonfun$3(v3);
        }
        else {
            if (!(e instanceof EntryModifierDiv)) {
                throw new MatchError((Object)e);
            }
            final float v4 = ((EntryModifierDiv)e).v();
            o = new Upgrades$$anonfun.Upgrades$$anonfun$4(v4);
        }
        final Function2 calc = (Function2)o;
        Object o2;
        if ("lifespan".equals(n)) {
            o2 = new Upgrades$$anonfun$makeNumMod.Upgrades$$anonfun$makeNumMod$1(calc);
        }
        else if ("territory".equals(n)) {
            o2 = new Upgrades$$anonfun$makeNumMod.Upgrades$$anonfun$makeNumMod$2(calc);
        }
        else if ("mutation".equals(n)) {
            o2 = new Upgrades$$anonfun$makeNumMod.Upgrades$$anonfun$makeNumMod$3(calc);
        }
        else if ("production".equals(n)) {
            o2 = new Upgrades$$anonfun$makeNumMod.Upgrades$$anonfun$makeNumMod$4(calc);
        }
        else if ("flowering".equals(n)) {
            o2 = new Upgrades$$anonfun$makeNumMod.Upgrades$$anonfun$makeNumMod$5(calc);
        }
        else if ("geneticDecay".equals(n)) {
            o2 = new Upgrades$$anonfun$makeNumMod.Upgrades$$anonfun$makeNumMod$6(calc);
        }
        else if ("energy".equals(n)) {
            o2 = new Upgrades$$anonfun$makeNumMod.Upgrades$$anonfun$makeNumMod$7(calc);
        }
        else if ("temperature".equals(n)) {
            o2 = new Upgrades$$anonfun$makeNumMod.Upgrades$$anonfun$makeNumMod$8(calc);
        }
        else {
            if (!"humidity".equals(n)) {
                throw package$.MODULE$.error(new StringOps(Predef$.MODULE$.augmentString("Unknown numeric upgrade modifier '%s' in upgrade '%s'")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { n, upg })));
            }
            o2 = new Upgrades$$anonfun$makeNumMod.Upgrades$$anonfun$makeNumMod$9(calc);
        }
        return (Function2<ApiaryModifiers, Object, BoxedUnit>)o2;
    }
    
    public boolean str2bool(final String s) {
        return Tuning$.MODULE$.trueVals().contains((Object)s.toLowerCase(Locale.US));
    }
    
    public Function2<ApiaryModifiers, Object, BoxedUnit> makeStrMod(final String upg, final String n, final String v) {
        Object o;
        if ("sealed".equals(n)) {
            o = new Upgrades$$anonfun$makeStrMod.Upgrades$$anonfun$makeStrMod$1(v);
        }
        else if ("selfLighted".equals(n)) {
            o = new Upgrades$$anonfun$makeStrMod.Upgrades$$anonfun$makeStrMod$2(v);
        }
        else if ("sunlightSimulated".equals(n)) {
            o = new Upgrades$$anonfun$makeStrMod.Upgrades$$anonfun$makeStrMod$3(v);
        }
        else if ("automated".equals(n)) {
            o = new Upgrades$$anonfun$makeStrMod.Upgrades$$anonfun$makeStrMod$4(v);
        }
        else if ("collectingPollen".equals(n)) {
            o = new Upgrades$$anonfun$makeStrMod.Upgrades$$anonfun$makeStrMod$5(v);
        }
        else {
            if (!"biomeOverride".equals(n)) {
                throw package$.MODULE$.error(new StringOps(Predef$.MODULE$.augmentString("Unknown string upgrade modifier '%s' in upgrade '%s'")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { n, upg })));
            }
            o = new Upgrades$$anonfun$makeStrMod.Upgrades$$anonfun$makeStrMod$6(v);
        }
        return (Function2<ApiaryModifiers, Object, BoxedUnit>)o;
    }
    
    public void init() {
        Tuning$.MODULE$.getSection("Upgrades").filterType((Class)ConfigSection.class).withFilter((Function1)new Upgrades$$anonfun$init.Upgrades$$anonfun$init$1()).foreach((Function1)new Upgrades$$anonfun$init.Upgrades$$anonfun$init$2());
    }
    
    private Upgrades$() {
        MODULE$ = this;
        this.map = (Map<Object, Upgrades.Upgrade>)Map$.MODULE$.empty();
    }
}
