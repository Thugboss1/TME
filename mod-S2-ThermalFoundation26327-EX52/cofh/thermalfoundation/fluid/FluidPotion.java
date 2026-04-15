// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.fluid;

import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Collection;
import net.minecraft.potion.PotionType;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.init.PotionTypes;
import net.minecraft.potion.PotionUtils;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;

public class FluidPotion extends Fluid
{
    public static int DEFAULT_COLOR;
    private final String prefix;
    
    public FluidPotion(final String fluidName, final String modName, final String prefix) {
        super(fluidName, new ResourceLocation(modName, "blocks/fluid/potion_still"), new ResourceLocation(modName, "blocks/fluid/potion_flow"));
        this.prefix = prefix;
    }
    
    public int getColor() {
        return 0xFF000000 | FluidPotion.DEFAULT_COLOR;
    }
    
    public int getColor(final FluidStack stack) {
        return 0xFF000000 | getPotionColor(stack);
    }
    
    public String getLocalizedName(final FluidStack stack) {
        final PotionType type = PotionUtils.func_185187_c(stack.tag);
        if (type == PotionTypes.field_185229_a || type == PotionTypes.field_185230_b) {
            return super.getLocalizedName(stack);
        }
        return StringHelper.localize(type.func_185174_b(this.prefix));
    }
    
    public static int getPotionColor(final FluidStack stack) {
        if (stack.tag != null && stack.tag.func_150297_b("CustomPotionColor", 99)) {
            return stack.tag.func_74762_e("CustomPotionColor");
        }
        return (getPotionTypeFromNBT(stack.tag) == PotionTypes.field_185229_a) ? FluidPotion.DEFAULT_COLOR : PotionUtils.func_185181_a((Collection)PotionUtils.func_185185_a(stack.tag));
    }
    
    public static PotionType getPotionTypeFromNBT(@Nullable final NBTTagCompound tag) {
        return (tag == null || !tag.func_74764_b("Potion")) ? PotionTypes.field_185229_a : PotionType.func_185168_a(tag.func_74779_i("Potion"));
    }
    
    static {
        FluidPotion.DEFAULT_COLOR = 16253176;
    }
}
