// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTilePollidisiac extends SubTileFunctional
{
    private static final int RANGE = 6;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.supertile.func_145831_w().field_72995_K) {
            final int manaCost = 12;
            final List<EntityItem> items = this.supertile.func_145831_w().func_72872_a((Class)EntityItem.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-6, -6, -6), this.supertile.func_174877_v().func_177982_a(7, 7, 7)));
            final List<EntityAnimal> animals = this.supertile.func_145831_w().func_72872_a((Class)EntityAnimal.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-6, -6, -6), this.supertile.func_174877_v().func_177982_a(7, 7, 7)));
            final int slowdown = this.getSlowdownFactor();
            for (final EntityAnimal animal : animals) {
                if (this.mana < manaCost) {
                    break;
                }
                if (animal.func_70874_b() != 0 || animal.func_70880_s()) {
                    continue;
                }
                for (final EntityItem item : items) {
                    if (item.field_70292_b >= 60 + slowdown) {
                        if (item.field_70128_L) {
                            continue;
                        }
                        final ItemStack stack = item.func_92059_d();
                        if (stack.func_190926_b() || !animal.func_70877_b(stack)) {
                            continue;
                        }
                        stack.func_190918_g(1);
                        this.mana -= manaCost;
                        animal.field_70881_d = 1200;
                        this.supertile.func_145831_w().func_72960_a((Entity)animal, (byte)18);
                    }
                }
            }
        }
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 6);
    }
    
    @Override
    public int getMaxMana() {
        return 120;
    }
    
    @Override
    public int getColor() {
        return 13584665;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.pollidisiac;
    }
}
