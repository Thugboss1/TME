// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.cfg.gui;

import net.minecraftforge.common.config.ConfigElement;
import java.util.ArrayList;
import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.Iterator;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import java.io.File;
import java.util.List;
import net.minecraftforge.common.config.Configuration;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class HCConfigGui extends GuiConfig
{
    public HCConfigGui(final GuiScreen prev, final Configuration cfg, final String modid) {
        super(prev, (List)getElements(cfg), modid, allRequireWorldRestart(cfg), allRequireMcRestart(cfg), getAbridgedConfigPath(cfg.toString()));
        final ModContainer mc = getContainerByID(modid);
        this.title = "Config GUI for " + ((mc != null) ? mc.getName() : "Unknown mod");
        final File configs = new File("config");
        final File c = new File(cfg.toString());
        this.titleLine2 = c.getAbsolutePath().substring(configs.getAbsolutePath().length() + 1);
    }
    
    public static ModContainer getContainerByID(final String modid) {
        for (final ModContainer mc : Loader.instance().getActiveModList()) {
            if (mc.getModId().equals(modid)) {
                return mc;
            }
        }
        return null;
    }
    
    public static boolean allRequireWorldRestart(final Configuration cfg) {
        for (final String cat : cfg.getCategoryNames()) {
            if (!cfg.getCategory(cat).requiresWorldRestart()) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean allRequireMcRestart(final Configuration cfg) {
        for (final String cat : cfg.getCategoryNames()) {
            if (!cfg.getCategory(cat).requiresMcRestart()) {
                return false;
            }
        }
        return true;
    }
    
    public static List<IConfigElement> getElements(final Configuration cfg) {
        final List<IConfigElement> a = new ArrayList<IConfigElement>();
        for (final String cat : cfg.getCategoryNames()) {
            a.add((IConfigElement)new ConfigElement(cfg.getCategory(cat)));
        }
        return a;
    }
}
