// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.morphtool;

import vazkii.arl.network.NetworkHandler;
import net.minecraftforge.fml.relauncher.Side;
import vazkii.morphtool.network.MessageMorphTool;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import vazkii.morphtool.proxy.CommonProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "morphtool", name = "Morph-o-Tool", version = "1.2-21", dependencies = "required-before:autoreglib", guiFactory = "vazkii.morphtool.GuiFactory", acceptedMinecraftVersions = "[1.12.2]")
public class MorphTool
{
    public static final String MOD_ID = "morphtool";
    public static final String MOD_NAME = "Morph-o-Tool";
    public static final String BUILD = "21";
    public static final String VERSION = "1.2-21";
    public static final String DEPENDENCIES = "required-before:autoreglib";
    public static final String GUI_FACTORY = "vazkii.morphtool.GuiFactory";
    @SidedProxy(clientSide = "vazkii.morphtool.proxy.ClientProxy", serverSide = "vazkii.morphtool.proxy.CommonProxy")
    public static CommonProxy proxy;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        ConfigHandler.init(event.getSuggestedConfigurationFile());
        NetworkHandler.register((Class)MessageMorphTool.class, Side.SERVER);
        MorphTool.proxy.preInit();
    }
}
