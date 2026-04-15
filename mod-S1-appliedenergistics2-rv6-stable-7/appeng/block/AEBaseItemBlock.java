// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block;

import appeng.tile.AEBaseTile;
import appeng.api.util.IOrientable;
import appeng.me.helpers.IGridProxyable;
import net.minecraft.world.IBlockAccess;
import appeng.api.util.IOrientableBlock;
import net.minecraft.util.math.MathHelper;
import appeng.block.misc.BlockSkyCompass;
import appeng.block.networking.BlockWireless;
import appeng.block.misc.BlockLightDetector;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class AEBaseItemBlock extends ItemBlock
{
    private final AEBaseBlock blockType;
    
    public AEBaseItemBlock(final Block id) {
        super(id);
        this.blockType = (AEBaseBlock)id;
        this.field_77787_bX = this.blockType.hasSubtypes();
    }
    
    public int func_77647_b(final int dmg) {
        if (this.field_77787_bX) {
            return dmg;
        }
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    public final void func_77624_a(final ItemStack itemStack, final World world, final List<String> toolTip, final ITooltipFlag advancedTooltips) {
        this.addCheckedInformation(itemStack, world, toolTip, advancedTooltips);
    }
    
    @SideOnly(Side.CLIENT)
    public void addCheckedInformation(final ItemStack itemStack, final World world, final List<String> toolTip, final ITooltipFlag advancedTooltips) {
        this.blockType.func_190948_a(itemStack, world, toolTip, advancedTooltips);
    }
    
    public boolean isBookEnchantable(final ItemStack itemstack1, final ItemStack itemstack2) {
        return false;
    }
    
    public String func_77667_c(final ItemStack is) {
        return this.blockType.getUnlocalizedName(is);
    }
    
    public boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World w, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        EnumFacing up = null;
        EnumFacing forward = null;
        if (this.blockType instanceof AEBaseTileBlock) {
            if (this.blockType instanceof BlockLightDetector) {
                up = side;
                if (up == EnumFacing.UP || up == EnumFacing.DOWN) {
                    forward = EnumFacing.SOUTH;
                }
                else {
                    forward = EnumFacing.UP;
                }
            }
            else if (this.blockType instanceof BlockWireless || this.blockType instanceof BlockSkyCompass) {
                forward = side;
                if (forward == EnumFacing.UP || forward == EnumFacing.DOWN) {
                    up = EnumFacing.SOUTH;
                }
                else {
                    up = EnumFacing.UP;
                }
            }
            else {
                up = EnumFacing.UP;
                final byte rotation = (byte)(MathHelper.func_76128_c(player.field_70177_z * 4.0f / 360.0f + 2.5) & 0x3);
                switch (rotation) {
                    default: {
                        forward = EnumFacing.SOUTH;
                        break;
                    }
                    case 1: {
                        forward = EnumFacing.WEST;
                        break;
                    }
                    case 2: {
                        forward = EnumFacing.NORTH;
                        break;
                    }
                    case 3: {
                        forward = EnumFacing.EAST;
                        break;
                    }
                }
                if (player.field_70125_A > 65.0f) {
                    up = forward.func_176734_d();
                    forward = EnumFacing.UP;
                }
                else if (player.field_70125_A < -65.0f) {
                    up = forward.func_176734_d();
                    forward = EnumFacing.DOWN;
                }
            }
        }
        IOrientable ori = null;
        if (this.blockType instanceof IOrientableBlock) {
            ori = ((IOrientableBlock)this.blockType).getOrientable((IBlockAccess)w, pos);
            up = side;
            forward = EnumFacing.SOUTH;
            if (up.func_96559_d() == 0) {
                forward = EnumFacing.UP;
            }
        }
        if (!this.blockType.isValidOrientation(w, pos, forward, up)) {
            return false;
        }
        if (super.placeBlockAt(stack, player, w, pos, side, hitX, hitY, hitZ, newState)) {
            if (this.blockType instanceof AEBaseTileBlock && !(this.blockType instanceof BlockLightDetector)) {
                final AEBaseTile tile = ((AEBaseTileBlock)this.blockType).getTileEntity((IBlockAccess)w, pos);
                if ((ori = tile) == null) {
                    return true;
                }
                if (ori.canBeRotated() && !this.blockType.hasCustomRotation()) {
                    ori.setOrientation(forward, up);
                }
                if (tile instanceof IGridProxyable) {
                    ((IGridProxyable)tile).getProxy().setOwner(player);
                }
                tile.onPlacement(stack, player, side);
            }
            else if (this.blockType instanceof IOrientableBlock) {
                ori.setOrientation(forward, up);
            }
            return true;
        }
        return false;
    }
}
