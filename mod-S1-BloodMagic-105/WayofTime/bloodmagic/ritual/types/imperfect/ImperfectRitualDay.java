// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types.imperfect;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.ritual.imperfect.IImperfectRitualStone;
import net.minecraft.init.Blocks;
import WayofTime.bloodmagic.ritual.imperfect.ImperfectRitual;

public class ImperfectRitualDay extends ImperfectRitual
{
    public ImperfectRitualDay() {
        super("day", s -> s.func_177230_c() == Blocks.field_150340_R, 5000, true, "ritual.bloodmagic.imperfect.day");
    }
    
    @Override
    public boolean onActivate(final IImperfectRitualStone imperfectRitualStone, final EntityPlayer player) {
        if (!imperfectRitualStone.getRitualWorld().field_72995_K) {
            imperfectRitualStone.getRitualWorld().func_72877_b(imperfectRitualStone.getRitualWorld().func_72820_D() / 24000L * 24000L);
        }
        return true;
    }
}
