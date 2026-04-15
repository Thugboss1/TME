// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.json;

import java.util.HashMap;
import jeresources.api.restrictions.DimensionRestriction;
import java.util.Iterator;
import jeresources.api.distributions.DistributionBase;
import java.util.List;
import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import java.io.FileNotFoundException;
import jeresources.entry.WorldGenEntry;
import jeresources.registry.WorldGenRegistry;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.JsonToNBT;
import com.google.gson.JsonElement;
import jeresources.api.drop.LootDrop;
import java.util.LinkedList;
import jeresources.api.distributions.DistributionCustom;
import jeresources.api.distributions.DistributionHelpers;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.Loader;
import java.io.Reader;
import java.io.FileReader;
import com.google.gson.JsonParser;
import jeresources.config.ConfigHandler;
import jeresources.api.restrictions.Restriction;
import java.util.Map;

public class WorldGenAdapter
{
    private static Map<String, Restriction> map;
    
    public static boolean hasWorldGenDIYData() {
        return ConfigHandler.getWorldGenFile().exists();
    }
    
    public static boolean readDIYData() {
        final JsonParser parser = new JsonParser();
        try {
            final JsonElement base = parser.parse((Reader)new FileReader(ConfigHandler.getWorldGenFile()));
            if (!base.isJsonArray() || base.getAsJsonArray().size() == 0) {
                return false;
            }
            final JsonArray array = base.getAsJsonArray();
            for (int i = 0; i < array.size(); ++i) {
                final JsonObject obj = array.get(i).getAsJsonObject();
                final JsonElement element = obj.get("mod");
                if (element == null || Loader.isModLoaded(element.getAsString())) {
                    final String block = obj.get("block").getAsString();
                    final JsonElement distribElement = obj.get("distrib");
                    if (distribElement != null) {
                        final String distrib = distribElement.getAsString();
                        final JsonElement silk = obj.get("silktouch");
                        final boolean silktouch = silk != null && silk.getAsBoolean();
                        final JsonElement dimElement = obj.get("dim");
                        final String dim = (dimElement != null) ? dimElement.getAsString() : "";
                        final String[] blockParts = block.split(":");
                        final Block blockBlock = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation(blockParts[0], blockParts[1]));
                        if (blockBlock != null) {
                            if (Item.func_150898_a(blockBlock) != null) {
                                final int oreMeta = (blockParts.length == 3) ? Integer.parseInt(blockParts[2]) : 0;
                                ItemStack blockStack = new ItemStack(blockBlock, 1, oreMeta);
                                final List<DistributionHelpers.OrePoint> points = new ArrayList<DistributionHelpers.OrePoint>();
                                for (final String point : distrib.split(";")) {
                                    final String[] split = point.split(",");
                                    if (split.length == 2) {
                                        points.add(new DistributionHelpers.OrePoint(Integer.parseInt(split[0]), Float.parseFloat(split[1])));
                                    }
                                }
                                final DistributionBase distribution = new DistributionCustom(DistributionHelpers.getDistributionFromPoints((DistributionHelpers.OrePoint[])points.toArray(new DistributionHelpers.OrePoint[points.size()])));
                                final JsonElement dropsListElement = obj.get("dropsList");
                                final List<LootDrop> dropList = new LinkedList<LootDrop>();
                                if (dropsListElement != null) {
                                    final JsonArray drops = dropsListElement.getAsJsonArray();
                                    for (final JsonElement dropElement : drops) {
                                        final JsonObject drop = dropElement.getAsJsonObject();
                                        final JsonElement itemStackElement = drop.get("itemStack");
                                        if (itemStackElement.isJsonNull()) {
                                            continue;
                                        }
                                        final String itemStackString = itemStackElement.getAsString();
                                        final String[] stackStrings = itemStackString.split(":", 4);
                                        final Item item = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation(stackStrings[0], stackStrings[1]));
                                        if (item == null) {
                                            continue;
                                        }
                                        final ItemStack itemStack = new ItemStack(item);
                                        if (stackStrings.length >= 3) {
                                            itemStack.func_77964_b((int)Integer.valueOf(stackStrings[2]));
                                        }
                                        if (stackStrings.length == 4) {
                                            try {
                                                itemStack.func_77982_d(JsonToNBT.func_180713_a(stackStrings[3]));
                                            }
                                            catch (final NBTException e) {
                                                e.printStackTrace();
                                            }
                                        }
                                        final JsonElement fortuneElement = drop.get("fortunes");
                                        if (fortuneElement == null) {
                                            continue;
                                        }
                                        final JsonObject fortunes = fortuneElement.getAsJsonObject();
                                        for (final Map.Entry<String, JsonElement> fortuneValue : fortunes.entrySet()) {
                                            final int fortuneLevel = Integer.valueOf(fortuneValue.getKey());
                                            final float dropAmount = fortuneValue.getValue().getAsFloat();
                                            dropList.add(new LootDrop(itemStack, dropAmount, fortuneLevel));
                                        }
                                    }
                                }
                                if ((blockStack.func_190926_b() || blockStack.func_77973_b() == Items.field_190931_a) && dropList.size() > 0) {
                                    blockStack = dropList.get(0).item.func_77946_l();
                                    blockStack.func_190920_e(1);
                                }
                                WorldGenRegistry.getInstance().registerEntry(new WorldGenEntry(blockStack, distribution, getRestriction(dim), silktouch, (LootDrop[])dropList.toArray(new LootDrop[dropList.size()])));
                            }
                        }
                    }
                }
            }
        }
        catch (final FileNotFoundException e2) {
            e2.printStackTrace();
        }
        WorldGenAdapter.map.clear();
        return true;
    }
    
    private static Restriction getRestriction(final String dim) {
        return WorldGenAdapter.map.computeIfAbsent(dim, k -> {
            new Restriction(new DimensionRestriction(dim));
            return;
        });
    }
    
    static {
        WorldGenAdapter.map = new HashMap<String, Restriction>();
    }
}
