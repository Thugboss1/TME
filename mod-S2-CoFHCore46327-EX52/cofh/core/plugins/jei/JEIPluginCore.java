// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.plugins.jei;

import mezz.jei.api.gui.IAdvancedGuiHandler;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class JEIPluginCore implements IModPlugin
{
    public void register(final IModRegistry registry) {
        registry.addAdvancedGuiHandlers(new IAdvancedGuiHandler[] { (IAdvancedGuiHandler)new SlotMover() });
    }
}
