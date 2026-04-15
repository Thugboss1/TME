// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.config;

import java.util.Iterator;
import net.minecraftforge.common.config.ConfigElement;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import java.util.ArrayList;
import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class ModConfigGui extends GuiConfig
{
    public ModConfigGui(final GuiScreen parent) {
        super(parent, (List)getConfigElements(), "storagedrawers", false, false, "Storage Drawers Configuration");
    }
    
    private static List<IConfigElement> getConfigElements() {
        final List<IConfigElement> list = new ArrayList<IConfigElement>();
        for (final ConfigManager.ConfigSection section : StorageDrawers.config.sections) {
            list.add((IConfigElement)new ConfigElement(section.getCategory()));
        }
        return list;
    }
}
