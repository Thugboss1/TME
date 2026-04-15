// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.ward.entity;

import javax.annotation.Nullable;
import java.util.UUID;
import net.minecraft.entity.IEntityOwnable;
import net.minecraft.entity.Entity;

public class WardOwnerProviderOwnable<T extends Entity & IEntityOwnable> implements IWardOwnerProvider
{
    protected T entity;
    
    public WardOwnerProviderOwnable(final T ownable) {
        this.entity = ownable;
    }
    
    @Nullable
    @Override
    public UUID getWardOwnerUUID() {
        return this.entity.func_184753_b();
    }
}
