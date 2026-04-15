// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.client.event.DrawBlockHighlightEvent;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.tile.TileInteractionProxy;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import com.rwtema.extrautils2.utils.Lang;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.MinecraftForge;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockInteractionProxy extends XUBlockStatic
{
    public BlockInteractionProxy() {
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final BoxModel model = new BoxModel();
        model.addBoxI(2, 2, 2, 14, 14, 14);
        model.addBoxI(0, 2, 0, 16, 2, 16);
        model.addBoxI(0, 14, 0, 16, 14, 16);
        model.addBoxI(2, 0, 0, 2, 16, 16);
        model.addBoxI(14, 0, 0, 14, 16, 16);
        model.addBoxI(0, 0, 2, 16, 16, 2);
        model.addBoxI(0, 0, 14, 16, 16, 14);
        model.setTexture("ender_pearl_construct");
        model.setLayer(BlockRenderLayer.CUTOUT);
        return model;
    }
    
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        super.addInformation(stack, playerIn, tooltip, advanced);
        tooltip.add(Lang.translate("Acts as a portal to a remote block location."));
        tooltip.add(Lang.translate("Use the GUI to specify a range of blocks from which the remote block is chosen."));
        tooltip.add(Lang.translate("The remote block changes once per second."));
        tooltip.add(Lang.translate("'Mechanical Users', 'Mechanical Miners' and 'Scanners' interact with the remote block."));
        tooltip.add(Lang.translate("In addition, items/fluids/energy can travel through the portal"));
        tooltip.add(Lang.translate("Requires GP, proportional to the distance covered by the portal."));
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileInteractionProxy();
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void onSelect(final DrawBlockHighlightEvent event) {
        final RayTraceResult movingObjectPositionIn = event.getTarget();
        if (movingObjectPositionIn.field_72313_a == RayTraceResult.Type.BLOCK) {
            final BlockPos blockpos = movingObjectPositionIn.func_178782_a();
            final EntityPlayer player = event.getPlayer();
            final IBlockState iblockstate = player.field_70170_p.func_180495_p(blockpos);
            if (iblockstate.func_177230_c() == this) {
                GlStateManager.func_179147_l();
                GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
                GlStateManager.func_187441_d(2.0f);
                GlStateManager.func_179090_x();
                GlStateManager.func_179132_a(false);
                final TileEntity tileEntity = player.field_70170_p.func_175625_s(blockpos);
                if (!(tileEntity instanceof TileInteractionProxy)) {
                    return;
                }
                final TileInteractionProxy proxy = (TileInteractionProxy)tileEntity;
                final float partialTicks = event.getPartialTicks();
                final double d3 = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * partialTicks;
                final double d4 = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * partialTicks;
                final double d5 = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * partialTicks;
                AxisAlignedBB union = new AxisAlignedBB((BlockPos)proxy.targetA).func_111270_a(new AxisAlignedBB((BlockPos)proxy.targetB));
                RenderGlobal.func_189697_a(union.func_186662_g(0.0020000000949949026).func_186670_a(blockpos).func_72317_d(-d3, -d4, -d5), 0.54901963f, 0.95686275f, 0.8862745f, 0.4f);
                union = new AxisAlignedBB((BlockPos)proxy.currentPos);
                RenderGlobal.func_189697_a(union.func_186662_g(0.0020000000949949026).func_186670_a(blockpos).func_72317_d(-d3, -d4, -d5), 0.54901963f, 0.95686275f, 0.8862745f, 0.4f);
                GlStateManager.func_179132_a(true);
                GlStateManager.func_179098_w();
                GlStateManager.func_179084_k();
            }
        }
    }
}
