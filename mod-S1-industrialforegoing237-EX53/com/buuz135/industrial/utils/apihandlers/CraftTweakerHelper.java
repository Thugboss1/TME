// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers;

import com.buuz135.industrial.utils.apihandlers.crafttweaker.CTExtractor;
import com.buuz135.industrial.utils.apihandlers.crafttweaker.CTFluidDictionary;
import com.buuz135.industrial.utils.apihandlers.crafttweaker.CTProteinReactor;
import com.buuz135.industrial.utils.apihandlers.crafttweaker.CTSludgeRefiner;
import com.buuz135.industrial.utils.apihandlers.crafttweaker.CTLaserDrill;
import crafttweaker.CraftTweakerAPI;
import com.buuz135.industrial.utils.apihandlers.crafttweaker.CTBioReactor;

public class CraftTweakerHelper
{
    public static void register() {
        CraftTweakerAPI.registerClass((Class)CTBioReactor.class);
        CraftTweakerAPI.registerClass((Class)CTLaserDrill.class);
        CraftTweakerAPI.registerClass((Class)CTSludgeRefiner.class);
        CraftTweakerAPI.registerClass((Class)CTProteinReactor.class);
        CraftTweakerAPI.registerClass((Class)CTFluidDictionary.class);
        CraftTweakerAPI.registerClass((Class)CTExtractor.class);
    }
}
