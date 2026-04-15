// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.portal;

import java.io.OutputStream;
import java.io.ObjectOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.FileInputStream;
import net.minecraftforge.common.DimensionManager;
import java.io.File;
import WayofTime.bloodmagic.util.BMLog;
import WayofTime.bloodmagic.teleport.PortalLocation;
import java.util.ArrayList;
import java.util.HashMap;
import java.io.Serializable;

public class LocationsHandler implements Serializable
{
    public static final long serialVersionUID = 10102001L;
    private static final String fileName;
    private static HashMap<String, ArrayList<PortalLocation>> portals;
    private static LocationsHandler locationsHandler;
    
    private LocationsHandler() {
        LocationsHandler.portals = new HashMap<String, ArrayList<PortalLocation>>();
    }
    
    public boolean addLocation(final String name, final PortalLocation location) {
        final ArrayList<PortalLocation> portalLocations = LocationsHandler.portals.get(name);
        if (portalLocations == null) {
            LocationsHandler.portals.put(name, new ArrayList<PortalLocation>());
            updateFile(LocationsHandler.fileName, LocationsHandler.portals);
        }
        if (!LocationsHandler.portals.get(name).isEmpty() && LocationsHandler.portals.get(name).size() >= 2) {
            BMLog.DEBUG.info("Location {} already exists.", name);
            updateFile(LocationsHandler.fileName, LocationsHandler.portals);
            return false;
        }
        LocationsHandler.portals.get(name).add(location);
        BMLog.DEBUG.info("Adding {}", name);
        updateFile(LocationsHandler.fileName, LocationsHandler.portals);
        return true;
    }
    
    public boolean removeLocation(final String name, final PortalLocation location) {
        if (LocationsHandler.portals.get(name) == null || LocationsHandler.portals.get(name).isEmpty()) {
            return false;
        }
        if (LocationsHandler.portals.get(name).contains(location)) {
            LocationsHandler.portals.get(name).remove(location);
            BMLog.DEBUG.info("Removing {}", name);
            updateFile(LocationsHandler.fileName, LocationsHandler.portals);
            return true;
        }
        BMLog.DEBUG.info("No location matching {}", name);
        updateFile(LocationsHandler.fileName, LocationsHandler.portals);
        return false;
    }
    
    public ArrayList<PortalLocation> getLinkedLocations(final String name) {
        return LocationsHandler.portals.get(name);
    }
    
    public static LocationsHandler getLocationsHandler() {
        if (LocationsHandler.locationsHandler == null || loadFile() == null) {
            return LocationsHandler.locationsHandler = new LocationsHandler();
        }
        LocationsHandler.portals = loadFile();
        return LocationsHandler.locationsHandler;
    }
    
    private static HashMap<String, ArrayList<PortalLocation>> loadFile() {
        final File file = new File(LocationsHandler.fileName);
        try {
            if (!file.exists()) {
                if (file.getParentFile().mkdir()) {
                    if (file.createNewFile()) {
                        BMLog.DEBUG.info("Creating {} in {}", LocationsHandler.fileName, DimensionManager.getCurrentSaveRootDirectory());
                    }
                }
                else if (file.createNewFile()) {
                    BMLog.DEBUG.info("Creating {} in {}", LocationsHandler.fileName, DimensionManager.getCurrentSaveRootDirectory());
                }
            }
            final FileInputStream fileIn = new FileInputStream(file);
            final ObjectInputStream in = new ObjectInputStream(fileIn);
            final HashMap<String, ArrayList<PortalLocation>> map = (HashMap<String, ArrayList<PortalLocation>>)in.readObject();
            in.close();
            fileIn.close();
            return map;
        }
        catch (final IOException e) {
            return null;
        }
        catch (final ClassNotFoundException e2) {
            BMLog.DEFAULT.error("{} was not found in {}", file, DimensionManager.getCurrentSaveRootDirectory());
            return null;
        }
    }
    
    private static void updateFile(final String file, final HashMap<String, ArrayList<PortalLocation>> object) {
        try {
            final FileOutputStream fos = new FileOutputStream(file);
            final ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(object);
            oos.close();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    static {
        fileName = String.valueOf(DimensionManager.getCurrentSaveRootDirectory()) + "/" + "bloodmagic" + "/PortalLocations.dat";
    }
}
