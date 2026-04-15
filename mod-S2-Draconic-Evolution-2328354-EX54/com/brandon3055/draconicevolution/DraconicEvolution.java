// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution;

import com.brandon3055.draconicevolution.client.creativetab.DETab;
import java.util.Locale;
import net.minecraft.item.ItemStack;
import com.google.common.collect.UnmodifiableIterator;
import com.brandon3055.draconicevolution.lib.OreDoublingRegistry;
import com.brandon3055.brandonscore.lib.StackReference;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import com.brandon3055.draconicevolution.world.DEWorldGenHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import com.brandon3055.brandonscore.registry.ModFeatureParser;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import com.brandon3055.draconicevolution.command.CommandReloadFusion;
import net.minecraft.command.ICommand;
import com.brandon3055.draconicevolution.command.CommandUpgrade;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "draconicevolution", name = "Draconic Evolution", version = "2.3.28", guiFactory = "com.brandon3055.draconicevolution.DEGuiFactory", dependencies = "before:thermalexpansion;after:thermalfoundation;required-after:brandonscore@[2.4.19,);", acceptedMinecraftVersions = "[1.12.2]")
public class DraconicEvolution
{
    public static final String MODID = "draconicevolution";
    public static final String MODNAME = "Draconic Evolution";
    public static final String VERSION = "2.3.28";
    public static final String MOD_PREFIX;
    public static final String PROXY_CLIENT = "com.brandon3055.draconicevolution.client.ClientProxy";
    public static final String PROXY_SERVER = "com.brandon3055.draconicevolution.CommonProxy";
    public static final String DEPENDENCIES = "before:thermalexpansion;after:thermalfoundation;required-after:brandonscore@[2.4.19,);";
    public static final String GUI_FACTORY = "com.brandon3055.draconicevolution.DEGuiFactory";
    public static final String networkChannelName = "DEvolutionNC";
    public static CreativeTabs tabToolsWeapons;
    public static CreativeTabs tabBlocksItems;
    public static SimpleNetworkWrapper network;
    @Mod.Instance("draconicevolution")
    public static DraconicEvolution instance;
    @SidedProxy(clientSide = "com.brandon3055.draconicevolution.client.ClientProxy", serverSide = "com.brandon3055.draconicevolution.CommonProxy")
    public static CommonProxy proxy;
    
    public DraconicEvolution() {
        LogHelper.info((Object)"Hello Minecraft!!!");
    }
    
    @Mod.EventHandler
    public void serverStart(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new CommandUpgrade());
        event.registerServerCommand((ICommand)new CommandReloadFusion());
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        ModFeatureParser.registerModFeatures("draconicevolution");
        DraconicEvolution.proxy.preInit(event);
        DraconicEvolution.proxy.registerParticles();
        OreHandler.initialize();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        DEWorldGenHandler.initialize();
        GuiHandler.initialize();
        DraconicEvolution.proxy.init(event);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        DraconicEvolution.proxy.postInit(event);
    }
    
    @Mod.EventHandler
    public void processMessage(final FMLInterModComms.IMCEvent event) {
        for (final FMLInterModComms.IMCMessage m : event.getMessages()) {
            LogHelper.info((Object)m.key);
            if (m.isItemStackMessage() && m.key.startsWith("addChestRecipe:")) {
                final String s = m.key.replace("addChestRecipe:", "");
                final StackReference reference = StackReference.fromString(s);
                if (reference == null) {
                    LogHelper.error((Object)("IMC error. Mod: " + m.getSender() + " tried to register a smelting override but the specified input stack was invalid! Input: " + s));
                }
                else {
                    final ItemStack stack = reference.createStack();
                    if (stack.func_190926_b()) {
                        LogHelper.error((Object)("IMC error. Mod: " + m.getSender() + " tried to register a smelting override but the specified input stack could not be found! Input: " + s));
                    }
                    else {
                        OreDoublingRegistry.registerResult(stack, m.getItemStackValue());
                        LogHelper.info((Object)("Added Chest recipe override: " + stack + " -> " + m.getItemStackValue()));
                    }
                }
            }
        }
    }
    
    static {
        MOD_PREFIX = "draconicevolution".toLowerCase(Locale.ENGLISH) + ":";
        DraconicEvolution.tabToolsWeapons = new DETab("draconicevolution", "toolsAndWeapons", 0);
        DraconicEvolution.tabBlocksItems = new DETab("draconicevolution", "blocksAndItems", 1);
    }
}
