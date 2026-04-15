// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap;

import appeng.core.features.ItemDefinition;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import java.util.function.Supplier;
import net.minecraft.creativetab.CreativeTabs;
import appeng.core.features.AEFeature;
import net.minecraft.item.Item;
import java.util.function.Function;

public interface IItemBuilder
{
    IItemBuilder bootstrap(final Function<Item, IBootstrapComponent> p0);
    
    IItemBuilder features(final AEFeature... p0);
    
    IItemBuilder addFeatures(final AEFeature... p0);
    
    IItemBuilder creativeTab(final CreativeTabs p0);
    
    IItemBuilder rendering(final ItemRenderingCustomizer p0);
    
    IItemBuilder dispenserBehavior(final Supplier<IBehaviorDispenseItem> p0);
    
    ItemDefinition build();
}
