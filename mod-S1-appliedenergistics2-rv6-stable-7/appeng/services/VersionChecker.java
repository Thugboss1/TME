// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services;

import net.minecraftforge.fml.common.event.FMLInterModComms;
import appeng.core.AppEng;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.Loader;
import appeng.services.version.github.FormattedRelease;
import appeng.services.version.Version;
import appeng.services.version.VersionFetcher;
import appeng.services.version.github.ReleaseFetcher;
import appeng.services.version.ModVersionFetcher;
import appeng.services.version.VersionParser;
import appeng.core.AELog;
import java.util.Date;
import com.google.common.base.Preconditions;
import javax.annotation.Nonnull;
import appeng.services.version.VersionCheckerConfig;

public final class VersionChecker implements Runnable
{
    private static final int SEC_TO_HOUR = 3600;
    private static final int MS_TO_SEC = 1000;
    private final VersionCheckerConfig config;
    
    public VersionChecker(@Nonnull final VersionCheckerConfig config) {
        Preconditions.checkNotNull((Object)config);
        this.config = config;
    }
    
    @Override
    public void run() {
        try {
            Thread.yield();
            this.config.save();
            final String rawLastCheck = this.config.lastCheck();
            final long lastCheck = Long.parseLong(rawLastCheck);
            final Date now = new Date();
            final long nowInMs = now.getTime();
            final long intervalInMs = this.config.interval() * 3600 * 1000;
            final long lastAfterInterval = lastCheck + intervalInMs;
            this.processInterval(nowInMs, lastAfterInterval);
        }
        catch (final Exception exception) {
            AELog.debug(exception);
        }
        AELog.info("Stopping AE2 VersionChecker", new Object[0]);
    }
    
    private void processInterval(final long nowInMs, final long lastAfterInterval) {
        if (nowInMs > lastAfterInterval) {
            final String rawModVersion = "rv6-stable-7";
            final VersionParser parser = new VersionParser();
            final VersionFetcher modFetcher = new ModVersionFetcher("rv6-stable-7", parser);
            final ReleaseFetcher githubFetcher = new ReleaseFetcher(this.config, parser);
            final Version modVersion = modFetcher.get();
            final FormattedRelease githubRelease = githubFetcher.get();
            this.processVersions(modVersion, githubRelease);
        }
        else {
            AELog.info("Last check was just recently.", new Object[0]);
        }
    }
    
    private void processVersions(@Nonnull final Version modVersion, @Nonnull final FormattedRelease githubRelease) {
        final Version githubVersion = githubRelease.version();
        final String modFormatted = modVersion.formatted();
        final String ghFormatted = githubVersion.formatted();
        if (githubVersion.isNewerAs(modVersion)) {
            final String changelog = githubRelease.changelog();
            if (this.config.shouldNotifyPlayer()) {
                AELog.info("Newer version is available: " + ghFormatted + " (found) > " + modFormatted + " (current)", new Object[0]);
                if (this.config.shouldPostChangelog()) {
                    AELog.info("Changelog: " + changelog, new Object[0]);
                }
            }
            this.interactWithVersionCheckerMod(modFormatted, ghFormatted, changelog);
        }
        else {
            AELog.info("No newer version is available: " + ghFormatted + "(found) < " + modFormatted + " (current)", new Object[0]);
        }
    }
    
    private void interactWithVersionCheckerMod(@Nonnull final String modFormatted, @Nonnull final String ghFormatted, @Nonnull final String changelog) {
        if (Loader.isModLoaded("VersionChecker")) {
            final NBTTagCompound versionInf = new NBTTagCompound();
            versionInf.func_74778_a("modDisplayName", "Applied Energistics 2");
            versionInf.func_74778_a("oldVersion", modFormatted);
            versionInf.func_74778_a("newVersion", ghFormatted);
            versionInf.func_74778_a("updateUrl", "http://ae-mod.info/builds/appliedenergistics2-" + ghFormatted + ".jar");
            versionInf.func_74757_a("isDirectLink", true);
            if (!changelog.isEmpty()) {
                versionInf.func_74778_a("changeLog", changelog);
            }
            versionInf.func_74778_a("newFileName", "appliedenergistics2-" + ghFormatted + ".jar");
            FMLInterModComms.sendRuntimeMessage((Object)AppEng.instance(), "VersionChecker", "addUpdate", versionInf);
            AELog.info("Reported new version to VersionChecker mod.", new Object[0]);
        }
        else {
            AELog.info("VersionChecker mod is not installed; Proceeding.", new Object[0]);
        }
    }
}
