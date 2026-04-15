// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.api.seals;

import java.util.HashMap;
import java.util.ArrayList;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.thaumicadditions.tiles.TileSeal;
import java.util.function.Function;
import java.util.Map;
import java.util.List;

public class SealManager
{
    private static final List<SealCombination> combinations;
    private static final Map<SealCombination, Function<TileSeal, SealInstance>> instances;
    public static ThreadLocal<Boolean> CROP_SEAL_DROP_GET;
    
    public static SealCombination getCombination(final TileSeal seal) {
        for (int i = 0; i < SealManager.combinations.size(); ++i) {
            if (SealManager.combinations.get(i).isValid(seal)) {
                return SealManager.combinations.get(i);
            }
        }
        return null;
    }
    
    public static SealInstance makeInstance(final TileSeal seal, final SealCombination combo, @Nullable final NBTTagCompound nbt) {
        final Function<TileSeal, SealInstance> instanceMaker = SealManager.instances.get(combo);
        if (instanceMaker != null) {
            final SealInstance inst = instanceMaker.apply(seal);
            if (nbt != null) {
                inst.readFromNBT(nbt);
            }
            return inst;
        }
        return null;
    }
    
    public static void registerCombination(final SealCombination combination, final Function<TileSeal, SealInstance> instanceMaker) {
        SealManager.combinations.add(combination);
        SealManager.instances.put(combination, instanceMaker);
    }
    
    static {
        combinations = new ArrayList<SealCombination>();
        instances = new HashMap<SealCombination, Function<TileSeal, SealInstance>>();
        SealManager.CROP_SEAL_DROP_GET = ThreadLocal.withInitial(() -> false);
    }
}
