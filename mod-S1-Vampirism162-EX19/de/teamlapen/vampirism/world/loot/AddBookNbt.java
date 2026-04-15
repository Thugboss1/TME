// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.world.loot;

import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.util.VampireBookManager;
import net.minecraft.world.storage.loot.LootContext;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;

public class AddBookNbt extends LootFunction
{
    protected AddBookNbt(final LootCondition[] conditionsIn) {
        super(conditionsIn);
    }
    
    public ItemStack func_186553_a(final ItemStack stack, final Random rand, final LootContext context) {
        VampireBookManager.getInstance().applyRandomBook(stack, rand);
        return stack;
    }
    
    public static class Serializer extends LootFunction.Serializer<AddBookNbt>
    {
        protected Serializer() {
            super(new ResourceLocation("vampirism", "add_book_nbt"), (Class)AddBookNbt.class);
        }
        
        public AddBookNbt deserialize(final JsonObject object, final JsonDeserializationContext deserializationContext, final LootCondition[] conditionsIn) {
            return new AddBookNbt(conditionsIn);
        }
        
        public void serialize(final JsonObject object, final AddBookNbt functionClazz, final JsonSerializationContext serializationContext) {
        }
    }
}
