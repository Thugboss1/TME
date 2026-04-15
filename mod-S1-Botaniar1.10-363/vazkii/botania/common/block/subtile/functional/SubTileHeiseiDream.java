// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.entity.EntityLivingBase;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.EntityLiving;
import com.google.common.base.Predicates;
import net.minecraft.entity.monster.IMob;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileHeiseiDream extends SubTileFunctional
{
    private static final int RANGE = 5;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.supertile.func_145831_w().field_72995_K) {
            return;
        }
        final int cost = 100;
        final List<IMob> mobs = this.supertile.func_145831_w().func_175647_a((Class)Entity.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-5, -5, -5), this.supertile.func_174877_v().func_177982_a(6, 6, 6)), Predicates.instanceOf((Class)IMob.class));
        if (mobs.size() > 1 && this.mana >= 100) {
            for (final IMob mob : mobs) {
                if (mob instanceof EntityLiving) {
                    final EntityLiving entity = (EntityLiving)mob;
                    if (brainwashEntity(entity, mobs)) {
                        this.mana -= 100;
                        this.sync();
                        break;
                    }
                    continue;
                }
            }
        }
    }
    
    public static boolean brainwashEntity(final EntityLiving entity, final List<IMob> mobs) {
        final EntityLivingBase target = entity.func_70638_az();
        boolean did = false;
        if (!(target instanceof IMob)) {
            IMob newTarget;
            do {
                newTarget = mobs.get(entity.field_70170_p.field_73012_v.nextInt(mobs.size()));
            } while (newTarget == entity);
            if (newTarget instanceof EntityLiving) {
                entity.func_70624_b((EntityLivingBase)null);
                for (final EntityAITasks.EntityAITaskEntry entry : entity.field_70715_bh.field_75782_a) {
                    if (entry.field_75733_a instanceof EntityAIHurtByTarget) {
                        entity.field_70715_bh.func_85156_a(entry.field_75733_a);
                        entity.field_70715_bh.func_75776_a(-1, entry.field_75733_a);
                        break;
                    }
                }
                entity.func_70604_c((EntityLivingBase)newTarget);
                did = true;
            }
        }
        return did;
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 5);
    }
    
    @Override
    public int getColor() {
        return 16720285;
    }
    
    @Override
    public int getMaxMana() {
        return 1000;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.heiseiDream;
    }
}
