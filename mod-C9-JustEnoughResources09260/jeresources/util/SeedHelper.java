// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.util;

import java.util.Iterator;
import net.minecraft.util.WeightedRandom;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.ForgeHooks;
import java.util.ArrayList;
import jeresources.api.drop.PlantDrop;
import java.util.List;

public class SeedHelper
{
    public static List<PlantDrop> getSeeds() {
        final List<PlantDrop> result = new ArrayList<PlantDrop>();
        final Class seedEntry = ReflectionHelper.findClass("net.minecraftforge.common.ForgeHooks$SeedEntry");
        if (seedEntry == null) {
            return result;
        }
        final List seedList = (List)ReflectionHelper.getPrivateValue((Class)ForgeHooks.class, (Object)null, "seedList");
        for (final Object o : seedList) {
            if (o == null) {
                continue;
            }
            final ItemStack seed = (ItemStack)ReflectionHelper.getPrivateValue(seedEntry, o, "seed");
            if (seed == null) {
                continue;
            }
            if (seed.func_77973_b() == null) {
                continue;
            }
            result.add(new PlantDrop(seed, ((WeightedRandom.Item)o).field_76292_a));
        }
        return result;
    }
}
