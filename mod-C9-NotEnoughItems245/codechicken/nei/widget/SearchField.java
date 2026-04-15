// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.widget;

import java.util.Iterator;
import java.util.LinkedList;
import codechicken.lib.item.filtering.IItemFilter;
import java.util.regex.PatternSyntaxException;
import java.util.regex.Pattern;
import net.minecraft.util.text.TextFormatting;
import codechicken.nei.config.KeyBindings;
import codechicken.nei.util.ItemList;
import codechicken.lib.gui.GuiDraw;
import java.awt.Color;
import codechicken.nei.jei.EnumItemBrowser;
import codechicken.nei.jei.JEIIntegrationManager;
import codechicken.nei.NEIClientConfig;
import codechicken.nei.api.API;
import java.util.List;
import codechicken.lib.item.filtering.IItemFilterProvider;

public class SearchField extends TextField implements IItemFilterProvider
{
    public static List<ISearchProvider> searchProviders;
    long lastclicktime;
    
    public SearchField(final String ident) {
        super(ident);
        API.addItemFilter((IItemFilterProvider)this);
        API.addSearchProvider(new DefaultSearchProvider());
    }
    
    public static boolean searchInventories() {
        return NEIClientConfig.world.nbt.func_74767_n("searchinventories");
    }
    
    @Override
    public int getTextColour() {
        if (JEIIntegrationManager.itemPanelOwner == EnumItemBrowser.JEI) {
            if (JEIIntegrationManager.getFilteredItems().size() != 0) {
                return super.getTextColour();
            }
        }
        else if (ItemPanel.items.size() != 0) {
            return super.getTextColour();
        }
        return Color.red.getRGB();
    }
    
    @Override
    public void drawBox() {
        if (searchInventories()) {
            GuiDraw.drawGradientRect(this.x, this.y, this.w, this.h, -256, -4149248);
        }
        else {
            GuiDraw.drawRect(this.x, this.y, this.w, this.h, -6250336);
        }
        GuiDraw.drawRect(this.x + 1, this.y + 1, this.w - 2, this.h - 2, -16777216);
    }
    
    @Override
    public boolean handleClick(final int mousex, final int mousey, final int button) {
        if (button == 0) {
            if (this.focused() && System.currentTimeMillis() - this.lastclicktime < 500L) {
                NEIClientConfig.world.nbt.func_74757_a("searchinventories", !searchInventories());
                NEIClientConfig.world.saveNBT();
            }
            else {
                this.lastclicktime = System.currentTimeMillis();
            }
        }
        return super.handleClick(mousex, mousey, button);
    }
    
    @Override
    public void onTextChange(final String oldText) {
        NEIClientConfig.setSearchExpression(this.text());
        ItemList.updateFilter.restart();
    }
    
    public void lastKeyTyped(final int keyID, final char keyChar) {
        if (KeyBindings.get("nei.options.keys.gui.search").isActiveAndMatches(keyID)) {
            this.setFocus(true);
        }
    }
    
    @Override
    public String filterText(final String s) {
        return TextFormatting.func_110646_a(s);
    }
    
    public static Pattern getPattern(String search) {
        switch (NEIClientConfig.getIntSetting("inventory.searchmode")) {
            case 0: {
                search = "\\Q" + search + "\\E";
                break;
            }
            case 1: {
                search = search.replace(".", "").replace("?", ".").replace("*", ".+?");
                break;
            }
        }
        Pattern pattern = null;
        try {
            pattern = Pattern.compile(search);
        }
        catch (final PatternSyntaxException ex) {}
        return (pattern == null || pattern.toString().length() == 0) ? null : pattern;
    }
    
    public IItemFilter getFilter() {
        final String s_filter = this.text().toLowerCase();
        final List<IItemFilter> primary = new LinkedList<IItemFilter>();
        final List<IItemFilter> secondary = new LinkedList<IItemFilter>();
        for (final ISearchProvider p : SearchField.searchProviders) {
            final IItemFilter filter = p.getFilter(s_filter);
            if (filter != null) {
                (p.isPrimary() ? primary : secondary).add(filter);
            }
        }
        if (!primary.isEmpty()) {
            return (IItemFilter)new ItemList.AnyMultiItemFilter(primary);
        }
        if (!secondary.isEmpty()) {
            return (IItemFilter)new ItemList.AnyMultiItemFilter(secondary);
        }
        return (IItemFilter)new ItemList.EverythingItemFilter();
    }
    
    static {
        SearchField.searchProviders = new LinkedList<ISearchProvider>();
    }
    
    private static class DefaultSearchProvider implements ISearchProvider
    {
        @Override
        public boolean isPrimary() {
            return false;
        }
        
        @Override
        public IItemFilter getFilter(final String searchText) {
            final Pattern pattern = SearchField.getPattern(searchText);
            return (IItemFilter)((pattern == null) ? null : new ItemList.PatternItemFilter(pattern));
        }
    }
    
    public interface ISearchProvider
    {
        boolean isPrimary();
        
        IItemFilter getFilter(final String p0);
    }
}
