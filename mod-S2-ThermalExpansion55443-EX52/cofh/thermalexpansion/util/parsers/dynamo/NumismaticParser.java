// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.parsers.dynamo;

import com.google.gson.JsonObject;
import java.util.Iterator;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import cofh.thermalexpansion.util.managers.dynamo.NumismaticManager;
import net.minecraft.item.ItemStack;
import java.util.Set;
import cofh.thermalexpansion.util.parsers.BaseParser;

public class NumismaticParser extends BaseParser
{
    public static final String GEM = "gem";
    public static final String LAPIDARY = "lapidary";
    int defaultEnergy;
    Set<ItemStack> removeQueue;
    Set<ItemStack> removeQueueGem;
    
    public NumismaticParser() {
        this.defaultEnergy = NumismaticManager.DEFAULT_ENERGY;
        this.removeQueue = (Set<ItemStack>)new ObjectOpenHashSet();
        this.removeQueueGem = (Set<ItemStack>)new ObjectOpenHashSet();
    }
    
    @Override
    public void parseArray(final JsonArray contentArray) {
        for (final JsonElement contentElement : contentArray) {
            final JsonObject content = contentElement.getAsJsonObject();
            if (content.has("//")) {
                continue;
            }
            int energy = this.defaultEnergy;
            final ItemStack input = BaseParser.parseItemStack(content.get("input"));
            if (content.has("remove") && content.get("remove").getAsBoolean()) {
                if (content.has("type")) {
                    final String type = content.get("type").getAsString();
                    if ("gem".equals(type) || "lapidary".equals(type)) {
                        this.removeQueueGem.add(input);
                        continue;
                    }
                }
                this.removeQueue.add(input);
            }
            else {
                if (content.has("energy")) {
                    energy = content.get("energy").getAsInt();
                }
                else if (content.has("energy_mod")) {
                    energy = content.get("energy_mod").getAsInt() * this.defaultEnergy / 100;
                }
                if (content.has("type")) {
                    final String type = content.get("type").getAsString();
                    if ("gem".equals(type) || "lapidary".equals(type)) {
                        if (NumismaticManager.addGemFuel(input, energy)) {
                            ++this.parseCount;
                        }
                        else {
                            ++this.errorCount;
                        }
                    }
                    else {
                        ++this.errorCount;
                    }
                }
                else if (NumismaticManager.addFuel(input, energy)) {
                    ++this.parseCount;
                }
                else {
                    ++this.errorCount;
                }
            }
        }
    }
    
    @Override
    public void postProcess() {
        for (final ItemStack stack : this.removeQueue) {
            NumismaticManager.removeFuel(stack);
        }
        for (final ItemStack stack : this.removeQueueGem) {
            NumismaticManager.removeGemFuel(stack);
        }
    }
}
