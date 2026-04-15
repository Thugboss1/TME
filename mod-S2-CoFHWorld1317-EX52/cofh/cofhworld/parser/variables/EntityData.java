// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.variables;

import cofh.shade.com.typesafe.config.Config;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.JsonToNBT;
import cofh.shade.com.typesafe.config.ConfigObject;
import cofh.cofhworld.CoFHWorld;
import cofh.shade.com.typesafe.config.ConfigList;
import cofh.shade.com.typesafe.config.ConfigValueType;
import cofh.cofhworld.util.random.WeightedNBTTag;
import java.util.List;
import cofh.shade.com.typesafe.config.ConfigValue;

public class EntityData
{
    public static boolean parseEntityList(final ConfigValue entityEntry, final List<WeightedNBTTag> list) {
        if (entityEntry.valueType() == ConfigValueType.LIST) {
            final ConfigList blockList = (ConfigList)entityEntry;
            for (int i = 0, e = blockList.size(); i < e; ++i) {
                final WeightedNBTTag entry = parseEntityEntry(blockList.get(i));
                if (entry == null) {
                    return false;
                }
                list.add(entry);
            }
        }
        else {
            final WeightedNBTTag entry2 = parseEntityEntry(entityEntry);
            if (entry2 == null) {
                return false;
            }
            list.add(entry2);
        }
        return true;
    }
    
    public static WeightedNBTTag parseEntityEntry(final ConfigValue entityEntry) {
        switch (entityEntry.valueType()) {
            case NULL: {
                CoFHWorld.log.warn("Null entity entry!");
                return null;
            }
            case OBJECT: {
                final Config entityObject = ((ConfigObject)entityEntry).toConfig();
                NBTTagCompound data = null;
                Label_0184: {
                    if (entityObject.hasPath("spawner-tag")) {
                        try {
                            data = JsonToNBT.func_180713_a(entityObject.getString("spawner-tag"));
                            break Label_0184;
                        }
                        catch (final NBTException e) {
                            CoFHWorld.log.error("Invalid `spawner-tag` value at line {}!", (Object)entityObject.getValue("spawner-tag").origin().lineNumber(), (Object)e);
                            return null;
                        }
                    }
                    if (!entityObject.hasPath("entity")) {
                        CoFHWorld.log.error("`entity` or `spawner-tag` tag missing on object at line {}!", (Object)entityEntry.origin().lineNumber());
                        return null;
                    }
                    data = new NBTTagCompound();
                    final String type = entityObject.getString("entity");
                    data.func_74778_a("EntityId", type);
                }
                final int weight = entityObject.hasPath("weight") ? entityObject.getInt("weight") : 100;
                return new WeightedNBTTag(weight, (NBTBase)data);
            }
            case STRING: {
                final String type2 = (String)entityEntry.unwrapped();
                if (type2 == null) {
                    CoFHWorld.log.error("Invalid entity entry!");
                    return null;
                }
                final NBTTagCompound tag = new NBTTagCompound();
                tag.func_74778_a("EntityId", type2);
                return new WeightedNBTTag(100, (NBTBase)tag);
            }
            default: {
                CoFHWorld.log.warn("Invalid entity entry type at line {}", (Object)entityEntry.origin().lineNumber());
                return null;
            }
        }
    }
}
