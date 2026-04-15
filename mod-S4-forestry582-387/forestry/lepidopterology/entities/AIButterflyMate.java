// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.entities;

import java.util.Iterator;
import java.util.List;
import forestry.api.lepidopterology.IEntityButterfly;
import forestry.api.lepidopterology.IButterflyNursery;
import com.mojang.authlib.GameProfile;
import forestry.api.genetics.IIndividual;
import net.minecraft.entity.Entity;
import forestry.core.utils.GeneticsUtil;
import forestry.lepidopterology.ModuleLepidopterology;
import javax.annotation.Nullable;

public class AIButterflyMate extends AIButterflyInteract
{
    @Nullable
    private EntityButterfly targetMate;
    
    public AIButterflyMate(final EntityButterfly entity) {
        super(entity);
    }
    
    @Override
    protected boolean canInteract() {
        return (this.entity.getButterfly().getMate() == null && this.entity.canMate()) || (this.entity.cooldownEgg <= 0 && this.entity.getButterfly().getMate() != null && this.entity.field_70170_p.func_72907_a((Class)EntityButterfly.class) <= ModuleLepidopterology.spawnConstraint && this.rest != null && GeneticsUtil.canNurse(this.entity.getButterfly(), this.entity.field_70170_p, this.rest));
    }
    
    public void func_75246_d() {
        if (this.func_75253_b()) {
            if (this.entity.getButterfly().getMate() == null && this.targetMate != null) {
                if (this.entity.cooldownMate <= 0 && this.entity.func_70032_d((Entity)this.targetMate) < 9.0) {
                    this.entity.getButterfly().mate(this.targetMate.getButterfly());
                    this.targetMate.getButterfly().mate(this.entity.getButterfly());
                    this.entity.cooldownMate = 1500;
                }
            }
            else if (this.rest != null) {
                final IButterflyNursery nursery = GeneticsUtil.getOrCreateNursery(null, this.entity.field_70170_p, this.rest, false);
                if (nursery != null && nursery.canNurse(this.entity.getButterfly())) {
                    nursery.setCaterpillar(this.entity.getButterfly().spawnCaterpillar(this.entity.field_70170_p, nursery));
                    if (this.entity.func_70681_au().nextFloat() < 1.0f / this.entity.getButterfly().getGenome().getFertility()) {
                        this.entity.func_70606_j(0.0f);
                    }
                }
                this.setHasInteracted();
                this.entity.cooldownEgg = 1500;
            }
        }
    }
    
    @Override
    public boolean func_75250_a() {
        if (!super.func_75250_a()) {
            return false;
        }
        if (this.entity.getButterfly().getMate() != null) {
            return true;
        }
        if (!this.entity.canMate()) {
            return false;
        }
        this.targetMate = this.getNearbyMate();
        return this.targetMate != null;
    }
    
    @Override
    public boolean func_75253_b() {
        return super.func_75253_b() && (this.entity.getButterfly().getMate() != null || (this.targetMate != null && this.targetMate.func_70089_S() && this.targetMate.canMate()));
    }
    
    @Override
    public void func_75251_c() {
        super.func_75251_c();
        this.targetMate = null;
    }
    
    @Nullable
    private EntityButterfly getNearbyMate() {
        final float f = 8.0f;
        final List<EntityButterfly> nextButterflys = this.entity.field_70170_p.func_72872_a((Class)EntityButterfly.class, this.entity.func_174813_aQ().func_72321_a((double)f, (double)f, (double)f));
        double d0 = Double.MAX_VALUE;
        EntityButterfly nextButterfly = null;
        for (final EntityButterfly butterfly : nextButterflys) {
            if (this.entity.canMateWith(butterfly) && this.entity.func_70032_d((Entity)butterfly) < d0) {
                nextButterfly = butterfly;
                d0 = this.entity.func_70032_d((Entity)butterfly);
            }
        }
        return nextButterfly;
    }
}
