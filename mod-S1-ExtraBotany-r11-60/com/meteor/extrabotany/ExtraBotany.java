// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany;

import java.util.LinkedHashSet;
import java.util.LinkedList;
import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import com.meteor.extrabotany.common.core.handler.Meme;
import java.util.function.Consumer;
import crafttweaker.CraftTweakerAPI;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.network.IGuiHandler;
import com.meteor.extrabotany.client.core.handler.GuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.Loader;
import com.meteor.extrabotany.common.core.network.ExtraBotanyNetwork;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.common.SidedProxy;
import com.meteor.extrabotany.common.CommonProxy;
import java.util.Set;
import crafttweaker.IAction;
import java.util.List;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "extrabotany", name = "extrabotany", version = "60", dependencies = "required-after:botania@[r1.10-357,);after:baubles@[1.5.2,);after:waila;after:theoneprobe;after:thaumcraft@[6.1.BETA25,);after:tconstruct;after:mtlib;after:crafttweaker;before:armoryexpansion", guiFactory = "com.meteor.extrabotany.common.core.config.ConfigGui", acceptedMinecraftVersions = "[1.12.2]")
public class ExtraBotany
{
    public static final Logger logger;
    public static final List<IAction> LATE_REMOVALS;
    public static final List<IAction> LATE_ADDITIONS;
    public static Set<String> subtilesForCreativeMenu;
    @SidedProxy(serverSide = "com.meteor.extrabotany.common.CommonProxy", clientSide = "com.meteor.extrabotany.client.ClientProxy")
    public static CommonProxy proxy;
    @Mod.Instance("extrabotany")
    public static ExtraBotany instance;
    public static boolean thaumcraftLoaded;
    public static boolean naturalpledgeLoaded;
    public static boolean zh_cn;
    public static boolean isTableclothServer;
    @SideOnly(Side.CLIENT)
    public static KeyBinding keyForward;
    @SideOnly(Side.CLIENT)
    public static KeyBinding keyBackward;
    @SideOnly(Side.CLIENT)
    public static KeyBinding keyLeft;
    @SideOnly(Side.CLIENT)
    public static KeyBinding keyRight;
    @SideOnly(Side.CLIENT)
    public static KeyBinding keyUp;
    @SideOnly(Side.CLIENT)
    public static KeyBinding keyDown;
    
    public static void addSubTileToCreativeMenu(final String key) {
        ExtraBotany.subtilesForCreativeMenu.add(key);
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        ExtraBotany.proxy.preInit(event);
        ExtraBotanyNetwork.instance.setup();
        ExtraBotany.thaumcraftLoaded = Loader.isModLoaded("thaumcraft");
        ExtraBotany.naturalpledgeLoaded = Loader.isModLoaded("botanicaladdons");
        if (event.getSide().isClient()) {
            final Minecraft mc = Minecraft.func_71410_x();
            final GameSettings gameSettings = mc.field_71474_y;
            ExtraBotany.keyForward = Minecraft.func_71410_x().field_71474_y.field_74351_w;
            ExtraBotany.keyBackward = Minecraft.func_71410_x().field_71474_y.field_74368_y;
            ExtraBotany.keyLeft = Minecraft.func_71410_x().field_71474_y.field_74370_x;
            ExtraBotany.keyRight = Minecraft.func_71410_x().field_71474_y.field_74366_z;
            ExtraBotany.keyUp = Minecraft.func_71410_x().field_71474_y.field_74314_A;
            ExtraBotany.keyDown = Minecraft.func_71410_x().field_71474_y.field_74311_E;
            if (gameSettings.field_74363_ab.equals("zh_cn")) {
                ExtraBotany.zh_cn = true;
            }
        }
        ExtraBotany.logger.info("Welcome to the World of the supreme principle of Mana");
    }
    
    @Mod.EventHandler
    public void Init(final FMLInitializationEvent event) {
        ExtraBotany.proxy.init(event);
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)ExtraBotany.instance, (IGuiHandler)new GuiHandler());
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        if (Loader.isModLoaded("mtlib") && Loader.isModLoaded("crafttweaker")) {
            try {
                ExtraBotany.LATE_REMOVALS.forEach(CraftTweakerAPI::apply);
                ExtraBotany.LATE_ADDITIONS.forEach(CraftTweakerAPI::apply);
            }
            catch (final Exception e) {
                e.printStackTrace();
                CraftTweakerAPI.logError("Error while applying actions", (Throwable)e);
            }
        }
        Meme.init();
    }
    
    @Mod.EventHandler
    public void serverStarting(final FMLServerStartingEvent event) {
        ExtraBotany.proxy.serverStarting(event);
    }
    
    static {
        logger = LogManager.getLogger("extrabotany");
        LATE_REMOVALS = new LinkedList<IAction>();
        LATE_ADDITIONS = new LinkedList<IAction>();
        ExtraBotany.subtilesForCreativeMenu = new LinkedHashSet<String>();
        ExtraBotany.thaumcraftLoaded = false;
        ExtraBotany.naturalpledgeLoaded = false;
        ExtraBotany.zh_cn = false;
        ExtraBotany.isTableclothServer = false;
        try {
            Class.forName("com.gamerforea.eventhelper.EventHelperMod");
            ExtraBotany.isTableclothServer = true;
        }
        catch (final ClassNotFoundException ex) {}
    }
}
