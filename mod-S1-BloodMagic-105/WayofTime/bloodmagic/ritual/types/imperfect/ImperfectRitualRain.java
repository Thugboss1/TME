// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types.imperfect;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.ritual.imperfect.IImperfectRitualStone;
import net.minecraft.init.Blocks;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.imperfect.ImperfectRitual;

@RitualRegister.Imperfect("rain")
public class ImperfectRitualRain extends ImperfectRitual
{
    public ImperfectRitualRain() {
        super("rain", s -> s.func_177230_c() == Blocks.field_150355_j, 5000, true, "ritual.bloodmagic.imperfect.rain");
    }
    
    @Override
    public boolean onActivate(final IImperfectRitualStone imperfectRitualStone, final EntityPlayer player) {
        if (!imperfectRitualStone.getRitualWorld().field_72995_K) {
            imperfectRitualStone.getRitualWorld().func_72912_H().func_76084_b(true);
        }
        if (imperfectRitualStone.getRitualWorld().field_72995_K) {
            imperfectRitualStone.getRitualWorld().func_72894_k(1.0f);
            imperfectRitualStone.getRitualWorld().func_147442_i(1.0f);
        }
        return true;
    }
}
