// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.tileentity.TileEntity;
import cofh.core.util.helpers.BlockHelper;
import cofh.core.util.RayTracer;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import cofh.thermaldynamics.duct.Attachment;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import cofh.thermaldynamics.ThermalDynamics;
import cofh.core.render.IModelRegister;
import cofh.core.util.core.IInitializer;
import net.minecraft.item.Item;

public abstract class ItemAttachment extends Item implements IInitializer, IModelRegister
{
    public ItemAttachment() {
        this.func_77627_a(true);
        this.func_77637_a(ThermalDynamics.tabUtils);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        final Attachment attachment = getAttachment(stack, player, world, pos, facing);
        if (attachment != null && attachment.addToTile()) {
            if (!player.field_71075_bZ.field_75098_d) {
                stack.func_190918_g(1);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    public static Attachment getAttachment(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side) {
        Attachment attachment = null;
        TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileGrid) {
            final RayTraceResult movingObjectPosition = RayTracer.retraceBlock(world, player, pos);
            if (movingObjectPosition != null) {
                final int subHit = movingObjectPosition.subHit;
                int s;
                if (subHit < 6) {
                    s = subHit;
                }
                else if (subHit < 12) {
                    s = subHit - 6;
                }
                else if (subHit == 13) {
                    s = side.ordinal();
                }
                else {
                    s = (subHit - 14) % 6;
                }
                if (s != -1) {
                    attachment = ((ItemAttachment)stack.func_77973_b()).getAttachment(EnumFacing.field_82609_l[s ^ 0x1], stack, (TileGrid)tile);
                }
            }
        }
        else {
            tile = BlockHelper.getAdjacentTileEntity(world, pos, side);
            if (tile instanceof TileGrid) {
                attachment = ((ItemAttachment)stack.func_77973_b()).getAttachment(side, stack, (TileGrid)tile);
            }
        }
        return attachment;
    }
    
    public abstract Attachment getAttachment(final EnumFacing p0, final ItemStack p1, final TileGrid p2);
    
    public boolean initialize() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
    }
}
