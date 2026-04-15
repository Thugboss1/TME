// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common;

import java.util.HashMap;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.google.common.collect.UnmodifiableIterator;
import blusunrize.immersiveengineering.common.util.IELogger;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import java.util.Map;

public class NameRemapper
{
    private static final Map<String, String> nameMap;
    
    public static void remap(final RegistryEvent.MissingMappings<?> ev) {
        for (final RegistryEvent.MissingMappings.Mapping miss : ev.getMappings()) {
            final String newName = NameRemapper.nameMap.get(miss.key.func_110623_a());
            if (newName != null) {
                final ResourceLocation newLoc = new ResourceLocation("immersiveengineering", newName);
                final IForgeRegistryEntry newTarget = miss.registry.getValue(newLoc);
                if (newTarget != null) {
                    IELogger.info((Object)("Successfully remapped RegistryEntry " + miss.key));
                    miss.remap(newTarget);
                }
                else {
                    miss.warn();
                }
            }
            else {
                IELogger.error((Object)("Couldn't remap " + miss.key));
            }
        }
    }
    
    static {
        (nameMap = new HashMap<String, String>()).put("woodendecoration", "wooden_decoration");
        NameRemapper.nameMap.put("storageslab", "storage_slab");
        NameRemapper.nameMap.put("stonedecorationstairs_concrete_leaded", "stone_decoration_stairs_concrete_leaded");
        NameRemapper.nameMap.put("fakelight", "fake_light");
        NameRemapper.nameMap.put("woodendevice0", "wooden_device0");
        NameRemapper.nameMap.put("woodendevice1", "wooden_device1");
        NameRemapper.nameMap.put("stonedecoration", "stone_decoration");
        NameRemapper.nameMap.put("metalmultiblock", "metal_multiblock");
        NameRemapper.nameMap.put("clothdevice", "cloth_device");
        NameRemapper.nameMap.put("stonedecorationstairs_concrete", "stone_decoration_stairs_concrete");
        NameRemapper.nameMap.put("treatedwoodstairs2", "treated_wood_stairs2");
        NameRemapper.nameMap.put("treatedwoodstairs1", "treated_wood_stairs1");
        NameRemapper.nameMap.put("treatedwoodstairs0", "treated_wood_stairs0");
        NameRemapper.nameMap.put("stonedevice", "stone_device");
        NameRemapper.nameMap.put("sheetmetalslab", "sheetmetal_slab");
        NameRemapper.nameMap.put("treatedwoodslab", "treated_wood_slab");
        NameRemapper.nameMap.put("metaldevice0", "metal_device0");
        NameRemapper.nameMap.put("metaldevice1", "metal_device1");
        NameRemapper.nameMap.put("stonedecorationstairs_concrete_tile", "stone_decoration_stairs_concrete_tile");
        NameRemapper.nameMap.put("metaldecoration1", "metal_decoration1");
        NameRemapper.nameMap.put("metaldecoration2", "metal_decoration2");
        NameRemapper.nameMap.put("metaldecoration0", "metal_decoration0");
        NameRemapper.nameMap.put("treatedwood", "treated_wood");
        NameRemapper.nameMap.put("stonedecorationslab", "stone_decoration_slab");
        NameRemapper.nameMap.put("stonedecorationstairs_hempcrete", "stone_decoration_stairs_hempcrete");
        NameRemapper.nameMap.put("faradaysuit_feet", "faraday_suit_feet");
        NameRemapper.nameMap.put("faradaysuit_head", "faraday_suit_head");
        NameRemapper.nameMap.put("fakeicon", "fake_icon");
        NameRemapper.nameMap.put("fluorescenttube", "fluorescent_tube");
        NameRemapper.nameMap.put("shaderbag", "shader_bag");
        NameRemapper.nameMap.put("faradaysuit_legs", "faraday_suit_legs");
        NameRemapper.nameMap.put("graphiteelectrode", "graphite_electrode");
        NameRemapper.nameMap.put("faradaysuit_chest", "faraday_suit_chest");
        NameRemapper.nameMap.put("immersiveengineeringflammable", "flammable");
        NameRemapper.nameMap.put("immersiveengineeringslippery", "slippery");
        NameRemapper.nameMap.put("immersiveengineeringconductive", "conductive");
        NameRemapper.nameMap.put("immersiveengineeringsticky", "sticky");
        NameRemapper.nameMap.put("immersiveengineeringstunned", "stunned");
        NameRemapper.nameMap.put("immersiveengineeringconcreteFeet", "concreteFeet");
        NameRemapper.nameMap.put("immersiveengineeringflashed", "flashed");
    }
}
