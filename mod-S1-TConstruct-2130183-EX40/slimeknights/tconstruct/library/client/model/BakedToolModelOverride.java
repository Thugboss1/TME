// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.client.model;

import net.minecraft.item.IItemPropertyGetter;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.item.Item;
import java.util.Map;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class BakedToolModelOverride
{
    public final ImmutableMap<ResourceLocation, Float> predicates;
    public final BakedToolModel bakedToolModel;
    
    public BakedToolModelOverride(final ImmutableMap<ResourceLocation, Float> predicates, final BakedToolModel bakedToolModel) {
        this.predicates = predicates;
        this.bakedToolModel = bakedToolModel;
    }
    
    public boolean matches(final ItemStack stack, @Nullable final World worldIn, @Nullable final EntityLivingBase entityIn) {
        final Item item = stack.func_77973_b();
        for (final Map.Entry<ResourceLocation, Float> entry : this.predicates.entrySet()) {
            final IItemPropertyGetter iitempropertygetter = item.func_185045_a((ResourceLocation)entry.getKey());
            if (iitempropertygetter == null || iitempropertygetter.func_185085_a(stack, worldIn, entityIn) < entry.getValue()) {
                return false;
            }
        }
        return true;
    }
}
