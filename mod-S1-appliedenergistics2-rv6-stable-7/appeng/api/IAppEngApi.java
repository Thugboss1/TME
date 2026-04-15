// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api;

import appeng.api.util.IClientHelper;
import appeng.api.definitions.IDefinitions;
import appeng.api.parts.IPartHelper;
import appeng.api.networking.IGridHelper;
import appeng.api.storage.IStorageHelper;
import appeng.api.features.IRegistryContainer;

@AEInjectable
public interface IAppEngApi
{
    IRegistryContainer registries();
    
    IStorageHelper storage();
    
    IGridHelper grid();
    
    IPartHelper partHelper();
    
    IDefinitions definitions();
    
    IClientHelper client();
}
