// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.blocks;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.init.Blocks;
import net.minecraft.block.SoundType;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.Entity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.FluidStack;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import java.util.Locale;
import net.minecraft.block.properties.IProperty;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import blusunrize.immersiveengineering.client.ClientProxy;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockIPBase extends ItemBlock
{
    public ItemBlockIPBase(final Block b) {
        super(b);
        if (((BlockIPBase)b).enumValues.length > 1) {
            this.func_77627_a(true);
        }
    }
    
    public int func_77647_b(final int damageValue) {
        return damageValue;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> itemList) {
        if (this.func_194125_a(tab)) {
            this.field_150939_a.func_149666_a(tab, (NonNullList)itemList);
        }
    }
    
    public String func_77667_c(final ItemStack stack) {
        return ((BlockIPBase)this.field_150939_a).getUnlocalizedName(stack);
    }
    
    @SideOnly(Side.CLIENT)
    public FontRenderer getFontRenderer(final ItemStack stack) {
        return (FontRenderer)ClientProxy.itemFont;
    }
    
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> list, final ITooltipFlag advInfo) {
        if (((BlockIPBase)this.field_150939_a).hasFlavour(stack)) {
            final String subName = ((BlockIPBase)this.field_150939_a).func_176203_a(stack.func_77952_i()).func_177229_b((IProperty)((BlockIPBase)this.field_150939_a).property).toString().toLowerCase(Locale.US);
            final String flavourKey = "desc.immersivepetroleum.flavor." + ((BlockIPBase)this.field_150939_a).name + "." + subName;
            list.add(TextFormatting.GRAY.toString() + I18n.func_135052_a(flavourKey, new Object[0]));
        }
        super.func_77624_a(stack, worldIn, (List)list, advInfo);
        if (ItemNBTHelper.hasKey(stack, "energyStorage")) {
            list.add(I18n.func_135052_a("desc.immersiveengineering.info.energyStored", new Object[] { ItemNBTHelper.getInt(stack, "energyStorage") }));
        }
        if (ItemNBTHelper.hasKey(stack, "tank")) {
            final FluidStack fs = FluidStack.loadFluidStackFromNBT(ItemNBTHelper.getTagCompound(stack, "tank"));
            if (fs != null) {
                list.add(fs.getLocalizedName() + ": " + fs.amount + "mB");
            }
        }
    }
    
    public boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        if (!((BlockIPBase)this.field_150939_a).canIEBlockBePlaced(world, pos, newState, side, hitX, hitY, hitZ, player, stack)) {
            return false;
        }
        final boolean ret = super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState);
        if (ret) {
            ((BlockIPBase)this.field_150939_a).onIEBlockPlacedBy(world, pos, newState, side, hitX, hitY, hitZ, (EntityLivingBase)player, stack);
        }
        return ret;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        final IBlockState iblockstate = world.func_180495_p(pos);
        final Block block = iblockstate.func_177230_c();
        if (!block.func_176200_f((IBlockAccess)world, pos)) {
            pos = pos.func_177972_a(side);
        }
        if (stack.func_190916_E() > 0 && player.func_175151_a(pos, side, stack) && this.canBlockBePlaced(world, pos, side, stack)) {
            final int i = this.func_77647_b(stack.func_77960_j());
            final IBlockState iblockstate2 = this.field_150939_a.func_180642_a(world, pos, side, hitX, hitY, hitZ, i, (EntityLivingBase)player);
            if (this.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, iblockstate2)) {
                final SoundType soundtype = world.func_180495_p(pos).func_177230_c().getSoundType(world.func_180495_p(pos), world, pos, (Entity)player);
                world.func_184133_a(player, pos, soundtype.func_185841_e(), SoundCategory.BLOCKS, (soundtype.func_185843_a() + 1.0f) / 2.0f, soundtype.func_185847_b() * 0.8f);
                if (!player.field_71075_bZ.field_75098_d) {
                    stack.func_190918_g(1);
                }
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    public boolean func_179222_a(final World worldIn, BlockPos pos, EnumFacing side, final EntityPlayer player, final ItemStack stack) {
        final Block block = worldIn.func_180495_p(pos).func_177230_c();
        if (block == Blocks.field_150431_aC && block.func_176200_f((IBlockAccess)worldIn, pos)) {
            side = EnumFacing.UP;
        }
        else if (!block.func_176200_f((IBlockAccess)worldIn, pos)) {
            pos = pos.func_177972_a(side);
        }
        return this.canBlockBePlaced(worldIn, pos, side, stack);
    }
    
    private boolean canBlockBePlaced(final World w, final BlockPos pos, final EnumFacing side, final ItemStack stack) {
        final BlockIPBase blockIn = (BlockIPBase)this.field_150939_a;
        final Block block = w.func_180495_p(pos).func_177230_c();
        final AxisAlignedBB axisalignedbb = blockIn.func_180646_a(blockIn.func_176203_a(stack.func_77952_i()), (IBlockAccess)w, pos);
        return (axisalignedbb == null || w.func_72917_a(axisalignedbb.func_186670_a(pos), (Entity)null)) && block.func_176200_f((IBlockAccess)w, pos) && blockIn.func_176198_a(w, pos, side);
    }
}
