// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.fluids;

import net.minecraftforge.fml.common.Loader;
import net.minecraft.item.EnumRarity;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;

public class FluidBlood extends Fluid
{
    public FluidBlood(final String name) {
        super(name, new ResourceLocation("vampirism", "blocks/" + name + "_still"), new ResourceLocation("vampirism", "blocks/" + name + "_flow"));
        this.setDensity(1300);
        this.setTemperature(309);
        this.setViscosity(3000);
        this.setRarity(EnumRarity.UNCOMMON);
        if (Loader.isModLoaded("vampirism_integrations")) {
            this.setUnlocalizedName("vampirism." + name + ".vampirism");
        }
        else {
            this.setUnlocalizedName("vampirism." + name);
        }
    }
    
    public int getColor() {
        return -285273839;
    }
}
