// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.world.expand;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntityLivingBase;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.mc1120.world.MCFacing;
import net.minecraft.util.EnumFacing;
import stanhebben.zenscript.annotations.ZenMethodStatic;
import crafttweaker.api.world.IFacing;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.world.IFacing")
@ZenRegister
public class ExpandFacing
{
    static final IFacing NORTH;
    static final IFacing EAST;
    static final IFacing WEST;
    static final IFacing SOUTH;
    static final IFacing UP;
    static final IFacing DOWN;
    
    @ZenMethodStatic
    public static IFacing north() {
        return ExpandFacing.NORTH;
    }
    
    @ZenMethodStatic
    public static IFacing east() {
        return ExpandFacing.EAST;
    }
    
    @ZenMethodStatic
    public static IFacing south() {
        return ExpandFacing.SOUTH;
    }
    
    @ZenMethodStatic
    public static IFacing west() {
        return ExpandFacing.WEST;
    }
    
    @ZenMethodStatic
    public static IFacing up() {
        return ExpandFacing.UP;
    }
    
    @ZenMethodStatic
    public static IFacing down() {
        return ExpandFacing.DOWN;
    }
    
    @ZenMethodStatic
    public static IFacing fromString(final String name) {
        return new MCFacing(EnumFacing.valueOf(name));
    }
    
    @ZenMethodStatic
    public static IFacing getDirectionFromEntityLiving(final IBlockPos pos, final IEntityLivingBase placer) {
        return new MCFacing(EnumFacing.func_190914_a(CraftTweakerMC.getBlockPos(pos), CraftTweakerMC.getEntityLivingBase(placer)));
    }
    
    static {
        NORTH = new MCFacing(EnumFacing.NORTH);
        EAST = new MCFacing(EnumFacing.EAST);
        WEST = new MCFacing(EnumFacing.WEST);
        SOUTH = new MCFacing(EnumFacing.SOUTH);
        UP = new MCFacing(EnumFacing.UP);
        DOWN = new MCFacing(EnumFacing.DOWN);
    }
}
