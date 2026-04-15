// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics.alleles;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.Vec3d;
import forestry.core.render.ParticleRender;
import java.util.Iterator;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.entity.monster.IMob;
import forestry.api.apiculture.BeeManager;
import net.minecraft.entity.EntityLivingBase;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.genetics.IEffectData;
import forestry.api.apiculture.IBeeGenome;
import java.util.Collection;
import net.minecraft.potion.PotionUtils;
import java.util.Collections;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;

public class AlleleEffectPotion extends AlleleEffectThrottled
{
    private final Potion potion;
    private final int potionFXColor;
    private final int duration;
    private final float chance;
    
    public AlleleEffectPotion(final String name, final boolean isDominant, final Potion potion, final int duration, final int throttle, final float chance) {
        super(name, isDominant, throttle, true, false);
        this.potion = potion;
        this.duration = duration;
        this.chance = chance;
        final Collection<PotionEffect> potionEffects = Collections.singleton(new PotionEffect(potion, 1, 0));
        this.potionFXColor = PotionUtils.func_185181_a((Collection)potionEffects);
    }
    
    public AlleleEffectPotion(final String name, final boolean isDominant, final Potion potion, final int duration) {
        this(name, isDominant, potion, duration, 200, 1.0f);
    }
    
    public IEffectData doEffectThrottled(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        final World world = housing.getWorldObj();
        final List<EntityLivingBase> entities = AlleleEffect.getEntitiesInRange(genome, housing, EntityLivingBase.class);
        for (final EntityLivingBase entity : entities) {
            if (world.field_73012_v.nextFloat() >= this.chance) {
                continue;
            }
            int dur = this.duration;
            if (this.potion.func_76398_f()) {
                final int count = BeeManager.armorApiaristHelper.wearsItems(entity, this.getUID(), true);
                if (count >= 4) {
                    continue;
                }
                if (count == 3) {
                    dur = this.duration / 4;
                }
                else if (count == 2) {
                    dur = this.duration / 2;
                }
                else if (count == 1) {
                    dur = this.duration * 3 / 4;
                }
            }
            else if (entity instanceof IMob) {
                continue;
            }
            entity.func_70690_d(new PotionEffect(this.potion, dur, 0));
        }
        return storedData;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IEffectData doFX(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        final World world = housing.getWorldObj();
        if (world.field_73012_v.nextBoolean()) {
            super.doFX(genome, storedData, housing);
        }
        else {
            final Vec3d beeFXCoordinates = housing.getBeeFXCoordinates();
            ParticleRender.addEntityPotionFX(world, beeFXCoordinates.field_72450_a, beeFXCoordinates.field_72448_b + 0.5, beeFXCoordinates.field_72449_c, this.potionFXColor);
        }
        return storedData;
    }
}
