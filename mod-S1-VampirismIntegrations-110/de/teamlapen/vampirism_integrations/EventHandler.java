// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.util.List;
import de.teamlapen.lib.lib.util.VersionChecker;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;

public class EventHandler
{
    @SubscribeEvent
    public void onPlayerLoggedIn(final PlayerEvent.PlayerLoggedInEvent event) {
        final VersionChecker.VersionInfo versionInfo = VampirismIntegrationsMod.instance.getVersionInfo();
        if (!versionInfo.isChecked()) {
            VampirismIntegrationsMod.log.w("EventHandler", "Version check is not finished yet", new Object[0]);
        }
        if (!VampirismCompat.disableVersionCheck && versionInfo.isNewVersionAvailable() && (!FMLCommonHandler.instance().getMinecraftServerInstance().func_71262_S() || UtilLib.isPlayerOp(event.player) || event.player.func_70681_au().nextInt(5) == 0) && event.player.func_70681_au().nextInt(4) == 0) {
            final VersionChecker.Version newVersion = versionInfo.getNewVersion();
            event.player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.outdated", new Object[] { versionInfo.getCurrentVersion().name, newVersion.name }));
            String template = UtilLib.translate("text.vampirism.update_message");
            template = template.replaceAll("@download@", (newVersion.getUrl() == null) ? versionInfo.getHomePage() : newVersion.getUrl()).replaceAll("@forum@", versionInfo.getHomePage());
            final ITextComponent component = ITextComponent.Serializer.func_150699_a(template);
            event.player.func_145747_a(component);
        }
        if ((!FMLCommonHandler.instance().getMinecraftServerInstance().func_71262_S() || UtilLib.isPlayerOp(event.player)) && event.player.func_70681_au().nextInt(4) == 0) {
            final List<IModCompat> list = VampirismIntegrationsMod.instance.compatLoader.getIncompatibleCompats();
            for (final IModCompat m : list) {
                final ModContainer mod = Loader.instance().getIndexedModList().get(m.getModID());
                event.player.func_145747_a((ITextComponent)new TextComponentString(String.format("Could not load Vampirism mod compat for %s because version %s is incompatible (Accepted %s)", m.getModID(), (mod == null) ? "Unknown" : mod.getVersion(), m.getAcceptedVersionRange())));
            }
        }
    }
}
