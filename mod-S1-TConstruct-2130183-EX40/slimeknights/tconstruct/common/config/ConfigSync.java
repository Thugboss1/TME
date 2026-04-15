// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.common.config;

import java.util.Iterator;
import net.minecraftforge.common.config.Property;
import java.util.Map;
import net.minecraftforge.common.config.ConfigCategory;
import java.util.List;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import slimeknights.mantle.network.AbstractPacket;
import slimeknights.tconstruct.common.TinkerNetwork;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ConfigSync
{
    @SideOnly(Side.CLIENT)
    private static boolean needsRestart;
    
    @SubscribeEvent
    @SideOnly(Side.SERVER)
    public void playerLoggedIn(final PlayerEvent.PlayerLoggedInEvent event) {
        if (event.player == null || !(event.player instanceof EntityPlayerMP) || FMLCommonHandler.instance().getSide().isClient()) {
            return;
        }
        final ConfigSyncPacket packet = new ConfigSyncPacket();
        packet.categories.add(Config.Modules);
        packet.categories.add(Config.Gameplay);
        TinkerNetwork.sendTo(packet, (EntityPlayerMP)event.player);
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void playerJoinedWorld(final TickEvent.ClientTickEvent event) {
        final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        if (ConfigSync.needsRestart) {
            player.func_145747_a((ITextComponent)new TextComponentString("[TConstruct] " + I18n.func_74838_a("config.synced.restart")));
        }
        else {
            player.func_145747_a((ITextComponent)new TextComponentString("[TConstruct] " + I18n.func_74838_a("config.synced.ok")));
        }
        MinecraftForge.EVENT_BUS.unregister((Object)this);
    }
    
    public static void syncConfig(final List<ConfigCategory> categories) {
        ConfigSync.needsRestart = false;
        boolean changed = false;
        Config.log.info("Syncing Config with Server");
        for (final ConfigCategory serverCategory : categories) {
            ConfigCategory category = Config.pulseConfig.getCategory();
            if (!serverCategory.getName().equals(category.getName())) {
                category = Config.configFile.getCategory(serverCategory.getName());
            }
            for (final Map.Entry<String, Property> entry : serverCategory.entrySet()) {
                final String name = entry.getKey();
                final Property serverProp = entry.getValue();
                final Property prop = category.get(name);
                if (prop == null) {
                    category.put(name, serverProp);
                }
                else {
                    if (prop.getString().equals(serverProp.getString())) {
                        continue;
                    }
                    prop.setValue(serverProp.getString());
                    ConfigSync.needsRestart |= prop.requiresMcRestart();
                    changed = true;
                    Config.log.debug("Syncing %s - %s: %s", (Object)category.getName(), (Object)prop.getName(), (Object)prop.getString());
                }
            }
        }
        if (Config.configFile.hasChanged()) {
            Config.configFile.save();
        }
        Config.pulseConfig.flush();
        if (changed) {
            MinecraftForge.EVENT_BUS.register((Object)new ConfigSync());
        }
    }
}
