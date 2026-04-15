// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import WayofTime.bloodmagic.core.data.Binding;
import java.util.Collection;
import java.util.Arrays;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.util.math.MathHelper;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import WayofTime.bloodmagic.block.BlockRitualStone;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import WayofTime.bloodmagic.ConfigHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import WayofTime.bloodmagic.iface.IBindable;
import WayofTime.bloodmagic.ritual.EnumRuneType;

public class ItemInscriptionTool extends Variant<EnumRuneType> implements IBindable
{
    public ItemInscriptionTool() {
        super(EnumRuneType.class, "scribe");
        this.func_77625_d(1);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_150895_a(final CreativeTabs creativeTab, final NonNullList<ItemStack> list) {
        if (!this.func_194125_a(creativeTab)) {
            return;
        }
        for (final EnumRuneType runeType : (EnumRuneType[])this.types) {
            if (runeType != EnumRuneType.BLANK) {
                if (ConfigHandler.general.enableTierSixEvenThoughThereIsNoContent || runeType != EnumRuneType.DAWN) {
                    final ItemStack stack = new ItemStack((Item)this, 1, runeType.ordinal());
                    final NBTTagCompound tag = new NBTTagCompound();
                    tag.func_74768_a("uses", 10);
                    stack.func_77982_d(tag);
                    list.add((Object)stack);
                }
            }
        }
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        ItemStack stack = player.func_184586_b(hand);
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() instanceof BlockRitualStone && !((BlockRitualStone)state.func_177230_c()).isRuneType(world, pos, this.getItemType(stack))) {
            stack = NBTHelper.checkNBT(stack);
            int uses = stack.func_77978_p().func_74762_e("uses");
            world.func_175656_a(pos, state.func_177226_a((IProperty)((BlockRitualStone)state.func_177230_c()).getProperty(), (Comparable)((ItemEnum<Comparable>)this).getItemType(stack)));
            if (!player.field_71075_bZ.field_75098_d) {
                stack.func_77978_p().func_74768_a("uses", --uses);
                if (uses <= 0) {
                    player.field_71071_by.func_70299_a(player.field_71071_by.field_70461_c, ItemStack.field_190927_a);
                }
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return stack.func_77942_o();
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        final int uses = stack.func_77978_p().func_74762_e("uses");
        return 1.0 - uses / 10.0;
    }
    
    public int getRGBDurabilityForDisplay(final ItemStack stack) {
        final int uses = stack.func_77978_p().func_74762_e("uses");
        return MathHelper.func_181758_c(Math.max(0.0f, uses / 10.0f) / 3.0f, 1.0f, 1.0f);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        tooltip.addAll(Arrays.asList(TextHelper.cutLongString(TextHelper.localizeEffect("tooltip.bloodmagic.inscriber.desc", new Object[0]))));
        if (!stack.func_77942_o()) {
            return;
        }
        final Binding binding = this.getBinding(stack);
        if (binding != null) {
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.currentOwner", binding.getOwnerName()));
        }
    }
}
