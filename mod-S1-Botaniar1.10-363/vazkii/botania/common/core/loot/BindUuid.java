// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.loot;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonObject;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.common.item.relic.ItemRelic;
import net.minecraft.world.storage.loot.LootContext;
import java.util.Random;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;

public class BindUuid extends LootFunction
{
    protected BindUuid(final LootCondition[] conditionsIn) {
        super(conditionsIn);
    }
    
    @Nonnull
    public ItemStack func_186553_a(@Nonnull final ItemStack stack, @Nonnull final Random rand, @Nonnull final LootContext context) {
        if (context.func_186495_b() != null) {
            ((ItemRelic)ModItems.dice).bindToUUID(context.func_186495_b().func_110124_au(), stack);
        }
        return stack;
    }
    
    public static class Serializer extends LootFunction.Serializer<BindUuid>
    {
        protected Serializer() {
            super(new ResourceLocation("botania", "bind_uuid"), (Class)BindUuid.class);
        }
        
        public void serialize(@Nonnull final JsonObject object, @Nonnull final BindUuid functionClazz, @Nonnull final JsonSerializationContext serializationContext) {
        }
        
        @Nonnull
        public BindUuid deserialize(@Nonnull final JsonObject object, @Nonnull final JsonDeserializationContext deserializationContext, @Nonnull final LootCondition[] conditionsIn) {
            return new BindUuid(conditionsIn);
        }
    }
}
