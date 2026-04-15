// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types.imperfect;

import net.minecraft.block.state.IBlockState;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.ritual.imperfect.IImperfectRitualStone;
import net.minecraft.init.Blocks;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.imperfect.ImperfectRitual;

@RitualRegister.Imperfect("resistance")
public class ImperfectRitualResistance extends ImperfectRitual
{
    public ImperfectRitualResistance() {
        super("resistance", s -> s.func_177230_c() == Blocks.field_150357_h, 5000, "ritual.bloodmagic.imperfect.resistance");
    }
    
    @Override
    public boolean onActivate(final IImperfectRitualStone imperfectRitualStone, final EntityPlayer player) {
        player.func_70690_d(new PotionEffect(MobEffects.field_76426_n, 1200, 1));
        return true;
    }
}
