// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap;

import java.util.Collections;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.function.BiFunction;
import net.minecraftforge.client.model.IModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import appeng.core.features.ItemStackSrc;
import appeng.core.features.ActivityState;
import appeng.api.util.AEColor;
import appeng.core.features.ColoredItemDefinition;
import appeng.api.util.AEColoredItemDefinition;
import appeng.api.definitions.IItemDefinition;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import java.util.function.Supplier;
import appeng.util.Platform;
import java.util.HashMap;
import appeng.bootstrap.components.TileEntityComponent;
import appeng.bootstrap.components.BuiltInModelComponent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import appeng.bootstrap.components.ModelOverrideComponent;
import java.util.List;
import java.util.Map;
import appeng.core.features.AEFeature;

public class FeatureFactory
{
    private final AEFeature[] defaultFeatures;
    private final Map<Class<? extends IBootstrapComponent>, List<IBootstrapComponent>> bootstrapComponents;
    @SideOnly(Side.CLIENT)
    private ModelOverrideComponent modelOverrideComponent;
    @SideOnly(Side.CLIENT)
    private BuiltInModelComponent builtInModelComponent;
    public final TileEntityComponent tileEntityComponent;
    
    public FeatureFactory() {
        this.defaultFeatures = new AEFeature[] { AEFeature.CORE };
        this.bootstrapComponents = new HashMap<Class<? extends IBootstrapComponent>, List<IBootstrapComponent>>();
        this.addBootstrapComponent(this.tileEntityComponent = new TileEntityComponent());
        if (Platform.isClient()) {
            this.addBootstrapComponent(this.modelOverrideComponent = new ModelOverrideComponent());
            this.addBootstrapComponent(this.builtInModelComponent = new BuiltInModelComponent());
        }
    }
    
    private FeatureFactory(final FeatureFactory parent, final AEFeature... defaultFeatures) {
        this.defaultFeatures = defaultFeatures.clone();
        this.bootstrapComponents = parent.bootstrapComponents;
        this.tileEntityComponent = parent.tileEntityComponent;
        if (Platform.isClient()) {
            this.modelOverrideComponent = parent.modelOverrideComponent;
            this.builtInModelComponent = parent.builtInModelComponent;
        }
    }
    
    public IBlockBuilder block(final String id, final Supplier<Block> block) {
        return new BlockDefinitionBuilder(this, id, block).features(this.defaultFeatures);
    }
    
    public IItemBuilder item(final String id, final Supplier<Item> item) {
        return new ItemDefinitionBuilder(this, id, item).features(this.defaultFeatures);
    }
    
    public AEColoredItemDefinition colored(final IItemDefinition target, final int offset) {
        final ColoredItemDefinition definition = new ColoredItemDefinition();
        target.maybeItem().ifPresent(targetItem -> {
            AEColor.VALID_COLORS.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final AEColor color = iterator.next();
                final ActivityState state = ActivityState.from(target.isEnabled());
                definition.add(color, new ItemStackSrc(targetItem, offset + color.ordinal(), state));
            }
            return;
        });
        return definition;
    }
    
    public FeatureFactory features(final AEFeature... features) {
        return new FeatureFactory(this, features);
    }
    
    public void addBootstrapComponent(final IBootstrapComponent component) {
        Arrays.stream(component.getClass().getInterfaces()).filter(i -> IBootstrapComponent.class.isAssignableFrom(i)).forEach(i -> this.addBootstrapComponent(i, component));
    }
    
    private <T extends IBootstrapComponent> void addBootstrapComponent(final Class<? extends IBootstrapComponent> eventType, final T component) {
        this.bootstrapComponents.computeIfAbsent(eventType, c -> new ArrayList()).add((Object)component);
    }
    
    @SideOnly(Side.CLIENT)
    void addBuiltInModel(final String path, final IModel model) {
        this.builtInModelComponent.addModel(path, model);
    }
    
    @SideOnly(Side.CLIENT)
    void addModelOverride(final String resourcePath, final BiFunction<ModelResourceLocation, IBakedModel, IBakedModel> customizer) {
        this.modelOverrideComponent.addOverride(resourcePath, customizer);
    }
    
    public <T extends IBootstrapComponent> Iterator<T> getBootstrapComponents(final Class<T> eventType) {
        return (Iterator<T>)this.bootstrapComponents.getOrDefault(eventType, Collections.emptyList()).iterator();
    }
}
