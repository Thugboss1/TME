// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.creativetabs;

import java.util.Objects;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.creativetab.CreativeTabs;
import crafttweaker.api.creativetabs.ICreativeTab;

public class MCCreativeTab implements ICreativeTab
{
    public final CreativeTabs tab;
    private final String label;
    
    public MCCreativeTab(final CreativeTabs tab, final String label) {
        this.tab = tab;
        this.label = label;
    }
    
    public static ICreativeTab getICreativeTab(final CreativeTabs tab) {
        if (tab == null) {
            return null;
        }
        return CraftTweakerMC.creativeTabs.values().stream().filter(ta -> ta.getInternal().equals(tab)).findFirst().orElse(null);
    }
    
    @Override
    public void setBackgroundImageName(final String backgroundImage) {
        this.tab.func_78025_a(backgroundImage);
    }
    
    @Override
    public int getSearchBarWidth() {
        return this.tab.getSearchbarWidth();
    }
    
    @Override
    public String getTabLabel() {
        return this.label;
    }
    
    @Override
    public void setNoScrollBar() {
        this.tab.func_78022_j();
    }
    
    @Override
    public void setNoTitle() {
        this.tab.func_78014_h();
    }
    
    @Override
    public CreativeTabs getInternal() {
        return this.tab;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCCreativeTab that = (MCCreativeTab)o;
        return Objects.equals(this.tab, that.tab) && Objects.equals(this.label, that.label);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.tab, this.label);
    }
}
