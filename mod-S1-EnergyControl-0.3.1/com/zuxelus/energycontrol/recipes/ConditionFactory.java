// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.recipes;

import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import net.minecraft.util.JsonUtils;
import java.util.function.BooleanSupplier;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IConditionFactory;

public class ConditionFactory implements IConditionFactory
{
    public BooleanSupplier parse(final JsonContext context, final JsonObject json) {
        final String key = JsonUtils.func_151200_h(json, "config");
        if (key.equals("classic")) {
            return () -> CrossModLoader.getCrossMod("ic2").getProfile() == 1;
        }
        return () -> CrossModLoader.getCrossMod("ic2").getProfile() != 1;
    }
}
