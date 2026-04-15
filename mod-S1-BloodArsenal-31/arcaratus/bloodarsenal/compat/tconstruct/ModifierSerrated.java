// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.compat.tconstruct;

import net.minecraft.potion.PotionEffect;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenal;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.modifiers.ModifierAspect;
import slimeknights.tconstruct.library.modifiers.ModifierTrait;

public class ModifierSerrated extends ModifierTrait
{
    public ModifierSerrated() {
        super("serrated", 14540253, 3, 36);
        this.addAspects(new ModifierAspect[] { ModifierAspect.weaponOnly });
    }
    
    public void afterHit(final ItemStack tool, final EntityLivingBase player, final EntityLivingBase target, final float damageDealt, final boolean wasCritical, final boolean wasHit) {
        if (wasHit && target.func_110143_aJ() > 0.01) {
            final ModifierNBT data = new ModifierNBT(TinkerUtil.getModifierTag(tool, this.getModifierIdentifier()));
            target.func_70690_d(new PotionEffect(RegistrarBloodArsenal.BLEEDING, 20 + ModifierSerrated.random.nextInt(data.level * 2) * 20, data.level));
        }
    }
}
