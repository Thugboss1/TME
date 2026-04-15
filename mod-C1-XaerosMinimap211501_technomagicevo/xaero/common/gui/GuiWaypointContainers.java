// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import java.util.List;
import java.util.Collections;
import xaero.common.misc.KeySortableByOther;
import java.util.ArrayList;
import xaero.common.minimap.waypoints.WaypointsManager;
import xaero.common.IXaeroMinimap;

public class GuiWaypointContainers extends GuiDropdownHelper
{
    public GuiWaypointContainers(final IXaeroMinimap modMain, final WaypointsManager waypointsManager, final String currentContainer, final String autoContainer) {
        final String c = currentContainer;
        final String a = (autoContainer == null) ? null : autoContainer.split("/")[0];
        this.current = -1;
        this.auto = -1;
        final ArrayList<KeySortableByOther<String>> keysList = new ArrayList<KeySortableByOther<String>>();
        final ArrayList<String> keysStringList = new ArrayList<String>();
        final ArrayList<String> optionsList = new ArrayList<String>();
        final String[] containerKeys = waypointsManager.getWaypointMap().keySet().toArray(new String[0]);
        for (int i = 0; i < containerKeys.length; ++i) {
            String sortName;
            final String containerKey = sortName = containerKeys[i];
            final String[] details = containerKey.split("_");
            if (details.length > 1 && details[0].equals("Realms")) {
                sortName = "Realm ID " + details[1].substring(details[1].indexOf(".") + 1);
            }
            else {
                sortName = details[details.length - 1].replace("%us%", "_").replace("%fs%", "/").replace("%bs%", "\\");
            }
            if (modMain.getSettings().hideWorldNames == 1 && details.length > 1 && details[0].equals("Multiplayer")) {
                final String[] dotSplit = sortName.split("\\.");
                final StringBuilder builder = new StringBuilder();
                for (int o = 0; o < dotSplit.length; ++o) {
                    if (o < dotSplit.length - 2) {
                        builder.append("-.");
                    }
                    else if (o < dotSplit.length - 1) {
                        builder.append(dotSplit[o].charAt(0) + "-.");
                    }
                    else {
                        builder.append(dotSplit[o]);
                    }
                }
                sortName = builder.toString();
            }
            keysList.add(new KeySortableByOther<String>(containerKey, new Comparable[] { containerKey.startsWith("Multiplayer_") ? 1 : (containerKey.startsWith("Realms_") ? 2 : 0), sortName.toLowerCase(), sortName }));
        }
        Collections.sort(keysList);
        for (int i = 0; i < keysList.size(); ++i) {
            final KeySortableByOther<String> k = keysList.get(i);
            final String containerKey2 = k.getKey();
            String option = "Error";
            try {
                if (this.current == -1 && containerKey2.equals(c)) {
                    this.current = i;
                }
                if (this.auto == -1 && containerKey2.equals(a)) {
                    this.auto = i;
                }
                option = (String)k.getDataToSortBy()[2];
                if (modMain.getSettings().hideWorldNames == 2) {
                    option = "hidden " + optionsList.size();
                }
                if (this.auto == optionsList.size()) {
                    option += " (auto)";
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            keysStringList.add(containerKey2);
            optionsList.add(option);
        }
        this.keys = keysStringList.toArray(new String[0]);
        this.options = optionsList.toArray(new String[0]);
    }
}
