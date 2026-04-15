// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.ritual.imperfect;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.ritual.imperfect.IImperfectRitualStone;
import arcaratus.bloodarsenal.ConfigHandler;
import net.minecraft.init.Blocks;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.imperfect.ImperfectRitual;

@RitualRegister.Imperfect("lightning")
public class ImperfectRitualLightning extends ImperfectRitual
{
    public ImperfectRitualLightning() {
        super("lightning", s -> s.func_177230_c() == Blocks.field_150339_S, ConfigHandler.rituals.imperfect.imperfectLightningActivationCost, false, "ritual.bloodarsenal.imperfect.lightning");
    }
    
    public boolean onActivate(final IImperfectRitualStone imperfectRitualStone, final EntityPlayer player) {
        final World world = imperfectRitualStone.getRitualWorld();
        if (world.field_72995_K) {
            return false;
        }
        final BlockPos pos = imperfectRitualStone.getRitualPos();
        world.func_72942_c((Entity)new EntityLightningBolt(world, (double)pos.func_177958_n(), (double)(pos.func_177956_o() + 2), (double)pos.func_177952_p(), false));
        return true;
    }
}
