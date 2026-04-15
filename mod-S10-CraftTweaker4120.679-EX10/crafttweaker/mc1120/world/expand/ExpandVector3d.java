// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.world.expand;

import stanhebben.zenscript.annotations.ZenMethodStatic;
import crafttweaker.mc1120.world.MCVector3d;
import net.minecraft.util.math.Vec3d;
import crafttweaker.api.world.IVector3d;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.world.IVector3d")
@ZenRegister
public class ExpandVector3d
{
    @ZenMethodStatic
    public static IVector3d create(final double x, final double y, final double z) {
        return new MCVector3d(new Vec3d(x, y, z));
    }
}
