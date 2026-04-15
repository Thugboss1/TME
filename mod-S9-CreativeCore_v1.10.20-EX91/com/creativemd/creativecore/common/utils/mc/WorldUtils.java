// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.mc;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import com.creativemd.creativecore.common.world.CreativeWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.chunk.EmptyChunk;
import net.minecraft.world.chunk.Chunk;

public class WorldUtils
{
    public static boolean checkIfChunkExists(final Chunk chunk) {
        return chunk != null && (!chunk.func_177412_p().field_72995_K || checkIfChunkExistsClient(chunk));
    }
    
    @SideOnly(Side.CLIENT)
    private static boolean checkIfChunkExistsClient(final Chunk chunk) {
        return !(chunk instanceof EmptyChunk);
    }
    
    public static void dropItem(final World world, final List<ItemStack> stacks, final BlockPos pos) {
        for (int i = 0; i < stacks.size(); ++i) {
            dropItem(world, stacks.get(i), pos);
        }
    }
    
    public static void dropItem(World world, final ItemStack stack, BlockPos pos) {
        if (stack == null) {
            return;
        }
        if (world instanceof CreativeWorld) {
            pos = ((CreativeWorld)world).transformToRealWorld(pos);
            world = ((CreativeWorld)world).getRealWorld();
        }
        final float f = 0.7f;
        final double d0 = world.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5;
        final double d2 = world.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5;
        final double d3 = world.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5;
        final EntityItem entityitem = new EntityItem(world, pos.func_177958_n() + d0, pos.func_177956_o() + d2, pos.func_177952_p() + d3, stack);
        entityitem.func_174867_a(10);
        world.func_72838_d((Entity)entityitem);
    }
    
    public static void dropItem(final EntityPlayer player, final ItemStack stack) {
        if (stack != null) {
            dropItem(player.field_70170_p, stack, player.func_180425_c());
        }
    }
    
    public static void dropItem(final EntityPlayer player, final List<ItemStack> stacks) {
        for (int i = 0; i < stacks.size(); ++i) {
            dropItem(player, stacks.get(i));
        }
    }
}
