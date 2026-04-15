// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.export;

import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistry;
import java.util.concurrent.TimeUnit;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import com.google.common.base.Stopwatch;
import net.minecraftforge.fml.common.Loader;
import appeng.core.AELog;
import com.google.common.base.Preconditions;
import net.minecraftforge.fml.common.ModContainer;
import java.util.List;
import javax.annotation.Nonnull;
import java.io.File;

public class ExportProcess implements Runnable
{
    private static final String FORCE_REFRESH_MESSAGE = "Force Refresh enabled. Will ignore cache and export CSV content.";
    private static final String CACHE_ENABLED_MESSAGE = "Cache is enabled. Checking for new mod configurations.";
    private static final String EQUAL_CONTENT_MESSAGE = "Same mod configuration was found. Not updating CSV content.";
    private static final String UNEQUAL_CONTENT_MESSAGE = "New mod configuration was found. Commencing exporting.";
    private static final String CACHE_DISABLED_MESSAGE = "Cache is disabled. Commencing exporting.";
    private static final String EXPORT_START_MESSAGE = "Item Exporting ( started )";
    private static final String EXPORT_END_MESSAGE = "Item Exporting ( ended after %s ms)";
    @Nonnull
    private final File exportDirectory;
    @Nonnull
    private final Checker<List<ModContainer>> modChecker;
    @Nonnull
    private final ExportConfig config;
    
    public ExportProcess(@Nonnull final File exportDirectory, @Nonnull final ExportConfig config) {
        this.exportDirectory = (File)Preconditions.checkNotNull((Object)exportDirectory);
        this.config = (ExportConfig)Preconditions.checkNotNull((Object)config);
        this.modChecker = new ModListChecker(config);
    }
    
    @Override
    public void run() {
        Thread.yield();
        if (this.config.isForceRefreshEnabled()) {
            AELog.info("Force Refresh enabled. Will ignore cache and export CSV content.", new Object[0]);
        }
        else if (this.config.isCacheEnabled()) {
            AELog.info("Cache is enabled. Checking for new mod configurations.", new Object[0]);
            final Loader loader = Loader.instance();
            final List<ModContainer> mods = loader.getActiveModList();
            if (this.modChecker.isEqual(mods) == CheckType.EQUAL) {
                AELog.info("Same mod configuration was found. Not updating CSV content.", new Object[0]);
                return;
            }
            AELog.info("New mod configuration was found. Commencing exporting.", new Object[0]);
        }
        else {
            AELog.info("Cache is disabled. Commencing exporting.", new Object[0]);
        }
        AELog.info("Item Exporting ( started )", new Object[0]);
        final Stopwatch watch = Stopwatch.createStarted();
        final IForgeRegistry<Item> itemRegistry = (IForgeRegistry<Item>)ForgeRegistries.ITEMS;
        final ExportMode mode = this.config.isAdditionalInformationEnabled() ? ExportMode.VERBOSE : ExportMode.MINIMAL;
        final Exporter exporter = new MinecraftItemCSVExporter(this.exportDirectory, itemRegistry, mode);
        exporter.export();
        AELog.info("Item Exporting ( ended after %s ms)", watch.elapsed(TimeUnit.MILLISECONDS));
    }
}
