// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.entities;

import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;

public abstract class AIButterflyInteract extends AIButterflyBase
{
    @Nullable
    protected BlockPos rest;
    private boolean canInteract;
    private boolean hasInteracted;
    
    protected AIButterflyInteract(final EntityButterfly entity) {
        super(entity);
        this.canInteract = false;
        this.hasInteracted = false;
        this.func_75248_a(3);
    }
    
    public boolean func_75250_a() {
        if (this.entity.getState() != EnumButterflyState.RESTING) {
            return false;
        }
        this.rest = new BlockPos((int)this.entity.field_70165_t, (int)Math.floor(this.entity.field_70163_u) - 1, (int)this.entity.field_70161_v);
        return !this.entity.field_70170_p.func_175623_d(this.rest) && (this.canInteract = this.canInteract());
    }
    
    protected abstract boolean canInteract();
    
    public boolean func_75253_b() {
        return this.canInteract && !this.hasInteracted;
    }
    
    public void func_75249_e() {
    }
    
    public void func_75251_c() {
        this.canInteract = false;
        this.hasInteracted = false;
        this.rest = null;
    }
    
    protected void setHasInteracted() {
        this.hasInteracted = true;
    }
}
