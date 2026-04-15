// 
// Decompiled by Procyon v0.6.0
// 

package appeng.worldgen.meteorite;

import appeng.util.Platform;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import appeng.api.definitions.IBlockDefinition;

public class Fallout
{
    private final MeteoriteBlockPutter putter;
    private final IBlockDefinition skyStoneDefinition;
    
    public Fallout(final MeteoriteBlockPutter putter, final IBlockDefinition skyStoneDefinition) {
        this.putter = putter;
        this.skyStoneDefinition = skyStoneDefinition;
    }
    
    public int adjustCrater() {
        return 0;
    }
    
    public void getRandomFall(final IMeteoriteWorld w, final int x, final int y, final int z) {
        final double a = Math.random();
        if (a > 0.9) {
            this.putter.put(w, x, y, z, Blocks.field_150348_b);
        }
        else if (a > 0.8) {
            this.putter.put(w, x, y, z, Blocks.field_150347_e);
        }
        else if (a > 0.7) {
            this.putter.put(w, x, y, z, Blocks.field_150346_d);
        }
        else {
            this.putter.put(w, x, y, z, Blocks.field_150351_n);
        }
    }
    
    public void getRandomInset(final IMeteoriteWorld w, final int x, final int y, final int z) {
        final double a = Math.random();
        if (a > 0.9) {
            this.putter.put(w, x, y, z, Blocks.field_150347_e);
        }
        else if (a > 0.8) {
            this.putter.put(w, x, y, z, Blocks.field_150348_b);
        }
        else if (a > 0.7) {
            this.putter.put(w, x, y, z, (Block)Blocks.field_150349_c);
        }
        else if (a > 0.6) {
            this.skyStoneDefinition.maybeBlock().ifPresent(block -> this.putter.put(w, x, y, z, block));
        }
        else if (a > 0.5) {
            this.putter.put(w, x, y, z, Blocks.field_150351_n);
        }
        else {
            this.putter.put(w, x, y, z, Platform.AIR_BLOCK);
        }
    }
}
