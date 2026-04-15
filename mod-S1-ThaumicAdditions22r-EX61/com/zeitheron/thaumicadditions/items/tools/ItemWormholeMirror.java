// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items.tools;

import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import thaumcraft.common.tiles.devices.TileMirrorEssentia;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.properties.IProperty;
import thaumcraft.common.blocks.IBlockFacing;
import com.zeitheron.hammercore.utils.SoundUtil;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.world.WorldServer;
import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.entity.player.EntityPlayerMP;
import thaumcraft.common.tiles.devices.TileMirror;
import thaumcraft.api.items.RechargeHelper;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.api.items.IRechargable;
import net.minecraft.item.Item;

public class ItemWormholeMirror extends Item implements IRechargable
{
    public ItemWormholeMirror() {
        this.func_77655_b("wormhole_mirror");
        this.func_77625_d(1);
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float par8, final float par9, final float par10, final EnumHand hand) {
        final Block bi = world.func_180495_p(pos).func_177230_c();
        if (bi != BlocksTC.mirror && bi != BlocksTC.mirrorEssentia) {
            return super.onItemUseFirst(player, world, pos, side, par8, par9, par10, hand);
        }
        if (world.field_72995_K) {
            player.func_184609_a(hand);
            return super.onItemUseFirst(player, world, pos, side, par8, par9, par10, hand);
        }
        final ItemStack mirror = player.func_184586_b(hand);
        if (RechargeHelper.getCharge(mirror) < 5) {
            return super.onItemUseFirst(player, world, pos, side, par8, par9, par10, hand);
        }
        final TileEntity tm = world.func_175625_s(pos);
        if (tm != null && tm instanceof TileMirror && player instanceof EntityPlayerMP) {
            final TileMirror tmr = (TileMirror)tm;
            if (tmr.linked) {
                WorldUtil.teleportPlayer((EntityPlayerMP)player, tmr.linkDim, tmr.linkX + 0.5, (double)(tmr.linkY - 0.8f), tmr.linkZ + 0.5);
                final WorldServer ws = (WorldServer)Cast.cast((Object)world, (Class)WorldServer.class);
                if (ws != null) {
                    SoundUtil.playSoundEffect((World)ws, SoundEvents.field_187534_aX.getRegistryName().toString(), tmr.func_174877_v(), 1.0f, 0.8f + ws.field_73012_v.nextFloat() * 0.2f, SoundCategory.PLAYERS);
                    final WorldServer rws = (tmr.linkDim != ws.field_73011_w.getDimension()) ? ws.func_73046_m().func_71218_a(tmr.linkDim) : ws;
                    if (rws != null) {
                        final BlockPos pos2 = new BlockPos(tmr.linkX, tmr.linkY, tmr.linkZ);
                        IBlockState state = rws.func_180495_p(pos2);
                        if (state.func_177227_a().contains(IBlockFacing.FACING)) {
                            final EnumFacing face = (EnumFacing)state.func_177229_b((IProperty)IBlockFacing.FACING);
                            if (face == EnumFacing.UP) {
                                WorldUtil.teleportPlayer((EntityPlayerMP)player, tmr.linkDim, tmr.linkX + 0.5, (double)(tmr.linkY + 0.2f), tmr.linkZ + 0.5);
                            }
                            else if (face.func_176740_k() != EnumFacing.Axis.Y) {
                                state = rws.func_180495_p(pos2.func_177977_b());
                                final boolean air = rws.func_175623_d(pos2.func_177977_b());
                                WorldUtil.teleportPlayer((EntityPlayerMP)player, tmr.linkDim, tmr.linkX + 0.5, (double)(tmr.linkY - 0.8f + ((!air && state.func_177230_c().func_149703_v()) ? 1 : 0)), tmr.linkZ + 0.5);
                                float yaw = 0.0f;
                                if (face == EnumFacing.SOUTH) {
                                    yaw = 0.0f;
                                }
                                if (face == EnumFacing.NORTH) {
                                    yaw = 180.0f;
                                }
                                if (face == EnumFacing.WEST) {
                                    yaw = 90.0f;
                                }
                                if (face == EnumFacing.EAST) {
                                    yaw = -90.0f;
                                }
                                ((EntityPlayerMP)player).field_71135_a.func_147364_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, yaw, 0.0f);
                            }
                        }
                        SoundUtil.playSoundEffect((World)rws, SoundEvents.field_187534_aX.getRegistryName().toString(), pos2, 1.0f, 0.8f + rws.field_73012_v.nextFloat() * 0.4f, SoundCategory.PLAYERS);
                    }
                }
                RechargeHelper.consumeCharge(mirror, (EntityLivingBase)player, 5);
            }
            else {
                SoundUtil.playSoundEffect(world, SoundsTC.jar.getRegistryName().toString(), player.func_180425_c(), 1.0f, 0.9f + world.field_73012_v.nextFloat() * 0.2f, SoundCategory.PLAYERS);
            }
        }
        if (tm != null && tm instanceof TileMirrorEssentia && player instanceof EntityPlayerMP) {
            final TileMirrorEssentia tmr2 = (TileMirrorEssentia)tm;
            if (tmr2.linked) {
                WorldUtil.teleportPlayer((EntityPlayerMP)player, tmr2.linkDim, tmr2.linkX + 0.5, (double)(tmr2.linkY - 0.8f), tmr2.linkZ + 0.5);
                final WorldServer ws = (WorldServer)Cast.cast((Object)world, (Class)WorldServer.class);
                if (ws != null) {
                    SoundUtil.playSoundEffect((World)ws, SoundEvents.field_187534_aX.getRegistryName().toString(), tmr2.func_174877_v(), 1.0f, 0.8f + ws.field_73012_v.nextFloat() * 0.2f, SoundCategory.PLAYERS);
                    final WorldServer rws = (tmr2.linkDim != ws.field_73011_w.getDimension()) ? ws.func_73046_m().func_71218_a(tmr2.linkDim) : ws;
                    if (rws != null) {
                        final BlockPos pos2 = new BlockPos(tmr2.linkX, tmr2.linkY, tmr2.linkZ);
                        IBlockState state = rws.func_180495_p(pos2);
                        if (state.func_177227_a().contains(IBlockFacing.FACING)) {
                            final EnumFacing face = (EnumFacing)state.func_177229_b((IProperty)IBlockFacing.FACING);
                            if (face == EnumFacing.UP) {
                                WorldUtil.teleportPlayer((EntityPlayerMP)player, tmr2.linkDim, tmr2.linkX + 0.5, (double)(tmr2.linkY + 0.2f), tmr2.linkZ + 0.5);
                            }
                            else if (face.func_176740_k() != EnumFacing.Axis.Y) {
                                state = rws.func_180495_p(pos2.func_177977_b());
                                final boolean air = rws.func_175623_d(pos2.func_177977_b());
                                WorldUtil.teleportPlayer((EntityPlayerMP)player, tmr2.linkDim, tmr2.linkX + 0.5, (double)(tmr2.linkY - 0.8f + ((!air && state.func_177230_c().func_149703_v()) ? 1 : 0)), tmr2.linkZ + 0.5);
                                float yaw = 0.0f;
                                if (face == EnumFacing.SOUTH) {
                                    yaw = 0.0f;
                                }
                                if (face == EnumFacing.NORTH) {
                                    yaw = 180.0f;
                                }
                                if (face == EnumFacing.WEST) {
                                    yaw = 90.0f;
                                }
                                if (face == EnumFacing.EAST) {
                                    yaw = -90.0f;
                                }
                                ((EntityPlayerMP)player).field_71135_a.func_147364_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, yaw, 0.0f);
                            }
                        }
                        SoundUtil.playSoundEffect((World)rws, SoundEvents.field_187534_aX.getRegistryName().toString(), pos2, 1.0f, 0.8f + rws.field_73012_v.nextFloat() * 0.4f, SoundCategory.PLAYERS);
                    }
                }
                RechargeHelper.consumeCharge(mirror, (EntityLivingBase)player, 5);
            }
            else {
                SoundUtil.playSoundEffect(world, SoundsTC.jar.getRegistryName().toString(), player.func_180425_c(), 1.0f, 0.9f + world.field_73012_v.nextFloat() * 0.2f, SoundCategory.PLAYERS);
            }
        }
        return EnumActionResult.PASS;
    }
    
    public int getMaxCharge(final ItemStack var1, final EntityLivingBase var2) {
        return 250;
    }
    
    public IRechargable.EnumChargeDisplay showInHud(final ItemStack var1, final EntityLivingBase var2) {
        return IRechargable.EnumChargeDisplay.NORMAL;
    }
}
