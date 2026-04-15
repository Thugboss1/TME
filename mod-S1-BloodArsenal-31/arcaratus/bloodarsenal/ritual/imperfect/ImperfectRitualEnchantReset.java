// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.ritual.imperfect;

import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.ritual.imperfect.IImperfectRitualStone;
import arcaratus.bloodarsenal.ConfigHandler;
import net.minecraft.init.Blocks;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.imperfect.ImperfectRitual;

@RitualRegister.Imperfect("enchant_reset")
public class ImperfectRitualEnchantReset extends ImperfectRitual
{
    public ImperfectRitualEnchantReset() {
        super("enchant_reset", s -> s.func_177230_c() == Blocks.field_150342_X, ConfigHandler.rituals.imperfect.imperfectEnchantResetActivationCost, true, "ritual.bloodarsenal.imperfect.enchant_reset");
    }
    
    public boolean onActivate(final IImperfectRitualStone imperfectRitualStone, final EntityPlayer player) {
        final World world = imperfectRitualStone.getRitualWorld();
        if (world.field_72995_K) {
            return false;
        }
        player.func_82242_a(1);
        player.func_82242_a(-1);
        return true;
    }
}
