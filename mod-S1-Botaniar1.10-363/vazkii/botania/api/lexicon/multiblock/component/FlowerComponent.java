// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.lexicon.multiblock.component;

import vazkii.botania.api.BotaniaAPI;
import net.minecraft.world.World;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;

public class FlowerComponent extends ColorSwitchingComponent
{
    public FlowerComponent(final BlockPos relPos, final Block block) {
        super(relPos, block, BotaniaStateProps.COLOR);
    }
    
    @Override
    public boolean matches(final World world, final BlockPos pos) {
        return BotaniaAPI.internalHandler.isBotaniaFlower(world, pos);
    }
    
    @Override
    public MultiblockComponent copy() {
        return new FlowerComponent(this.relPos, this.state.func_177230_c());
    }
}
