// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.survivaltab;

import net.minecraft.client.gui.inventory.GuiContainer;
import java.util.ArrayList;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public enum SurvivalTabHandler
{
    INSTANCE;
    
    private List<SurvivalTab> survivalTabList;
    private int currentPage;
    
    private SurvivalTabHandler() {
        this.survivalTabList = new ArrayList<SurvivalTab>();
    }
    
    public SurvivalTab create(final String label, final Class<? extends GuiContainer> container) {
        final SurvivalTab survivalTab = new SurvivalTab(this.survivalTabList.size(), label, container);
        this.survivalTabList.add(survivalTab);
        return survivalTab;
    }
    
    public List<SurvivalTab> getSurvivalTabList() {
        return this.survivalTabList;
    }
    
    public int getCurrentPage() {
        return this.currentPage;
    }
    
    public void setCurrentPage(final int page) {
        this.currentPage = page;
    }
}
