// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.schematics;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import java.util.List;

public class Blueprint implements ISchematic
{
    private List<String> requiredMods;
    private short sizeX;
    private short sizeY;
    private short sizeZ;
    private short palleteSize;
    private IBlockState[] pallete;
    private String name;
    private String[] architects;
    private short[][][] structure;
    private NBTTagCompound[] tileEntities;
    
    public Blueprint(final short sizeX, final short sizeY, final short sizeZ, final short palleteSize, final IBlockState[] pallete, final short[][][] structure, final NBTTagCompound[] tileEntities, final List<String> requiredMods) {
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        this.sizeZ = sizeZ;
        this.palleteSize = palleteSize;
        this.pallete = pallete;
        this.structure = structure;
        this.tileEntities = tileEntities;
        this.requiredMods = requiredMods;
    }
    
    public void build(final World world, final BlockPos pos) {
        final IBlockState[] pallete = this.getPallete();
        final short[][][] structure = this.getStructure();
        for (short y = 0; y < this.getSizeY(); ++y) {
            for (short z = 0; z < this.getSizeZ(); ++z) {
                for (short x = 0; x < this.getSizeX(); ++x) {
                    final IBlockState state = pallete[structure[y][z][x] & 0xFFFF];
                    if (state.func_177230_c() != Blocks.field_189881_dj) {
                        if (state.func_185917_h()) {
                            world.func_180501_a(pos.func_177982_a((int)x, (int)y, (int)z), state, 2);
                        }
                    }
                }
            }
        }
        for (short y = 0; y < this.getSizeY(); ++y) {
            for (short z = 0; z < this.getSizeZ(); ++z) {
                for (short x = 0; x < this.getSizeX(); ++x) {
                    final IBlockState state = pallete[structure[y][z][x]];
                    if (state.func_177230_c() != Blocks.field_189881_dj) {
                        if (!state.func_185917_h()) {
                            world.func_180501_a(pos.func_177982_a((int)x, (int)y, (int)z), state, 2);
                        }
                    }
                }
            }
        }
        if (this.getTileEntities() != null) {
            for (final NBTTagCompound tag : this.getTileEntities()) {
                final TileEntity te = world.func_175625_s(pos.func_177982_a((int)tag.func_74765_d("x"), (int)tag.func_74765_d("y"), (int)tag.func_74765_d("z")));
                tag.func_74768_a("x", pos.func_177958_n() + tag.func_74765_d("x"));
                tag.func_74768_a("y", pos.func_177956_o() + tag.func_74765_d("y"));
                tag.func_74768_a("z", pos.func_177952_p() + tag.func_74765_d("z"));
                te.deserializeNBT(tag);
            }
        }
    }
    
    public short getSizeX() {
        return this.sizeX;
    }
    
    public short getSizeY() {
        return this.sizeY;
    }
    
    public short getSizeZ() {
        return this.sizeZ;
    }
    
    public short getPalleteSize() {
        return this.palleteSize;
    }
    
    public IBlockState[] getPallete() {
        return this.pallete;
    }
    
    public short[][][] getStructure() {
        return this.structure;
    }
    
    public NBTTagCompound[] getTileEntities() {
        return this.tileEntities;
    }
    
    public List<String> getRequiredMods() {
        return this.requiredMods;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public String[] getArchitects() {
        return this.architects;
    }
    
    public void setArchitects(final String[] architects) {
        this.architects = architects;
    }
    
    @Override
    public short getWidth() {
        return this.getSizeX();
    }
    
    @Override
    public short getHeight() {
        return this.getSizeZ();
    }
    
    @Override
    public short getLength() {
        return this.getSizeY();
    }
    
    @Override
    public int getTileEntitySize() {
        return this.tileEntities.length;
    }
    
    @Override
    public NBTTagCompound getTileEntity(final int i) {
        return this.tileEntities[i];
    }
    
    @Override
    public IBlockState getBlockState(final int x, final int y, final int z) {
        return this.pallete[this.structure[y][z][x]];
    }
    
    @Override
    public IBlockState getBlockState(final int i) {
        final int x = i % this.getWidth();
        final int z = (i - x) / this.getWidth() % this.getLength();
        final int y = ((i - x) / this.getWidth() - z) / this.getLength();
        return this.getBlockState(x, y, z);
    }
    
    @Override
    public NBTTagCompound getNBT() {
        return BlueprintUtil.writeBlueprintToNBT(this);
    }
}
