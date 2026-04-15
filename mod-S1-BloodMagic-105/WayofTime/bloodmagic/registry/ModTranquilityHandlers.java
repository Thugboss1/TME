// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.registry;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import net.minecraft.block.BlockLog;
import net.minecraft.block.BlockGrass;
import net.minecraft.block.BlockFire;
import WayofTime.bloodmagic.incense.IncenseTranquilityRegistry;
import WayofTime.bloodmagic.incense.EnumTranquilityType;
import WayofTime.bloodmagic.incense.TranquilityStack;
import net.minecraft.block.BlockLeaves;

public class ModTranquilityHandlers
{
    public static void init() {
        IncenseTranquilityRegistry.registerTranquilityHandler((world, pos, block, state) -> {
            TranquilityStack tranquilityStack = null;
            if (block instanceof BlockLeaves) {
                new(WayofTime.bloodmagic.incense.TranquilityStack.class)();
                new TranquilityStack(EnumTranquilityType.PLANT, 1.0);
            }
            else {
                tranquilityStack = null;
            }
            return tranquilityStack;
        });
        IncenseTranquilityRegistry.registerTranquilityHandler((world, pos, block, state) -> {
            TranquilityStack tranquilityStack2 = null;
            if (block instanceof BlockFire) {
                new(WayofTime.bloodmagic.incense.TranquilityStack.class)();
                new TranquilityStack(EnumTranquilityType.FIRE, 1.0);
            }
            else {
                tranquilityStack2 = null;
            }
            return tranquilityStack2;
        });
        IncenseTranquilityRegistry.registerTranquilityHandler((world, pos, block, state) -> {
            TranquilityStack tranquilityStack3 = null;
            if (block instanceof BlockGrass) {
                new(WayofTime.bloodmagic.incense.TranquilityStack.class)();
                new TranquilityStack(EnumTranquilityType.EARTHEN, 0.5);
            }
            else {
                tranquilityStack3 = null;
            }
            return tranquilityStack3;
        });
        IncenseTranquilityRegistry.registerTranquilityHandler((world, pos, block, state) -> {
            TranquilityStack tranquilityStack4 = null;
            if (block instanceof BlockLog) {
                new(WayofTime.bloodmagic.incense.TranquilityStack.class)();
                new TranquilityStack(EnumTranquilityType.TREE, 1.0);
            }
            else {
                tranquilityStack4 = null;
            }
            return tranquilityStack4;
        });
        IncenseTranquilityRegistry.registerTranquilityHandler((world, pos, block, state) -> BloodMagicAPI.INSTANCE.getValueManager().getTranquility().get(state));
    }
}
