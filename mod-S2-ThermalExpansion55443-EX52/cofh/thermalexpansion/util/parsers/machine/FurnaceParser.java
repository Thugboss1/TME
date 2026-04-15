// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.parsers.machine;

import com.google.gson.JsonObject;
import java.util.Iterator;
import cofh.thermalexpansion.util.managers.machine.FurnaceManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.minecraft.item.ItemStack;
import java.util.Set;
import cofh.thermalexpansion.util.parsers.BaseParser;

public class FurnaceParser extends BaseParser
{
    public static final String PYROLYSIS = "pyrolysis";
    public static final String CREOSOTE = "creosote";
    int defaultEnergy;
    Set<ItemStack> removeQueue;
    Set<ItemStack> removeQueuePyrolysis;
    
    public FurnaceParser() {
        this.defaultEnergy = 2000;
        this.removeQueue = (Set<ItemStack>)new ObjectOpenHashSet();
        this.removeQueuePyrolysis = (Set<ItemStack>)new ObjectOpenHashSet();
    }
    
    @Override
    public void parseArray(final JsonArray contentArray) {
        for (final JsonElement recipe : contentArray) {
            final JsonObject content = recipe.getAsJsonObject();
            if (content.has("//")) {
                continue;
            }
            int energy = this.defaultEnergy;
            final ItemStack input = BaseParser.parseItemStack(content.get("input"));
            if (content.has("remove") && content.get("remove").getAsBoolean()) {
                if (content.has("type")) {
                    final String type = content.get("type").getAsString();
                    if ("pyrolysis".equals(type) || content.has("creosote")) {
                        this.removeQueuePyrolysis.add(input);
                        continue;
                    }
                }
                this.removeQueue.add(input);
            }
            else {
                final ItemStack output = BaseParser.parseItemStack(content.get("output"));
                if (content.has("energy")) {
                    energy = content.get("energy").getAsInt();
                }
                else if (content.has("energy_mod")) {
                    energy = content.get("energy_mod").getAsInt() * this.defaultEnergy / 100;
                }
                if (content.has("creosote")) {
                    final int creosote = content.get("creosote").getAsInt();
                    if (FurnaceManager.addRecipePyrolysis(energy, input, output, creosote) != null) {
                        ++this.parseCount;
                    }
                    else {
                        ++this.errorCount;
                    }
                }
                else if (FurnaceManager.addRecipe(energy, input, output) != null) {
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
            FurnaceManager.removeRecipe(stack);
        }
        for (final ItemStack stack : this.removeQueuePyrolysis) {
            FurnaceManager.removeRecipePyrolysis(stack);
        }
    }
}
