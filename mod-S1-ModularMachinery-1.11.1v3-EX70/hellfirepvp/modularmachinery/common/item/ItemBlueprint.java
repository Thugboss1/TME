// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.item;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import java.util.Iterator;
import hellfirepvp.modularmachinery.common.machine.DynamicMachine;
import hellfirepvp.modularmachinery.common.machine.MachineRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import hellfirepvp.modularmachinery.common.CommonProxy;
import net.minecraft.item.Item;

public class ItemBlueprint extends Item
{
    public static final String DYNAMIC_MACHINE_NBT_KEY = "dynamicmachine";
    
    public ItemBlueprint() {
        this.func_77625_d(16);
        this.func_77637_a(CommonProxy.creativeTabModularMachinery);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final DynamicMachine machine : MachineRegistry.getRegistry()) {
                final ItemStack i = new ItemStack((Item)this);
                setAssociatedMachine(i, machine);
                items.add((Object)i);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final DynamicMachine machine = getAssociatedMachine(stack);
        if (machine == null) {
            tooltip.add(TextFormatting.GRAY + I18n.func_135052_a("tooltip.machinery.empty", new Object[0]));
        }
        else {
            tooltip.add(TextFormatting.GRAY + machine.getLocalizedName());
        }
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (worldIn.field_72995_K && getAssociatedMachine(player.func_184586_b(hand)) != null) {
            player.openGui((Object)"modularmachinery", CommonProxy.GuiType.BLUEPRINT_PREVIEW.ordinal(), worldIn, (int)((hand != EnumHand.MAIN_HAND) ? 1 : 0), 0, 0);
        }
        return EnumActionResult.SUCCESS;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer player, final EnumHand hand) {
        final ItemStack held = player.func_184586_b(hand);
        if (worldIn.field_72995_K && getAssociatedMachine(held) != null) {
            player.openGui((Object)"modularmachinery", CommonProxy.GuiType.BLUEPRINT_PREVIEW.ordinal(), worldIn, (int)((hand != EnumHand.MAIN_HAND) ? 1 : 0), 0, 0);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)held);
    }
    
    @Nullable
    public static DynamicMachine getAssociatedMachine(final ItemStack stack) {
        return MachineRegistry.getRegistry().getMachine(getAssociatedMachineKey(stack));
    }
    
    @Nullable
    public static ResourceLocation getAssociatedMachineKey(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            return null;
        }
        if (!stack.func_77978_p().func_74764_b("dynamicmachine")) {
            return null;
        }
        return new ResourceLocation(stack.func_77978_p().func_74779_i("dynamicmachine"));
    }
    
    public static void setAssociatedMachine(final ItemStack stack, final DynamicMachine machine) {
        setAssociatedMachine(stack, machine.getRegistryName());
    }
    
    public static void setAssociatedMachine(final ItemStack stack, final ResourceLocation machineKey) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.func_77978_p().func_74778_a("dynamicmachine", machineKey.toString());
    }
}
