// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.entity.ai;

import net.minecraft.util.EntitySelectors;
import java.util.List;
import java.util.Collections;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLiving;
import com.google.common.base.Predicate;
import net.minecraft.entity.EntityLivingBase;

public class EntityAINearestAttackableTargetAnyLiving<T extends EntityLivingBase> extends EntityAITargetAnyLiving
{
    protected Class<T> targetClass;
    protected int targetChance;
    protected Predicate<? super T> targetEntitySelector;
    protected T targetEntity;
    
    public EntityAINearestAttackableTargetAnyLiving(final EntityLiving living, final Class<T> classTarget, final boolean checkSight) {
        this(living, classTarget, checkSight, 10, null);
    }
    
    public EntityAINearestAttackableTargetAnyLiving(final EntityLiving living, final Class<T> classTarget, final boolean checkSight, final int chance, @Nullable final Predicate<? super T> targetSelector) {
        super(living, checkSight);
        this.targetClass = classTarget;
        this.targetChance = chance;
        this.func_75248_a(1);
        this.targetEntitySelector = (Predicate<? super T>)(input -> input != null && (targetSelector == null || targetSelector.apply((Object)input)) && EntitySelectors.field_180132_d.apply((Object)input) && this.isSuitableTarget(input, false));
    }
    
    protected AxisAlignedBB getTargetableArea(final double targetDistance) {
        return this.entity.func_174813_aQ().func_72314_b(targetDistance, 4.0, targetDistance);
    }
    
    public boolean func_75250_a() {
        if (this.targetChance > 0 && this.entity.func_70681_au().nextInt(this.targetChance) != 0) {
            return false;
        }
        final List<T> entities = this.entity.field_70170_p.func_175647_a((Class)this.targetClass, this.getTargetableArea(this.getTargetDistance()), (Predicate)this.targetEntitySelector);
        if (entities.isEmpty()) {
            return false;
        }
        Collections.sort(entities, (e1, e2) -> Double.compare(this.entity.func_70068_e((Entity)e1), this.entity.func_70068_e((Entity)e2)));
        this.targetEntity = entities.get(0);
        return true;
    }
    
    @Override
    public void func_75249_e() {
        super.func_75249_e();
        this.entity.func_70624_b((EntityLivingBase)this.targetEntity);
    }
}
