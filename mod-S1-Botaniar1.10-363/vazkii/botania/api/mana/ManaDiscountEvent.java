// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.Event;

public class ManaDiscountEvent extends Event
{
    private final EntityPlayer entityPlayer;
    private float discount;
    private ItemStack tool;
    
    public ManaDiscountEvent(final EntityPlayer entityPlayer, final float discount, final ItemStack tool) {
        this.entityPlayer = entityPlayer;
        this.discount = discount;
        this.tool = tool;
    }
    
    @Deprecated
    public ManaDiscountEvent(final EntityPlayer entityPlayer, final float discount) {
        this(entityPlayer, discount, ItemStack.field_190927_a);
    }
    
    public ItemStack getTool() {
        return this.tool;
    }
    
    public EntityPlayer getEntityPlayer() {
        return this.entityPlayer;
    }
    
    public float getDiscount() {
        return this.discount;
    }
    
    public void setDiscount(final float discount) {
        this.discount = discount;
    }
}
