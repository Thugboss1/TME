// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.util.NonNullList;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import binnie.extrabees.items.types.EnumIndustrialFrame;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class ItemIndustrialFrame extends Item
{
    public ItemIndustrialFrame() {
        this.func_77637_a(CreativeTabs.field_78026_f);
        this.func_77656_e(400);
        this.func_77625_d(1);
        this.func_77655_b("industrialFrame");
    }
    
    @Nullable
    public static EnumIndustrialFrame getFrame(final ItemStack stack) {
        final NBTTagCompound tagCompound = stack.func_77978_p();
        if (tagCompound == null || !tagCompound.func_74764_b("frame")) {
            return null;
        }
        return EnumIndustrialFrame.values()[tagCompound.func_74762_e("frame")];
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final EnumIndustrialFrame frame : EnumIndustrialFrame.values()) {
                final ItemStack stack = new ItemStack((Item)this);
                final NBTTagCompound nbt = new NBTTagCompound();
                nbt.func_74768_a("frame", frame.ordinal());
                stack.func_77982_d(nbt);
                items.add((Object)stack);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        final EnumIndustrialFrame frame = getFrame(stack);
        if (frame == null) {
            tooltip.add("Invalid Contents");
        }
        else {
            tooltip.add(frame.getName());
        }
    }
    
    public String func_77653_i(final ItemStack itemStack) {
        return "Industrial Frame";
    }
}
