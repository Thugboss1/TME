// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.version;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "botania")
public final class VersionChecker
{
    private static final int FLAVOUR_MESSAGES = 65;
    public static volatile boolean doneChecking;
    public static volatile String onlineVersion;
    private static boolean triedToWarnPlayer;
    public static volatile boolean startedDownload;
    public static volatile boolean downloadedFile;
    
    private VersionChecker() {
    }
    
    public static void init() {
        new ThreadVersionChecker();
    }
    
    @SubscribeEvent
    public static void onTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END && Minecraft.func_71410_x().field_71439_g != null && !VersionChecker.triedToWarnPlayer && VersionChecker.doneChecking) {
            if (!VersionChecker.onlineVersion.isEmpty()) {
                final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
                final int onlineBuild = Integer.parseInt(VersionChecker.onlineVersion.split("-")[1]);
                final int clientBuild = "363".contains("GRADLE") ? Integer.MAX_VALUE : Integer.parseInt("363");
                if (onlineBuild > clientBuild) {
                    player.func_145747_a(new TextComponentTranslation("botania.versioning.flavour" + player.field_70170_p.field_73012_v.nextInt(65), new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.LIGHT_PURPLE)));
                    player.func_145747_a((ITextComponent)new TextComponentTranslation("botania.versioning.outdated", new Object[] { clientBuild, onlineBuild }));
                    final ITextComponent component = ITextComponent.Serializer.func_186877_b(I18n.func_74838_a("botania.versioning.updateMessage").replaceAll("%version%", VersionChecker.onlineVersion));
                    player.func_145747_a(component);
                }
            }
            VersionChecker.triedToWarnPlayer = true;
        }
    }
    
    static {
        VersionChecker.doneChecking = false;
        VersionChecker.onlineVersion = "";
        VersionChecker.triedToWarnPlayer = false;
        VersionChecker.startedDownload = false;
        VersionChecker.downloadedFile = false;
    }
}
