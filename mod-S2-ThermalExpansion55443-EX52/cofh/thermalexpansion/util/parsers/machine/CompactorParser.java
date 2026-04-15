// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.parsers.machine;

import com.google.gson.JsonObject;
import java.util.Iterator;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import cofh.thermalexpansion.util.managers.machine.CompactorManager;
import net.minecraft.item.ItemStack;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Set;
import cofh.thermalexpansion.util.parsers.BaseParser;

public class CompactorParser extends BaseParser
{
    public static final String PLATE = "plate";
    public static final String COIN = "coin";
    public static final String MINT = "mint";
    public static final String GEAR = "gear";
    int defaultEnergy;
    Set<Pair<ItemStack, CompactorManager.Mode>> removeQueue;
    
    public CompactorParser() {
        this.defaultEnergy = 4000;
        this.removeQueue = (Set<Pair<ItemStack, CompactorManager.Mode>>)new ObjectOpenHashSet();
    }
    
    @Override
    public void parseArray(final JsonArray contentArray) {
        for (final JsonElement recipe : contentArray) {
            final JsonObject content = recipe.getAsJsonObject();
            if (content.has("//")) {
                continue;
            }
            int energy = this.defaultEnergy;
            CompactorManager.Mode mode = CompactorManager.Mode.ALL;
            final ItemStack input = BaseParser.parseItemStack(content.get("input"));
            if (content.has("type")) {
                final String asString = content.get("type").getAsString();
                switch (asString) {
                    case "plate": {
                        mode = CompactorManager.Mode.PLATE;
                        break;
                    }
                    case "mint":
                    case "coin": {
                        mode = CompactorManager.Mode.COIN;
                        break;
                    }
                    case "gear": {
                        mode = CompactorManager.Mode.GEAR;
                        break;
                    }
                    default: {
                        mode = CompactorManager.Mode.ALL;
                        break;
                    }
                }
            }
            if (content.has("remove") && content.get("remove").getAsBoolean()) {
                this.removeQueue.add((Pair<ItemStack, CompactorManager.Mode>)Pair.of((Object)input, (Object)mode));
            }
            else {
                final ItemStack output = BaseParser.parseItemStack(content.get("output"));
                if (content.has("energy")) {
                    energy = content.get("energy").getAsInt();
                }
                else if (content.has("energy_mod")) {
                    energy = content.get("energy_mod").getAsInt() * this.defaultEnergy / 100;
                }
                if (CompactorManager.addRecipe(energy, input, output, mode) != null) {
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
        for (final Pair<ItemStack, CompactorManager.Mode> removal : this.removeQueue) {
            CompactorManager.removeRecipe((ItemStack)removal.getLeft(), (CompactorManager.Mode)removal.getRight());
        }
    }
}
