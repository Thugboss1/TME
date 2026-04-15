// 
// Decompiled by Procyon v0.6.0
// 

package appeng.entity;

import java.util.Iterator;
import java.util.List;
import appeng.api.definitions.IMaterials;
import net.minecraft.init.Items;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import appeng.api.AEApi;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import appeng.client.EffectType;
import appeng.core.AppEng;
import appeng.util.Platform;
import appeng.core.features.AEFeature;
import appeng.core.AEConfig;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public final class EntityChargedQuartz extends AEBaseEntityItem
{
    private int delay;
    private int transformTime;
    
    public EntityChargedQuartz(final World w) {
        super(w);
        this.delay = 0;
        this.transformTime = 0;
    }
    
    public EntityChargedQuartz(final World w, final double x, final double y, final double z, final ItemStack is) {
        super(w, x, y, z, is);
        this.delay = 0;
        this.transformTime = 0;
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.field_70128_L || !AEConfig.instance().isFeatureEnabled(AEFeature.IN_WORLD_FLUIX)) {
            return;
        }
        if (Platform.isClient() && this.delay > 30 && AEConfig.instance().isEnableEffects()) {
            AppEng.proxy.spawnEffect(EffectType.Lightning, this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, null);
            this.delay = 0;
        }
        ++this.delay;
        final int j = MathHelper.func_76128_c(this.field_70165_t);
        final int i = MathHelper.func_76128_c((this.func_174813_aQ().field_72338_b + this.func_174813_aQ().field_72337_e) / 2.0);
        final int k = MathHelper.func_76128_c(this.field_70161_v);
        final IBlockState state = this.field_70170_p.func_180495_p(new BlockPos(j, i, k));
        final Material mat = state.func_185904_a();
        if (Platform.isServer() && mat.func_76224_d()) {
            ++this.transformTime;
            if (this.transformTime > 60 && !this.transform()) {
                this.transformTime = 0;
            }
        }
        else {
            this.transformTime = 0;
        }
    }
    
    private boolean transform() {
        final ItemStack item = this.func_92059_d();
        final IMaterials materials = AEApi.instance().definitions().materials();
        if (materials.certusQuartzCrystalCharged().isSameAs(item)) {
            final AxisAlignedBB region = new AxisAlignedBB(this.field_70165_t - 1.0, this.field_70163_u - 1.0, this.field_70161_v - 1.0, this.field_70165_t + 1.0, this.field_70163_u + 1.0, this.field_70161_v + 1.0);
            final List<Entity> l = this.getCheckedEntitiesWithinAABBExcludingEntity(region);
            EntityItem redstone = null;
            EntityItem netherQuartz = null;
            for (final Entity e : l) {
                if (e instanceof EntityItem && !e.field_70128_L) {
                    final ItemStack other = ((EntityItem)e).func_92059_d();
                    if (other.func_190926_b()) {
                        continue;
                    }
                    if (ItemStack.func_179545_c(other, new ItemStack(Items.field_151137_ax))) {
                        redstone = (EntityItem)e;
                    }
                    if (!ItemStack.func_179545_c(other, new ItemStack(Items.field_151128_bU))) {
                        continue;
                    }
                    netherQuartz = (EntityItem)e;
                }
            }
            if (redstone != null && netherQuartz != null) {
                this.func_92059_d().func_190917_f(-1);
                redstone.func_92059_d().func_190917_f(-1);
                netherQuartz.func_92059_d().func_190917_f(-1);
                if (this.func_92059_d().func_190916_E() <= 0) {
                    this.func_70106_y();
                }
                if (redstone.func_92059_d().func_190916_E() <= 0) {
                    redstone.func_70106_y();
                }
                if (netherQuartz.func_92059_d().func_190916_E() <= 0) {
                    netherQuartz.func_70106_y();
                }
                materials.fluixCrystal().maybeStack(2).ifPresent(is -> {
                    final EntityItem entity = new EntityItem(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, is);
                    this.field_70170_p.func_72838_d((Entity)entity);
                    return;
                });
                return true;
            }
        }
        return false;
    }
}
