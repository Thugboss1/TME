// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.world.loot;

import com.google.gson.JsonSerializationContext;
import net.minecraft.util.JsonUtils;
import de.teamlapen.vampirism.VampirismMod;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.LootContext;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import de.teamlapen.vampirism.api.items.IItemWithTier;
import net.minecraft.world.storage.loot.functions.LootFunction;

class SetItemTier extends LootFunction
{
    private final IItemWithTier.TIER tier;
    
    private SetItemTier(final LootCondition[] conditionsIn, final IItemWithTier.TIER tier) {
        super(conditionsIn);
        this.tier = tier;
    }
    
    public ItemStack func_186553_a(final ItemStack stack, final Random rand, final LootContext context) {
        return ((IItemWithTier)stack.func_77973_b()).setTier(stack, this.tier);
    }
    
    public static class Serializer extends LootFunction.Serializer<SetItemTier>
    {
        protected Serializer() {
            super(new ResourceLocation("vampirism", "set_item_tier"), (Class)SetItemTier.class);
        }
        
        public SetItemTier deserialize(final JsonObject object, final JsonDeserializationContext deserializationContext, final LootCondition[] conditionsIn) {
            if (!object.has("tier")) {
                VampirismMod.log.t("%s", object);
            }
            final String name = JsonUtils.func_151200_h(object, "tier");
            IItemWithTier.TIER tier = IItemWithTier.TIER.NORMAL;
            for (final IItemWithTier.TIER t : IItemWithTier.TIER.values()) {
                if (t.func_176610_l().equals(name)) {
                    tier = t;
                    break;
                }
            }
            return new SetItemTier(conditionsIn, tier, null);
        }
        
        public void serialize(final JsonObject object, final SetItemTier functionClazz, final JsonSerializationContext serializationContext) {
            object.addProperty("tier", functionClazz.tier.func_176610_l());
        }
    }
}
