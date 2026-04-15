// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.items;

import forestry.api.lepidopterology.EnumFlutterType;
import forestry.core.items.ItemRegistry;

public class ItemRegistryLepidopterology extends ItemRegistry
{
    public final ItemButterflyGE butterflyGE;
    public final ItemButterflyGE serumGE;
    public final ItemButterflyGE caterpillarGE;
    public final ItemButterflyGE cocoonGE;
    
    public ItemRegistryLepidopterology() {
        this.butterflyGE = ItemRegistry.registerItem(new ItemButterflyGE(EnumFlutterType.BUTTERFLY), "butterfly_ge");
        this.serumGE = ItemRegistry.registerItem(new ItemButterflyGE(EnumFlutterType.SERUM), "serum_ge");
        this.caterpillarGE = ItemRegistry.registerItem(new ItemButterflyGE(EnumFlutterType.CATERPILLAR), "caterpillar_ge");
        this.cocoonGE = ItemRegistry.registerItem(new ItemButterflyGE(EnumFlutterType.COCOON), "cocoon_ge");
    }
}
