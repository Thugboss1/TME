// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.tiles.crafting;

import thaumcraft.client.fx.FXDispatcher;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import thaumcraft.common.lib.utils.EntityUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.item.ItemStack;
import thaumcraft.common.entities.EntityFluxRift;
import thaumcraft.api.items.ItemsTC;
import thaumcraft.common.lib.utils.BlockStateUtils;
import thaumcraft.common.tiles.TileThaumcraftInventory;

public class TileVoidSiphon extends TileThaumcraftInventory
{
    private static final int[] slots;
    int counter;
    public int progress;
    public final int PROGREQ = 2000;
    
    public TileVoidSiphon() {
        super(1);
        this.counter = 0;
        this.progress = 0;
    }
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        ++this.counter;
        if (!this.func_145831_w().field_72995_K || !BlockStateUtils.isEnabled(this.func_145832_p())) {
            if (!this.func_145831_w().field_72995_K && BlockStateUtils.isEnabled(this.func_145832_p()) && this.counter % 20 == 0 && this.progress < 2000 && (this.func_70301_a(0).func_190926_b() || (this.func_70301_a(0).func_77973_b() == ItemsTC.voidSeed && this.func_70301_a(0).func_190916_E() < this.func_70301_a(0).func_77976_d()))) {
                final List<EntityFluxRift> frl = this.getValidRifts();
                boolean b = false;
                for (final EntityFluxRift fr : frl) {
                    final double d = Math.sqrt(fr.getRiftSize());
                    this.progress += (int)d;
                    fr.setRiftStability((float)(fr.getRiftStability() - d / 15.0));
                    if (this.field_145850_b.field_73012_v.nextInt(33) == 0) {
                        fr.setRiftSize(fr.getRiftSize() - 1);
                    }
                    b = (d >= 1.0);
                }
                if (b && this.counter % 40 == 0) {
                    this.field_145850_b.func_175641_c(this.field_174879_c, this.func_145838_q(), 5, this.counter);
                }
                b = false;
                while (this.progress >= 2000 && (this.func_70301_a(0).func_190926_b() || (this.func_70301_a(0).func_77973_b() == ItemsTC.voidSeed && this.func_70301_a(0).func_190916_E() < this.func_70301_a(0).func_77976_d()))) {
                    this.progress -= 2000;
                    if (this.func_70301_a(0).func_190926_b()) {
                        this.func_70299_a(0, new ItemStack(ItemsTC.voidSeed));
                    }
                    else {
                        this.func_70301_a(0).func_190920_e(this.func_70301_a(0).func_190916_E() + 1);
                    }
                    b = true;
                }
                if (b) {
                    this.syncTile(false);
                    this.func_70296_d();
                }
            }
        }
    }
    
    private List<EntityFluxRift> getValidRifts() {
        final ArrayList<EntityFluxRift> ret = new ArrayList<EntityFluxRift>();
        final List<EntityFluxRift> frl = EntityUtils.getEntitiesInRange(this.func_145831_w(), this.func_174877_v(), (Entity)null, (Class<? extends EntityFluxRift>)EntityFluxRift.class, 8.0);
        for (final EntityFluxRift fr : frl) {
            if (!fr.field_70128_L) {
                if (fr.getRiftSize() < 2) {
                    continue;
                }
                final double xx = this.func_174877_v().func_177958_n() + 0.5;
                final double yy = this.func_174877_v().func_177956_o() + 1;
                final double zz = this.func_174877_v().func_177952_p() + 0.5;
                Vec3d v1 = new Vec3d(xx, yy, zz);
                final Vec3d v2 = new Vec3d(fr.field_70165_t, fr.field_70163_u, fr.field_70161_v);
                v1 = v1.func_178787_e(v2.func_178788_d(v1).func_72432_b());
                if (!EntityUtils.canEntityBeSeen(fr, v1.field_72450_a, v1.field_72448_b, v1.field_72449_c)) {
                    continue;
                }
                ret.add(fr);
            }
        }
        return ret;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.progress = nbt.func_74765_d("progress");
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74777_a("progress", (short)this.progress);
        return nbt;
    }
    
    @Override
    public boolean func_94041_b(final int par1, final ItemStack stack) {
        return stack.func_77973_b() == ItemsTC.voidSeed;
    }
    
    @Override
    public int[] func_180463_a(final EnumFacing side) {
        return TileVoidSiphon.slots;
    }
    
    @Override
    public boolean func_180462_a(final int par1, final ItemStack stack, final EnumFacing par3) {
        return false;
    }
    
    @Override
    public boolean func_180461_b(final int par1, final ItemStack stack2, final EnumFacing par3) {
        return true;
    }
    
    public boolean func_145842_c(final int i, final int j) {
        if (i == 5) {
            if (this.field_145850_b.field_72995_K) {
                final List<EntityFluxRift> frl = this.getValidRifts();
                for (final EntityFluxRift fr : frl) {
                    FXDispatcher.INSTANCE.voidStreak(fr.field_70165_t, fr.field_70163_u, fr.field_70161_v, this.func_174877_v().func_177958_n() + 0.5, this.func_174877_v().func_177956_o() + 0.5625f, this.func_174877_v().func_177952_p() + 0.5, j, 0.04f);
                }
            }
            return true;
        }
        return super.func_145842_c(i, j);
    }
    
    static {
        slots = new int[] { 0 };
    }
}
