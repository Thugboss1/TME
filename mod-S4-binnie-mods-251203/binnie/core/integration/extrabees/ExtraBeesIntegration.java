// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.integration.extrabees;

import net.minecraftforge.fml.common.Loader;
import forestry.api.genetics.AlleleManager;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.IAlleleSpecies;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.block.Block;
import javax.annotation.Nullable;
import forestry.api.apiculture.IAlleleBeeSpecies;
import binnie.core.IInitializable;

public class ExtraBeesIntegration implements IInitializable
{
    private static final boolean loaded;
    @Nullable
    private static IAlleleBeeSpecies water;
    @Nullable
    private static IAlleleBeeSpecies rock;
    @Nullable
    private static IAlleleBeeSpecies basalt;
    @Nullable
    private static IAlleleBeeSpecies marble;
    private static Block hive;
    
    public static boolean isLoaded() {
        return ExtraBeesIntegration.loaded;
    }
    
    @Override
    public void preInit() {
    }
    
    @Override
    public void init() {
        ExtraBeesIntegration.hive = (Block)ForgeRegistries.BLOCKS.getValue(new ResourceLocation("extrabees", "hive"));
    }
    
    @Override
    public void postInit() {
        ExtraBeesIntegration.water = this.getExtraBeesSpecies("water");
        ExtraBeesIntegration.rock = this.getExtraBeesSpecies("rock");
        ExtraBeesIntegration.basalt = this.getExtraBeesSpecies("basalt");
        ExtraBeesIntegration.marble = this.getExtraBeesSpecies("marble");
    }
    
    public static ItemStack getHive(@Nullable final IAlleleSpecies speciesCurrent) {
        if (speciesCurrent == null || ExtraBeesIntegration.hive == null) {
            return ItemStack.field_190927_a;
        }
        if (speciesCurrent == ExtraBeesIntegration.water) {
            return new ItemStack(ExtraBeesIntegration.hive, 1, 0);
        }
        if (speciesCurrent == ExtraBeesIntegration.rock) {
            return new ItemStack(ExtraBeesIntegration.hive, 1, 1);
        }
        if (speciesCurrent == ExtraBeesIntegration.basalt) {
            return new ItemStack(ExtraBeesIntegration.hive, 1, 2);
        }
        if (speciesCurrent == ExtraBeesIntegration.marble) {
            return new ItemStack(ExtraBeesIntegration.hive, 1, 3);
        }
        return ItemStack.field_190927_a;
    }
    
    @Nullable
    private IAlleleBeeSpecies getExtraBeesSpecies(final String species) {
        return (IAlleleBeeSpecies)AlleleManager.alleleRegistry.getAllele("extrabees.species." + species);
    }
    
    static {
        loaded = Loader.isModLoaded("extrabees");
    }
}
