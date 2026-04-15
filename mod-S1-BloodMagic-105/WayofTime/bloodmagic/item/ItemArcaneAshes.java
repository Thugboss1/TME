// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.tile.TileAlchemyArray;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.item.Item;

public class ItemArcaneAshes extends Item implements IVariantProvider
{
    public ItemArcaneAshes() {
        this.func_77655_b("bloodmagic.arcaneAshes");
        this.func_77625_d(1);
        this.func_77656_e(19);
        this.func_77637_a(BloodMagic.TAB_BM);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.arcaneAshes", new Object[0]));
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos blockPos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        final BlockPos newPos = blockPos.func_177972_a(side);
        if (world.func_175623_d(newPos)) {
            if (!world.field_72995_K) {
                final EnumFacing rotation = EnumFacing.func_176733_a((double)player.func_70079_am());
                world.func_175656_a(newPos, RegistrarBloodMagicBlocks.ALCHEMY_ARRAY.func_176223_P());
                final TileEntity tile = world.func_175625_s(newPos);
                if (tile instanceof TileAlchemyArray) {
                    ((TileAlchemyArray)tile).setRotation(rotation);
                }
                stack.func_77972_a(1, (EntityLivingBase)player);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    public void gatherVariants(final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=arcaneashes");
    }
}
