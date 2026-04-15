// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import java.util.Iterator;
import java.util.List;
import javax.vecmath.Tuple3d;
import javax.vecmath.Vector3d;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import c4.conarm.lib.traits.AbstractArmorTraitLeveled;

public class TraitMagnetic extends AbstractArmorTraitLeveled
{
    public TraitMagnetic(final int lvl) {
        super("magnetic", 14540253, 3, lvl);
    }
    
    @Override
    public void onAbilityTick(final int level, final World world, final EntityPlayer player) {
        final double x = player.field_70165_t;
        final double y = player.field_70163_u;
        final double z = player.field_70161_v;
        final double range = 1.8 + (level - 1) * 0.3f;
        final List<EntityItem> items = player.func_130014_f_().func_72872_a((Class)EntityItem.class, new AxisAlignedBB(x - range, y - range, z - range, x + range, y + range, z + range));
        int pulled = 0;
        for (final EntityItem item : items) {
            if (!item.func_92059_d().func_190926_b() && !item.field_70128_L) {
                if (item.func_174874_s()) {
                    continue;
                }
                if (pulled > 200) {
                    break;
                }
                final float strength = 0.07f;
                final Vector3d vec = new Vector3d(x, y, z);
                vec.sub((Tuple3d)new Vector3d(item.field_70165_t, item.field_70163_u, item.field_70161_v));
                vec.normalize();
                vec.scale((double)strength);
                final EntityItem entityItem = item;
                entityItem.field_70159_w += vec.x;
                final EntityItem entityItem2 = item;
                entityItem2.field_70181_x += vec.y;
                final EntityItem entityItem3 = item;
                entityItem3.field_70179_y += vec.z;
                ++pulled;
            }
        }
    }
}
