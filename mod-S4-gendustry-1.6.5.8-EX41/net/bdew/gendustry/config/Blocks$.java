// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config;

import scala.collection.Seq;
import scala.Predef$;
import net.bdew.gendustry.Gendustry$;
import net.minecraft.creativetab.CreativeTabs;
import net.bdew.gendustry.misc.GendustryCreativeTabs$;
import net.bdew.lib.config.BlockManager;

public final class Blocks$ extends BlockManager
{
    public static final Blocks$ MODULE$;
    
    static {
        new Blocks$();
    }
    
    private Blocks$() {
        super((CreativeTabs)GendustryCreativeTabs$.MODULE$.main());
        MODULE$ = this;
        Gendustry$.MODULE$.logInfo("Blocks loaded", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
    }
}
