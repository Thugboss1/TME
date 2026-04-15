// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.parsers.machine;

import net.minecraftforge.fluids.FluidStack;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.List;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import java.util.ArrayList;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.minecraft.item.ItemStack;
import java.util.Set;
import cofh.thermalexpansion.util.parsers.BaseParser;

public class CentrifugeParser extends BaseParser
{
    int defaultEnergy;
    Set<ItemStack> removeQueue;
    
    public CentrifugeParser() {
        this.defaultEnergy = 2000;
        this.removeQueue = (Set<ItemStack>)new ObjectOpenHashSet();
    }
    
    @Override
    public void parseArray(final JsonArray contentArray) {
        for (final JsonElement recipe : contentArray) {
            final JsonObject content = recipe.getAsJsonObject();
            if (content.has("//")) {
                continue;
            }
            final ArrayList<ItemStack> output = new ArrayList<ItemStack>();
            final ArrayList<Integer> chance = new ArrayList<Integer>();
            FluidStack fluid = null;
            int energy = this.defaultEnergy;
            final ItemStack input = BaseParser.parseItemStack(content.get("input"));
            if (content.has("output")) {
                final JsonElement outputElement = content.get("output");
                output.add(BaseParser.parseItemStack(outputElement));
                chance.add(BaseParser.getChance(outputElement));
            }
            if (content.has("output2")) {
                final JsonElement outputElement = content.get("output2");
                output.add(BaseParser.parseItemStack(outputElement));
                chance.add(BaseParser.getChance(outputElement));
            }
            if (content.has("output3")) {
                final JsonElement outputElement = content.get("output3");
                output.add(BaseParser.parseItemStack(outputElement));
                chance.add(BaseParser.getChance(outputElement));
            }
            if (content.has("output4")) {
                final JsonElement outputElement = content.get("output4");
                output.add(BaseParser.parseItemStack(outputElement));
                chance.add(BaseParser.getChance(outputElement));
            }
            if (content.has("remove") && content.get("remove").getAsBoolean()) {
                this.removeQueue.add(input);
            }
            else {
                if (content.has("fluid")) {
                    fluid = BaseParser.parseFluidStack(content.get("fluid"));
                }
                if (content.has("energy")) {
                    energy = content.get("energy").getAsInt();
                }
                else if (content.has("energy_mod")) {
                    energy = content.get("energy_mod").getAsInt() * this.defaultEnergy / 100;
                }
                if (CentrifugeManager.addRecipe(energy, input, output, chance, fluid) != null) {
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
            CentrifugeManager.removeRecipe(stack);
        }
    }
}
