// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core;

import appeng.api.definitions.IBlocks;
import appeng.api.definitions.IItems;
import appeng.api.definitions.IMaterials;
import appeng.api.definitions.IParts;
import appeng.core.features.registries.PartModels;
import appeng.bootstrap.FeatureFactory;
import appeng.core.api.definitions.ApiParts;
import appeng.core.api.definitions.ApiMaterials;
import appeng.core.api.definitions.ApiItems;
import appeng.core.api.definitions.ApiBlocks;
import appeng.api.definitions.IDefinitions;

public final class ApiDefinitions implements IDefinitions
{
    private ApiBlocks blocks;
    private ApiItems items;
    private final ApiMaterials materials;
    private final ApiParts parts;
    private final FeatureFactory registry;
    
    public ApiDefinitions(final PartModels partModels) {
        this.registry = new FeatureFactory();
        this.blocks = new ApiBlocks(this.registry, partModels);
        this.items = new ApiItems(this.registry);
        this.materials = new ApiMaterials(this.registry);
        this.parts = new ApiParts(this.registry, partModels);
    }
    
    public FeatureFactory getRegistry() {
        return this.registry;
    }
    
    @Override
    public ApiBlocks blocks() {
        return this.blocks;
    }
    
    @Override
    public ApiItems items() {
        return this.items;
    }
    
    @Override
    public ApiMaterials materials() {
        return this.materials;
    }
    
    @Override
    public ApiParts parts() {
        return this.parts;
    }
}
