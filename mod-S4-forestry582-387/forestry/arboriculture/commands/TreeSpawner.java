// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.commands;

import forestry.core.commands.SpeciesNotFoundException;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.command.ICommandSender;

public class TreeSpawner implements ITreeSpawner
{
    @Override
    public boolean spawn(final ICommandSender sender, final String treeName, final EntityPlayer player) throws SpeciesNotFoundException {
        final Vec3d look = player.func_70040_Z();
        final int x = (int)Math.round(player.field_70165_t + 3.0 * look.field_72450_a);
        final int y = (int)Math.round(player.field_70163_u);
        final int z = (int)Math.round(player.field_70161_v + 3.0 * look.field_72449_c);
        final BlockPos pos = new BlockPos(x, y, z);
        final WorldGenerator gen = TreeGenHelper.getWorldGen(treeName, player, pos);
        TreeGenHelper.generateTree(gen, player.field_70170_p, pos);
        return true;
    }
}
