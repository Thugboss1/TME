// 
// Decompiled by Procyon v0.6.0
// 

package me.jellysquid.mods.phosphor.mod;

import net.minecraftforge.fml.common.CertificateHelper;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber({ Side.CLIENT })
public class PhosphorEvents
{
    @SubscribeEvent
    public static void onPlayerJoinWorld(final EntityJoinWorldEvent event) {
        if (!event.getWorld().field_72995_K) {
            return;
        }
        final PhosphorConfig config = PhosphorConfig.instance();
        if (!config.enablePhosphor || !config.showPatreonMessage) {
            return;
        }
        if (!(event.getEntity() instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)event.getEntity();
        if (isAetherInstalled()) {
            player.func_145747_a(new TextComponentString(TextFormatting.YELLOW + "The Aether II includes the Phosphor mod! \u2764 " + TextFormatting.GOLD + "You can help fund the development of Phosphor with a pledge to the author's Patreon. " + TextFormatting.YELLOW + TextFormatting.UNDERLINE + "Click this link to make a pledge!").func_150255_a(new Style().func_150241_a(new ClickEvent(ClickEvent.Action.OPEN_URL, "https://www.patreon.com/jellysquid"))));
        }
        else {
            player.func_145747_a(new TextComponentString(TextFormatting.YELLOW + "Thanks for installing Phosphor! \u2764 " + TextFormatting.GOLD + "You can help fund the development of future optimization mods like this one through pledging to my Patreon. " + TextFormatting.YELLOW + TextFormatting.UNDERLINE + "Click this link to make a pledge!").func_150255_a(new Style().func_150241_a(new ClickEvent(ClickEvent.Action.OPEN_URL, "https://www.patreon.com/jellysquid"))));
        }
        config.showPatreonMessage = false;
        config.saveConfig();
    }
    
    private static boolean isAetherInstalled() {
        if (!Loader.isModLoaded("aether")) {
            return false;
        }
        final ModContainer mod = Loader.instance().getIndexedModList().get("aether");
        if (mod == null) {
            return false;
        }
        final String fingerprint = CertificateHelper.getFingerprint(mod.getSigningCertificate());
        return fingerprint.equals("db341c083b1b8ce9160a769b569ef6737b3f4cdf");
    }
}
