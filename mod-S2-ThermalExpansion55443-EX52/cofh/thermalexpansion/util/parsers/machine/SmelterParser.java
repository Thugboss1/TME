// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.parsers.machine;

import com.google.gson.JsonObject;
import java.util.Iterator;
import cofh.thermalexpansion.util.managers.machine.SmelterManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.minecraft.item.ItemStack;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Set;
import cofh.thermalexpansion.util.parsers.BaseParser;

public class SmelterParser extends BaseParser
{
    int defaultEnergy;
    Set<Pair<ItemStack, ItemStack>> removeQueue;
    
    public SmelterParser() {
        this.defaultEnergy = 4000;
        this.removeQueue = (Set<Pair<ItemStack, ItemStack>>)new ObjectOpenHashSet();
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
            final ItemStack input2 = BaseParser.parseItemStack(content.get("input2"));
            if (content.has("remove") && content.get("remove").getAsBoolean()) {
                this.removeQueue.add((Pair<ItemStack, ItemStack>)Pair.of((Object)input, (Object)input2));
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
                if (SmelterManager.addRecipe(energy, input, input2, output3, output2, chance) != null) {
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
        for (final Pair<ItemStack, ItemStack> removal : this.removeQueue) {
            SmelterManager.removeRecipe((ItemStack)removal.getLeft(), (ItemStack)removal.getRight());
            SmelterManager.removeRecipe((ItemStack)removal.getRight(), (ItemStack)removal.getLeft());
        }
    }
}
