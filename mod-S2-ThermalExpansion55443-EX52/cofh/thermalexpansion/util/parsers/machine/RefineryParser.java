// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.parsers.machine;

import com.google.gson.JsonObject;
import java.util.Iterator;
import cofh.thermalexpansion.util.managers.machine.RefineryManager;
import net.minecraft.item.ItemStack;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.minecraftforge.fluids.FluidStack;
import java.util.Set;
import cofh.thermalexpansion.util.parsers.BaseParser;

public class RefineryParser extends BaseParser
{
    public static final String FOSSILFUEL = "fossil-fuel";
    public static final String FOSSIL_FUEL = "fossil_fuel";
    public static final String BIOFUEL = "bio-fuel";
    public static final String BIO_FUEL = "bio_fuel";
    int defaultEnergy;
    Set<FluidStack> removeQueue;
    
    public RefineryParser() {
        this.defaultEnergy = 5000;
        this.removeQueue = (Set<FluidStack>)new ObjectOpenHashSet();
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
            final FluidStack input = BaseParser.parseFluidStack(content.get("input"));
            if (content.has("remove") && content.get("remove").getAsBoolean()) {
                this.removeQueue.add(input);
            }
            else {
                final FluidStack output3 = BaseParser.parseFluidStack(content.get("output"));
                if (input == null || output3 == null) {
                    ++this.errorCount;
                }
                else {
                    if (content.has("output2")) {
                        final JsonElement outputElement = content.get("output2");
                        output2 = BaseParser.parseItemStack(outputElement);
                        chance = BaseParser.getChance(outputElement);
                    }
                    if (content.has("type")) {
                        final String type = content.get("type").getAsString();
                        if ("bio-fuel".equals(type) || "bio_fuel".equals(type)) {
                            RefineryManager.addBioFuel(input.getFluid());
                        }
                        if ("fossil-fuel".equals(type) || "fossil_fuel".equals(type)) {
                            RefineryManager.addFossilFuel(input.getFluid());
                        }
                    }
                    if (content.has("energy")) {
                        energy = content.get("energy").getAsInt();
                    }
                    else if (content.has("energy_mod")) {
                        energy = content.get("energy_mod").getAsInt() * this.defaultEnergy / 100;
                    }
                    if (RefineryManager.addRecipe(energy, input, output3, output2, chance) != null) {
                        ++this.parseCount;
                    }
                    else {
                        ++this.errorCount;
                    }
                }
            }
        }
    }
    
    @Override
    public void postProcess() {
        for (final FluidStack stack : this.removeQueue) {
            RefineryManager.removeRecipe(stack);
        }
    }
}
