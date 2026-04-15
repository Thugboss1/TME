// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.world.expand;

import stanhebben.zenscript.annotations.ZenMethodStatic;
import crafttweaker.mc1120.util.MCPosition3f;
import crafttweaker.api.util.Position3f;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.util.Position3f")
@ZenRegister
public class ExpandPosition3f
{
    @ZenMethodStatic
    public static Position3f create(final float x, final float y, final float z) {
        return new MCPosition3f(x, y, z);
    }
}
