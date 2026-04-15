// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.world.BlockEvent;
import com.buuz135.industrial.IndustrialForegoing;
import net.minecraft.init.Blocks;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.world.World;
import java.util.ArrayList;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.Block;
import com.google.common.collect.HashMultimap;

public class BlockUtils
{
    private static HashMultimap<String, Block> oreDictBlocks;
    
    public static List<BlockPos> getBlockPosInAABB(final AxisAlignedBB axisAlignedBB) {
        final List<BlockPos> blocks = new ArrayList<BlockPos>();
        for (double y = axisAlignedBB.field_72338_b; y < axisAlignedBB.field_72337_e; ++y) {
            for (double x = axisAlignedBB.field_72340_a; x < axisAlignedBB.field_72336_d; ++x) {
                for (double z = axisAlignedBB.field_72339_c; z < axisAlignedBB.field_72334_f; ++z) {
                    blocks.add(new BlockPos(x, y, z));
                }
            }
        }
        return blocks;
    }
    
    public static boolean isBlockOreDict(final World world, final BlockPos pos, final String ore) {
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (BlockUtils.oreDictBlocks.containsEntry((Object)ore, (Object)block)) {
            return true;
        }
        final Item item = Item.func_150898_a(block);
        if (!item.equals(Items.field_190931_a)) {
            final ItemStack stack = new ItemStack(item);
            final int id = OreDictionary.getOreID(ore);
            for (final int i : OreDictionary.getOreIDs(stack)) {
                if (i == id) {
                    BlockUtils.oreDictBlocks.put((Object)ore, (Object)block);
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean isLog(final World world, final BlockPos pos) {
        return world.func_180495_p(pos).func_177230_c().isWood((IBlockAccess)world, pos) || isBlockOreDict(world, pos, "blockSlimeCongealed");
    }
    
    public static boolean isLeaves(final World world, final BlockPos pos) {
        return world.func_180495_p(pos).func_177230_c().isLeaves(world.func_180495_p(pos), (IBlockAccess)world, pos);
    }
    
    public static boolean isChorus(final World world, final BlockPos pos) {
        return world.func_180495_p(pos).func_177230_c().equals(Blocks.field_185765_cR) || world.func_180495_p(pos).func_177230_c().equals(Blocks.field_185766_cS);
    }
    
    public static boolean canBlockBeBroken(final World world, final BlockPos pos) {
        if (world.func_175623_d(pos)) {
            return false;
        }
        final BlockEvent.BreakEvent event = new BlockEvent.BreakEvent(world, pos, world.func_180495_p(pos), (EntityPlayer)IndustrialForegoing.getFakePlayer(world));
        MinecraftForge.EVENT_BUS.post((Event)event);
        return !event.isCanceled();
    }
    
    public static List<ItemStack> getBlockDrops(final World world, final BlockPos pos) {
        return getBlockDrops(world, pos, 0);
    }
    
    public static List<ItemStack> getBlockDrops(final World world, final BlockPos pos, final int fortune) {
        final IBlockState state = world.func_180495_p(pos);
        final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        state.func_177230_c().getDrops((NonNullList)stacks, (IBlockAccess)world, pos, state, fortune);
        final BlockEvent.HarvestDropsEvent event = new BlockEvent.HarvestDropsEvent(world, pos, world.func_180495_p(pos), 0, 1.0f, (List)stacks, (EntityPlayer)IndustrialForegoing.getFakePlayer(world), false);
        MinecraftForge.EVENT_BUS.post((Event)event);
        return event.getDrops();
    }
    
    public static void renderLaserBeam(final TileEntity tile, final double x, final double y, final double z, final EnumFacing direction, final float partialTicks, final int length) {
        final Tessellator tess = Tessellator.func_178181_a();
        GlStateManager.func_179094_E();
        double tempX = x;
        double tempY = y;
        double tempZ = z;
        switch (direction) {
            case NORTH: {
                GlStateManager.func_179114_b(270.0f, 1.0f, 0.0f, 0.0f);
                tempY = -z;
                tempZ = y;
                break;
            }
            case SOUTH: {
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                tempY = z + 1.0;
                tempZ = -y - 1.0;
                break;
            }
            case EAST: {
                GlStateManager.func_179114_b(270.0f, 0.0f, 0.0f, 1.0f);
                tempY = x + 1.0;
                tempX = -y - 1.0;
                break;
            }
            case WEST: {
                GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
                tempY = -x;
                tempX = y;
                break;
            }
            default: {
                tempY -= length;
                break;
            }
        }
        RenderHelper.func_74518_a();
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0f, 240.0f);
        GL11.glDisable(2884);
        GL11.glDisable(3042);
        GL11.glDepthMask(true);
        final BufferBuilder buffer = tess.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        final double d1 = -(tile.func_145831_w().func_72820_D() % 15L) / 15.0;
        final double d2 = tile.func_145831_w().func_72820_D() % 40L / 2.0;
        double pointA = 0.45 - d2 / 200.0;
        if (d2 >= 10.0) {
            pointA = 0.35 + d2 / 200.0;
        }
        final double pointB = 1.0 - pointA;
        final double uStart = 0.0;
        final double uEnd = 1.0;
        final double vStart = -1.0 + d1;
        final double vEnd = length * 2 + vStart;
        buffer.func_181662_b(tempX + pointA, tempY + length, tempZ + pointA).func_187315_a(uEnd, vEnd).func_181675_d();
        buffer.func_181662_b(tempX + pointA, tempY, tempZ + pointA).func_187315_a(uEnd, vStart).func_181675_d();
        buffer.func_181662_b(tempX + pointB, tempY, tempZ + pointA).func_187315_a(uStart, vStart).func_181675_d();
        buffer.func_181662_b(tempX + pointB, tempY + length, tempZ + pointA).func_187315_a(uStart, vEnd).func_181675_d();
        buffer.func_181662_b(tempX + pointB, tempY + length, tempZ + pointB).func_187315_a(uEnd, vEnd).func_181675_d();
        buffer.func_181662_b(tempX + pointB, tempY, tempZ + pointB).func_187315_a(uEnd, vStart).func_181675_d();
        buffer.func_181662_b(tempX + pointA, tempY, tempZ + pointB).func_187315_a(uStart, vStart).func_181675_d();
        buffer.func_181662_b(tempX + pointA, tempY + length, tempZ + pointB).func_187315_a(uStart, vEnd).func_181675_d();
        buffer.func_181662_b(tempX + pointB, tempY + length, tempZ + pointA).func_187315_a(uEnd, vEnd).func_181675_d();
        buffer.func_181662_b(tempX + pointB, tempY, tempZ + pointA).func_187315_a(uEnd, vStart).func_181675_d();
        buffer.func_181662_b(tempX + pointB, tempY, tempZ + pointB).func_187315_a(uStart, vStart).func_181675_d();
        buffer.func_181662_b(tempX + pointB, tempY + length, tempZ + pointB).func_187315_a(uStart, vEnd).func_181675_d();
        buffer.func_181662_b(tempX + pointA, tempY + length, tempZ + pointB).func_187315_a(uEnd, vEnd).func_181675_d();
        buffer.func_181662_b(tempX + pointA, tempY, tempZ + pointB).func_187315_a(uEnd, vStart).func_181675_d();
        buffer.func_181662_b(tempX + pointA, tempY, tempZ + pointA).func_187315_a(uStart, vStart).func_181675_d();
        buffer.func_181662_b(tempX + pointA, tempY + length, tempZ + pointA).func_187315_a(uStart, vEnd).func_181675_d();
        tess.func_78381_a();
        RenderHelper.func_74519_b();
        GL11.glEnable(2884);
        GlStateManager.func_179121_F();
    }
    
    static {
        BlockUtils.oreDictBlocks = (HashMultimap<String, Block>)HashMultimap.create();
    }
}
