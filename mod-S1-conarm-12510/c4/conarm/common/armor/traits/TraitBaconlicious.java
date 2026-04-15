// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import slimeknights.tconstruct.shared.TinkerCommons;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitBaconlicious extends AbstractArmorTrait
{
    private static final float chance = 0.025f;
    
    public TraitBaconlicious() {
        super("baconlicious", 16755370);
    }
    
    @Override
    public float onDamaged(final ItemStack armor, final EntityPlayer player, final DamageSource source, final float damage, final float newDamage, final LivingDamageEvent evt) {
        this.dropBacon(player.func_130014_f_(), player.field_70165_t, player.field_70163_u, player.field_70161_v);
        return super.onDamaged(armor, player, source, damage, newDamage, evt);
    }
    
    private void dropBacon(final World world, final double x, final double y, final double z) {
        if (!world.field_72995_K && TraitBaconlicious.random.nextFloat() < 0.025f) {
            final EntityItem entity = new EntityItem(world, x, y, z, TinkerCommons.bacon.func_77946_l());
            world.func_72838_d((Entity)entity);
        }
    }
}
