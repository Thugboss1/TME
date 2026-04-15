// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.injections;

import net.minecraft.network.PacketBuffer;
import net.minecraft.world.chunk.BlockStateContainer;

public class BlockStateContainerSpongeInject extends BlockStateContainer
{
    public int func_186018_a() {
        final int len = this.field_186021_b.func_188143_a().length;
        return 1 + this.field_186022_c.func_186040_a() + PacketBuffer.func_150790_a(len) + len * 8;
    }
}
