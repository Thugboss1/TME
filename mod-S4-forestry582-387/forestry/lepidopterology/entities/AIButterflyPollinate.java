// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.entities;

import forestry.api.genetics.IPollinatable;
import forestry.api.genetics.IIndividual;
import com.mojang.authlib.GameProfile;
import forestry.api.genetics.ICheckPollinatable;
import forestry.core.utils.GeneticsUtil;
import forestry.lepidopterology.ModuleLepidopterology;

public class AIButterflyPollinate extends AIButterflyInteract
{
    public AIButterflyPollinate(final EntityButterfly entity) {
        super(entity);
    }
    
    @Override
    protected boolean canInteract() {
        if (this.entity.cooldownPollination > 0 || !ModuleLepidopterology.isPollinationAllowed()) {
            return false;
        }
        if (this.rest == null) {
            return false;
        }
        final ICheckPollinatable checkPollinatable = GeneticsUtil.getCheckPollinatable(this.entity.field_70170_p, this.rest);
        return checkPollinatable != null && this.entity.getButterfly().getGenome().getFlowerProvider().isAcceptedPollinatable(this.entity.field_70170_p, checkPollinatable) && (this.entity.getPollen() == null || checkPollinatable.canMateWith(this.entity.getPollen()));
    }
    
    public void func_75246_d() {
        if (this.func_75253_b() && this.rest != null) {
            final ICheckPollinatable checkPollinatable = GeneticsUtil.getCheckPollinatable(this.entity.field_70170_p, this.rest);
            if (checkPollinatable != null) {
                if (this.entity.getPollen() == null) {
                    this.entity.setPollen(checkPollinatable.getPollen());
                }
                else if (checkPollinatable.canMateWith(this.entity.getPollen())) {
                    final IPollinatable realPollinatable = GeneticsUtil.getOrCreatePollinatable(null, this.entity.field_70170_p, this.rest, false);
                    if (realPollinatable != null) {
                        realPollinatable.mateWith(this.entity.getPollen());
                        this.entity.setPollen(null);
                    }
                }
            }
            this.setHasInteracted();
            this.entity.cooldownPollination = 1500;
        }
    }
}
