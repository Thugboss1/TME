// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.alchemy;

import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import javax.annotation.Nonnull;
import java.util.Locale;
import WayofTime.bloodmagic.item.types.ISubItem;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.iface.ICustomAlchemyConsumable;
import WayofTime.bloodmagic.item.ItemEnum;

public class ItemCuttingFluid extends Variant<FluidType> implements ICustomAlchemyConsumable
{
    public ItemCuttingFluid() {
        super(FluidType.class, "cutting_fluid");
        this.func_77625_d(1);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (!stack.func_77942_o()) {
            return;
        }
        final int max = this.getMaxUsesForFluid(stack);
        tooltip.add(TextHelper.localize("tooltip.bloodmagic.cuttingFluidRatio", max - this.getDamageOfFluid(stack), max));
    }
    
    public int getDamageOfFluid(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74762_e("used");
    }
    
    public void applyDamageToFluid(final ItemStack stack) {
        final int damage = Math.min(this.getDamageOfFluid(stack) + 1, this.getMaxUsesForFluid(stack));
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74768_a("used", damage);
    }
    
    public int getMaxUsesForFluid(final ItemStack stack) {
        switch (stack.func_77960_j()) {
            case 0: {
                return 16;
            }
            case 1: {
                return 64;
            }
            default: {
                return 1;
            }
        }
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        return this.getDamageOfFluid(stack) / (double)this.getMaxUsesForFluid(stack);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return this.getDamageOfFluid(stack) > 0;
    }
    
    @Override
    public ItemStack drainUseOnAlchemyCraft(final ItemStack stack) {
        this.applyDamageToFluid(stack);
        if (this.getDamageOfFluid(stack) >= this.getMaxUsesForFluid(stack)) {
            return ItemStack.field_190927_a;
        }
        return stack;
    }
    
    public enum FluidType implements ISubItem
    {
        BASIC, 
        EXPLOSIVE;
        
        @Nonnull
        @Override
        public String getInternalName() {
            return this.name().toLowerCase(Locale.ROOT);
        }
        
        @Nonnull
        @Override
        public ItemStack getStack(final int count) {
            return new ItemStack(RegistrarBloodMagicItems.CUTTING_FLUID, count, this.ordinal());
        }
    }
}
