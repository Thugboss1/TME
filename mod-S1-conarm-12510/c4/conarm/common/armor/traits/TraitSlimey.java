// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import java.lang.reflect.InvocationTargetException;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.Util;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.entity.monster.EntitySlime;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitSlimey extends AbstractArmorTrait
{
    private static final float CHANCE = 0.01f;
    protected final Class<? extends EntitySlime> slime;
    
    public TraitSlimey(final String suffix, final Class<? extends EntitySlime> slime) {
        super("slimey_" + suffix, TextFormatting.GREEN);
        this.slime = slime;
    }
    
    public String getLocalizedName() {
        return Util.translate(String.format("modifier.%s.name", "slimey"), new Object[0]);
    }
    
    public String getLocalizedDesc() {
        return Util.translate(String.format("modifier.%s.desc", "slimey"), new Object[0]);
    }
    
    @Override
    public float onDamaged(final ItemStack armor, final EntityPlayer player, final DamageSource source, final float damage, final float newDamage, final LivingDamageEvent evt) {
        final EntityLivingBase entity = evt.getEntityLiving();
        if (!entity.field_70170_p.field_72995_K && TraitSlimey.random.nextFloat() < 0.01f) {
            this.spawnSlime(entity, entity.field_70165_t + 0.5, entity.field_70163_u, entity.field_70161_v + 0.5, entity.field_70170_p);
        }
        return super.onDamaged(armor, player, source, damage, newDamage, evt);
    }
    
    protected void spawnSlime(final EntityLivingBase player, final double x, final double y, final double z, final World world) {
        try {
            final EntitySlime entity = (EntitySlime)this.slime.getConstructor(World.class).newInstance(world);
            entity.func_70799_a(1, true);
            entity.func_70107_b(x, y, z);
            world.func_72838_d((Entity)entity);
            entity.func_130011_c((Entity)player);
            entity.func_70642_aH();
        }
        catch (final InstantiationException | InvocationTargetException | IllegalAccessException | NoSuchMethodException e) {
            e.printStackTrace();
        }
    }
}
