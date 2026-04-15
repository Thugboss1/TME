// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import javax.annotation.Nonnull;
import java.util.Locale;
import WayofTime.bloodmagic.item.types.ISubItem;
import net.minecraftforge.common.DimensionManager;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.core.data.Binding;
import java.util.Collection;
import java.util.Arrays;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.iface.IBindable;

public class ItemTelepositionFocus extends Variant<FocusType> implements IBindable
{
    public ItemTelepositionFocus() {
        super(FocusType.class, "focus");
        this.func_77625_d(1);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        if (player.func_70093_af()) {
            final RayTraceResult mop = this.func_77621_a(world, player, false);
            if (mop != null && mop.field_72313_a == RayTraceResult.Type.BLOCK) {
                this.setBlockPos(player.func_184586_b(hand), world, mop.func_178782_a());
            }
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        tooltip.addAll(Arrays.asList(TextHelper.cutLongString(TextHelper.localize("tooltip.bloodmagic.telepositionFocus." + this.getItemType(stack).getInternalName(), new Object[0]))));
        super.func_77624_a(stack, world, (List)tooltip, flag);
        final Binding binding = this.getBinding(stack);
        if (binding != null) {
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.currentOwner", binding.getOwnerName()));
        }
        if (!stack.func_77942_o()) {
            return;
        }
        final NBTTagCompound tag = stack.func_77978_p();
        final BlockPos coords = this.getBlockPos(stack);
        if (coords != null && tag != null) {
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.telepositionFocus.coords", coords.func_177958_n(), coords.func_177956_o(), coords.func_177952_p()));
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.telepositionFocus.dimension", tag.func_74762_e("dimensionId")));
        }
    }
    
    public World getWorld(ItemStack stack) {
        stack = NBTHelper.checkNBT(stack);
        return (World)DimensionManager.getWorld(stack.func_77978_p().func_74762_e("dimensionId"));
    }
    
    public BlockPos getBlockPos(ItemStack stack) {
        stack = NBTHelper.checkNBT(stack);
        return new BlockPos(stack.func_77978_p().func_74762_e("xCoord"), stack.func_77978_p().func_74762_e("yCoord"), stack.func_77978_p().func_74762_e("zCoord"));
    }
    
    public ItemStack setBlockPos(ItemStack stack, final World world, final BlockPos pos) {
        stack = NBTHelper.checkNBT(stack);
        final NBTTagCompound itemTag = stack.func_77978_p();
        itemTag.func_74768_a("xCoord", pos.func_177958_n());
        itemTag.func_74768_a("yCoord", pos.func_177956_o());
        itemTag.func_74768_a("zCoord", pos.func_177952_p());
        itemTag.func_74768_a("dimensionId", world.field_73011_w.getDimension());
        return stack;
    }
    
    public enum FocusType implements ISubItem
    {
        WEAK, 
        ENHANCED, 
        REINFORCED, 
        DEMONIC;
        
        @Nonnull
        @Override
        public String getInternalName() {
            return this.name().toLowerCase(Locale.ROOT);
        }
        
        @Nonnull
        @Override
        public ItemStack getStack(final int count) {
            return new ItemStack(RegistrarBloodMagicItems.TELEPOSITION_FOCUS, count, this.ordinal());
        }
    }
}
