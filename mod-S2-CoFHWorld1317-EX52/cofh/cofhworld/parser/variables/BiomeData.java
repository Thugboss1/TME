// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.variables;

import java.util.List;
import cofh.cofhworld.data.biome.BiomeInfoRarity;
import java.util.Collection;
import java.util.EnumSet;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.BiomeDictionary;
import java.util.ArrayList;
import cofh.shade.com.typesafe.config.ConfigObject;
import cofh.cofhworld.CoFHWorld;
import cofh.cofhworld.data.biome.BiomeInfo;
import cofh.shade.com.typesafe.config.ConfigValue;
import cofh.shade.com.typesafe.config.ConfigList;
import cofh.shade.com.typesafe.config.ConfigValueType;
import cofh.cofhworld.data.biome.BiomeInfoSet;
import cofh.shade.com.typesafe.config.Config;

public class BiomeData
{
    public static BiomeInfoSet parseBiomeRestrictions(final Config biomeEntry) {
        final ConfigValue data = biomeEntry.getValue("value");
        BiomeInfoSet set;
        if (data.valueType() == ConfigValueType.LIST) {
            final ConfigList restrictionList = (ConfigList)data;
            set = new BiomeInfoSet(restrictionList.size());
            for (int i = 0, e = restrictionList.size(); i < e; ++i) {
                final BiomeInfo info = parseBiomeEntry(restrictionList.get(i));
                if (info != null) {
                    set.add(info);
                }
            }
        }
        else {
            set = new BiomeInfoSet(1);
            final BiomeInfo info2 = parseBiomeEntry(data);
            if (info2 != null) {
                set.add(info2);
            }
        }
        return set;
    }
    
    public static BiomeInfo parseBiomeEntry(final ConfigValue biomeEntry) {
        BiomeInfo info = null;
        switch (biomeEntry.valueType()) {
            case NULL: {
                CoFHWorld.log.debug("Null biome entry. Ignoring.");
                break;
            }
            case OBJECT: {
                final Config obj = ((ConfigObject)biomeEntry).toConfig();
                final String type = obj.getString("type");
                final boolean wl = !obj.hasPath("whitelist") || obj.getBoolean("whitelist");
                final ConfigValue value = obj.getValue("entry");
                final List<String> array = (value.valueType() == ConfigValueType.LIST) ? obj.getStringList("entry") : null;
                final String entry = (array != null) ? null : ((String)value.unwrapped());
                final int rarity = obj.hasPath("rarity") ? obj.getInt("rarity") : -1;
                if (!type.equalsIgnoreCase("name")) {
                    Object data;
                    int t;
                    if (type.equalsIgnoreCase("dictionary")) {
                        if (array != null) {
                            final ArrayList<BiomeDictionary.Type> tags = new ArrayList<BiomeDictionary.Type>(array.size());
                            for (int k = 0, j = array.size(); k < j; ++k) {
                                tags.add(BiomeDictionary.Type.getType((String)array.get(k), new BiomeDictionary.Type[0]));
                            }
                            data = tags.toArray(new BiomeDictionary.Type[tags.size()]);
                            t = 6;
                        }
                        else {
                            data = BiomeDictionary.Type.getType(entry, new BiomeDictionary.Type[0]);
                            t = 2;
                        }
                    }
                    else if (type.equalsIgnoreCase("id")) {
                        if (array != null) {
                            final ArrayList<ResourceLocation> ids = new ArrayList<ResourceLocation>(array.size());
                            for (int k = 0, j = array.size(); k < j; ++k) {
                                ids.add(new ResourceLocation((String)array.get(k)));
                            }
                            data = ids;
                            t = 8;
                        }
                        else {
                            data = new ResourceLocation(entry);
                            t = 7;
                        }
                    }
                    else {
                        if (!type.equalsIgnoreCase("temperature")) {
                            CoFHWorld.log.warn("Biome entry of unknown type");
                            break;
                        }
                        if (array != null) {
                            final ArrayList<Biome.TempCategory> temps = new ArrayList<Biome.TempCategory>(array.size());
                            for (int k = 0, j = array.size(); k < j; ++k) {
                                temps.add(Biome.TempCategory.valueOf((String)array.get(k)));
                            }
                            data = EnumSet.copyOf(temps);
                            t = 5;
                        }
                        else {
                            data = Biome.TempCategory.valueOf(entry);
                            t = 1;
                        }
                    }
                    if (data != null) {
                        if (rarity > 0) {
                            info = new BiomeInfoRarity(data, t, wl, rarity);
                        }
                        else {
                            info = new BiomeInfo(data, t, wl);
                        }
                    }
                    break;
                }
                if (array != null) {
                    final List<String> names = array;
                    if (rarity > 0) {
                        info = new BiomeInfoRarity(names, 4, true, rarity);
                    }
                    else {
                        info = new BiomeInfo(names, 4, true);
                    }
                    break;
                }
                if (rarity > 0) {
                    info = new BiomeInfoRarity(entry, rarity);
                    break;
                }
                info = new BiomeInfo(entry);
                break;
            }
            case STRING: {
                info = new BiomeInfo((String)biomeEntry.unwrapped());
                break;
            }
            default: {
                CoFHWorld.log.error("Unknown biome type in at line {}", (Object)biomeEntry.origin().lineNumber());
                break;
            }
        }
        return info;
    }
}
