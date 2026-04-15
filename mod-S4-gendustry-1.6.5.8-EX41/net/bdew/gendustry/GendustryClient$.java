// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry;

import net.bdew.gendustry.misc.GendustryCreativeTabs$;
import net.bdew.gendustry.misc.GeneticsCache$;
import net.bdew.gendustry.custom.BeeModelProvider$;
import net.bdew.gendustry.machines.apiary.upgrades.ItemApiaryUpgrade$;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.bdew.gendustry.model.ExtendedModelLoader$;
import net.bdew.gendustry.misc.ResourceListener$;

public final class GendustryClient$
{
    public static final GendustryClient$ MODULE$;
    
    static {
        new GendustryClient$();
    }
    
    public void preInit() {
        ResourceListener$.MODULE$.init();
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)ExtendedModelLoader$.MODULE$);
        ItemApiaryUpgrade$.MODULE$.registerUpgradeModels();
    }
    
    public void init() {
        ItemApiaryUpgrade$.MODULE$.registerItemModels();
        BeeModelProvider$.MODULE$.registerModelsManual();
    }
    
    public void postInit() {
        GeneticsCache$.MODULE$.load();
        GendustryCreativeTabs$.MODULE$.init();
    }
    
    private GendustryClient$() {
        MODULE$ = this;
    }
}
