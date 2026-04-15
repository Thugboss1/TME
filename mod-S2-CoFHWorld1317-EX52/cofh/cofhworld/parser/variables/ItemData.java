// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.variables;

import net.minecraft.nbt.NBTTagCompound;
import cofh.shade.com.typesafe.config.Config;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.JsonToNBT;
import net.minecraftforge.oredict.OreDictionary;
import cofh.cofhworld.CoFHWorld;
import cofh.cofhworld.util.Utils;
import cofh.shade.com.typesafe.config.ConfigObject;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import cofh.shade.com.typesafe.config.ConfigList;
import cofh.shade.com.typesafe.config.ConfigValueType;
import cofh.cofhworld.util.random.WeightedItemStack;
import java.util.List;
import cofh.shade.com.typesafe.config.ConfigValue;

public class ItemData
{
    public static boolean parseItemList(final ConfigValue itemEntry, final List<WeightedItemStack> list) {
        if (itemEntry.valueType() == ConfigValueType.LIST) {
            final ConfigList configList = (ConfigList)itemEntry;
            for (int i = 0, e = configList.size(); i < e; ++i) {
                final WeightedItemStack entry = parseItemEntry(configList.get(i));
                if (entry == null) {
                    return false;
                }
                list.add(entry);
            }
        }
        else {
            final WeightedItemStack entry2 = parseItemEntry(itemEntry);
            if (entry2 == null) {
                return false;
            }
            list.add(entry2);
        }
        return true;
    }
    
    public static WeightedItemStack parseItemEntry(final ConfigValue itemEntry) {
        if (itemEntry.valueType() == ConfigValueType.NULL) {
            return null;
        }
        int metadata = 0;
        int stackSize = 1;
        int chance = 100;
        ItemStack stack;
        if (itemEntry.valueType() != ConfigValueType.OBJECT) {
            stack = new ItemStack((Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation(String.valueOf(itemEntry.unwrapped()))), 1, metadata);
        }
        else {
            final Config itemObject = ((ConfigObject)itemEntry).toConfig();
            if (itemObject.hasPath("metadata")) {
                metadata = itemObject.getInt("metadata");
            }
            if (itemObject.hasPath("count")) {
                stackSize = itemObject.getInt("count");
            }
            else if (itemObject.hasPath("stack-size")) {
                stackSize = itemObject.getInt("stack-size");
            }
            else if (itemObject.hasPath("amount")) {
                stackSize = itemObject.getInt("amount");
            }
            if (stackSize <= 0) {
                stackSize = 1;
            }
            if (itemObject.hasPath("weight")) {
                chance = itemObject.getInt("weight");
            }
            if (itemObject.hasPath("ore-name")) {
                final String oreName = itemObject.getString("ore-name");
                if (!Utils.oreNameExists(oreName)) {
                    CoFHWorld.log.error("Invalid ore name `{}` for item at line {}!", (Object)oreName, (Object)itemEntry.origin().lineNumber());
                    return null;
                }
                final ItemStack oreStack = (ItemStack)OreDictionary.getOres(oreName, false).get(0);
                stack = Utils.cloneStack(oreStack, stackSize);
            }
            else {
                if (!itemObject.hasPath("name")) {
                    CoFHWorld.log.error("Item entry missing valid name or ore name at line {}!", (Object)itemEntry.origin().lineNumber());
                    return null;
                }
                stack = new ItemStack((Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation(itemObject.getString("name"))), stackSize, metadata);
            }
            if (itemObject.hasPath("nbt")) {
                try {
                    final NBTTagCompound tagCompound = JsonToNBT.func_180713_a(itemObject.getString("nbt"));
                    stack.func_77982_d(tagCompound);
                }
                catch (final NBTException t) {
                    CoFHWorld.log.error("Item has invalid NBT data at line {}.", (Object)itemObject.getValue("nbt").origin().lineNumber(), (Object)t);
                }
            }
        }
        return new WeightedItemStack(stack, chance);
    }
}
