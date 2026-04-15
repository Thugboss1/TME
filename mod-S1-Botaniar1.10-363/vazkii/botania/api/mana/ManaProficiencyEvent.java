// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.Event;

public class ManaProficiencyEvent extends Event
{
    private final EntityPlayer entityPlayer;
    private ItemStack rod;
    private boolean proficient;
    
    public ManaProficiencyEvent(final EntityPlayer entityPlayer, final ItemStack rod, final boolean proficient) {
        this.entityPlayer = entityPlayer;
        this.rod = rod;
        this.proficient = proficient;
    }
    
    public EntityPlayer getEntityPlayer() {
        return this.entityPlayer;
    }
    
    public ItemStack getRod() {
        return this.rod;
    }
    
    public boolean isProficient() {
        return this.proficient;
    }
    
    public void setProficient(final boolean proficient) {
        this.proficient = proficient;
    }
}
