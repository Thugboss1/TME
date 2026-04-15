// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.misc;

import net.minecraft.client.resources.Language;
import scala.math.Ordering;
import net.minecraft.client.resources.IResourceManager;
import scala.Function1;
import java.io.FileInputStream;
import net.bdew.lib.Misc$;
import java.io.File;
import scala.collection.Seq;
import scala.Predef$;
import net.bdew.gendustry.Gendustry$;
import net.bdew.lib.Client$;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;

public final class ResourceListener$ implements IResourceManagerReloadListener
{
    public static final ResourceListener$ MODULE$;
    
    static {
        new ResourceListener$();
    }
    
    public void init() {
        ((IReloadableResourceManager)Client$.MODULE$.minecraft().func_110442_L()).func_110542_a((IResourceManagerReloadListener)this);
        Gendustry$.MODULE$.logInfo("Registered reload listener", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
    }
    
    public void loadLangFile(final String fileName) {
        final File langFile = new File(Gendustry$.MODULE$.configDir(), fileName);
        Gendustry$.MODULE$.logInfo("Loading language file %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { langFile.getCanonicalPath() }));
        Misc$.MODULE$.withAutoClose((AutoCloseable)new FileInputStream(langFile), (Function1)new ResourceListener$$anonfun$loadLangFile.ResourceListener$$anonfun$loadLangFile$1());
    }
    
    public void func_110549_a(final IResourceManager rm) {
        final Language newLang = Client$.MODULE$.minecraft().func_135016_M().func_135041_c();
        Gendustry$.MODULE$.logInfo("Resource manager reload, new language: %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { newLang.func_135034_a() }));
        final String[] configFiles = (String[])Predef$.MODULE$.refArrayOps((Object[])Gendustry$.MODULE$.configDir().list()).sorted((Ordering)Ordering.Ordering$String$.MODULE$);
        Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])configFiles).filter((Function1)new ResourceListener$$anonfun$onResourceManagerReload.ResourceListener$$anonfun$onResourceManagerReload$1())).foreach((Function1)new ResourceListener$$anonfun$onResourceManagerReload.ResourceListener$$anonfun$onResourceManagerReload$2());
        final String func_135034_a = newLang.func_135034_a();
        final String s = "en_US";
        if (func_135034_a == null) {
            if (s == null) {
                return;
            }
        }
        else if (func_135034_a.equals(s)) {
            return;
        }
        Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])configFiles).filter((Function1)new ResourceListener$$anonfun$onResourceManagerReload.ResourceListener$$anonfun$onResourceManagerReload$3(newLang))).foreach((Function1)new ResourceListener$$anonfun$onResourceManagerReload.ResourceListener$$anonfun$onResourceManagerReload$4());
    }
    
    private ResourceListener$() {
        MODULE$ = this;
    }
}
