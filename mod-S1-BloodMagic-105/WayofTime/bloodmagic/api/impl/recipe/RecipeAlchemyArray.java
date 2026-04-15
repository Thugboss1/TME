// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.api.impl.recipe;

import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.item.crafting.Ingredient;

public class RecipeAlchemyArray
{
    @Nonnull
    private final Ingredient input;
    @Nonnull
    private final Ingredient catalyst;
    @Nonnull
    private final ItemStack output;
    @Nonnull
    private final ResourceLocation circleTexture;
    
    public RecipeAlchemyArray(@Nonnull final Ingredient input, @Nonnull final Ingredient catalyst, @Nonnull final ItemStack output, @Nullable final ResourceLocation circleTexture) {
        Preconditions.checkNotNull((Object)input, (Object)"input cannot be null.");
        Preconditions.checkNotNull((Object)catalyst, (Object)"catalyst cannot be null.");
        Preconditions.checkNotNull((Object)output, (Object)"output cannot be null.");
        this.input = input;
        this.catalyst = catalyst;
        this.output = output;
        this.circleTexture = ((circleTexture == null) ? new ResourceLocation("bloodmagic", "textures/models/AlchemyArrays/WIPArray.png") : circleTexture);
    }
    
    @Nonnull
    public Ingredient getInput() {
        return this.input;
    }
    
    @Nonnull
    public Ingredient getCatalyst() {
        return this.catalyst;
    }
    
    @Nonnull
    public ItemStack getOutput() {
        return this.output;
    }
    
    @Nonnull
    public ResourceLocation getCircleTexture() {
        return this.circleTexture;
    }
}
