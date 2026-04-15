// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.init;

import com.zeitheron.thaumicadditions.api.seals.SealManager;
import com.zeitheron.thaumicadditions.seals.magic.SealPortal;
import com.zeitheron.thaumicadditions.seals.woid.SealPickup;
import com.zeitheron.thaumicadditions.seals.tool.SealHarvestCrops2;
import com.zeitheron.thaumicadditions.seals.tool.SealHarvestCrops1;
import com.zeitheron.thaumicadditions.seals.life.SealFertilizeCrops;
import com.zeitheron.thaumicadditions.seals.earth.SealTillSoil;
import com.zeitheron.thaumicadditions.api.seals.SealInstance;
import com.zeitheron.thaumicadditions.tiles.TileSeal;
import java.util.function.Function;
import com.zeitheron.thaumicadditions.seals.water.SealWaterHydrate;
import com.zeitheron.thaumicadditions.api.seals.SealCombination;
import thaumcraft.api.aspects.Aspect;
import com.zeitheron.thaumicadditions.TAReconstructed;

public class SealsTAR
{
    private static int seals;
    
    public static void init() {
        TAReconstructed.LOG.info("Registering seals...");
        register(new SealCombination(Aspect.WATER, null, null).withDescriptionKey("seal.thaumadditions:fertilesoil"), (Function<TileSeal, SealInstance>)SealWaterHydrate::new);
        register(new SealCombination(Aspect.EARTH, Aspect.EARTH, Aspect.EARTH).withDescriptionKey("seal.thaumadditions:createsoil"), (Function<TileSeal, SealInstance>)SealTillSoil::new);
        register(new SealCombination(Aspect.LIFE, Aspect.PLANT, null).withDescriptionKey("seal.thaumadditions:bonemealcrops"), (Function<TileSeal, SealInstance>)SealFertilizeCrops::new);
        register(new SealCombination(Aspect.TOOL, Aspect.PLANT, null).withDescriptionKey("seal.thaumadditions:harvestcrops1"), (Function<TileSeal, SealInstance>)SealHarvestCrops1::new);
        register(new SealCombination(Aspect.TOOL, Aspect.PLANT, Aspect.ORDER).withDescriptionKey("seal.thaumadditions:harvestcrops2"), (Function<TileSeal, SealInstance>)SealHarvestCrops2::new);
        register(new SealCombination(Aspect.VOID, Aspect.VOID, Aspect.VOID).withDescriptionKey("seal.thaumadditions:pickupitems"), (Function<TileSeal, SealInstance>)SealPickup::new);
        register(new SealPortal.PortalSealCombination(), (Function<TileSeal, SealInstance>)SealPortal::new);
        TAReconstructed.LOG.info("-Registered " + SealsTAR.seals + " seals.");
    }
    
    private static void register(final SealCombination combo, final Function<TileSeal, SealInstance> obtainer) {
        TAReconstructed.LOG.info(" -" + combo + "...");
        SealManager.registerCombination(combo, obtainer);
        ++SealsTAR.seals;
    }
}
