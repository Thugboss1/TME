// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import xaero.common.minimap.waypoints.WaypointWorld;
import java.util.List;
import java.util.Collections;
import xaero.common.minimap.waypoints.WaypointWorldRootContainer;
import java.util.HashMap;
import xaero.common.misc.KeySortableByOther;
import java.util.ArrayList;
import xaero.common.minimap.waypoints.WaypointsManager;
import xaero.common.minimap.waypoints.WaypointWorldContainer;

public class GuiWaypointWorlds extends GuiDropdownHelper
{
    public GuiWaypointWorlds(final WaypointWorldContainer wc, final WaypointsManager waypointsManager, final String currentWorld, final String autoContainer, final String autoWorld) {
        final String a = autoContainer + "_" + autoWorld;
        this.current = -1;
        this.auto = -1;
        final ArrayList<KeySortableByOther<String>> keysList = new ArrayList<KeySortableByOther<String>>();
        final HashMap<String, String> nameMap = new HashMap<String, String>();
        final boolean connections = autoContainer != null && waypointsManager.isMultiplayer(autoContainer) && wc.getKey().equals(waypointsManager.getAutoRootContainerID());
        final WaypointWorld autoWorldObj = (autoWorld == null) ? null : waypointsManager.getWorld(autoContainer, autoWorld);
        this.addWorlds((WaypointWorldRootContainer)wc, autoWorldObj, connections, wc, a, keysList, nameMap);
        Collections.sort(keysList);
        final ArrayList<String> keysStringList = new ArrayList<String>();
        final ArrayList<String> optionsList = new ArrayList<String>();
        for (int j = 0; j < keysList.size(); ++j) {
            final KeySortableByOther<String> keySortable = keysList.get(j);
            final String key = keySortable.getKey();
            if (this.current == -1 && key.equals(currentWorld)) {
                this.current = j;
            }
            String option = "Error";
            try {
                if (this.auto == -1 && key.equals(a)) {
                    this.auto = j;
                }
                option = nameMap.get(key);
                if (this.auto == j) {
                    option += " (auto)";
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            keysStringList.add(key);
            optionsList.add(option);
        }
        if (this.current == -1) {
            this.current = 0;
        }
        this.keys = keysStringList.toArray(new String[0]);
        this.options = optionsList.toArray(new String[0]);
    }
    
    private void addWorlds(final WaypointWorldRootContainer rootWC, final WaypointWorld autoWorld, final boolean connections, final WaypointWorldContainer wc, final String a, final ArrayList<KeySortableByOther<String>> keysList, final HashMap<String, String> nameMap) {
        final String[] worldKeys = wc.worlds.keySet().toArray(new String[0]);
        for (int j = 0; j < worldKeys.length; ++j) {
            final String worldKey = worldKeys[j];
            final String containerName = wc.getSubName();
            String worldName = wc.getFullName(worldKey, containerName);
            final String fullKey = wc.getKey() + "_" + worldKey;
            final int firstNameSpace = worldName.indexOf(32);
            final String firstNameWord = (firstNameSpace != -1) ? worldName.substring(0, firstNameSpace) : "";
            int firstNameWordAsInt = 0;
            try {
                firstNameWordAsInt = Integer.parseInt(firstNameWord);
            }
            catch (final NumberFormatException ex) {}
            boolean connected = false;
            if (connections) {
                final WaypointWorld waypointWorld = wc.worlds.get(worldKey);
                if (rootWC.getSubWorldConnections().isConnected(autoWorld, waypointWorld)) {
                    connected = true;
                    if (!fullKey.equals(a)) {
                        worldName += " *";
                    }
                }
            }
            keysList.add(new KeySortableByOther<String>(fullKey, new Comparable[] { !connected, containerName.toLowerCase(), firstNameWordAsInt, worldName.toLowerCase() }));
            nameMap.put(fullKey, worldName);
        }
        final WaypointWorldContainer[] subContainers = wc.subContainers.values().toArray(new WaypointWorldContainer[0]);
        for (int i = 0; i < subContainers.length; ++i) {
            this.addWorlds(rootWC, autoWorld, connections, subContainers[i], a, keysList, nameMap);
        }
    }
    
    public String[] getCurrentKeys() {
        final String fullKey = this.getCurrentKey();
        return new String[] { fullKey.substring(0, fullKey.lastIndexOf("_")), fullKey.substring(fullKey.lastIndexOf("_") + 1) };
    }
}
