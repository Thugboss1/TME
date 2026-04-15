// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.integration;

import javax.annotation.Nullable;
import net.minecraft.client.gui.GuiScreen;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Optional;
import com.brandon3055.projectintelligence.api.PiAPI;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.common.Loader;

public class PIHelper
{
    public static boolean isInstalled() {
        return Loader.isModLoaded("projectintelligence");
    }
    
    @Optional.Method(modid = "projectintelligence")
    public static KeyBinding getETGuiKey() {
        return PiAPI.getETGuiKey();
    }
    
    @Optional.Method(modid = "projectintelligence")
    public static List<String> getRelatedPages(final ItemStack stack) {
        return PiAPI.getRelatedPages(stack);
    }
    
    @Optional.Method(modid = "projectintelligence")
    public static void openGui(@Nullable final GuiScreen parentScreen, final List<String> pageURIs) {
        PiAPI.openGui(parentScreen, (List)pageURIs);
    }
}
