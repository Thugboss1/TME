// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.parsers.machine;

import com.google.gson.JsonObject;
import java.util.Iterator;
import cofh.thermalexpansion.util.managers.machine.PulverizerManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.minecraft.item.ItemStack;
import java.util.Set;
import cofh.thermalexpansion.util.parsers.BaseParser;

public class PulverizerParser extends BaseParser
{
    int defaultEnergy;
    Set<ItemStack> removeQueue;
    
    public PulverizerParser() {
        this.defaultEnergy = 4000;
        this.removeQueue = (Set<ItemStack>)new ObjectOpenHashSet();
    }
    
    @Override
    public void parseArray(final JsonArray contentArray) {
        for (final JsonElement recipe : contentArray) {
            final JsonObject content = recipe.getAsJsonObject();
            if (content.has("//")) {
                continue;
            }
            ItemStack output2 = ItemStack.field_190927_a;
            int energy = this.defaultEnergy;
            int chance = 100;
            final ItemStack input = BaseParser.parseItemStack(content.get("input"));
            if (content.has("remove") && content.get("remove").getAsBoolean()) {
                this.removeQueue.add(input);
            }
            else {
                final ItemStack output3 = BaseParser.parseItemStack(content.get("output"));
                if (content.has("output2")) {
                    final JsonElement outputElement = content.get("output2");
                    output2 = BaseParser.parseItemStack(outputElement);
                    chance = BaseParser.getChance(outputElement);
                }
                if (content.has("energy")) {
                    energy = content.get("energy").getAsInt();
                }
                else if (content.has("energy_mod")) {
                    energy = content.get("energy_mod").getAsInt() * this.defaultEnergy / 100;
                }
                if (PulverizerManager.addRecipe(energy, input, output3, output2, chance) != null) {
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
            PulverizerManager.removeRecipe(stack);
        }
    }
}
