// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.loot;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonObject;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.common.entity.EntityDoppleganger;
import net.minecraft.world.storage.loot.LootContext;
import javax.annotation.Nonnull;
import java.util.Random;
import net.minecraft.world.storage.loot.conditions.LootCondition;

public class TrueGuardianKiller implements LootCondition
{
    public boolean func_186618_a(@Nonnull final Random rand, @Nonnull final LootContext context) {
        return context.func_186493_a() instanceof EntityDoppleganger && context.func_186495_b() == ((EntityDoppleganger)context.func_186493_a()).trueKiller;
    }
    
    public static class Serializer extends LootCondition.Serializer<TrueGuardianKiller>
    {
        protected Serializer() {
            super(new ResourceLocation("botania", "true_guardian_killer"), (Class)TrueGuardianKiller.class);
        }
        
        public void serialize(@Nonnull final JsonObject json, @Nonnull final TrueGuardianKiller value, @Nonnull final JsonSerializationContext context) {
        }
        
        @Nonnull
        public TrueGuardianKiller deserialize(@Nonnull final JsonObject json, @Nonnull final JsonDeserializationContext context) {
            return new TrueGuardianKiller();
        }
    }
}
