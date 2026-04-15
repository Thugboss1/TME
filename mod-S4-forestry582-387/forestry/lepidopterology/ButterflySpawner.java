// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology;

import forestry.lepidopterology.entities.EntityButterfly;
import forestry.api.lepidopterology.ButterflyManager;
import forestry.api.lepidopterology.IButterfly;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import forestry.api.arboriculture.ITree;
import forestry.api.arboriculture.ILeafTickHandler;

public class ButterflySpawner implements ILeafTickHandler
{
    @Override
    public boolean onRandomLeafTick(final ITree tree, final World world, final Random rand, final BlockPos pos, final boolean isDestroyed) {
        if (!world.func_82736_K().func_82766_b("doMobSpawning")) {
            return false;
        }
        if (rand.nextFloat() >= tree.getGenome().getSappiness() * tree.getGenome().getYield()) {
            return false;
        }
        final IButterfly spawn = ButterflyManager.butterflyRoot.getIndividualTemplates().get(rand.nextInt(ButterflyManager.butterflyRoot.getIndividualTemplates().size()));
        float rarity;
        if (!ModuleLepidopterology.spawnRaritys.containsKey(spawn.getGenome().getPrimary().getUID())) {
            rarity = spawn.getGenome().getPrimary().getRarity();
        }
        else {
            rarity = ModuleLepidopterology.spawnRaritys.get(spawn.getGenome().getPrimary().getUID());
        }
        if (rand.nextFloat() >= rarity * 0.5f) {
            return false;
        }
        if (world.func_72907_a((Class)EntityButterfly.class) > ModuleLepidopterology.spawnConstraint) {
            return false;
        }
        if (!spawn.canSpawn(world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p())) {
            return false;
        }
        if (world.func_175623_d(pos.func_177978_c())) {
            ButterflyUtils.attemptButterflySpawn(world, spawn, pos.func_177978_c());
        }
        else if (world.func_175623_d(pos.func_177968_d())) {
            ButterflyUtils.attemptButterflySpawn(world, spawn, pos.func_177968_d());
        }
        else if (world.func_175623_d(pos.func_177976_e())) {
            ButterflyUtils.attemptButterflySpawn(world, spawn, pos.func_177976_e());
        }
        else if (world.func_175623_d(pos.func_177974_f())) {
            ButterflyUtils.attemptButterflySpawn(world, spawn, pos.func_177974_f());
        }
        return false;
    }
}
