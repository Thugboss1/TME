// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.tfbp;

import java.util.Map;
import java.util.Collections;
import java.util.IdentityHashMap;
import ic2.core.block.machine.tileentity.TileEntityTerra;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import ic2.core.ref.BlockName;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import java.util.Set;

class Flatification extends TerraformerBase
{
    static Set<Block> removable;
    
    @Override
    void init() {
        Flatification.removable.add(Blocks.field_150433_aE);
        Flatification.removable.add(Blocks.field_150432_aD);
        Flatification.removable.add((Block)Blocks.field_150349_c);
        Flatification.removable.add(Blocks.field_150348_b);
        Flatification.removable.add(Blocks.field_150351_n);
        Flatification.removable.add((Block)Blocks.field_150354_m);
        Flatification.removable.add(Blocks.field_150346_d);
        Flatification.removable.add((Block)Blocks.field_150362_t);
        Flatification.removable.add((Block)Blocks.field_150361_u);
        Flatification.removable.add(Blocks.field_150364_r);
        Flatification.removable.add((Block)Blocks.field_150329_H);
        Flatification.removable.add((Block)Blocks.field_150328_O);
        Flatification.removable.add((Block)Blocks.field_150327_N);
        Flatification.removable.add(Blocks.field_150345_g);
        Flatification.removable.add(Blocks.field_150464_aj);
        Flatification.removable.add((Block)Blocks.field_150337_Q);
        Flatification.removable.add((Block)Blocks.field_150338_P);
        Flatification.removable.add(Blocks.field_150423_aK);
        Flatification.removable.add(Blocks.field_150440_ba);
        Flatification.removable.add(BlockName.leaves.getInstance());
        Flatification.removable.add(BlockName.sapling.getInstance());
        Flatification.removable.add(BlockName.rubber_wood.getInstance());
    }
    
    @Override
    boolean terraform(final World world, final BlockPos pos) {
        BlockPos workPos = TileEntityTerra.getFirstBlockFrom(world, pos, 20);
        if (workPos == null) {
            return false;
        }
        if (world.func_180495_p(workPos).func_177230_c() == Blocks.field_150431_aC) {
            workPos = workPos.func_177977_b();
        }
        if (pos.func_177956_o() == workPos.func_177956_o()) {
            return false;
        }
        if (workPos.func_177956_o() < pos.func_177956_o()) {
            world.func_175656_a(workPos.func_177984_a(), Blocks.field_150346_d.func_176223_P());
            return true;
        }
        if (canRemove(world.func_180495_p(workPos).func_177230_c())) {
            world.func_175698_g(workPos);
            return true;
        }
        return false;
    }
    
    private static boolean canRemove(final Block block) {
        return Flatification.removable.contains(block);
    }
    
    static {
        Flatification.removable = Collections.newSetFromMap(new IdentityHashMap<Block, Boolean>());
    }
}
