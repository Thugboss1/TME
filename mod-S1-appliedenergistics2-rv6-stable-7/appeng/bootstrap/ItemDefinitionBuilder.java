// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap;

import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.block.BlockDispenser;
import appeng.core.AEConfig;
import appeng.core.features.ItemDefinition;
import java.util.Collection;
import java.util.Collections;
import appeng.util.Platform;
import appeng.core.CreativeTab;
import java.util.ArrayList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import java.util.function.Function;
import java.util.List;
import appeng.core.features.AEFeature;
import java.util.EnumSet;
import net.minecraft.item.Item;
import java.util.function.Supplier;

class ItemDefinitionBuilder implements IItemBuilder
{
    private final FeatureFactory factory;
    private final String registryName;
    private final Supplier<Item> itemSupplier;
    private final EnumSet<AEFeature> features;
    private final List<Function<Item, IBootstrapComponent>> boostrapComponents;
    private Supplier<IBehaviorDispenseItem> dispenserBehaviorSupplier;
    @SideOnly(Side.CLIENT)
    private ItemRendering itemRendering;
    private CreativeTabs creativeTab;
    
    ItemDefinitionBuilder(final FeatureFactory factory, final String registryName, final Supplier<Item> itemSupplier) {
        this.features = EnumSet.noneOf(AEFeature.class);
        this.boostrapComponents = new ArrayList<Function<Item, IBootstrapComponent>>();
        this.creativeTab = CreativeTab.instance;
        this.factory = factory;
        this.registryName = registryName;
        this.itemSupplier = itemSupplier;
        if (Platform.isClient()) {
            this.itemRendering = new ItemRendering();
        }
    }
    
    @Override
    public IItemBuilder bootstrap(final Function<Item, IBootstrapComponent> component) {
        this.boostrapComponents.add(component);
        return this;
    }
    
    @Override
    public IItemBuilder features(final AEFeature... features) {
        this.features.clear();
        this.addFeatures(features);
        return this;
    }
    
    @Override
    public IItemBuilder addFeatures(final AEFeature... features) {
        Collections.addAll(this.features, features);
        return this;
    }
    
    @Override
    public IItemBuilder creativeTab(final CreativeTabs tab) {
        this.creativeTab = tab;
        return this;
    }
    
    @Override
    public IItemBuilder rendering(final ItemRenderingCustomizer callback) {
        if (Platform.isClient()) {
            this.customizeForClient(callback);
        }
        return this;
    }
    
    @Override
    public IItemBuilder dispenserBehavior(final Supplier<IBehaviorDispenseItem> behavior) {
        this.dispenserBehaviorSupplier = behavior;
        return this;
    }
    
    @SideOnly(Side.CLIENT)
    private void customizeForClient(final ItemRenderingCustomizer callback) {
        callback.customize(this.itemRendering);
    }
    
    @Override
    public ItemDefinition build() {
        if (!AEConfig.instance().areFeaturesEnabled(this.features)) {
            return new ItemDefinition(this.registryName, null);
        }
        final Item item = this.itemSupplier.get();
        item.setRegistryName("appliedenergistics2", this.registryName);
        final ItemDefinition definition = new ItemDefinition(this.registryName, item);
        item.func_77655_b("appliedenergistics2." + this.registryName);
        item.func_77637_a(this.creativeTab);
        this.boostrapComponents.forEach(component -> this.factory.addBootstrapComponent(component.apply(item)));
        if (this.dispenserBehaviorSupplier != null) {
            this.factory.addBootstrapComponent(side -> {
                final IBehaviorDispenseItem behavior = this.dispenserBehaviorSupplier.get();
                BlockDispenser.field_149943_a.func_82595_a((Object)item, (Object)behavior);
                return;
            });
        }
        this.factory.addBootstrapComponent((side, reg) -> reg.register((IForgeRegistryEntry)item));
        if (Platform.isClient()) {
            this.itemRendering.apply(this.factory, item);
        }
        return definition;
    }
}
