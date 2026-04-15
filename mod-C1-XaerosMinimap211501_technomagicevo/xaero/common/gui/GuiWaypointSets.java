// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import java.util.List;
import java.util.Collections;
import net.minecraft.client.resources.I18n;
import xaero.common.misc.KeySortableByOther;
import java.util.ArrayList;
import xaero.common.minimap.waypoints.WaypointWorld;

public class GuiWaypointSets
{
    private int currentSet;
    private String[] options;
    
    public GuiWaypointSets(final boolean canCreate, final WaypointWorld currentWorld) {
        this(canCreate, currentWorld, currentWorld.getCurrent());
    }
    
    public GuiWaypointSets(final boolean canCreate, final WaypointWorld currentWorld, final String currentSetName) {
        final int size = currentWorld.getSets().size() + (canCreate ? 1 : 0);
        final String[] keys = currentWorld.getSets().keySet().toArray(new String[0]);
        final ArrayList<KeySortableByOther<String>> keysList = new ArrayList<KeySortableByOther<String>>();
        for (int i = 0; i < keys.length; ++i) {
            final String key = keys[i];
            keysList.add(new KeySortableByOther<String>(key, new Comparable[] { I18n.func_135052_a(key, new Object[0]).toLowerCase() }));
        }
        Collections.sort(keysList);
        this.options = new String[size];
        for (int i = 0; i < keysList.size(); ++i) {
            this.options[i] = keysList.get(i).getKey();
            if (this.options[i].equals(currentSetName)) {
                this.currentSet = i;
            }
        }
        if (canCreate) {
            this.options[this.options.length - 1] = "§8" + I18n.func_135052_a("gui.xaero_create_set", new Object[0]);
        }
    }
    
    public String getCurrentSetKey() {
        return this.options[this.currentSet];
    }
    
    public int getCurrentSet() {
        return this.currentSet;
    }
    
    public void setCurrentSet(final int currentSet) {
        this.currentSet = currentSet;
    }
    
    public String[] getOptions() {
        return this.options;
    }
}
