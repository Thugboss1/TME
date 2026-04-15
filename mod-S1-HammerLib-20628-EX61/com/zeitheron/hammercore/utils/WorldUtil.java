// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraft.world.WorldServer;
import net.minecraft.world.Teleporter;
import java.util.Iterator;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketBlockBreakAnim;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.inventory.IInventory;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.io.File;
import com.zeitheron.hammercore.HammerCore;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.world.World;
import com.zeitheron.hammercore.utils.base.Cast;

public class WorldUtil
{
    @Deprecated
    public static <T> T cast(final Object obj, final Class<T> to) {
        return Cast.cast(obj, to);
    }
    
    public static EnumMoonPhase getEMoonPhase(final World world) {
        return EnumMoonPhase.getMoonPhase(world);
    }
    
    public static World getWorld(final PacketContext context, final int dim) {
        return HammerCore.renderProxy.getWorld(context, dim);
    }
    
    public static File getWorldSubfile(final String file) {
        final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        return new File((server.func_71262_S() ? "" : ("saves" + File.separator)) + server.func_71270_I(), file);
    }
    
    public static NBTTagList saveInv(final IInventory inventory) {
        final NBTTagList list = new NBTTagList();
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            final NBTTagCompound nbt = new NBTTagCompound();
            inventory.func_70301_a(i).func_77955_b(nbt);
            nbt.func_74768_a("Slot", i);
            list.func_74742_a((NBTBase)nbt);
        }
        return list;
    }
    
    public static void readInv(final NBTTagList list, final IInventory inv) {
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound nbt = list.func_150305_b(i);
            inv.func_70299_a(nbt.func_74762_e("Slot"), new ItemStack(nbt));
        }
    }
    
    public static EntityItem spawnItemStack(final World worldIn, final double x, final double y, final double z, final ItemStack stackIn) {
        final EntityItem entityItem = new EntityItem(worldIn, x, y, z, stackIn);
        entityItem.field_70159_w = 0.0;
        entityItem.field_70179_y = 0.0;
        if (!worldIn.field_72995_K) {
            worldIn.func_72838_d((Entity)entityItem);
        }
        return entityItem;
    }
    
    public static EnumFacing getFacing(final int meta) {
        return EnumFacing.func_82600_a(meta & 0x7);
    }
    
    public static boolean isEnabled(final int meta) {
        return (meta & 0x8) != 0x8;
    }
    
    public static EnumFacing getFacing(final IBlockState state) {
        return getFacing(state.func_177230_c().func_176201_c(state));
    }
    
    public static boolean isEnabled(final IBlockState state) {
        return isEnabled(state.func_177230_c().func_176201_c(state));
    }
    
    public static EntityItem spawnItemStack(final World worldIn, final BlockPos pos, final ItemStack stackIn) {
        return spawnItemStack(worldIn, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, stackIn);
    }
    
    public static EntityItem spawnItemStack(final WorldLocation loc, final ItemStack stackIn) {
        return spawnItemStack(loc.getWorld(), loc.getPos(), stackIn);
    }
    
    public static void breakBlockPartially(final World world, final int breakerId, final BlockPos pos, final int progress) {
        for (final EntityPlayer entityplayer : world.field_73010_i) {
            if (entityplayer != null && entityplayer instanceof EntityPlayerMP && entityplayer.field_70170_p == FMLCommonHandler.instance().getMinecraftServerInstance().func_130014_f_() && entityplayer.func_145782_y() != breakerId) {
                if (entityplayer.func_174818_b(pos) >= 1024.0) {
                    continue;
                }
                ((EntityPlayerMP)entityplayer).field_71135_a.func_147359_a((Packet)new SPacketBlockBreakAnim(breakerId, pos, progress));
            }
        }
    }
    
    public static void teleportPlayer(final EntityPlayerMP mp, final int dim, final double x, final double y, final double z) {
        if (!mp.field_70170_p.field_72995_K) {
            TeleporterDimPos.of(x, y, z, dim).teleport((Entity)mp);
        }
    }
    
    public static void teleportEntity(final Entity ent, final int dim, final double x, final double y, final double z) {
        if (!ent.field_70170_p.field_72995_K) {
            if (ent.field_70170_p.field_73011_w.getDimension() != dim) {
                final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
                final WorldServer old = server.func_71218_a(ent.field_70170_p.field_73011_w.getDimension());
                final WorldServer nev = server.func_71218_a(dim);
                server.func_184103_al().transferEntityToWorld(ent, ent.field_70170_p.field_73011_w.getDimension(), old, nev, (Teleporter)new BlankTeleporter(nev));
            }
            ent.func_70634_a(x, y, z);
        }
    }
    
    public static void teleportEntity(final Entity ent, final double x, final double y, final double z) {
        teleportEntity(ent, ent.field_70170_p.field_73011_w.getDimension(), x, y, z);
    }
    
    public static void teleportEntity(final Entity ent, final int dim) {
        teleportEntity(ent, dim, ent.field_70165_t, ent.field_70163_u, ent.field_70161_v);
    }
}
