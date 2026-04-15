// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.loot.functions;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonObject;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import artifacts.common.init.ModItems;
import net.minecraft.world.storage.loot.LootContext;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import mcp.MethodsReturnNonnullByDefault;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraft.world.storage.loot.functions.LootFunction;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class GenerateEverlastingFish extends LootFunction
{
    public GenerateEverlastingFish(final LootCondition[] conditionsIn) {
        super(conditionsIn);
    }
    
    public ItemStack func_186553_a(final ItemStack stack, final Random random, final LootContext context) {
        switch (random.nextInt(4)) {
            case 0: {
                return new ItemStack((Item)ModItems.EVERLASTING_SALMON);
            }
            case 1: {
                return new ItemStack((Item)ModItems.EVERLASTING_CLOWNFISH);
            }
            default: {
                return new ItemStack((Item)ModItems.EVERLASTING_COD);
            }
        }
    }
    
    public static class Serializer extends LootFunction.Serializer<GenerateEverlastingFish>
    {
        public Serializer() {
            super(new ResourceLocation("artifacts", "generate_everlasting_fish"), (Class)GenerateEverlastingFish.class);
        }
        
        public void serialize(final JsonObject object, final GenerateEverlastingFish function, final JsonSerializationContext serializationContext) {
        }
        
        public GenerateEverlastingFish deserialize(final JsonObject object, final JsonDeserializationContext deserializationContext, final LootCondition[] conditions) {
            return new GenerateEverlastingFish(conditions);
        }
    }
}
