// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.item;

import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import li.cil.scannable.common.capabilities.CapabilityProviderModuleStructure;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import li.cil.scannable.common.init.Items;
import net.minecraft.item.ItemStack;

public final class ItemScannerModuleStructure extends AbstractItemScannerModule
{
    private static final String TAG_HIDE_EXPLORED = "hideExplored";
    
    public static boolean hideExplored(final ItemStack stack) {
        if (!Items.isModuleStructure(stack)) {
            return false;
        }
        final NBTTagCompound nbt = stack.func_77978_p();
        return nbt != null && nbt.func_74767_n("hideExplored");
    }
    
    private static void setHideExplored(final ItemStack stack, final boolean hideExplored) {
        NBTTagCompound nbt;
        if (!stack.func_77942_o()) {
            stack.func_77982_d(nbt = new NBTTagCompound());
        }
        else {
            nbt = stack.func_77978_p();
        }
        assert nbt != null;
        nbt.func_74757_a("hideExplored", hideExplored);
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        return (ICapabilityProvider)CapabilityProviderModuleStructure.INSTANCE;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        tooltip.add(I18n.func_135052_a("tooltip.scannable.module_structure", new Object[0]));
        if (hideExplored(stack)) {
            tooltip.add(I18n.func_135052_a("tooltip.scannable.module_structure.hide_explored", new Object[0]));
        }
        else {
            tooltip.add(I18n.func_135052_a("tooltip.scannable.module_structure.show_explored", new Object[0]));
        }
        super.func_77624_a(stack, world, tooltip, flag);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!player.func_70093_af()) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
        setHideExplored(stack, !hideExplored(stack));
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
}
