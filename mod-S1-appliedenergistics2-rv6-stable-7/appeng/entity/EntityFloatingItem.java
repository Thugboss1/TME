// 
// Decompiled by Procyon v0.6.0
// 

package appeng.entity;

import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.entity.item.EntityItem;

public final class EntityFloatingItem extends EntityItem
{
    private final ICanDie parent;
    private int superDeath;
    private float progress;
    
    public EntityFloatingItem(final ICanDie parent, final World world, final double x, final double y, final double z, final ItemStack stack) {
        super(world, x, y, z, stack);
        this.superDeath = 0;
        this.progress = 0.0f;
        final double field_70159_w = 0.0;
        this.field_70179_y = field_70159_w;
        this.field_70181_x = field_70159_w;
        this.field_70159_w = field_70159_w;
        this.field_70290_d = 0.5f;
        this.field_70177_z = 0.0f;
        this.parent = parent;
    }
    
    public void func_70071_h_() {
        if (!this.field_70128_L && this.parent.isDead()) {
            this.func_70106_y();
        }
        if (this.superDeath > 100) {
            this.func_70106_y();
        }
        ++this.superDeath;
        this.func_174873_u();
    }
    
    public void setProgress(final float progress) {
        this.progress = progress;
        if (this.progress > 0.99) {
            this.func_70106_y();
        }
    }
    
    float getProgress() {
        return this.progress;
    }
}
