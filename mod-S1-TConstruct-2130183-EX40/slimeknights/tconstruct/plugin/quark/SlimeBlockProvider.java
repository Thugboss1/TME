// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.quark;

import slimeknights.tconstruct.plugin.quark.block.BlockSlimeQuark;
import slimeknights.tconstruct.shared.block.BlockSlime;

public class SlimeBlockProvider
{
    public static BlockSlime get() {
        return new BlockSlimeQuark();
    }
}
