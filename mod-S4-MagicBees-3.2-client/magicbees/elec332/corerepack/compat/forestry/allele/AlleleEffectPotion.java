// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.elec332.corerepack.compat.forestry.allele;

import java.util.Iterator;
import java.util.List;
import forestry.api.apiculture.BeeManager;
import net.minecraft.entity.EntityLivingBase;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.apiculture.IBeeGenome;
import magicbees.elec332.corerepack.compat.forestry.EffectData;
import forestry.api.genetics.IEffectData;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.PotionEffect;

public class AlleleEffectPotion extends AlleleEffectThrottled
{
    private final PotionEffect baseEffect;
    private boolean bypassesArmour;
    
    public AlleleEffectPotion(final ResourceLocation rl, final PotionEffect baseEffect) {
        super(rl);
        this.setThrottle(200);
        this.baseEffect = baseEffect;
    }
    
    public AlleleEffectPotion(final String s, final PotionEffect baseEffect) {
        super(s);
        this.setThrottle(200);
        this.baseEffect = baseEffect;
    }
    
    public AlleleEffectPotion(final String uid, final String unlocalizedName, final PotionEffect baseEffect) {
        super(uid, unlocalizedName);
        this.setThrottle(200);
        this.baseEffect = baseEffect;
    }
    
    public AlleleEffectPotion setBypassesArmour() {
        this.bypassesArmour = true;
        return this;
    }
    
    @Override
    public IEffectData validateStorage(IEffectData storedData) {
        if (storedData == null) {
            storedData = (IEffectData)new EffectData(1, 0, 0);
        }
        return storedData;
    }
    
    @Override
    public IEffectData doEffectThrottled(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        final List<EntityLivingBase> entities = AlleleEffect.getEntitiesInRange(genome, housing, EntityLivingBase.class);
        for (final EntityLivingBase entityLivingBase : entities) {
            if (this.bypassesArmour) {
                entityLivingBase.func_70690_d(new PotionEffect(this.baseEffect));
            }
            else {
                final int armour = BeeManager.armorApiaristHelper.wearsItems(entityLivingBase, this.getUID(), true);
                final PotionEffect effect = new PotionEffect(this.baseEffect.func_188419_a(), this.baseEffect.func_76459_b() / 4 * armour * 20, this.baseEffect.func_76458_c(), false, this.baseEffect.func_188418_e());
                effect.setCurativeItems(this.baseEffect.getCurativeItems());
                entityLivingBase.func_70690_d(effect);
            }
        }
        return storedData;
    }
}
