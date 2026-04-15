// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.widget.action;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.HashSet;
import java.util.HashMap;

public class NEIActions
{
    public static final int protocol = 0;
    public static HashMap<String, NEIActions> nameActionMap;
    public static HashSet<String> canDisable;
    public static final String[] timeZones;
    public static final String[] gameModes;
    public String name;
    public String base;
    public boolean smpreq;
    
    public static void addAction(final String name, final String base, final boolean smpreq) {
        final NEIActions action = new NEIActions(name, base, smpreq);
        NEIActions.nameActionMap.put(name, action);
    }
    
    private static void addAction(final String name, final String base) {
        addAction(name, base, false);
    }
    
    public static void addAction(final String name) {
        addAction(name, name);
    }
    
    private static void addAction(final String name, final boolean smpreq) {
        addAction(name, name, smpreq);
    }
    
    public static String base(final String name) {
        final NEIActions action = NEIActions.nameActionMap.get(name);
        return (action == null) ? name : action.base;
    }
    
    public static boolean smpRequired(final String name) {
        return NEIActions.nameActionMap.get(name).smpreq;
    }
    
    public static void init() {
        addAction("time");
        addAction("dawn", "time");
        addAction("noon", "time");
        addAction("dusk", "time");
        addAction("midnight", "time");
        addAction("creative");
        addAction("creative+", true);
        addAction("adventure", "creative");
        addAction("rain");
        addAction("item");
        addAction("heal");
        addAction("delete", true);
        addAction("magnet", true);
        addAction("enchant", true);
        addAction("potion", true);
        NEIActions.canDisable.add("dawn");
        NEIActions.canDisable.add("noon");
        NEIActions.canDisable.add("dusk");
        NEIActions.canDisable.add("midnight");
        NEIActions.canDisable.add("rain");
    }
    
    public NEIActions(final String name, final String base, final boolean smpreq) {
        this.name = name;
        this.base = base;
        this.smpreq = smpreq;
    }
    
    public static List<String> baseActions() {
        final List<String> list = new LinkedList<String>();
        for (final NEIActions a : NEIActions.nameActionMap.values()) {
            if (a.base.equals(a.name)) {
                list.add(a.name);
            }
        }
        return list;
    }
    
    static {
        NEIActions.nameActionMap = new HashMap<String, NEIActions>();
        NEIActions.canDisable = new HashSet<String>();
        timeZones = new String[] { "dawn", "noon", "dusk", "midnight" };
        gameModes = new String[] { "survival", "creative", "creative+", "adventure" };
    }
}
