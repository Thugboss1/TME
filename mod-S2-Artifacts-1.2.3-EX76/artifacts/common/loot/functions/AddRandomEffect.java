// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.loot.functions;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonObject;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.PotionUtils;
import net.minecraft.potion.PotionType;
import net.minecraft.world.storage.loot.LootContext;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import mcp.MethodsReturnNonnullByDefault;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraft.world.storage.loot.functions.LootFunction;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class AddRandomEffect extends LootFunction
{
    public AddRandomEffect(final LootCondition[] conditions) {
        super(conditions);
    }
    
    public ItemStack func_186553_a(final ItemStack stack, final Random random, final LootContext context) {
        PotionType type = (PotionType)PotionType.field_185176_a.func_186801_a(random);
        if (type == PotionType.func_185168_a("empty")) {
            type = PotionType.func_185168_a("water");
        }
        PotionUtils.func_185188_a(stack, type);
        return stack;
    }
    
    public static class Serializer extends LootFunction.Serializer<AddRandomEffect>
    {
        public Serializer() {
            super(new ResourceLocation("artifacts", "add_random_effect"), (Class)AddRandomEffect.class);
        }
        
        public void serialize(final JsonObject object, final AddRandomEffect function, final JsonSerializationContext serializationContext) {
        }
        
        public AddRandomEffect deserialize(final JsonObject object, final JsonDeserializationContext deserializationContext, final LootCondition[] conditions) {
            return new AddRandomEffect(conditions);
        }
    }
}
