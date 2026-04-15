// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element.tab;

public class TabTracker
{
    private static Class<? extends TabBase> openedLeftTab;
    private static Class<? extends TabBase> openedRightTab;
    
    private TabTracker() {
    }
    
    public static Class<? extends TabBase> getOpenedLeftTab() {
        return TabTracker.openedLeftTab;
    }
    
    public static Class<? extends TabBase> getOpenedRightTab() {
        return TabTracker.openedRightTab;
    }
    
    public static void setOpenedLeftTab(final Class<? extends TabBase> tabClass) {
        TabTracker.openedLeftTab = tabClass;
    }
    
    public static void setOpenedRightTab(final Class<? extends TabBase> tabClass) {
        TabTracker.openedRightTab = tabClass;
    }
}
