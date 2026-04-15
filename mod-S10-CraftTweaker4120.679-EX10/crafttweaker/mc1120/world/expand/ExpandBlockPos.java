// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.world.expand;

import stanhebben.zenscript.annotations.ZenMethodStatic;
import crafttweaker.mc1120.world.MCBlockPos;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.world.IBlockPos")
@ZenRegister
public class ExpandBlockPos
{
    @ZenMethodStatic
    public static IBlockPos create(final int x, final int y, final int z) {
        return new MCBlockPos(x, y, z);
    }
}
