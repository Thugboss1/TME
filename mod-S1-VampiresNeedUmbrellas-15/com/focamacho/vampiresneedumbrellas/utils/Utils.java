// 
// Decompiled by Procyon v0.6.0
// 

package com.focamacho.vampiresneedumbrellas.utils;

import net.minecraftforge.fml.common.Loader;
import net.minecraft.util.ResourceLocation;

public class Utils
{
    public static final boolean isVampirismLoaded;
    public static final boolean isBaublesLoaded;
    
    public static String getColorNameFromNumber(final int number) {
        switch (number) {
            case 0: {
                return "black";
            }
            case 1: {
                return "red";
            }
            case 2: {
                return "cactus_green";
            }
            case 3: {
                return "brown";
            }
            case 4: {
                return "lapis_blue";
            }
            case 5: {
                return "purple";
            }
            case 6: {
                return "cyan";
            }
            case 7: {
                return "light_gray";
            }
            case 8: {
                return "gray";
            }
            case 9: {
                return "pink";
            }
            case 10: {
                return "lime_green";
            }
            case 11: {
                return "yellow";
            }
            case 12: {
                return "light_blue";
            }
            case 13: {
                return "magenta";
            }
            case 14: {
                return "orange";
            }
            case 15: {
                return "white";
            }
            default: {
                return "";
            }
        }
    }
    
    public static ResourceLocation getResourceLocationFromRegistry(final ResourceLocation registry) {
        if (registry.toString().contains("rod") || registry.toString().contains("creative")) {
            return registry;
        }
        if (registry.toString().contains("iron_umbrella")) {
            return new ResourceLocation("vampiresneedumbrellas", "iron_umbrella");
        }
        if (registry.toString().contains("gold_umbrella")) {
            return new ResourceLocation("vampiresneedumbrellas", "gold_umbrella");
        }
        if (registry.toString().contains("diamond_umbrella")) {
            return new ResourceLocation("vampiresneedumbrellas", "diamond_umbrella");
        }
        return null;
    }
    
    static {
        isVampirismLoaded = Loader.isModLoaded("vampirism");
        isBaublesLoaded = Loader.isModLoaded("baubles");
    }
}
