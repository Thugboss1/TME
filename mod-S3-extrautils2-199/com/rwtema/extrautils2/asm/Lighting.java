// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.asm;

import java.util.Iterator;
import net.minecraft.util.math.BlockPos;
import com.rwtema.extrautils2.utils.datastructures.WeakLinkedSet;
import com.rwtema.extrautils2.lighting.ILight;
import java.util.Set;
import net.minecraft.world.EnumSkyBlock;
import java.util.HashMap;
import net.minecraft.world.World;
import java.util.WeakHashMap;

public class Lighting
{
    public static final WeakHashMap<World, HashMap<EnumSkyBlock, Set<ILight>>> plusLights;
    public static final WeakHashMap<World, HashMap<EnumSkyBlock, Set<ILight>>> negLights;
    private static final EnumSkyBlock[] removeTypes;
    
    public static void register(final ILight light, final WeakHashMap<World, HashMap<EnumSkyBlock, Set<ILight>>> lightType) {
        final HashMap<EnumSkyBlock, Set<ILight>> enumMap = lightType.computeIfAbsent(light.getLightWorld(), k -> new HashMap());
        for (final EnumSkyBlock type : light.getLightType()) {
            Set<ILight> lightMap = enumMap.get(type);
            if (lightMap == null) {
                lightMap = new WeakLinkedSet<ILight>();
                enumMap.put(type, lightMap);
            }
            lightMap.add(light);
        }
        Set<ILight> lightMap2 = enumMap.get(null);
        if (lightMap2 == null) {
            lightMap2 = new WeakLinkedSet<ILight>();
            enumMap.put(null, lightMap2);
        }
        lightMap2.add(light);
    }
    
    public static void unregister(final ILight light, final WeakHashMap<World, HashMap<EnumSkyBlock, Set<ILight>>> lightType) {
        final HashMap<EnumSkyBlock, Set<ILight>> map = lightType.get(light.getLightWorld());
        if (map == null) {
            return;
        }
        for (final EnumSkyBlock type : Lighting.removeTypes) {
            final Set<ILight> lightMap = map.get(type);
            if (lightMap != null) {
                lightMap.remove(light);
                if (lightMap.isEmpty()) {
                    map.remove(type);
                    if (map.isEmpty()) {
                        lightType.remove(light.getLightWorld());
                    }
                }
            }
        }
    }
    
    public static Set<ILight> getLightList(final World world, final BlockPos pos, final EnumSkyBlock type, final WeakHashMap<World, HashMap<EnumSkyBlock, Set<ILight>>> lightType) {
        final HashMap<EnumSkyBlock, Set<ILight>> enumMap = lightType.get(world);
        if (enumMap == null) {
            return null;
        }
        final Set<ILight> worldMap = enumMap.get(type);
        if (worldMap == null) {
            return null;
        }
        if (worldMap.isEmpty()) {
            enumMap.remove(type);
            if (enumMap.isEmpty()) {
                lightType.remove(world);
            }
            return null;
        }
        return worldMap;
    }
    
    public static int getLightFor(final World world, final EnumSkyBlock type, final BlockPos pos, final int curLevel) {
        if (Lighting.plusLights.isEmpty() && Lighting.negLights.isEmpty()) {
            return curLevel;
        }
        final Set<ILight> negLightList = getLightList(world, pos, type, Lighting.negLights);
        final Set<ILight> plusLightList = getLightList(world, pos, type, Lighting.plusLights);
        if (negLightList != null) {
            float level = (float)curLevel;
            if (plusLightList != null) {
                for (final ILight iLight : plusLightList) {
                    level += iLight.getLightOffset(pos, type);
                    if (level > 15.0f) {
                        break;
                    }
                }
            }
            if (level > 15.0f) {
                level = 15.0f;
            }
            for (final ILight iLight : negLightList) {
                level += iLight.getLightOffset(pos, type);
                if (level < 0.0f) {
                    return 0;
                }
            }
            return Math.max(0, (int)level);
        }
        if (plusLightList == null) {
            return curLevel;
        }
        float level = (float)curLevel;
        for (final ILight iLight : plusLightList) {
            level += iLight.getLightOffset(pos, type);
            if (level > 15.0f) {
                return 15;
            }
        }
        return Math.min((int)level, 15);
    }
    
    public static int getCombinedLight(final World world, final BlockPos pos, final int curLevel) {
        if (Lighting.plusLights.isEmpty() && Lighting.negLights.isEmpty()) {
            return curLevel;
        }
        final Set<ILight> plusLights = getLightList(world, pos, null, Lighting.plusLights);
        final Set<ILight> negLights = getLightList(world, pos, null, Lighting.negLights);
        if (negLights != null) {
            float level = (float)curLevel;
            if (plusLights != null) {
                for (final ILight iLight : plusLights) {
                    level += iLight.getLightOffset(pos, null);
                    if (level >= 15.0f) {
                        break;
                    }
                }
            }
            if (level > 15.0f) {
                level = 15.0f;
            }
            for (final ILight iLight : negLights) {
                level += iLight.getLightOffset(pos, null);
                if (level <= 0.0f) {
                    return 0;
                }
            }
            return (int)level;
        }
        if (curLevel == 15) {
            return 15;
        }
        float level = (float)curLevel;
        if (plusLights != null) {
            for (final ILight iLight : plusLights) {
                level += iLight.getLightOffset(pos, null);
                if (level >= 15.0f) {
                    return 15;
                }
            }
        }
        return (int)level;
    }
    
    static {
        plusLights = new WeakHashMap<World, HashMap<EnumSkyBlock, Set<ILight>>>();
        negLights = new WeakHashMap<World, HashMap<EnumSkyBlock, Set<ILight>>>();
        removeTypes = new EnumSkyBlock[] { null, EnumSkyBlock.BLOCK, EnumSkyBlock.SKY };
    }
}
