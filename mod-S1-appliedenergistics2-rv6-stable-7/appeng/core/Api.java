// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core;

import appeng.api.parts.IPartHelper;
import appeng.api.definitions.IDefinitions;
import appeng.core.api.ApiClientHelper;
import appeng.core.features.registries.PartModels;
import appeng.core.features.registries.RegistryContainer;
import appeng.core.api.ApiGrid;
import appeng.core.api.ApiStorage;
import appeng.api.util.IClientHelper;
import appeng.api.networking.IGridHelper;
import appeng.api.storage.IStorageHelper;
import appeng.api.features.IRegistryContainer;
import appeng.core.api.ApiPart;
import appeng.api.IAppEngApi;

public final class Api implements IAppEngApi
{
    public static final Api INSTANCE;
    private final ApiPart partHelper;
    private final IRegistryContainer registryContainer;
    private final IStorageHelper storageHelper;
    private final IGridHelper networkHelper;
    private final ApiDefinitions definitions;
    private final IClientHelper client;
    
    private Api() {
        this.storageHelper = new ApiStorage();
        this.networkHelper = new ApiGrid();
        this.registryContainer = new RegistryContainer();
        this.partHelper = new ApiPart();
        this.definitions = new ApiDefinitions((PartModels)this.registryContainer.partModels());
        this.client = new ApiClientHelper();
    }
    
    public PartModels getPartModels() {
        return (PartModels)this.registryContainer.partModels();
    }
    
    @Override
    public IRegistryContainer registries() {
        return this.registryContainer;
    }
    
    @Override
    public IStorageHelper storage() {
        return this.storageHelper;
    }
    
    @Override
    public IGridHelper grid() {
        return this.networkHelper;
    }
    
    @Override
    public ApiPart partHelper() {
        return this.partHelper;
    }
    
    @Override
    public ApiDefinitions definitions() {
        return this.definitions;
    }
    
    @Override
    public IClientHelper client() {
        return this.client;
    }
    
    static {
        INSTANCE = new Api();
    }
}
