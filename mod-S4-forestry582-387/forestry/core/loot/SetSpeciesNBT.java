// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.loot;

import net.minecraft.util.JsonUtils;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonObject;
import net.minecraft.util.ResourceLocation;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.AlleleManager;
import net.minecraft.world.storage.loot.LootContext;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;

public class SetSpeciesNBT extends LootFunction
{
    private final String speciesUid;
    
    public SetSpeciesNBT(final LootCondition[] conditionsIn, final String speciesUid) {
        super(conditionsIn);
        this.speciesUid = speciesUid;
    }
    
    public ItemStack func_186553_a(final ItemStack stack, final Random rand, final LootContext context) {
        final ISpeciesRoot speciesRoot = AlleleManager.alleleRegistry.getSpeciesRoot(stack);
        if (speciesRoot != null) {
            final ISpeciesType speciesType = speciesRoot.getType(stack);
            if (speciesType != null) {
                final IAllele[] template = speciesRoot.getTemplate(this.speciesUid);
                if (template != null) {
                    final IIndividual individual = speciesRoot.templateAsIndividual(template);
                    return speciesRoot.getMemberStack(individual, speciesType);
                }
            }
        }
        return stack;
    }
    
    public static class Serializer extends LootFunction.Serializer<SetSpeciesNBT>
    {
        public Serializer() {
            super(new ResourceLocation("set_species_nbt"), (Class)SetSpeciesNBT.class);
        }
        
        public void serialize(final JsonObject object, final SetSpeciesNBT functionClazz, final JsonSerializationContext serializationContext) {
            object.addProperty("speciesUid", functionClazz.speciesUid);
        }
        
        public SetSpeciesNBT deserialize(final JsonObject object, final JsonDeserializationContext deserializationContext, final LootCondition[] conditionsIn) {
            final String speciesUid = JsonUtils.func_151200_h(object, "speciesUid");
            return new SetSpeciesNBT(conditionsIn, speciesUid);
        }
    }
}
