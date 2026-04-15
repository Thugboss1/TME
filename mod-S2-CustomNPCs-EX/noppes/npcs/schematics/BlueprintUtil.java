// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.schematics;

import java.io.InputStream;
import java.io.IOException;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import java.util.ArrayList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class BlueprintUtil
{
    public static Blueprint createBlueprint(final World world, final BlockPos pos, final short sizeX, final short sizeY, final short sizeZ) {
        return createBlueprint(world, pos, sizeX, sizeY, sizeZ, null, new String[0]);
    }
    
    public static Blueprint createBlueprint(final World world, final BlockPos pos, final short sizeX, final short sizeY, final short sizeZ, final String name, final String... architects) {
        final List<IBlockState> pallete = new ArrayList<IBlockState>();
        final short[][][] structure = new short[sizeY][sizeZ][sizeX];
        final List<NBTTagCompound> tileEntities = new ArrayList<NBTTagCompound>();
        final List<String> requiredMods = new ArrayList<String>();
        for (short y = 0; y < sizeY; ++y) {
            for (short z = 0; z < sizeZ; ++z) {
                for (short x = 0; x < sizeX; ++x) {
                    final IBlockState state = world.func_180495_p(pos.func_177982_a((int)x, (int)y, (int)z));
                    final String modName;
                    if (!requiredMods.contains(modName = state.func_177230_c().getRegistryName().func_110624_b())) {
                        requiredMods.add(modName);
                    }
                    final TileEntity te = world.func_175625_s(pos.func_177982_a((int)x, (int)y, (int)z));
                    if (te != null) {
                        final NBTTagCompound teTag = te.serializeNBT();
                        teTag.func_74777_a("x", x);
                        teTag.func_74777_a("y", y);
                        teTag.func_74777_a("z", z);
                        tileEntities.add(teTag);
                    }
                    if (!pallete.contains(state)) {
                        pallete.add(state);
                    }
                    structure[y][z][x] = (short)pallete.indexOf(state);
                }
            }
        }
        IBlockState[] states = new IBlockState[pallete.size()];
        states = pallete.toArray(states);
        NBTTagCompound[] tes = new NBTTagCompound[tileEntities.size()];
        tes = tileEntities.toArray(tes);
        final Blueprint schem = new Blueprint(sizeX, sizeY, sizeZ, (byte)pallete.size(), states, structure, tes, requiredMods);
        if (name != null) {
            schem.setName(name);
        }
        if (architects != null) {
            schem.setArchitects(architects);
        }
        return schem;
    }
    
    public static NBTTagCompound writeBlueprintToNBT(final Blueprint schem) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74774_a("version", (byte)1);
        tag.func_74777_a("size_x", schem.getSizeX());
        tag.func_74777_a("size_y", schem.getSizeY());
        tag.func_74777_a("size_z", schem.getSizeZ());
        final IBlockState[] palette = schem.getPallete();
        final NBTTagList paletteTag = new NBTTagList();
        for (short i = 0; i < schem.getPalleteSize(); ++i) {
            final NBTTagCompound state = new NBTTagCompound();
            NBTUtil.func_190009_a(state, palette[i]);
            paletteTag.func_74742_a((NBTBase)state);
        }
        tag.func_74782_a("palette", (NBTBase)paletteTag);
        final int[] blockInt = convertBlocksToSaveData(schem.getStructure(), schem.getSizeX(), schem.getSizeY(), schem.getSizeZ());
        tag.func_74783_a("blocks", blockInt);
        final NBTTagList finishedTes = new NBTTagList();
        final NBTTagCompound[] tes = schem.getTileEntities();
        for (int j = 0; j < tes.length; ++j) {
            finishedTes.func_74742_a((NBTBase)tes[j]);
        }
        tag.func_74782_a("tile_entities", (NBTBase)finishedTes);
        final List<String> requiredMods = schem.getRequiredMods();
        final NBTTagList modsList = new NBTTagList();
        for (int k = 0; k < requiredMods.size(); ++k) {
            modsList.func_74742_a((NBTBase)new NBTTagString((String)requiredMods.get(k)));
        }
        tag.func_74782_a("required_mods", (NBTBase)modsList);
        final String name = schem.getName();
        final String[] architects = schem.getArchitects();
        if (name != null) {
            tag.func_74778_a("name", name);
        }
        if (architects != null) {
            final NBTTagList architectsTag = new NBTTagList();
            for (final String architect : architects) {
                architectsTag.func_74742_a((NBTBase)new NBTTagString(architect));
            }
            tag.func_74782_a("architects", (NBTBase)architectsTag);
        }
        return tag;
    }
    
    public static Blueprint readBlueprintFromNBT(final NBTTagCompound tag) {
        final byte version = tag.func_74771_c("version");
        if (version == 1) {
            final short sizeX = tag.func_74765_d("size_x");
            final short sizeY = tag.func_74765_d("size_y");
            final short sizeZ = tag.func_74765_d("size_z");
            final List<String> requiredMods = new ArrayList<String>();
            final NBTTagList modsList = (NBTTagList)tag.func_74781_a("required_mods");
            final short modListSize = (short)modsList.func_74745_c();
            for (int i = 0; i < modListSize; ++i) {
                requiredMods.add(((NBTTagString)modsList.func_179238_g(i)).func_150285_a_());
                if (!Loader.isModLoaded((String)requiredMods.get(i))) {
                    Logger.getGlobal().log(Level.WARNING, "Couldn't load Blueprint, the following mod is missing: " + requiredMods.get(i));
                    return null;
                }
            }
            final NBTTagList paletteTag = (NBTTagList)tag.func_74781_a("palette");
            final short paletteSize = (short)paletteTag.func_74745_c();
            final IBlockState[] palette = new IBlockState[paletteSize];
            for (short j = 0; j < palette.length; ++j) {
                palette[j] = NBTUtil.func_190008_d(paletteTag.func_150305_b((int)j));
            }
            final short[][][] blocks = convertSaveDataToBlocks(tag.func_74759_k("blocks"), sizeX, sizeY, sizeZ);
            final NBTTagList teTag = (NBTTagList)tag.func_74781_a("tile_entities");
            final NBTTagCompound[] tileEntities = new NBTTagCompound[teTag.func_74745_c()];
            for (short k = 0; k < tileEntities.length; ++k) {
                tileEntities[k] = teTag.func_150305_b((int)k);
            }
            final Blueprint schem = new Blueprint(sizeX, sizeY, sizeZ, paletteSize, palette, blocks, tileEntities, requiredMods);
            if (tag.func_74764_b("name")) {
                schem.setName(tag.func_74779_i("name"));
            }
            if (tag.func_74764_b("architects")) {
                final NBTTagList architectsTag = (NBTTagList)tag.func_74781_a("architects");
                final String[] architects = new String[architectsTag.func_74745_c()];
                for (int l = 0; l < architectsTag.func_74745_c(); ++l) {
                    architects[l] = architectsTag.func_150307_f(l);
                }
                schem.setArchitects(architects);
            }
            return schem;
        }
        return null;
    }
    
    public static void writeToFile(final OutputStream os, final Blueprint schem) {
        try {
            CompressedStreamTools.func_74799_a(writeBlueprintToNBT(schem), os);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public static Blueprint readFromFile(final InputStream is) {
        try {
            final NBTTagCompound tag = CompressedStreamTools.func_74796_a(is);
            return readBlueprintFromNBT(tag);
        }
        catch (final IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    private static int[] convertBlocksToSaveData(final short[][][] multDimArray, final short sizeX, final short sizeY, final short sizeZ) {
        final short[] oneDimArray = new short[sizeX * sizeY * sizeZ];
        int j = 0;
        for (short y = 0; y < sizeY; ++y) {
            for (short z = 0; z < sizeZ; ++z) {
                for (short x = 0; x < sizeX; ++x) {
                    oneDimArray[j++] = multDimArray[y][z][x];
                }
            }
        }
        final int[] ints = new int[(int)Math.ceil(oneDimArray.length / 2.0f)];
        int currentInt = 0;
        for (int i = 1; i < oneDimArray.length; i += 2) {
            currentInt = oneDimArray[i - 1];
            currentInt = (currentInt << 16 | oneDimArray[i]);
            ints[(int)Math.ceil(i / 2.0f) - 1] = currentInt;
            currentInt = 0;
        }
        if (oneDimArray.length % 2 == 1) {
            currentInt = oneDimArray[oneDimArray.length - 1] << 16;
            ints[ints.length - 1] = currentInt;
        }
        return ints;
    }
    
    public static short[][][] convertSaveDataToBlocks(final int[] ints, final short sizeX, final short sizeY, final short sizeZ) {
        final short[] oneDimArray = new short[ints.length * 2];
        for (int i = 0; i < ints.length; ++i) {
            oneDimArray[i * 2] = (short)(ints[i] >> 16);
            oneDimArray[i * 2 + 1] = (short)ints[i];
        }
        final short[][][] multDimArray = new short[sizeY][sizeZ][sizeX];
        int j = 0;
        for (short y = 0; y < sizeY; ++y) {
            for (short z = 0; z < sizeZ; ++z) {
                for (short x = 0; x < sizeX; ++x) {
                    multDimArray[y][z][x] = oneDimArray[j++];
                }
            }
        }
        return multDimArray;
    }
}
