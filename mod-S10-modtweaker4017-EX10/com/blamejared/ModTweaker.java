// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared;

import java.util.LinkedList;
import com.blamejared.compat.inspirations.Inspirations;
import com.blamejared.compat.chisel.Chisel;
import com.blamejared.compat.botania.Botania;
import com.blamejared.compat.tconstruct.TConstruct;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import java.util.function.Consumer;
import crafttweaker.CraftTweakerAPI;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import com.blamejared.compat.thaumcraft.handlers.ThaumCraft;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import crafttweaker.IAction;
import java.util.List;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "modtweaker", name = "Modtweaker", version = "4.0.17", dependencies = "required-after:crafttweaker;required-after:mtlib;before:jei", acceptedMinecraftVersions = "[1.12.2]")
public class ModTweaker
{
    public static final List<IAction> LATE_REMOVALS;
    public static final List<IAction> LATE_ADDITIONS;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent e) {
        if (Loader.isModLoaded("thaumcraft")) {
            ThaumCraft.preInit();
        }
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent e) {
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent e) {
    }
    
    @Mod.EventHandler
    public void loadComplete(final FMLLoadCompleteEvent event) {
        try {
            ModTweaker.LATE_REMOVALS.forEach(CraftTweakerAPI::apply);
            ModTweaker.LATE_ADDITIONS.forEach(CraftTweakerAPI::apply);
        }
        catch (final Exception e) {
            e.printStackTrace();
            CraftTweakerAPI.logError("Error while applying actions", (Throwable)e);
        }
        ModTweaker.LATE_REMOVALS.clear();
        ModTweaker.LATE_ADDITIONS.clear();
    }
    
    @Mod.EventHandler
    public void onFMLServerStarting(final FMLServerStartingEvent event) {
        if (Loader.isModLoaded("tconstruct")) {
            TConstruct.registerCommands();
        }
        if (Loader.isModLoaded("botania")) {
            Botania.registerCommands();
        }
        if (Loader.isModLoaded("chisel")) {
            Chisel.registerCommands();
        }
        if (Loader.isModLoaded("inspirations")) {
            Inspirations.registerCommands();
        }
        if (Loader.isModLoaded("thaumcraft")) {
            ThaumCraft.registerCommands();
        }
    }
    
    static {
        LATE_REMOVALS = new LinkedList<IAction>();
        LATE_ADDITIONS = new LinkedList<IAction>();
    }
}
