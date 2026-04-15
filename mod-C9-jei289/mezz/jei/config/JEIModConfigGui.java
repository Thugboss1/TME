// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.config;

import mezz.jei.network.packets.PacketJei;
import mezz.jei.network.packets.PacketRequestCheatPermission;
import mezz.jei.JustEnoughItems;
import net.minecraft.client.gui.GuiButton;
import mezz.jei.util.Translator;
import net.minecraftforge.fml.client.GuiModList;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraft.network.NetworkManager;
import net.minecraftforge.common.config.Configuration;
import java.util.Collection;
import net.minecraftforge.common.config.ConfigElement;
import net.minecraftforge.fml.client.FMLClientHandler;
import java.util.ArrayList;
import net.minecraftforge.fml.client.config.IConfigElement;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.inventory.GuiInventory;
import mezz.jei.gui.recipes.RecipesGui;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class JEIModConfigGui extends GuiConfig
{
    public JEIModConfigGui(final GuiScreen parent) {
        super(getParent(parent), (List)getConfigElements(), "jei", false, false, getTitle(parent));
    }
    
    private static GuiScreen getParent(final GuiScreen parent) {
        if (parent instanceof RecipesGui) {
            final GuiScreen parentScreen = ((RecipesGui)parent).getParentScreen();
            if (parentScreen != null) {
                return parentScreen;
            }
            final Minecraft minecraft = parent.field_146297_k;
            if (minecraft != null) {
                final EntityPlayerSP player = minecraft.field_71439_g;
                if (player != null) {
                    return (GuiScreen)new GuiInventory((EntityPlayer)player);
                }
            }
        }
        return parent;
    }
    
    private static List<IConfigElement> getConfigElements() {
        final List<IConfigElement> configElements = new ArrayList<IConfigElement>();
        if (Minecraft.func_71410_x().field_71441_e != null) {
            final Configuration worldConfig = Config.getWorldConfig();
            if (worldConfig != null) {
                final NetworkManager networkManager = FMLClientHandler.instance().getClientToServerNetworkManager();
                final ConfigCategory categoryWorldConfig = worldConfig.getCategory(ServerInfo.getWorldUid(networkManager));
                configElements.addAll(new ConfigElement(categoryWorldConfig).getChildElements());
            }
        }
        final LocalizedConfiguration config = Config.getConfig();
        if (config != null) {
            final ConfigCategory categoryAdvanced = config.getCategory("advanced");
            configElements.addAll(new ConfigElement(categoryAdvanced).getChildElements());
            final ConfigCategory categorySearch = config.getCategory("search");
            configElements.add((IConfigElement)new ConfigElement(categorySearch));
        }
        return configElements;
    }
    
    private static String getTitle(final GuiScreen parent) {
        if (parent instanceof GuiModList) {
            final LocalizedConfiguration config = Config.getConfig();
            if (config != null) {
                return GuiConfig.getAbridgedConfigPath(config.toString());
            }
        }
        return Translator.translateToLocal("config.jei.title").replace("%MODNAME", "Just Enough Items");
    }
    
    protected void func_146284_a(final GuiButton button) {
        super.func_146284_a(button);
        if (Config.isCheatItemsEnabled() && ServerInfo.isJeiOnServer()) {
            JustEnoughItems.getProxy().sendPacketToServer(new PacketRequestCheatPermission());
        }
    }
}
