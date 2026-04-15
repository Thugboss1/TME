// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.api.impl;

import WayofTime.bloodmagic.api.IBloodMagicBlacklist;
import WayofTime.bloodmagic.api.IBloodMagicRecipeRegistrar;
import WayofTime.bloodmagic.api.IBloodMagicValueManager;
import java.util.List;
import WayofTime.bloodmagic.util.BMLog;
import javax.annotation.Nonnull;
import com.google.common.collect.ArrayListMultimap;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.altar.ComponentType;
import com.google.common.collect.Multimap;
import WayofTime.bloodmagic.api.IBloodMagicAPI;

public class BloodMagicAPI implements IBloodMagicAPI
{
    public static final BloodMagicAPI INSTANCE;
    private final BloodMagicBlacklist blacklist;
    private final BloodMagicRecipeRegistrar recipeRegistrar;
    private final BloodMagicValueManager valueManager;
    private final Multimap<ComponentType, IBlockState> altarComponents;
    
    public BloodMagicAPI() {
        this.blacklist = new BloodMagicBlacklist();
        this.recipeRegistrar = new BloodMagicRecipeRegistrar();
        this.valueManager = new BloodMagicValueManager();
        this.altarComponents = (Multimap<ComponentType, IBlockState>)ArrayListMultimap.create();
    }
    
    @Nonnull
    @Override
    public BloodMagicBlacklist getBlacklist() {
        return this.blacklist;
    }
    
    @Nonnull
    @Override
    public BloodMagicRecipeRegistrar getRecipeRegistrar() {
        return this.recipeRegistrar;
    }
    
    @Nonnull
    @Override
    public BloodMagicValueManager getValueManager() {
        return this.valueManager;
    }
    
    @Override
    public void registerAltarComponent(@Nonnull final IBlockState state, @Nonnull final String componentType) {
        ComponentType component = null;
        for (final ComponentType type : ComponentType.VALUES) {
            if (type.name().equalsIgnoreCase(componentType)) {
                component = type;
                break;
            }
        }
        if (component != null) {
            BMLog.API_VERBOSE.info("Registered {} as a {} altar component.", state, componentType);
            this.altarComponents.put((Object)component, (Object)state);
        }
        else {
            BMLog.API.warn("Invalid Altar component type: {}.", componentType);
        }
    }
    
    @Override
    public void unregisterAltarComponent(@Nonnull final IBlockState state, @Nonnull final String componentType) {
        ComponentType component = null;
        for (final ComponentType type : ComponentType.VALUES) {
            if (type.name().equalsIgnoreCase(componentType)) {
                component = type;
                break;
            }
        }
        if (component != null) {
            BMLog.API_VERBOSE.info("Unregistered {} from being a {} altar component.", state, componentType);
            this.altarComponents.remove((Object)component, (Object)state);
        }
        else {
            BMLog.API.warn("Invalid Altar component type: {}.", componentType);
        }
    }
    
    @Nonnull
    public List<IBlockState> getComponentStates(final ComponentType component) {
        return (List)this.altarComponents.get((Object)component);
    }
    
    static {
        INSTANCE = new BloodMagicAPI();
    }
}
