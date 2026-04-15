// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.data.structure;

import java.util.Optional;
import java.util.Iterator;
import net.minecraft.block.properties.IProperty;
import java.util.Map;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class StructureInfo
{
    public IBlockState[][][] data;
    public int blockCount;
    public int[] countPerLevel;
    public int structureHeight;
    public int structureLength;
    public int structureWidth;
    public int showLayer;
    private int blockIndex;
    private int maxBlockIndex;
    
    public StructureInfo(final int length, final int height, final int width, final BlockData[] blockData) {
        this.blockCount = 0;
        this.structureHeight = 0;
        this.structureLength = 0;
        this.structureWidth = 0;
        this.showLayer = -1;
        this.blockIndex = 0;
        this.structureWidth = width;
        this.structureHeight = height;
        this.structureLength = length;
        final IBlockState[][][] states = new IBlockState[height][length][width];
        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < length; ++x) {
                for (int z = 0; z < width; ++z) {
                    for (final BlockData data : blockData) {
                        if (this.inside(x, y, z, data.pos, data.endPos)) {
                            states[y][x][z] = this.convert(data);
                            break;
                        }
                    }
                }
            }
        }
        this.data = states;
        final int n = this.structureHeight * this.structureLength * this.structureWidth;
        this.blockIndex = n;
        this.maxBlockIndex = n;
    }
    
    private IBlockState convert(final BlockData data) {
        final Block block = Block.func_149684_b(data.block);
        if (block == null) {
            return Blocks.field_150350_a.func_176223_P();
        }
        IBlockState state;
        if (data.state == null || data.state.isEmpty()) {
            state = block.func_176203_a((int)data.meta);
        }
        else {
            state = block.func_176223_P();
            for (final Map.Entry<String, String> entry : data.state.entrySet()) {
                final Optional<IProperty<?>> property = state.func_177227_a().stream().filter(iProperty -> entry.getKey().equals(iProperty.func_177701_a())).findFirst();
                if (property.isPresent()) {
                    state = this.setProperty(state, property.get(), entry.getValue());
                }
            }
        }
        return state;
    }
    
    private <T extends Comparable<T>> IBlockState setProperty(IBlockState state, final IProperty<T> prop, final String valueString) {
        final com.google.common.base.Optional<T> value = (com.google.common.base.Optional<T>)prop.func_185929_b(valueString);
        if (value.isPresent()) {
            state = state.func_177226_a((IProperty)prop, (Comparable)value.get());
        }
        return state;
    }
    
    private boolean inside(final int x, final int y, final int z, final int[] rangeStart, final int[] rangeEnd) {
        return x >= rangeStart[0] && x <= rangeEnd[0] && y >= rangeStart[1] && y <= rangeEnd[1] && z >= rangeStart[2] && z <= rangeEnd[2];
    }
    
    public void setShowLayer(final int layer) {
        this.showLayer = layer;
        this.blockIndex = (layer + 1) * (this.structureLength * this.structureWidth) - 1;
    }
    
    public void reset() {
        this.blockIndex = this.maxBlockIndex;
    }
    
    public boolean canStep() {
        int index = this.blockIndex;
        while (++index < this.maxBlockIndex) {
            if (!this.isEmpty(index)) {
                return true;
            }
        }
        return false;
    }
    
    public void step() {
        final int start = this.blockIndex;
        do {
            if (++this.blockIndex >= this.maxBlockIndex) {
                this.blockIndex = 0;
            }
        } while (this.isEmpty(this.blockIndex) && this.blockIndex != start);
    }
    
    private boolean isEmpty(final int index) {
        final int y = index / (this.structureLength * this.structureWidth);
        final int r = index % (this.structureLength * this.structureWidth);
        final int x = r / this.structureWidth;
        final int z = r % this.structureWidth;
        return this.data[y][x][z] == null || this.data[y][x][z].func_177230_c() == Blocks.field_150350_a;
    }
    
    public int getLimiter() {
        return this.blockIndex;
    }
}
