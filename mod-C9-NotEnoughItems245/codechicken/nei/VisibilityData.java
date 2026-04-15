// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei;

import codechicken.nei.jei.JEIIntegrationManager;

public class VisibilityData
{
    public boolean showUtilityButtons;
    public boolean showStateButtons;
    public boolean showItemPanel;
    @Deprecated
    public boolean showItemSection;
    public boolean showSearchSection;
    public boolean showWidgets;
    public boolean showNEI;
    public boolean enableDeleteMode;
    
    public VisibilityData() {
        this.showUtilityButtons = true;
        this.showStateButtons = true;
        this.showItemPanel = true;
        this.showItemSection = true;
        this.showSearchSection = true;
        this.showWidgets = true;
        this.showNEI = true;
        this.enableDeleteMode = true;
    }
    
    public void translateDependencies() {
        if (!this.showNEI) {
            this.showWidgets = false;
        }
        if (!this.showWidgets) {
            final boolean b = false;
            this.showStateButtons = b;
            this.showUtilityButtons = b;
            this.showItemPanel = b;
            this.showSearchSection = b;
        }
        JEIIntegrationManager.pushChanges(this);
    }
}
