// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features.registries;

import appeng.api.features.IWorldGen;
import appeng.core.features.registries.cell.CellRegistry;
import appeng.core.features.registries.charger.ChargerRegistry;
import appeng.core.features.registries.inscriber.InscriberRegistry;
import appeng.core.features.registries.grinder.GrinderRecipeManager;
import appeng.api.parts.IPartModels;
import appeng.api.features.IRecipeHandlerRegistry;
import appeng.api.features.IPlayerRegistry;
import appeng.api.features.IMatterCannonAmmoRegistry;
import appeng.api.movable.IMovableRegistry;
import appeng.api.features.IP2PTunnelRegistry;
import appeng.api.networking.IGridCacheRegistry;
import appeng.api.features.IWirelessTermRegistry;
import appeng.api.features.ISpecialComparisonRegistry;
import appeng.api.features.ILocatableRegistry;
import appeng.api.storage.ICellRegistry;
import appeng.api.features.IChargerRegistry;
import appeng.api.features.IInscriberRegistry;
import appeng.api.features.IGrinderRegistry;
import appeng.api.features.IRegistryContainer;

public class RegistryContainer implements IRegistryContainer
{
    private final IGrinderRegistry grinder;
    private final IInscriberRegistry inscriber;
    private final IChargerRegistry charger;
    private final ICellRegistry cell;
    private final ILocatableRegistry locatable;
    private final ISpecialComparisonRegistry comparison;
    private final IWirelessTermRegistry wireless;
    private final IGridCacheRegistry gridCache;
    private final IP2PTunnelRegistry p2pTunnel;
    private final IMovableRegistry movable;
    private final IMatterCannonAmmoRegistry matterCannonReg;
    private final IPlayerRegistry playerRegistry;
    private final IRecipeHandlerRegistry recipeReg;
    private final IPartModels partModels;
    
    public RegistryContainer() {
        this.grinder = new GrinderRecipeManager();
        this.inscriber = new InscriberRegistry();
        this.charger = new ChargerRegistry();
        this.cell = new CellRegistry();
        this.locatable = new LocatableRegistry();
        this.comparison = new SpecialComparisonRegistry();
        this.wireless = new WirelessRegistry();
        this.gridCache = new GridCacheRegistry();
        this.p2pTunnel = new P2PTunnelRegistry();
        this.movable = new MovableTileRegistry();
        this.matterCannonReg = new MatterCannonAmmoRegistry();
        this.playerRegistry = new PlayerRegistry();
        this.recipeReg = new RecipeHandlerRegistry();
        this.partModels = new PartModels();
    }
    
    @Override
    public IMovableRegistry movable() {
        return this.movable;
    }
    
    @Override
    public IGridCacheRegistry gridCache() {
        return this.gridCache;
    }
    
    @Override
    public ISpecialComparisonRegistry specialComparison() {
        return this.comparison;
    }
    
    @Override
    public IWirelessTermRegistry wireless() {
        return this.wireless;
    }
    
    @Override
    public ICellRegistry cell() {
        return this.cell;
    }
    
    @Override
    public IGrinderRegistry grinder() {
        return this.grinder;
    }
    
    @Override
    public IInscriberRegistry inscriber() {
        return this.inscriber;
    }
    
    @Override
    public IChargerRegistry charger() {
        return this.charger;
    }
    
    @Override
    public ILocatableRegistry locatable() {
        return this.locatable;
    }
    
    @Override
    public IP2PTunnelRegistry p2pTunnel() {
        return this.p2pTunnel;
    }
    
    @Override
    public IMatterCannonAmmoRegistry matterCannon() {
        return this.matterCannonReg;
    }
    
    @Override
    public IPlayerRegistry players() {
        return this.playerRegistry;
    }
    
    @Override
    public IRecipeHandlerRegistry recipes() {
        return this.recipeReg;
    }
    
    @Override
    public IWorldGen worldgen() {
        return WorldGenRegistry.INSTANCE;
    }
    
    @Override
    public IPartModels partModels() {
        return this.partModels;
    }
}
