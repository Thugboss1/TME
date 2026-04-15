// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.world.loot;

import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.items.ItemStake;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.storage.loot.LootContext;
import java.util.Random;
import net.minecraft.world.storage.loot.conditions.LootCondition;

public class StakeCondition implements LootCondition
{
    public boolean func_186618_a(final Random rand, final LootContext context) {
        final Entity player = context.func_186495_b();
        if (player instanceof EntityPlayer) {
            final ItemStack active = ((EntityPlayer)player).func_184614_ca();
            if (!active.func_190926_b() && active.func_77973_b() instanceof ItemStake) {
                return true;
            }
        }
        return false;
    }
    
    public static class Serializer extends LootCondition.Serializer<StakeCondition>
    {
        protected Serializer() {
            super(new ResourceLocation("vampirism", "with_stake"), (Class)StakeCondition.class);
        }
        
        public StakeCondition deserialize(final JsonObject json, final JsonDeserializationContext context) {
            return new StakeCondition();
        }
        
        public void serialize(final JsonObject json, final StakeCondition value, final JsonSerializationContext context) {
        }
    }
}
