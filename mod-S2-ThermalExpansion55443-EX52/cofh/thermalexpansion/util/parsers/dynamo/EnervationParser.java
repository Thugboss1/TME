// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.parsers.dynamo;

import com.google.gson.JsonObject;
import java.util.Iterator;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import cofh.thermalexpansion.util.managers.dynamo.EnervationManager;
import net.minecraft.item.ItemStack;
import java.util.Set;
import cofh.thermalexpansion.util.parsers.BaseParser;

public class EnervationParser extends BaseParser
{
    int defaultEnergy;
    Set<ItemStack> removeQueue;
    
    public EnervationParser() {
        this.defaultEnergy = EnervationManager.DEFAULT_ENERGY;
        this.removeQueue = (Set<ItemStack>)new ObjectOpenHashSet();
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
                this.removeQueue.add(input);
            }
            else {
                if (content.has("energy")) {
                    energy = content.get("energy").getAsInt();
                }
                else if (content.has("energy_mod")) {
                    energy = content.get("energy_mod").getAsInt() * this.defaultEnergy / 100;
                }
                if (EnervationManager.addFuel(input, energy)) {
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
            EnervationManager.removeFuel(stack);
        }
    }
}
