// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types.imperfect;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.ritual.imperfect.IImperfectRitualStone;
import net.minecraft.init.Blocks;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.imperfect.ImperfectRitual;

@RitualRegister.Imperfect("zombie")
public class ImperfectRitualZombie extends ImperfectRitual
{
    public ImperfectRitualZombie() {
        super("zombie", s -> s.func_177230_c() == Blocks.field_150402_ci, 5000, "ritual.bloodmagic.imperfect.zombie");
    }
    
    @Override
    public boolean onActivate(final IImperfectRitualStone imperfectRitualStone, final EntityPlayer player) {
        final EntityZombie zombie = new EntityZombie(imperfectRitualStone.getRitualWorld());
        zombie.func_70107_b(imperfectRitualStone.getRitualPos().func_177958_n() + 0.5, imperfectRitualStone.getRitualPos().func_177956_o() + 2.1, imperfectRitualStone.getRitualPos().func_177952_p() + 0.5);
        zombie.func_70690_d(new PotionEffect(MobEffects.field_76426_n, 2000));
        zombie.func_70690_d(new PotionEffect(MobEffects.field_76420_g, 20000, 7));
        zombie.func_70690_d(new PotionEffect(MobEffects.field_76429_m, 20000, 3));
        if (!imperfectRitualStone.getRitualWorld().field_72995_K) {
            imperfectRitualStone.getRitualWorld().func_72838_d((Entity)zombie);
        }
        return true;
    }
}
