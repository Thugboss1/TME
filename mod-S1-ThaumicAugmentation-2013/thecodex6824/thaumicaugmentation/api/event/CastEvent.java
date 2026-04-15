// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.event;

import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.api.util.FocusWrapper;
import net.minecraftforge.event.entity.living.LivingEvent;

public abstract class CastEvent extends LivingEvent
{
    protected FocusWrapper focus;
    protected ItemStack caster;
    
    public CastEvent(final EntityLivingBase living, final ItemStack casterStack, final FocusWrapper fPackage) {
        super(living);
        this.caster = casterStack;
        this.focus = fPackage;
    }
    
    public ItemStack getCasterStack() {
        return this.caster;
    }
    
    public FocusWrapper getFocus() {
        return this.focus;
    }
    
    @Cancelable
    public static class Pre extends CastEvent
    {
        public Pre(final EntityLivingBase living, final ItemStack casterStack, final FocusWrapper fPackage) {
            super(living, casterStack, fPackage);
        }
    }
    
    public static class Post extends CastEvent
    {
        public Post(final EntityLivingBase living, final ItemStack casterStack, final FocusWrapper fPackage) {
            super(living, casterStack, fPackage);
        }
    }
}
