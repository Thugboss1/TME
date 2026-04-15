// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item;

import net.minecraft.init.SoundEvents;
import ic2.core.ref.ItemName;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class EntityBoatRubber extends EntityIC2Boat
{
    public EntityBoatRubber(final World world) {
        super(world);
    }
    
    @Override
    protected ItemStack getItem() {
        return ItemName.boat.getItemStack(ItemIC2Boat.BoatType.rubber);
    }
    
    @Override
    protected ItemStack getBrokenItem() {
        this.func_184185_a(SoundEvents.field_187638_cR, 16.0f, 8.0f);
        return ItemName.boat.getItemStack(ItemIC2Boat.BoatType.broken_rubber);
    }
    
    @Override
    public String getTexture() {
        return "textures/models/boat_rubber.png";
    }
}
