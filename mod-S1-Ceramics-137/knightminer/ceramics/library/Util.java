// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.library;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ResourceLocation;
import java.util.Locale;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3i;
import com.google.common.collect.ImmutableMap;

public class Util
{
    private static ImmutableMap<Vec3i, EnumFacing> offsetMap;
    
    public static String resource(final String name) {
        return String.format("%s:%s", "ceramics", name.toLowerCase(Locale.US));
    }
    
    public static String prefix(final String name) {
        return String.format("%s.%s", "ceramics", name.toLowerCase(Locale.US));
    }
    
    public static ResourceLocation getResource(final String res) {
        return new ResourceLocation("ceramics", res);
    }
    
    public static EnumFacing facingFromOffset(final BlockPos offset) {
        return (EnumFacing)Util.offsetMap.get((Object)offset);
    }
    
    public static EnumFacing facingFromNeighbor(final BlockPos pos, final BlockPos neighbor) {
        return facingFromOffset(neighbor.func_177973_b((Vec3i)pos));
    }
    
    public static boolean clickAABB(final AxisAlignedBB aabb, final float hitX, final float hitY, final float hitZ) {
        return aabb.field_72340_a <= hitX && hitX <= aabb.field_72336_d && aabb.field_72338_b <= hitY && hitY <= aabb.field_72337_e && aabb.field_72339_c <= hitZ && hitZ <= aabb.field_72334_f;
    }
    
    static {
        final ImmutableMap.Builder<Vec3i, EnumFacing> builder = (ImmutableMap.Builder<Vec3i, EnumFacing>)ImmutableMap.builder();
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            builder.put((Object)facing.func_176730_m(), (Object)facing);
        }
        Util.offsetMap = (ImmutableMap<Vec3i, EnumFacing>)builder.build();
    }
}
