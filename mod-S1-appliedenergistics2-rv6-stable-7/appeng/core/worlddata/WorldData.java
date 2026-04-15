// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.worlddata;

import java.util.Iterator;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.server.MinecraftServer;
import java.util.concurrent.ThreadFactory;
import com.google.common.collect.Lists;
import appeng.services.CompassService;
import appeng.services.compass.CompassThreadFactory;
import com.google.common.base.Preconditions;
import javax.annotation.Nonnull;
import net.minecraftforge.common.config.Configuration;
import java.io.File;
import java.util.List;
import javax.annotation.Nullable;

public final class WorldData implements IWorldData
{
    private static final String AE2_DIRECTORY_NAME = "AE2";
    private static final String SETTING_FILE_NAME = "settings.cfg";
    private static final String SPAWNDATA_DIR_NAME = "spawndata";
    private static final String COMPASS_DIR_NAME = "compass";
    @Nullable
    private static IWorldData instance;
    private final IWorldPlayerData playerData;
    private final IWorldGridStorageData storageData;
    private final IWorldCompassData compassData;
    private final IWorldSpawnData spawnData;
    private final List<IOnWorldStartable> startables;
    private final List<IOnWorldStoppable> stoppables;
    private final File ae2directory;
    private final File spawnDirectory;
    private final File compassDirectory;
    private final Configuration sharedConfig;
    
    private WorldData(@Nonnull final File worldDirectory) {
        Preconditions.checkNotNull((Object)worldDirectory);
        Preconditions.checkArgument(worldDirectory.isDirectory());
        this.ae2directory = new File(worldDirectory, "AE2");
        this.spawnDirectory = new File(this.ae2directory, "spawndata");
        this.compassDirectory = new File(this.ae2directory, "compass");
        final File settingsFile = new File(this.ae2directory, "settings.cfg");
        this.sharedConfig = new Configuration(settingsFile, "rv6-stable-7");
        final PlayerData playerData = new PlayerData(this.sharedConfig);
        final StorageData storageData = new StorageData(this.sharedConfig);
        final ThreadFactory compassThreadFactory = new CompassThreadFactory();
        final CompassService compassService = new CompassService(this.compassDirectory, compassThreadFactory);
        final CompassData compassData = new CompassData(this.compassDirectory, compassService);
        final IWorldSpawnData spawnData = new SpawnData(this.spawnDirectory);
        this.playerData = playerData;
        this.storageData = storageData;
        this.compassData = compassData;
        this.spawnData = spawnData;
        this.startables = Lists.newArrayList((Object[])new IOnWorldStartable[] { playerData, storageData });
        this.stoppables = Lists.newArrayList((Object[])new IOnWorldStoppable[] { playerData, storageData, compassData });
    }
    
    @Deprecated
    @Nonnull
    public static IWorldData instance() {
        return WorldData.instance;
    }
    
    public static void onServerAboutToStart(final MinecraftServer server) {
        File worldDirectory = DimensionManager.getCurrentSaveRootDirectory();
        if (worldDirectory == null) {
            worldDirectory = server.func_71254_M().func_75804_a(server.func_71270_I(), false).func_75765_b();
        }
        final WorldData newInstance = new WorldData(worldDirectory);
        ((WorldData)(WorldData.instance = newInstance)).onServerStarting();
    }
    
    private void onServerStarting() {
        if (!this.ae2directory.isDirectory() && !this.ae2directory.mkdir()) {
            throw new IllegalStateException("Failed to create " + this.ae2directory.getAbsolutePath());
        }
        if (!this.compassDirectory.isDirectory() && !this.compassDirectory.mkdir()) {
            throw new IllegalStateException("Failed to create " + this.compassDirectory.getAbsolutePath());
        }
        if (!this.spawnDirectory.isDirectory() && !this.spawnDirectory.mkdir()) {
            throw new IllegalStateException("Failed to create " + this.spawnDirectory.getAbsolutePath());
        }
        for (final IOnWorldStartable startable : this.startables) {
            startable.onWorldStart();
        }
        this.startables.clear();
    }
    
    @Override
    public void onServerStopping() {
        for (final IOnWorldStoppable stoppable : this.stoppables) {
            stoppable.onWorldStop();
        }
    }
    
    @Override
    public void onServerStoppped() {
        Preconditions.checkNotNull((Object)WorldData.instance);
        this.stoppables.clear();
        WorldData.instance = null;
    }
    
    @Nonnull
    @Override
    public IWorldGridStorageData storageData() {
        return this.storageData;
    }
    
    @Nonnull
    @Override
    public IWorldPlayerData playerData() {
        return this.playerData;
    }
    
    @Nonnull
    @Override
    public IWorldCompassData compassData() {
        return this.compassData;
    }
    
    @Nonnull
    @Override
    public IWorldSpawnData spawnData() {
        return this.spawnData;
    }
}
