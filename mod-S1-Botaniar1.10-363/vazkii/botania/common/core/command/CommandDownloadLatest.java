// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.command;

import vazkii.botania.common.core.version.ThreadDownloadMod;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import vazkii.botania.common.core.version.VersionChecker;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import javax.annotation.Nonnull;
import net.minecraft.command.CommandBase;

public class CommandDownloadLatest extends CommandBase
{
    private static final boolean ENABLED = true;
    
    @Nonnull
    public String func_71517_b() {
        return "botania-download-latest";
    }
    
    @Nonnull
    public String func_71518_a(@Nonnull final ICommandSender var1) {
        return "/botania-download-latest <version>";
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return server.func_71264_H() || super.func_184882_a(server, sender);
    }
    
    public void func_184881_a(@Nonnull final MinecraftServer server, @Nonnull final ICommandSender var1, @Nonnull final String[] var2) {
        if (var2.length == 1) {
            if (VersionChecker.downloadedFile) {
                var1.func_145747_a(new TextComponentTranslation("botania.versioning.downloadedAlready", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
            }
            else if (VersionChecker.startedDownload) {
                var1.func_145747_a(new TextComponentTranslation("botania.versioning.downloadingAlready", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
            }
            else {
                new ThreadDownloadMod("Botania " + var2[0] + ".jar");
            }
        }
    }
}
