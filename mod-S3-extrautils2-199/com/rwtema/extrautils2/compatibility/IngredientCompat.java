// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import javax.annotation.Nonnull;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IIngredientFactory;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;
import net.minecraft.item.crafting.Ingredient;

public abstract class IngredientCompat extends Ingredient implements Predicate<ItemStack>, com.google.common.base.Predicate<ItemStack>
{
    protected IngredientCompat(final int size) {
        super(size);
    }
    
    protected IngredientCompat(final ItemStack... p_i47503_1_) {
        super(p_i47503_1_);
    }
    
    public Ingredient toCompat() {
        return this;
    }
    
    public abstract Object getStandby();
    
    public boolean apply(@Nullable final ItemStack p_apply_1_) {
        return this.test(p_apply_1_);
    }
    
    public abstract static class Factory<T extends Ingredient> implements IIngredientFactory
    {
        @Nonnull
        public Ingredient parse(final JsonContext context, final JsonObject json) {
            return this.parse(new JsonContextCompat(context), json);
        }
        
        public abstract T parse(final JsonContextCompat p0, final JsonObject p1);
    }
    
    public static class JsonContextCompat
    {
        final JsonContext context;
        
        public JsonContextCompat(final JsonContext context) {
            this.context = context;
        }
        
        public String getModId() {
            return this.context.getModId();
        }
        
        public String appendModId(final String data) {
            return this.context.appendModId(data);
        }
        
        @Nullable
        public Ingredient getConstant(final String name) {
            return this.context.getConstant(name);
        }
    }
}
