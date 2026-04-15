// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import java.util.Iterator;
import java.util.List;
import com.google.common.base.Predicate;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.pattern.BlockStateMatcher;
import net.minecraft.init.Blocks;
import java.util.ArrayList;
import java.util.Set;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.common.block.ModFluffBlocks;
import vazkii.botania.api.state.enums.BiomeStoneVariant;
import gnu.trove.list.array.TIntArrayList;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraftforge.common.BiomeDictionary;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileMarimorphosis extends SubTileFunctional
{
    private static final int COST = 12;
    private static final int RANGE = 8;
    private static final int RANGE_Y = 5;
    private static final int RANGE_MINI = 2;
    private static final int RANGE_Y_MINI = 1;
    private static final BiomeDictionary.Type[] TYPES;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.supertile.func_145831_w().field_72995_K || this.redstoneSignal > 0) {
            return;
        }
        if (this.mana >= 12 && this.ticksExisted % 2 == 0) {
            final BlockPos coords = this.getCoordsToPut();
            if (coords != null) {
                final IBlockState state = this.getStoneToPut(coords);
                if (state != null) {
                    this.supertile.func_145831_w().func_175656_a(coords, state);
                    if (ConfigHandler.blockBreakParticles) {
                        this.supertile.func_145831_w().func_175718_b(2001, coords, Block.func_176210_f(state));
                    }
                    this.mana -= 12;
                    this.sync();
                }
            }
        }
    }
    
    public IBlockState getStoneToPut(final BlockPos coords) {
        final Set<BiomeDictionary.Type> types = BiomeDictionary.getTypes(this.supertile.func_145831_w().func_180494_b(coords));
        final TIntArrayList values = new TIntArrayList();
        for (int i = 0; i < SubTileMarimorphosis.TYPES.length; ++i) {
            int times = 1;
            if (types.contains(SubTileMarimorphosis.TYPES[i])) {
                times = 12;
            }
            for (int j = 0; j < times; ++j) {
                values.add(i);
            }
        }
        final int meta = values.get(this.supertile.func_145831_w().field_73012_v.nextInt(values.size()));
        final BiomeStoneVariant variant = BiomeStoneVariant.values()[meta];
        return ModFluffBlocks.biomeStoneA.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.BIOMESTONE_VARIANT, (Comparable)variant);
    }
    
    private BlockPos getCoordsToPut() {
        final List<BlockPos> possibleCoords = new ArrayList<BlockPos>();
        final int range = this.getRange();
        final int rangeY = this.getRangeY();
        final BlockStateMatcher matcher = BlockStateMatcher.func_177638_a(Blocks.field_150348_b);
        for (final BlockPos pos : BlockPos.func_177980_a(this.getPos().func_177982_a(-range, -rangeY, -range), this.getPos().func_177982_a(range, rangeY, range))) {
            final IBlockState state = this.supertile.func_145831_w().func_180495_p(pos);
            if (state.func_177230_c().isReplaceableOreGen(state, (IBlockAccess)this.supertile.func_145831_w(), pos, (Predicate)matcher)) {
                possibleCoords.add(pos);
            }
        }
        if (possibleCoords.isEmpty()) {
            return null;
        }
        return possibleCoords.get(this.supertile.func_145831_w().field_73012_v.nextInt(possibleCoords.size()));
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), this.getRange());
    }
    
    public int getRange() {
        return 8;
    }
    
    public int getRangeY() {
        return 5;
    }
    
    @Override
    public int getColor() {
        return 7772311;
    }
    
    @Override
    public boolean acceptsRedstone() {
        return true;
    }
    
    @Override
    public int getMaxMana() {
        return 1000;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.marimorphosis;
    }
    
    static {
        TYPES = new BiomeDictionary.Type[] { BiomeDictionary.Type.FOREST, BiomeDictionary.Type.PLAINS, BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.MUSHROOM, BiomeDictionary.Type.SWAMP, BiomeDictionary.Type.SANDY, BiomeDictionary.Type.COLD, BiomeDictionary.Type.MESA };
    }
    
    public static class Mini extends SubTileMarimorphosis
    {
        @Override
        public int getRange() {
            return 2;
        }
        
        @Override
        public int getRangeY() {
            return 1;
        }
    }
}
