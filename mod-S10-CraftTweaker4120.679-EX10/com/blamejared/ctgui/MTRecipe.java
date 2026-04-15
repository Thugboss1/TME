// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.ctgui;

import net.minecraft.command.ICommand;
import com.blamejared.ctgui.commands.CommandCTGUI;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import com.blamejared.ctgui.api.GuiRegistry;
import com.blamejared.ctgui.reference.Reference;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import com.blamejared.ctgui.proxy.CommonProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "ctgui", name = "CT-GUI", version = "1.0.0", clientSideOnly = true, dependencies = "required-after:crafttweaker;", acceptedMinecraftVersions = "[1.12, 1.13)")
public class MTRecipe
{
    @Mod.Instance("ctgui")
    public static MTRecipe INSTANCE;
    @SidedProxy(clientSide = "com.blamejared.ctgui.proxy.ClientProxy", serverSide = "com.blamejared.ctgui.proxy.CommonProxy")
    public static CommonProxy PROXY;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        MTRecipe.PROXY.registerGuis();
        MTRecipe.PROXY.registerEvents();
        GuiRegistry.registerGuis((String[])Reference.GUI_HANDLED.toArray(new String[0]));
    }
    
    @Mod.EventHandler
    public void serverStarting(final FMLServerStartingEvent e) {
        e.registerServerCommand((ICommand)new CommandCTGUI());
    }
}
