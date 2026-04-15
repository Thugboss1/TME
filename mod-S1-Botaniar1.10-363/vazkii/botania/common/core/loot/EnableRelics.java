// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.loot;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonObject;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.world.storage.loot.LootContext;
import javax.annotation.Nonnull;
import java.util.Random;
import net.minecraft.world.storage.loot.conditions.LootCondition;

public class EnableRelics implements LootCondition
{
    public boolean func_186618_a(@Nonnull final Random rand, @Nonnull final LootContext context) {
        return ConfigHandler.relicsEnabled;
    }
    
    public static class Serializer extends LootCondition.Serializer<EnableRelics>
    {
        protected Serializer() {
            super(new ResourceLocation("botania", "enable_relics"), (Class)EnableRelics.class);
        }
        
        public void serialize(@Nonnull final JsonObject json, @Nonnull final EnableRelics value, @Nonnull final JsonSerializationContext context) {
        }
        
        @Nonnull
        public EnableRelics deserialize(@Nonnull final JsonObject json, @Nonnull final JsonDeserializationContext context) {
            return new EnableRelics();
        }
    }
}
