// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.parsers.machine;

import net.minecraftforge.fluids.FluidStack;
import com.google.gson.JsonObject;
import java.util.Iterator;
import cofh.thermalexpansion.util.managers.machine.CrucibleManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.minecraft.item.ItemStack;
import java.util.Set;
import cofh.thermalexpansion.util.parsers.BaseParser;

public class CrucibleParser extends BaseParser
{
    int defaultEnergy;
    Set<ItemStack> removeQueue;
    
    public CrucibleParser() {
        this.defaultEnergy = 8000;
        this.removeQueue = (Set<ItemStack>)new ObjectOpenHashSet();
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
                this.removeQueue.add(input);
            }
            else {
                final FluidStack output = BaseParser.parseFluidStack(content.get("output"));
                if (content.has("energy")) {
                    energy = content.get("energy").getAsInt();
                }
                else if (content.has("energy_mod")) {
                    energy = content.get("energy_mod").getAsInt() * this.defaultEnergy / 100;
                }
                if (CrucibleManager.addRecipe(energy, input, output) != null) {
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
            CrucibleManager.removeRecipe(stack);
        }
    }
}
