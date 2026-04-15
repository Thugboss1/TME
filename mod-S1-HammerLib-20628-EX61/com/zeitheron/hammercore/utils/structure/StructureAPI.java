// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.structure;

import java.util.HashSet;
import java.io.InputStream;
import java.net.URL;
import net.minecraft.world.storage.loot.LootTableManager;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import java.util.Scanner;
import java.io.IOException;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.OutputStream;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraft.util.math.Vec3i;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Set;

public class StructureAPI
{
    private static final Set<String> allStructures;
    
    public static Structure Export(final World world, final BlockPos start, final BlockPos end, final boolean includeAir) {
        final Structure s = new Structure();
        for (int x = Math.min(start.func_177958_n(), end.func_177958_n()); x <= Math.max(start.func_177958_n(), end.func_177958_n()); ++x) {
            for (int y = Math.min(start.func_177956_o(), end.func_177956_o()); y <= Math.max(start.func_177956_o(), end.func_177956_o()); ++y) {
                for (int z = Math.min(start.func_177952_p(), end.func_177952_p()); z <= Math.max(start.func_177952_p(), end.func_177952_p()); ++z) {
                    final BlockPos pos = new BlockPos(x, y, z);
                    if (!world.func_175623_d(pos) || includeAir) {
                        final BlockPos absPos = new BlockPos(x - Math.min(start.func_177958_n(), end.func_177958_n()), y - Math.min(start.func_177956_o(), end.func_177956_o()), z - Math.min(start.func_177952_p(), end.func_177952_p()));
                        s.placeStateAt(absPos, world.func_180495_p(pos));
                        if (world.func_175625_s(pos) != null) {
                            final NBTTagCompound nbt = world.func_175625_s(pos).serializeNBT();
                            nbt.func_82580_o("x");
                            nbt.func_82580_o("y");
                            nbt.func_82580_o("z");
                            s.placeTileNBTAt(absPos, nbt);
                        }
                    }
                }
            }
        }
        return s;
    }
    
    public static void Import(final World world, final BlockPos startPos, final Structure structure) {
        structure.build(world, startPos);
    }
    
    public static boolean IsValid(final World world, final BlockPos centerPos, final Structure structure) {
        for (final Long pl : structure.stateMap.keySet()) {
            final BlockPos tpos = BlockPos.func_177969_a((long)pl);
            if (!world.func_175667_e(tpos)) {
                world.func_175726_f(tpos);
            }
            final IBlockState src = structure.getStateAt(tpos);
            final IBlockState state = world.func_180495_p(tpos.func_177971_a((Vec3i)centerPos));
            if (state.func_177230_c() == src.func_177230_c() && state.func_177230_c().func_176201_c(src) == state.func_177230_c().func_176201_c(state)) {
                continue;
            }
            return false;
        }
        for (final Long pl : structure.tileMap.keySet()) {
            final BlockPos tpos = BlockPos.func_177969_a((long)pl);
            if (!world.func_175667_e(tpos)) {
                world.func_175726_f(tpos);
            }
            final TileEntity te = world.func_175625_s(tpos.func_177971_a((Vec3i)centerPos));
            final NBTTagCompound src2 = structure.getTileNBTAt(tpos);
            final NBTTagCompound nbt = te.serializeNBT();
            final NBTTagCompound merged = nbt.func_74737_b();
            merged.func_179237_a(src2);
            if (!nbt.equals((Object)merged)) {
                return false;
            }
        }
        return true;
    }
    
    public static void Save(final Structure s, final OutputStream os) throws IOException {
        CompressedStreamTools.func_74799_a(s.serialize(), os);
    }
    
    public static Structure Parse(final Scanner in) throws IOException {
        final Structure struct = new Structure();
        in.nextLine();
        int line = 0;
        while (in.hasNextLine()) {
            ++line;
            String ln = in.nextLine().replaceAll("\r", "");
            if (!ln.startsWith("#")) {
                if (ln.trim().isEmpty()) {
                    continue;
                }
                try {
                    if (ln.startsWith("{block}.{")) {
                        ln = ln.substring(9);
                        final String[] pos = ln.substring(0, ln.indexOf("}")).split(",");
                        if (pos.length != 3) {
                            throw new IOException("Failed to parse position at line #" + line + "!");
                        }
                        final int[] xs = From(pos[0]);
                        final int[] ys = From(pos[1]);
                        final int[] zs = From(pos[2]);
                        final String state = ln.substring(ln.indexOf("}.") + 2);
                        final int meta = Integer.parseInt(state.substring(0, state.indexOf(46)));
                        final Block block = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation(state.substring(state.indexOf(46) + 1)));
                        for (final int x : xs) {
                            for (final int y : ys) {
                                for (final int z : zs) {
                                    struct.placeStateAt(new BlockPos(x, y, z), block.func_176203_a(meta));
                                }
                            }
                        }
                    }
                    else {
                        if (!ln.startsWith("{tile}.{")) {
                            throw new IOException("Unable to read modifier! [" + ln + "]");
                        }
                        ln = ln.substring(8);
                        final String[] pos = ln.substring(0, ln.indexOf("}")).split(",");
                        if (pos.length != 3) {
                            throw new IOException("Failed to parse position at line #" + line + "!");
                        }
                        final int[] xs = From(pos[0]);
                        final int[] ys = From(pos[1]);
                        final int[] zs = From(pos[2]);
                        final String nbtStr = ln.substring(ln.indexOf("}.") + 2);
                        final NBTTagCompound nbt = JsonToNBT.func_180713_a(nbtStr);
                        for (final int x2 : xs) {
                            for (final int y2 : ys) {
                                for (final int z2 : zs) {
                                    struct.placeTileNBTAt(new BlockPos(x2, y2, z2), nbt);
                                }
                            }
                        }
                    }
                }
                catch (final Throwable err) {
                    throw new IOException("Failed to parse line #" + line + ": " + err.getMessage(), err);
                }
            }
        }
        return struct;
    }
    
    public static ResourceLocation registerSpawnableStructure(final ResourceLocation resource) {
        StructureAPI.allStructures.add(resource.toString());
        return resource;
    }
    
    public static Structure ParseBuiltin(final ResourceLocation resource) throws IOException {
        final URL url = LootTableManager.class.getResource("/assets/" + resource.func_110624_b() + "/structures/" + resource.func_110623_a() + ".hcstr");
        if (url != null) {
            final Scanner s = new Scanner(url.openStream());
            final Structure struct = Parse(s);
            s.close();
            return struct;
        }
        return new Structure();
    }
    
    public static Set<String> GetAllStructures() {
        return StructureAPI.allStructures;
    }
    
    private static int[] From(final String str) {
        if (!str.contains(" to ")) {
            return new int[] { Integer.parseInt(str) };
        }
        final String[] ab = str.split(" to ");
        final int a = Integer.parseInt(ab[0]);
        final int b = Integer.parseInt(ab[1]);
        if (a > b) {
            return new int[0];
        }
        final int[] abs = new int[b - a + 1];
        for (int i = 0; i < abs.length; ++i) {
            abs[i] = a + i;
        }
        return abs;
    }
    
    public static Structure Load(final InputStream in) throws IOException {
        final Structure s = new Structure();
        s.deserialize(CompressedStreamTools.func_74796_a(in));
        return s;
    }
    
    static {
        allStructures = new HashSet<String>();
    }
}
