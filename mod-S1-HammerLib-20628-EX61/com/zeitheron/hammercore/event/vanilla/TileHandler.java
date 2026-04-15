// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.event.vanilla;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zeitheron.hammercore.utils.AABBUtils;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.GlStateManager;
import com.zeitheron.hammercore.tile.IVoxelShapeTile;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.client.event.DrawBlockHighlightEvent;
import java.util.List;
import net.minecraft.world.Explosion;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.event.world.ExplosionEvent;
import com.zeitheron.hammercore.internal.blocks.IWitherProofBlock;
import net.minecraft.entity.boss.EntityWither;
import net.minecraftforge.event.entity.living.LivingDestroyBlockEvent;
import net.minecraft.block.Block;
import com.zeitheron.hammercore.tile.TileSyncable;
import net.minecraft.block.ITileEntityProvider;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.net.HCNet;
import com.zeitheron.hammercore.utils.wrench.IWrenchable;
import com.zeitheron.hammercore.utils.WorldLocation;
import net.minecraftforge.fml.common.eventhandler.Event;
import com.zeitheron.hammercore.event.WrenchEvent;
import net.minecraftforge.common.MinecraftForge;
import com.zeitheron.hammercore.utils.WorldUtil;
import com.zeitheron.hammercore.utils.wrench.IWrenchItem;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import com.zeitheron.hammercore.tile.ITileDroppable;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class TileHandler
{
    @SubscribeEvent
    public static void breakBlock(final BlockEvent.BreakEvent evt) {
        final IBlockState state = evt.getState();
        if (state.func_177230_c() instanceof ITileDroppable) {
            ((ITileDroppable)state.func_177230_c()).createDrop(evt.getPlayer(), evt.getWorld(), evt.getPos());
        }
        final TileEntity te = evt.getWorld().func_175625_s(evt.getPos());
        if (te instanceof ITileDroppable) {
            ((ITileDroppable)te).createDrop(evt.getPlayer(), evt.getWorld(), evt.getPos());
        }
    }
    
    @SubscribeEvent(priority = EventPriority.NORMAL)
    public static void playerInteract(final PlayerInteractEvent.RightClickBlock evt) {
        final EntityPlayer player = evt.getEntityPlayer();
        if (player != null && !player.func_184586_b(evt.getHand()).func_190926_b()) {
            final IWrenchItem item = WorldUtil.cast(player.func_184586_b(evt.getHand()).func_77973_b(), IWrenchItem.class);
            if (item != null && item.canWrench(player.func_184586_b(evt.getHand()))) {
                MinecraftForge.EVENT_BUS.post((Event)new WrenchEvent(player, evt.getPos(), evt.getHand(), evt.getFace()));
                item.onWrenchUsed(player, evt.getPos(), evt.getHand());
                final WorldLocation wl = new WorldLocation(evt.getWorld(), evt.getPos());
                boolean swing = false;
                if (wl.getBlock() instanceof IWrenchable && ((IWrenchable)wl.getBlock()).onWrenchUsed(wl, player, evt.getHand())) {
                    swing = true;
                }
                if (wl.getTile() instanceof IWrenchable && ((IWrenchable)wl.getTile()).onWrenchUsed(wl, player, evt.getHand())) {
                    swing = true;
                }
                if (swing) {
                    HCNet.swingArm(player, evt.getHand());
                    evt.setCanceled(true);
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void placeBlock(final BlockEvent.PlaceEvent evt) {
        TileEntity te = evt.getWorld().func_175625_s(evt.getPos());
        if (te == null) {
            final Block block = evt.getPlacedBlock().func_177230_c();
            if (block instanceof ITileEntityProvider) {
                te = block.createTileEntity(evt.getWorld(), evt.getPlacedBlock());
                evt.getWorld().func_175690_a(evt.getPos(), te);
            }
        }
        if (te instanceof TileSyncable) {
            final TileSyncable tile = (TileSyncable)te;
            tile.onPlacedBy(evt.getPlayer(), evt.getHand());
        }
    }
    
    @SubscribeEvent
    public static void handleWitherBlocks(final LivingDestroyBlockEvent e) {
        if (e.getEntityLiving() instanceof EntityWither) {
            final IBlockState state = e.getState();
            if (state.func_177230_c() instanceof IWitherProofBlock && ((IWitherProofBlock)state.func_177230_c()).isWitherproof(state)) {
                e.setCanceled(true);
            }
        }
    }
    
    @SubscribeEvent
    public static void handleWitherBlocks(final ExplosionEvent.Detonate w) {
        final Explosion expl = w.getExplosion();
        if (expl != null && expl.func_94613_c() instanceof EntityWither) {
            final List<BlockPos> b = w.getAffectedBlocks();
            for (int i = 0; i < b.size(); ++i) {
                final BlockPos p = b.get(i);
                final IBlockState state = w.getWorld().func_180495_p(p);
                if (state.func_177230_c() instanceof IWitherProofBlock && ((IWitherProofBlock)state.func_177230_c()).isWitherproof(state)) {
                    b.remove(i);
                    --i;
                }
            }
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void overrideBlockHiglight(final DrawBlockHighlightEvent e) {
        final RayTraceResult rtr = e.getTarget();
        if (rtr != null && rtr.field_72313_a == RayTraceResult.Type.BLOCK) {
            final float partialTicks = e.getPartialTicks();
            final EntityPlayer player = e.getPlayer();
            final TileEntity tile = player.field_70170_p.func_175625_s(rtr.func_178782_a());
            if (tile instanceof IVoxelShapeTile) {
                final IVoxelShapeTile lineHighlight = (IVoxelShapeTile)tile;
                e.setCanceled(true);
                GlStateManager.func_179147_l();
                GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
                GlStateManager.func_187441_d(2.0f);
                GlStateManager.func_179090_x();
                GlStateManager.func_179132_a(false);
                final BlockPos blockpos = rtr.func_178782_a();
                final IBlockState iblockstate = player.field_70170_p.func_180495_p(blockpos);
                if (iblockstate.func_185904_a() != Material.field_151579_a && player.field_70170_p.func_175723_af().func_177746_a(blockpos)) {
                    final double d3 = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * partialTicks;
                    final double d4 = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * partialTicks;
                    final double d5 = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * partialTicks;
                    AABBUtils.Line.LineRenderer.drawBoundingBox(lineHighlight.getHighlightedLines().grow(0.0020000000949949026).offset(blockpos.func_177958_n() - d3, blockpos.func_177956_o() - d4, blockpos.func_177952_p() - d5).asLines().stream(), 0.0f, 0.0f, 0.0f, 0.4f);
                }
                GlStateManager.func_179132_a(true);
                GlStateManager.func_179098_w();
                GlStateManager.func_179084_k();
            }
        }
    }
}
