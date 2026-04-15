// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer;

import java.util.HashMap;
import javax.annotation.Nullable;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DeepCustomizationLayerRegistry
{
    protected static Map<String, DeepCustomizationLayer> layers;
    
    public static void registerLayer(final DeepCustomizationLayer layer) {
        DeepCustomizationLayerRegistry.layers.put(layer.getParentMenuIdentifier(), layer);
    }
    
    public static void unregisterLayer(final DeepCustomizationLayer layer) {
        DeepCustomizationLayerRegistry.layers.remove(layer.getParentMenuIdentifier());
    }
    
    public static void unregisterLayer(final String menuIdentifier) {
        DeepCustomizationLayerRegistry.layers.remove(menuIdentifier);
    }
    
    public static Map<String, DeepCustomizationLayer> getLayersMap() {
        return DeepCustomizationLayerRegistry.layers;
    }
    
    public static List<DeepCustomizationLayer> getLayersList() {
        final List<DeepCustomizationLayer> l = new ArrayList<DeepCustomizationLayer>();
        l.addAll(DeepCustomizationLayerRegistry.layers.values());
        return l;
    }
    
    @Nullable
    public static DeepCustomizationLayer getLayerByMenuIdentifier(final String menuIdentifier) {
        return DeepCustomizationLayerRegistry.layers.get(menuIdentifier);
    }
    
    public boolean hasLayerForMenuIdentifier(final String menuIdentifier) {
        return getLayerByMenuIdentifier(menuIdentifier) != null;
    }
    
    static {
        DeepCustomizationLayerRegistry.layers = new HashMap<String, DeepCustomizationLayer>();
    }
}
