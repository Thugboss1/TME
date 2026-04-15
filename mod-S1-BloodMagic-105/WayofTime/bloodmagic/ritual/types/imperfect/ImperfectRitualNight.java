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

@RitualRegister.Imperfect("night")
public class ImperfectRitualNight extends ImperfectRitual
{
    public ImperfectRitualNight() {
        super("night", s -> s.func_177230_c() == Blocks.field_150368_y, 100, true, "ritual.bloodmagic.imperfect.night");
    }
    
    @Override
    public boolean onActivate(final IImperfectRitualStone imperfectRitualStone, final EntityPlayer player) {
        if (!imperfectRitualStone.getRitualWorld().field_72995_K) {
            imperfectRitualStone.getRitualWorld().func_72877_b(imperfectRitualStone.getRitualWorld().func_72820_D() / 24000L * 24000L + 13800L);
        }
        return true;
    }
}
