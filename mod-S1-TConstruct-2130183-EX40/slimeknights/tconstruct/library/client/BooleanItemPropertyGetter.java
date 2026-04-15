// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.client;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.IItemPropertyGetter;

public abstract class BooleanItemPropertyGetter implements IItemPropertyGetter
{
    @SideOnly(Side.CLIENT)
    public final float func_185085_a(final ItemStack stack, @Nullable final World worldIn, @Nullable final EntityLivingBase entityIn) {
        return this.applyIf(stack, worldIn, entityIn) ? 1.0f : 0.0f;
    }
    
    @SideOnly(Side.CLIENT)
    public abstract boolean applyIf(final ItemStack p0, @Nullable final World p1, @Nullable final EntityLivingBase p2);
}
