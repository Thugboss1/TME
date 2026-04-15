// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.world.villages;

import java.util.Iterator;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import de.teamlapen.vampirism.tileentity.TileTotem;
import javax.annotation.Nullable;
import net.minecraft.village.Village;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class VampirismVillageHelper
{
    @Nullable
    public static VampirismVillage getNearestVillage(final World w, final BlockPos pos, final int r) {
        final Village v = w.field_72982_D.func_176056_a(pos, r);
        if (v != null) {
            return VampirismVillage.get(v);
        }
        return null;
    }
    
    @Nullable
    public static TileTotem getNearestVillageTotem(final World w, final BlockPos pos, final int r) {
        final VampirismVillage v = getNearestVillage(w, pos, r);
        if (v != null && v.getTotemLocation() != null) {
            final TileEntity t = w.func_175625_s(v.getTotemLocation());
            if (t instanceof TileTotem) {
                return (TileTotem)t;
            }
        }
        return null;
    }
    
    @Nullable
    public static VampirismVillage getNearestVillage(final Entity e) {
        return getNearestVillage(e.func_130014_f_(), e.func_180425_c(), 10);
    }
    
    public static void tick(final World w) {
        if (w.field_72982_D != null) {
            for (final Village v : w.field_72982_D.func_75540_b()) {
                VampirismVillage.get(v).tick(w.func_82737_E());
            }
        }
    }
}
