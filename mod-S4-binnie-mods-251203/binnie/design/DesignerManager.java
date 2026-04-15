// 
// Decompiled by Procyon v0.6.0
// 

package binnie.design;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import binnie.design.api.IDesignSystem;
import java.util.List;
import binnie.design.api.IDesignCategory;
import binnie.design.api.IDesign;
import java.util.Map;
import binnie.design.api.IDesignManager;

public final class DesignerManager implements IDesignManager
{
    private static final Map<Integer, IDesign> designMap;
    private static final Map<String, IDesignCategory> designCategories;
    private final List<IDesignSystem> systems;
    
    DesignerManager() {
        this.systems = new ArrayList<IDesignSystem>();
    }
    
    @Override
    public void registerDesignSystem(final IDesignSystem system) {
        this.systems.add(system);
    }
    
    @Override
    public Collection<IDesignSystem> getDesignSystems() {
        return this.systems;
    }
    
    @Override
    public boolean registerDesign(final int index, final IDesign design) {
        return DesignerManager.designMap.put(index, design) == null;
    }
    
    @Override
    public int getDesignIndex(final IDesign design) {
        for (final Integer integer : DesignerManager.designMap.keySet()) {
            if (DesignerManager.designMap.get(integer).equals(design)) {
                return integer;
            }
        }
        return -1;
    }
    
    @Override
    public IDesign getDesign(final int index) {
        return DesignerManager.designMap.get(index);
    }
    
    @Override
    public boolean registerDesignCategory(final IDesignCategory category) {
        return DesignerManager.designCategories.put(category.getId(), category) == null;
    }
    
    @Override
    public Collection<IDesignCategory> getAllDesignCategories() {
        final List<IDesignCategory> categories = new ArrayList<IDesignCategory>();
        for (final IDesignCategory category : DesignerManager.designCategories.values()) {
            if (category.getDesigns().size() > 0) {
                categories.add(category);
            }
        }
        return categories;
    }
    
    @Override
    public List<IDesign> getSortedDesigns() {
        final List<IDesign> designs = new ArrayList<IDesign>();
        for (final IDesignCategory category : this.getAllDesignCategories()) {
            designs.addAll(category.getDesigns());
        }
        return designs;
    }
    
    static {
        designMap = new LinkedHashMap<Integer, IDesign>();
        designCategories = new HashMap<String, IDesignCategory>();
    }
}
