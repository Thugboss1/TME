// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.generating;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.world.IBlockAccess;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.block.tile.TileCell;
import java.util.Iterator;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import java.util.ArrayList;
import vazkii.botania.api.subtile.SubTileGenerating;

public class SubTileDandelifeon extends SubTileGenerating
{
    private static final int RANGE = 12;
    private static final int SPEED = 10;
    private static final int MAX_MANA_GENERATIONS = 100;
    private static final int MANA_PER_GEN = 60;
    private static final int[][] ADJACENT_BLOCKS;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.supertile.func_145831_w().field_72995_K && this.redstoneSignal > 0 && this.ticksExisted % 10 == 0) {
            this.runSimulation();
        }
    }
    
    void runSimulation() {
        final int[][] table = this.getCellTable();
        final List<int[]> changes = new ArrayList<int[]>();
        new ArrayList();
        boolean wipe = false;
        for (int i = 0; i < table.length; ++i) {
            for (int j = 0; j < table[0].length; ++j) {
                int gen = table[i][j];
                final int adj = this.getAdjCells(table, i, j);
                int newVal = gen;
                if (adj < 2 || adj > 3) {
                    newVal = -1;
                }
                else if (adj == 3 && gen == -1) {
                    newVal = this.getSpawnCellGeneration(table, i, j);
                }
                else if (gen > -1) {
                    newVal = gen + 1;
                }
                final int xdist = Math.abs(i - 12);
                final int zdist = Math.abs(j - 12);
                final int allowDist = 1;
                if (xdist <= allowDist && zdist <= allowDist && newVal > -1) {
                    gen = newVal;
                    newVal = ((gen == 1) ? -1 : -2);
                }
                if (newVal != gen) {
                    changes.add(new int[] { i, j, newVal, gen });
                    if (newVal == -2) {
                        wipe = true;
                    }
                }
            }
        }
        final BlockPos pos = this.supertile.func_174877_v();
        for (final int[] change : changes) {
            final BlockPos pos_ = pos.func_177982_a(-12 + change[0], 0, -12 + change[1]);
            int val = change[2];
            if (val != -2 && wipe) {
                val = -1;
            }
            final int old = change[3];
            this.setBlockForGeneration(pos_, val, old);
        }
    }
    
    int[][] getCellTable() {
        final int diam = 25;
        final int[][] table = new int[diam][diam];
        final BlockPos pos = this.supertile.func_174877_v();
        for (int i = 0; i < diam; ++i) {
            for (int j = 0; j < diam; ++j) {
                final BlockPos pos_ = pos.func_177982_a(-12 + i, 0, -12 + j);
                table[i][j] = this.getCellGeneration(pos_);
            }
        }
        return table;
    }
    
    int getCellGeneration(final BlockPos pos) {
        final TileEntity tile = this.supertile.func_145831_w().func_175625_s(pos);
        if (tile instanceof TileCell) {
            return ((TileCell)tile).isSameFlower(this.supertile) ? ((TileCell)tile).getGeneration() : 0;
        }
        return -1;
    }
    
    int getAdjCells(final int[][] table, final int x, final int z) {
        int count = 0;
        for (final int[] shift : SubTileDandelifeon.ADJACENT_BLOCKS) {
            final int xp = x + shift[0];
            final int zp = z + shift[1];
            if (!this.isOffBounds(table, xp, zp)) {
                final int gen = table[xp][zp];
                if (gen >= 0) {
                    ++count;
                }
            }
        }
        return count;
    }
    
    int getSpawnCellGeneration(final int[][] table, final int x, final int z) {
        int max = -1;
        for (final int[] shift : SubTileDandelifeon.ADJACENT_BLOCKS) {
            final int xp = x + shift[0];
            final int zp = z + shift[1];
            if (!this.isOffBounds(table, xp, zp)) {
                final int gen = table[xp][zp];
                if (gen > max) {
                    max = gen;
                }
            }
        }
        return (max == -1) ? -1 : (max + 1);
    }
    
    boolean isOffBounds(final int[][] table, final int x, final int z) {
        return x < 0 || z < 0 || x >= table.length || z >= table[0].length;
    }
    
    void setBlockForGeneration(final BlockPos pos, final int gen, final int prevGen) {
        final World world = this.supertile.func_145831_w();
        final IBlockState stateAt = world.func_180495_p(pos);
        final Block blockAt = stateAt.func_177230_c();
        TileEntity tile = world.func_175625_s(pos);
        if (gen == -2) {
            final int val = Math.min(100, prevGen) * 60;
            this.mana = Math.min(this.getMaxMana(), this.mana + val);
        }
        else if (blockAt == ModBlocks.cellBlock) {
            if (gen < 0) {
                world.func_175698_g(pos);
            }
            else {
                ((TileCell)tile).setGeneration(this.supertile, gen);
            }
        }
        else if (gen >= 0 && blockAt.isAir(stateAt, (IBlockAccess)this.supertile.func_145831_w(), pos)) {
            world.func_175656_a(pos, ModBlocks.cellBlock.func_176223_P());
            tile = world.func_175625_s(pos);
            ((TileCell)tile).setGeneration(this.supertile, gen);
        }
    }
    
    @Override
    public boolean acceptsRedstone() {
        return true;
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 12);
    }
    
    @Override
    public int getMaxMana() {
        return 50000;
    }
    
    @Override
    public int getColor() {
        return 10226302;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.dandelifeon;
    }
    
    static {
        ADJACENT_BLOCKS = new int[][] { { -1, -1 }, { -1, 0 }, { -1, 1 }, { 0, 1 }, { 1, 1 }, { 1, 0 }, { 1, -1 }, { 0, -1 } };
    }
}
