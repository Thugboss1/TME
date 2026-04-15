// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.world.loot;

import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSyntaxException;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.items.IBloodChargeable;
import net.minecraft.world.storage.loot.LootContext;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;

class SetItemBloodCharge extends LootFunction
{
    private final int charge;
    private final int minCharge;
    private final int maxCharge;
    
    private SetItemBloodCharge(final LootCondition[] conditionsIn, final int charge, final int minCharge, final int maxCharge) {
        super(conditionsIn);
        this.charge = charge;
        this.minCharge = minCharge;
        this.maxCharge = maxCharge;
    }
    
    public ItemStack func_186553_a(final ItemStack stack, final Random rand, final LootContext context) {
        if (this.charge > 0) {
            ((IBloodChargeable)stack.func_77973_b()).charge(stack, this.charge);
        }
        else {
            ((IBloodChargeable)stack.func_77973_b()).charge(stack, this.minCharge + rand.nextInt(this.maxCharge - this.minCharge));
        }
        return stack;
    }
    
    public static class Serializer extends LootFunction.Serializer<SetItemBloodCharge>
    {
        protected Serializer() {
            super(new ResourceLocation("vampirism", "set_item_blood_charge"), (Class)SetItemBloodCharge.class);
        }
        
        public SetItemBloodCharge deserialize(final JsonObject object, final JsonDeserializationContext deserializationContext, final LootCondition[] conditionsIn) {
            if (object.has("charge")) {
                final int value = JsonUtils.func_151203_m(object, "charge");
                return new SetItemBloodCharge(conditionsIn, Math.max(0, value), -1, -1, null);
            }
            if (object.has("min_charge") && object.has("max_charge")) {
                final int l = JsonUtils.func_151203_m(object, "min_charge");
                final int u = JsonUtils.func_151203_m(object, "max_charge");
                return new SetItemBloodCharge(conditionsIn, -1, Math.max(0, l), Math.max(0, u), null);
            }
            throw new JsonSyntaxException("Need charge property for vampirism:set_item_blood_charge");
        }
        
        public void serialize(final JsonObject object, final SetItemBloodCharge functionClazz, final JsonSerializationContext serializationContext) {
            if (functionClazz.charge != -1) {
                object.addProperty("charge", (Number)functionClazz.charge);
            }
            else {
                object.addProperty("min_charge", (Number)functionClazz.minCharge);
                object.addProperty("max_charge", (Number)functionClazz.maxCharge);
            }
        }
    }
}
