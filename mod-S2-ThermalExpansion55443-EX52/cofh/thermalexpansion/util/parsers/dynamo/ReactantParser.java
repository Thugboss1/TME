// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.parsers.dynamo;

import net.minecraft.item.ItemStack;
import com.google.gson.JsonObject;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidRegistry;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import cofh.thermalexpansion.util.managers.dynamo.ReactantManager;
import cofh.thermalexpansion.util.parsers.BaseParser;

public class ReactantParser extends BaseParser
{
    public static final String ELEMENTAL = "elemental";
    int defaultEnergy;
    
    public ReactantParser() {
        this.defaultEnergy = ReactantManager.DEFAULT_ENERGY;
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
            final String fluidName = content.get("fluid").getAsString();
            if (content.has("energy")) {
                energy = content.get("energy").getAsInt();
            }
            else if (content.has("energy_mod")) {
                energy = content.get("energy_mod").getAsInt() * this.defaultEnergy / 100;
            }
            if (content.has("type")) {
                if ("elemental".equals(content.get("type").getAsString())) {
                    if (ReactantManager.addElementalReaction(input, FluidRegistry.getFluid(fluidName), energy)) {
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
            else if (ReactantManager.addReaction(input, FluidRegistry.getFluid(fluidName), energy)) {
                ++this.parseCount;
            }
            else {
                ++this.errorCount;
            }
        }
    }
}
