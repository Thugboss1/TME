// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.multiblock;

import io.github.phantamanta44.threng.ThrEng;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import io.github.phantamanta44.threng.block.ThrEngBlocks;
import io.github.phantamanta44.libnine.util.world.CuboidIterator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import io.github.phantamanta44.libnine.InitMe;
import io.github.phantamanta44.libnine.util.world.structmatcher.IStructureMatcher;
import io.github.phantamanta44.libnine.util.world.structmatcher.StructureMatcherBlockState;
import net.minecraft.block.properties.IProperty;
import io.github.phantamanta44.threng.block.BlockBigAssembler;
import io.github.phantamanta44.libnine.util.world.structmatcher.StructureMatcherCuboid;
import io.github.phantamanta44.threng.tile.base.IBigAssemblerUnit;
import io.github.phantamanta44.libnine.component.multiblock.MultiBlockType;

public class ThrEngMultiBlocks
{
    public static final MultiBlockType<IBigAssemblerUnit> BIG_ASSEMBLER;
    
    @InitMe
    public static void init() {
        final StructureMatcherCuboid mBigAssembler = new StructureMatcherCuboid(StructureMatcherCuboid.CorePosition.IN_FACE, (IStructureMatcher)new StructureMatcherBlockState(s -> {
            switch ((BlockBigAssembler.Type)s.func_177229_b((IProperty)BlockBigAssembler.TYPE)) {
                case VENT:
                case CONTROLLER:
                case IO_PORT: {
                    return true;
                }
                default: {
                    return false;
                }
            }
        }), (IStructureMatcher)new StructureMatcherBlockState(s -> {
            switch ((BlockBigAssembler.Type)s.func_177229_b((IProperty)BlockBigAssembler.TYPE)) {
                case MODULE_PATTERN:
                case MODULE_CPU: {
                    return true;
                }
                default: {
                    return false;
                }
            }
        }));
        mBigAssembler.setMinVolume(1);
        mBigAssembler.setMaxVolume(512);
        mBigAssembler.setWallEdgeMatcher((IStructureMatcher)new StructureMatcherBlockState(s -> s.func_177229_b((IProperty)BlockBigAssembler.TYPE) == BlockBigAssembler.Type.FRAME));
        mBigAssembler.setPostTest((w, min, max) -> {
            final Iterator<BlockPos> iter = (Iterator<BlockPos>)new CuboidIterator(min.func_177982_a(1, 1, 1), max.func_177982_a(-1, -1, -1));
            boolean seenPatternStore = false;
            while (iter.hasNext()) {
                final BlockPos pos = iter.next();
                if (!w.func_175623_d(pos)) {
                    final IBlockState state = w.func_180495_p(pos);
                    if (state.func_177230_c() != ThrEngBlocks.BIG_ASSEMBLER) {
                        return false;
                    }
                    if (state.func_177229_b((IProperty)BlockBigAssembler.TYPE) != BlockBigAssembler.Type.MODULE_PATTERN) {
                        continue;
                    }
                    seenPatternStore = true;
                }
            }
            return seenPatternStore;
        });
        ThrEngMultiBlocks.BIG_ASSEMBLER.setStructureMatcher((IStructureMatcher)mBigAssembler);
    }
    
    static {
        BIG_ASSEMBLER = ThrEng.INSTANCE.newMultiBlockType("big_assembler", 64, (Class)IBigAssemblerUnit.class);
    }
}
