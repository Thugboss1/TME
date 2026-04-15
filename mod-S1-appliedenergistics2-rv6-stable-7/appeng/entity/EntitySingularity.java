// 
// Decompiled by Procyon v0.6.0
// 

package appeng.entity;

import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import appeng.api.definitions.IMaterials;
import java.util.Date;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import appeng.api.AEApi;
import appeng.core.features.AEFeature;
import appeng.core.AEConfig;
import appeng.util.Platform;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public final class EntitySingularity extends AEBaseEntityItem
{
    private static int randTickSeed;
    
    public EntitySingularity(final World w) {
        super(w);
    }
    
    public EntitySingularity(final World w, final double x, final double y, final double z, final ItemStack is) {
        super(w, x, y, z, is);
    }
    
    public boolean func_70097_a(final DamageSource src, final float dmg) {
        if (src.func_94541_c()) {
            this.doExplosion();
            return false;
        }
        return super.func_70097_a(src, dmg);
    }
    
    private void doExplosion() {
        if (Platform.isClient()) {
            return;
        }
        if (!AEConfig.instance().isFeatureEnabled(AEFeature.IN_WORLD_SINGULARITY)) {
            return;
        }
        final ItemStack item = this.func_92059_d();
        final IMaterials materials = AEApi.instance().definitions().materials();
        if (materials.singularity().isSameAs(item)) {
            final AxisAlignedBB region = new AxisAlignedBB(this.field_70165_t - 4.0, this.field_70163_u - 4.0, this.field_70161_v - 4.0, this.field_70165_t + 4.0, this.field_70163_u + 4.0, this.field_70161_v + 4.0);
            final List<Entity> l = this.getCheckedEntitiesWithinAABBExcludingEntity(region);
            for (final Entity e : l) {
                if (e instanceof EntityItem) {
                    final ItemStack other = ((EntityItem)e).func_92059_d();
                    if (other.func_190926_b()) {
                        continue;
                    }
                    boolean matches = false;
                    for (final ItemStack is : OreDictionary.getOres("dustEnder")) {
                        if (OreDictionary.itemMatches(other, is, false)) {
                            matches = true;
                            break;
                        }
                    }
                    if (!matches) {
                        for (final ItemStack is : OreDictionary.getOres("dustEnderPearl")) {
                            if (OreDictionary.itemMatches(other, is, false)) {
                                matches = true;
                                break;
                            }
                        }
                    }
                    if (!matches) {
                        continue;
                    }
                    while (item.func_190916_E() > 0 && other.func_190916_E() > 0) {
                        other.func_190917_f(-1);
                        if (other.func_190916_E() == 0) {
                            e.func_70106_y();
                        }
                        materials.qESingularity().maybeStack(2).ifPresent(singularityStack -> {
                            final NBTTagCompound cmp = Platform.openNbtData(singularityStack);
                            cmp.func_74772_a("freq", new Date().getTime() * 100L + EntitySingularity.randTickSeed % 100);
                            ++EntitySingularity.randTickSeed;
                            item.func_190917_f(-1);
                            final EntitySingularity entity = new EntitySingularity(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, singularityStack);
                            this.field_70170_p.func_72838_d((Entity)entity);
                            return;
                        });
                    }
                    if (item.func_190916_E() > 0) {
                        continue;
                    }
                    this.func_70106_y();
                }
            }
        }
    }
    
    static {
        EntitySingularity.randTickSeed = 0;
    }
}
