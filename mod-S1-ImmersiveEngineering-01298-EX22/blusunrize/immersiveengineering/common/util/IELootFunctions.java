// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util;

import blusunrize.immersiveengineering.common.items.ItemRevolver;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonSerializationContext;
import javax.annotation.Nonnull;
import com.google.gson.JsonObject;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.LootContext;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;
import net.minecraft.world.storage.loot.functions.LootFunctionManager;

public class IELootFunctions
{
    public static void preInit() {
        LootFunctionManager.func_186582_a((LootFunction.Serializer)new Bluprintz.Serializer());
        LootFunctionManager.func_186582_a((LootFunction.Serializer)new Revolver.Serializer());
    }
    
    public static class Bluprintz extends LootFunction
    {
        protected Bluprintz(final LootCondition[] conditionsIn) {
            super(conditionsIn);
        }
        
        public ItemStack func_186553_a(final ItemStack stack, final Random rand, final LootContext context) {
            stack.func_151001_c("Super Special BluPrintz");
            ItemNBTHelper.setLore(stack, "Congratulations!", "You have found an easter egg!");
            return stack;
        }
        
        public static class Serializer extends LootFunction.Serializer<Bluprintz>
        {
            protected Serializer() {
                super(new ResourceLocation("immersiveengineering", "secret_bluprintz"), (Class)Bluprintz.class);
            }
            
            public void serialize(@Nonnull final JsonObject object, @Nonnull final Bluprintz functionClazz, @Nonnull final JsonSerializationContext serializationContext) {
            }
            
            @Nonnull
            public Bluprintz deserialize(@Nonnull final JsonObject object, @Nonnull final JsonDeserializationContext deserializationContext, @Nonnull final LootCondition[] conditionsIn) {
                return new Bluprintz(conditionsIn);
            }
        }
    }
    
    public static class Revolver extends LootFunction
    {
        protected Revolver(final LootCondition[] conditionsIn) {
            super(conditionsIn);
        }
        
        public ItemStack func_186553_a(final ItemStack stack, final Random rand, final LootContext context) {
            ItemNBTHelper.setTagCompound(stack, "perks", ItemRevolver.RevolverPerk.generatePerkSet(rand, context.func_186491_f()));
            return stack;
        }
        
        public static class Serializer extends LootFunction.Serializer<Revolver>
        {
            protected Serializer() {
                super(new ResourceLocation("immersiveengineering", "revolver_perks"), (Class)Revolver.class);
            }
            
            public void serialize(@Nonnull final JsonObject object, @Nonnull final Revolver functionClazz, @Nonnull final JsonSerializationContext serializationContext) {
            }
            
            @Nonnull
            public Revolver deserialize(@Nonnull final JsonObject object, @Nonnull final JsonDeserializationContext deserializationContext, @Nonnull final LootCondition[] conditionsIn) {
                return new Revolver(conditionsIn);
            }
        }
    }
}
