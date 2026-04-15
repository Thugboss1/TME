// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.waypoints;

import java.io.FileNotFoundException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.Writer;
import java.io.FileWriter;
import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.io.File;
import java.io.PrintWriter;
import xaero.common.XaeroMinimapSession;
import xaero.common.IXaeroMinimap;

public class WaypointWorldRootContainer extends WaypointWorldContainer
{
    public boolean configLoaded;
    private boolean usingMultiworldDetection;
    private boolean ignoreServerLevelId;
    private String defaultMultiworldId;
    private boolean teleportationEnabled;
    private boolean usingDefaultTeleportCommand;
    private String serverTeleportCommand;
    private WaypointsSort sortType;
    private boolean sortReversed;
    private boolean ignoreHeightmaps;
    private WaypointWorldConnectionManager subWorldConnections;
    
    public WaypointWorldRootContainer(final IXaeroMinimap modMain, final XaeroMinimapSession minimapSession, final String key) {
        super(modMain, minimapSession, key);
        this.configLoaded = false;
        this.usingMultiworldDetection = false;
        this.ignoreServerLevelId = false;
        this.teleportationEnabled = true;
        this.usingDefaultTeleportCommand = true;
        this.sortType = WaypointsSort.NONE;
        this.updateConnectionsField(minimapSession);
    }
    
    public void updateConnectionsField(final XaeroMinimapSession minimapSession) {
        this.subWorldConnections = (minimapSession.getWaypointsManager().isMultiplayer(this.key) ? new WaypointWorldConnectionManager() : new WaypointWorldConnectionManager() {
            @Override
            public boolean isConnected(final WaypointWorld world1, final WaypointWorld world2) {
                return true;
            }
            
            @Override
            public void save(final PrintWriter writer) {
            }
        });
    }
    
    private File getConfigFile() {
        final Path directoryPath = this.getDirectory().toPath();
        try {
            if (!Files.exists(directoryPath, new LinkOption[0])) {
                Files.createDirectories(directoryPath, (FileAttribute<?>[])new FileAttribute[0]);
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return directoryPath.resolve("config.txt").toFile();
    }
    
    public void saveConfig() {
        final File configFile = this.getConfigFile();
        PrintWriter writer = null;
        try {
            writer = new PrintWriter(new FileWriter(configFile));
            writer.println("//waypoints config options");
            writer.println("usingMultiworldDetection:" + this.usingMultiworldDetection);
            writer.println("ignoreServerLevelId:" + this.ignoreServerLevelId);
            if (this.defaultMultiworldId != null) {
                writer.println("defaultMultiworldId:" + this.defaultMultiworldId);
            }
            writer.println("teleportationEnabled:" + this.teleportationEnabled);
            writer.println("usingDefaultTeleportCommand:" + this.usingDefaultTeleportCommand);
            if (this.serverTeleportCommand != null) {
                writer.println("serverTeleportCommand:" + this.serverTeleportCommand.replace(":", "^col^"));
            }
            writer.println("sortType:" + this.sortType.name());
            writer.println("sortReversed:" + this.sortReversed);
            writer.println("");
            writer.println("//other config options");
            writer.println("ignoreHeightmaps:" + this.ignoreHeightmaps);
            this.subWorldConnections.save(writer);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        if (writer != null) {
            writer.close();
        }
    }
    
    public void loadConfig() {
        this.configLoaded = true;
        final File configFile = this.getConfigFile();
        if (!configFile.exists()) {
            this.saveConfig();
            return;
        }
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(configFile));
            String line;
            while ((line = reader.readLine()) != null) {
                final String[] args = line.split(":");
                if (args[0].equals("usingMultiworldDetection")) {
                    this.usingMultiworldDetection = args[1].equals("true");
                }
                else if (args[0].equals("ignoreServerLevelId")) {
                    this.ignoreServerLevelId = args[1].equals("true");
                }
                else if (args[0].equals("defaultMultiworldId")) {
                    this.defaultMultiworldId = args[1];
                }
                else if (args[0].equals("teleportationEnabled")) {
                    this.teleportationEnabled = args[1].equals("true");
                }
                else if (args[0].equals("usingDefaultTeleportCommand")) {
                    this.usingDefaultTeleportCommand = args[1].equals("true");
                }
                else if (args[0].equals("teleportCommand")) {
                    this.serverTeleportCommand = "/" + args[1].replace("^col^", ":");
                }
                else if (args[0].equals("serverTeleportCommand")) {
                    this.serverTeleportCommand = args[1].replace("^col^", ":");
                }
                else if (args[0].equals("sortType")) {
                    this.sortType = WaypointsSort.valueOf(args[1]);
                }
                else if (args[0].equals("sortReversed")) {
                    this.sortReversed = args[1].equals("true");
                }
                else if (args[0].equals("ignoreHeightmaps")) {
                    this.ignoreHeightmaps = args[1].equals("true");
                }
                else {
                    if (!args[0].equals("connection")) {
                        continue;
                    }
                    final String worldKey1 = args[1];
                    final String worldKey2 = args[2];
                    this.subWorldConnections.addConnection(worldKey1, worldKey2);
                }
            }
        }
        catch (final FileNotFoundException e) {
            e.printStackTrace();
        }
        catch (final IOException e2) {
            e2.printStackTrace();
        }
        if (reader != null) {
            try {
                reader.close();
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
        }
    }
    
    public boolean isUsingMultiworldDetection() {
        return this.usingMultiworldDetection;
    }
    
    public void setUsingMultiworldDetection(final boolean usingMultiworldDetection) {
        this.usingMultiworldDetection = usingMultiworldDetection;
    }
    
    public String getDefaultMultiworldId() {
        return this.defaultMultiworldId;
    }
    
    public void setDefaultMultiworldId(final String defaultMultiworldId) {
        this.defaultMultiworldId = defaultMultiworldId;
    }
    
    public boolean isTeleportationEnabled() {
        return this.teleportationEnabled;
    }
    
    public void setTeleportationEnabled(final boolean teleportation) {
        this.teleportationEnabled = teleportation;
    }
    
    public boolean isUsingDefaultTeleportCommand() {
        return this.usingDefaultTeleportCommand;
    }
    
    public void setUsingDefaultTeleportCommand(final boolean usingDefaultTeleportCommand) {
        this.usingDefaultTeleportCommand = usingDefaultTeleportCommand;
    }
    
    public String getTeleportCommand() {
        return this.serverTeleportCommand;
    }
    
    public void setTeleportCommand(final String teleportCommand) {
        this.serverTeleportCommand = teleportCommand;
    }
    
    public WaypointsSort getSortType() {
        return this.sortType;
    }
    
    public void toggleSortType() {
        this.sortType = WaypointsSort.values()[(this.sortType.ordinal() + 1) % WaypointsSort.values().length];
    }
    
    public boolean isSortReversed() {
        return this.sortReversed;
    }
    
    public void toggleSortReversed() {
        this.sortReversed = !this.sortReversed;
    }
    
    public boolean isIgnoreServerLevelId() {
        return this.ignoreServerLevelId;
    }
    
    public WaypointWorldConnectionManager getSubWorldConnections() {
        return this.subWorldConnections;
    }
    
    public boolean isIgnoreHeightmaps() {
        return this.ignoreHeightmaps;
    }
    
    public void setIgnoreHeightmaps(final boolean ignoreHeightmaps) {
        this.ignoreHeightmaps = ignoreHeightmaps;
    }
}
