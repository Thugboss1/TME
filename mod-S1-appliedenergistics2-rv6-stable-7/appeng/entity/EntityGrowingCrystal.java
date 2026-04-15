// 
// Decompiled by Procyon v0.6.0
// 

package appeng.entity;

import net.minecraft.tileentity.TileEntity;
import appeng.api.implementations.tiles.ICrystalGrowthAccelerator;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import appeng.client.EffectType;
import appeng.core.AppEng;
import appeng.util.Platform;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import appeng.api.implementations.items.IGrowableCrystal;
import appeng.core.features.AEFeature;
import appeng.core.AEConfig;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.entity.item.EntityItem;

public final class EntityGrowingCrystal extends EntityItem
{
    private int progress_1000;
    
    public EntityGrowingCrystal(final World w) {
        super(w);
        this.progress_1000 = 0;
    }
    
    public EntityGrowingCrystal(final World w, final double x, final double y, final double z, final ItemStack is) {
        super(w, x, y, z, is);
        this.progress_1000 = 0;
        this.func_174873_u();
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (!AEConfig.instance().isFeatureEnabled(AEFeature.IN_WORLD_PURIFICATION)) {
            return;
        }
        final ItemStack is = this.func_92059_d();
        final Item gc = is.func_77973_b();
        if (gc instanceof IGrowableCrystal) {
            final int j = MathHelper.func_76128_c(this.field_70165_t);
            final int i = MathHelper.func_76128_c((this.func_174813_aQ().field_72338_b + this.func_174813_aQ().field_72337_e) / 2.0);
            final int k = MathHelper.func_76128_c(this.field_70161_v);
            final IBlockState state = this.field_70170_p.func_180495_p(new BlockPos(j, i, k));
            final Material mat = state.func_185904_a();
            final IGrowableCrystal cry = (IGrowableCrystal)is.func_77973_b();
            final float multiplier = cry.getMultiplier(state.func_177230_c(), mat);
            final int speed = (int)Math.max(1.0f, this.getSpeed(j, i, k) * multiplier);
            final boolean isClient = Platform.isClient();
            if (mat.func_76224_d()) {
                if (isClient) {
                    ++this.progress_1000;
                }
                else {
                    this.progress_1000 += speed;
                }
            }
            else {
                this.progress_1000 = 0;
            }
            if (isClient) {
                int len = 40;
                if (speed > 2) {
                    len = 20;
                }
                if (speed > 90) {
                    len = 15;
                }
                if (speed > 150) {
                    len = 10;
                }
                if (speed > 240) {
                    len = 7;
                }
                if (speed > 360) {
                    len = 3;
                }
                if (speed > 500) {
                    len = 1;
                }
                if (this.progress_1000 >= len) {
                    this.progress_1000 = 0;
                    AppEng.proxy.spawnEffect(EffectType.Vibrant, this.field_70170_p, this.field_70165_t, this.field_70163_u + 0.2, this.field_70161_v, null);
                }
            }
            else if (this.progress_1000 > 1000) {
                this.progress_1000 -= 1000;
                this.func_92058_a(cry.triggerGrowth(is));
            }
        }
    }
    
    private int getSpeed(final int x, final int y, final int z) {
        final int per = 80;
        final float mul = 0.3f;
        int qty = 0;
        if (this.isAccelerated(x + 1, y, z)) {
            qty += (int)(80.0f + qty * 0.3f);
        }
        if (this.isAccelerated(x, y + 1, z)) {
            qty += (int)(80.0f + qty * 0.3f);
        }
        if (this.isAccelerated(x, y, z + 1)) {
            qty += (int)(80.0f + qty * 0.3f);
        }
        if (this.isAccelerated(x - 1, y, z)) {
            qty += (int)(80.0f + qty * 0.3f);
        }
        if (this.isAccelerated(x, y - 1, z)) {
            qty += (int)(80.0f + qty * 0.3f);
        }
        if (this.isAccelerated(x, y, z - 1)) {
            qty += (int)(80.0f + qty * 0.3f);
        }
        return qty;
    }
    
    private boolean isAccelerated(final int x, final int y, final int z) {
        final TileEntity te = this.field_70170_p.func_175625_s(new BlockPos(x, y, z));
        return te instanceof ICrystalGrowthAccelerator && ((ICrystalGrowthAccelerator)te).isPowered();
    }
}
