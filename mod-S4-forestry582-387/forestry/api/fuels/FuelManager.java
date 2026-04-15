// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.fuels;

import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.ItemStack;
import java.util.Map;

public class FuelManager
{
    public static Map<ItemStack, FermenterFuel> fermenterFuel;
    public static Map<ItemStack, MoistenerFuel> moistenerResource;
    public static Map<ItemStack, RainSubstrate> rainSubstrate;
    public static Map<Fluid, EngineBronzeFuel> bronzeEngineFuel;
    public static Map<ItemStack, EngineCopperFuel> copperEngineFuel;
    public static Map<Fluid, GeneratorFuel> generatorFuel;
}
