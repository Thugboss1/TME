// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap;

import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.block.Block;
import appeng.bootstrap.components.ItemColorComponent;
import java.util.Collections;
import appeng.bootstrap.components.ItemVariantsComponent;
import java.util.function.BiConsumer;
import com.google.common.collect.ImmutableMap;
import net.minecraft.item.ItemBlock;
import appeng.bootstrap.components.ItemModelComponent;
import appeng.bootstrap.components.ItemMeshDefinitionComponent;
import net.minecraft.item.Item;
import java.util.Collection;
import java.util.HashSet;
import java.util.HashMap;
import net.minecraftforge.client.model.IModel;
import net.minecraft.util.ResourceLocation;
import java.util.Set;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.Map;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IItemColor;

class ItemRendering implements IItemRendering
{
    @SideOnly(Side.CLIENT)
    private IItemColor itemColor;
    @SideOnly(Side.CLIENT)
    private ItemMeshDefinition itemMeshDefinition;
    @SideOnly(Side.CLIENT)
    private Map<Integer, ModelResourceLocation> itemModels;
    @SideOnly(Side.CLIENT)
    private Set<ResourceLocation> variants;
    @SideOnly(Side.CLIENT)
    private Map<String, IModel> builtInModels;
    
    ItemRendering() {
        this.itemModels = new HashMap<Integer, ModelResourceLocation>();
        this.variants = new HashSet<ResourceLocation>();
        this.builtInModels = new HashMap<String, IModel>();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IItemRendering meshDefinition(final ItemMeshDefinition meshDefinition) {
        this.itemMeshDefinition = meshDefinition;
        return this;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IItemRendering model(final int meta, final ModelResourceLocation model) {
        this.itemModels.put(meta, model);
        return this;
    }
    
    @Override
    public IItemRendering variants(final Collection<ResourceLocation> resources) {
        this.variants.addAll(resources);
        return this;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IItemRendering color(final IItemColor itemColor) {
        this.itemColor = itemColor;
        return this;
    }
    
    @Override
    public IItemRendering builtInModel(final String name, final IModel model) {
        this.builtInModels.put(name, model);
        return this;
    }
    
    void apply(final FeatureFactory factory, final Item item) {
        if (this.itemMeshDefinition != null) {
            factory.addBootstrapComponent(new ItemMeshDefinitionComponent(item, this.itemMeshDefinition));
        }
        if (!this.itemModels.isEmpty()) {
            factory.addBootstrapComponent(new ItemModelComponent(item, this.itemModels));
        }
        final Set<ResourceLocation> resources = new HashSet<ResourceLocation>(this.variants);
        if (this.itemMeshDefinition == null && this.itemModels.isEmpty()) {
            ModelResourceLocation model;
            if (item instanceof ItemBlock) {
                final Block block = ((ItemBlock)item).func_179223_d();
                final StateMapperHelper helper = new StateMapperHelper(item.getRegistryName());
                model = helper.func_178132_a(block.func_176223_P());
            }
            else {
                model = new ModelResourceLocation(item.getRegistryName(), "inventory");
            }
            factory.addBootstrapComponent(new ItemModelComponent(item, (Map<Integer, ModelResourceLocation>)ImmutableMap.of((Object)0, (Object)model)));
        }
        this.builtInModels.forEach(factory::addBuiltInModel);
        if (!resources.isEmpty()) {
            factory.addBootstrapComponent(new ItemVariantsComponent(item, resources));
        }
        else if (this.itemMeshDefinition != null) {
            factory.addBootstrapComponent(new ItemVariantsComponent(item, (Collection<ResourceLocation>)Collections.emptyList()));
        }
        if (this.itemColor != null) {
            factory.addBootstrapComponent(new ItemColorComponent(item, this.itemColor));
        }
    }
    
    private static class StateMapperHelper extends StateMapperBase
    {
        private final ResourceLocation registryName;
        
        public StateMapperHelper(final ResourceLocation registryName) {
            this.registryName = registryName;
        }
        
        protected ModelResourceLocation func_178132_a(final IBlockState state) {
            return new ModelResourceLocation(this.registryName, this.func_178131_a((Map)state.func_177228_b()));
        }
    }
}
