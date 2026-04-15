// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.world.loot;

import com.google.gson.JsonSerializationContext;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.api.difficulty.IAdjustableLevel;
import net.minecraft.world.storage.loot.LootContext;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;

public class SetMetaBasedOnLevel extends LootFunction
{
    private final int max;
    
    protected SetMetaBasedOnLevel(final LootCondition[] conditionsIn, final int max) {
        super(conditionsIn);
        this.max = max;
    }
    
    public ItemStack func_186553_a(final ItemStack stack, final Random rand, final LootContext context) {
        final Entity e = context.func_186493_a();
        if (e instanceof IAdjustableLevel) {
            int l = ((IAdjustableLevel)e).getLevel();
            if (this.max != -1) {
                l = Math.min(this.max, l);
            }
            stack.func_77964_b(l);
        }
        return stack;
    }
    
    public static class Serializer extends LootFunction.Serializer<SetMetaBasedOnLevel>
    {
        protected Serializer() {
            super(new ResourceLocation("vampirism", "set_meta_from_level"), (Class)SetMetaBasedOnLevel.class);
        }
        
        public SetMetaBasedOnLevel deserialize(final JsonObject object, final JsonDeserializationContext deserializationContext, final LootCondition[] conditionsIn) {
            return new SetMetaBasedOnLevel(conditionsIn, object.has("max") ? JsonUtils.func_151203_m(object, "max") : -1);
        }
        
        public void serialize(final JsonObject object, final SetMetaBasedOnLevel functionClazz, final JsonSerializationContext serializationContext) {
            if (functionClazz.max != -1) {
                object.addProperty("max", (Number)functionClazz.max);
            }
        }
    }
}
