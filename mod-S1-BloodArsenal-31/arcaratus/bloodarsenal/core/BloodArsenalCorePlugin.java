// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.core;

import WayofTime.bloodmagic.api.impl.BloodMagicRecipeRegistrar;
import WayofTime.bloodmagic.api.IBloodMagicRecipeRegistrar;
import WayofTime.bloodmagic.altar.ComponentType;
import WayofTime.bloodmagic.api.IBloodMagicAPI;
import WayofTime.bloodmagic.api.BloodMagicPlugin;
import WayofTime.bloodmagic.api.IBloodMagicPlugin;

@BloodMagicPlugin
public class BloodArsenalCorePlugin implements IBloodMagicPlugin
{
    public void register(final IBloodMagicAPI apiInterface) {
        apiInterface.registerAltarComponent(RegistrarBloodArsenalBlocks.BLOOD_INFUSED_GLOWSTONE.func_176223_P(), ComponentType.GLOWSTONE.name());
    }
    
    public void registerRecipes(final IBloodMagicRecipeRegistrar recipeRegistrar) {
        RegistrarBloodArsenalRecipes.registerAltarRecipes(recipeRegistrar);
        RegistrarBloodArsenalRecipes.registerTartaricForgeRecipes((BloodMagicRecipeRegistrar)recipeRegistrar);
        RegistrarBloodArsenalRecipes.registerAlchemyArrayRecipes((BloodMagicRecipeRegistrar)recipeRegistrar);
    }
}
