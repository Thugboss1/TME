// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore;

import net.minecraftforge.fml.common.Loader;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import java.io.File;
import com.brandon3055.brandonscore.handlers.FileHandler;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import com.brandon3055.brandonscore.registry.ModConfigProperty;
import com.brandon3055.brandonscore.registry.ModConfigContainer;
import com.brandon3055.brandonscore.registry.IModConfigHelper;

@ModConfigContainer(modid = "brandonscore")
public class BCConfig implements IModConfigHelper
{
    @ModConfigProperty(name = "disableInvasiveConfigGui", category = "Server", comment = "This disables the gui that is shown to clients if a server side config that cant be hot swapped has changed.\nIt is replaced by a chat message that has an option to open the gui")
    public static boolean disableInvasiveGui;
    @ModConfigProperty(name = "devLog", category = "Misc", comment = "Enable DEV log output.")
    public static boolean devLog;
    @ModConfigProperty(name = "enableTpx", category = "Misc", comment = "Allows you to disable the tpx command.")
    public static boolean enableTpx;
    
    @Override
    public Configuration createConfiguration(final FMLPreInitializationEvent event) {
        final File configFile = new File(FileHandler.brandon3055Folder, "BrandonsCore.cfg");
        Configuration config = new Configuration(configFile, true);
        if (config.hasKey("Category Booleans", "aBoolean") && configFile.delete()) {
            config = new Configuration(configFile, true);
        }
        return config;
    }
    
    @Override
    public String getCategoryComment(final String category) {
        return "Comment for category: " + category;
    }
    
    @Override
    public void onConfigChanged(final String name, final String category) {
        LogHelperBC.dev((Object)("Config Changed! " + name));
    }
    
    static {
        BCConfig.disableInvasiveGui = false;
        BCConfig.devLog = false;
        BCConfig.enableTpx = !Loader.isModLoaded("mystcraft");
    }
}
