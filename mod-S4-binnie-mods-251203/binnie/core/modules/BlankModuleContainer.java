// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.modules;

import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import forestry.api.modules.IModuleContainer;
import forestry.api.core.ForestryAPI;
import binnie.core.AbstractMod;

public abstract class BlankModuleContainer extends AbstractMod
{
    protected final ModuleContainer container;
    
    public BlankModuleContainer() {
        this.container = new ModuleContainer(this.getModId(), this::isAvailable);
        ForestryAPI.moduleManager.registerContainers(new IModuleContainer[] { (IModuleContainer)this.container });
    }
    
    @Override
    protected void preInitModules(final FMLPreInitializationEvent event) {
        this.container.runPreInit(event);
    }
    
    @Override
    public void init(final FMLInitializationEvent event) {
        super.init(event);
        this.container.runInit(event);
    }
    
    @Override
    public void postInit(final FMLPostInitializationEvent event) {
        super.postInit(event);
        this.container.runPostInit(event);
    }
}
