// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.tools;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.Block;
import appeng.core.sync.GuiBridge;
import appeng.api.util.AEPartLocation;
import appeng.container.AEBaseContainer;
import appeng.api.util.DimensionalCoord;
import net.minecraft.world.IBlockAccess;
import appeng.api.parts.SelectedPart;
import appeng.api.util.INetworkToolAgent;
import appeng.api.parts.IPartHost;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumActionResult;
import appeng.core.sync.AppEngPacket;
import net.minecraft.util.EnumFacing;
import appeng.core.sync.packets.PacketClick;
import appeng.core.sync.network.NetworkHandler;
import net.minecraft.util.math.RayTraceResult;
import appeng.core.AppEng;
import appeng.util.Platform;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import appeng.items.contents.NetworkToolViewer;
import appeng.api.networking.IGridHost;
import appeng.api.implementations.guiobjects.IGuiItemObject;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Optional;
import cofh.api.item.IToolHammer;
import appeng.api.implementations.items.IAEWrench;
import appeng.api.implementations.guiobjects.IGuiItem;
import appeng.items.AEBaseItem;

@Optional.Interface(iface = "cofh.api.item.IToolHammer", modid = "cofhcore")
public class ToolNetworkTool extends AEBaseItem implements IGuiItem, IAEWrench, IToolHammer
{
    public ToolNetworkTool() {
        this.func_77625_d(1);
        this.setHarvestLevel("wrench", 0);
    }
    
    @Override
    public IGuiItemObject getGuiObject(final ItemStack is, final World world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        return new NetworkToolViewer(is, (te instanceof IGridHost) ? te : null);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World w, final EntityPlayer p, final EnumHand hand) {
        if (Platform.isClient()) {
            final RayTraceResult mop = AppEng.proxy.getRTR();
            if (mop == null || mop.field_72313_a == RayTraceResult.Type.MISS) {
                NetworkHandler.instance().sendToServer(new PacketClick(BlockPos.field_177992_a, null, 0.0f, 0.0f, 0.0f, hand));
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)p.func_184586_b(hand));
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final RayTraceResult mop = new RayTraceResult(new Vec3d((double)hitX, (double)hitY, (double)hitZ), side, pos);
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof IPartHost) {
            final SelectedPart part = ((IPartHost)te).selectPart(mop.field_72307_f);
            if (part.part != null || part.facade != null) {
                if (part.part instanceof INetworkToolAgent && !((INetworkToolAgent)part.part).showNetworkInfo(mop)) {
                    return EnumActionResult.FAIL;
                }
                if (player.func_70093_af()) {
                    return EnumActionResult.PASS;
                }
            }
        }
        else if (te instanceof INetworkToolAgent && !((INetworkToolAgent)te).showNetworkInfo(mop)) {
            return EnumActionResult.FAIL;
        }
        if (Platform.isClient()) {
            NetworkHandler.instance().sendToServer(new PacketClick(pos, side, hitX, hitY, hitZ, hand));
        }
        return EnumActionResult.SUCCESS;
    }
    
    public boolean doesSneakBypassUse(final ItemStack itemstack, final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    public boolean serverSideToolLogic(final ItemStack is, final EntityPlayer p, final EnumHand hand, final World w, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (side != null) {
            if (!Platform.hasPermissions(new DimensionalCoord(w, pos), p)) {
                return false;
            }
            final Block b = w.func_180495_p(pos).func_177230_c();
            if (!p.func_70093_af()) {
                final TileEntity te = w.func_175625_s(pos);
                if (!(te instanceof IGridHost) && b.rotateBlock(w, pos, side)) {
                    b.func_189540_a(Platform.AIR_BLOCK.func_176223_P(), w, pos, Platform.AIR_BLOCK, (BlockPos)null);
                    p.func_184609_a(hand);
                    return !w.field_72995_K;
                }
            }
            if (!p.func_70093_af()) {
                if (p.field_71070_bA instanceof AEBaseContainer) {
                    return true;
                }
                final TileEntity te = w.func_175625_s(pos);
                if (te instanceof IGridHost) {
                    Platform.openGUI(p, te, AEPartLocation.fromFacing(side), GuiBridge.GUI_NETWORK_STATUS);
                }
                else {
                    Platform.openGUI(p, null, AEPartLocation.INTERNAL, GuiBridge.GUI_NETWORK_TOOL);
                }
                return true;
            }
            else {
                b.func_180639_a(w, pos, w.func_180495_p(pos), p, hand, side, hitX, hitY, hitZ);
            }
        }
        else {
            Platform.openGUI(p, null, AEPartLocation.INTERNAL, GuiBridge.GUI_NETWORK_TOOL);
        }
        return false;
    }
    
    @Override
    public boolean canWrench(final ItemStack wrench, final EntityPlayer player, final BlockPos pos) {
        return true;
    }
    
    public boolean isUsable(final ItemStack item, final EntityLivingBase user, final BlockPos pos) {
        return true;
    }
    
    public boolean isUsable(final ItemStack item, final EntityLivingBase user, final Entity entity) {
        return true;
    }
    
    public void toolUsed(final ItemStack item, final EntityLivingBase user, final BlockPos pos) {
    }
    
    public void toolUsed(final ItemStack item, final EntityLivingBase user, final Entity entity) {
    }
}
