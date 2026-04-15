// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.charcoal;

import java.util.Collection;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import forestry.core.config.Config;
import com.google.common.base.Preconditions;
import net.minecraft.block.Block;
import forestry.api.arboriculture.TreeManager;
import forestry.api.arboriculture.ICharcoalPileWall;
import java.util.List;
import forestry.api.arboriculture.ICharcoalManager;

public class CharcoalManager implements ICharcoalManager
{
    private final List<ICharcoalPileWall> walls;
    
    public CharcoalManager() {
        this.walls = TreeManager.pileWalls;
    }
    
    @Override
    public void registerWall(final Block block, final int amount) {
        Preconditions.checkNotNull((Object)block, (Object)"block must not be null.");
        Preconditions.checkArgument(amount > -Config.charcoalAmountBase && amount < 63 - Config.charcoalAmountBase, (Object)"amount must be bigger than -10 and smaller than 64.");
        this.walls.add(new CharcoalPileWall(block, amount));
    }
    
    @Override
    public void registerWall(final IBlockState blockState, final int amount) {
        Preconditions.checkNotNull((Object)blockState, (Object)"block state must not be null.");
        Preconditions.checkArgument(amount > -Config.charcoalAmountBase && amount < 63 - Config.charcoalAmountBase, (Object)"amount must be bigger than -10 and smaller than 64.");
        this.walls.add(new CharcoalPileWall(blockState, amount));
    }
    
    @Override
    public void registerWall(final ICharcoalPileWall wall) {
        this.walls.add(wall);
    }
    
    @Override
    public boolean removeWall(final Block block) {
        return this.removeWall(block.func_176223_P());
    }
    
    @Override
    public boolean removeWall(final IBlockState state) {
        for (final ICharcoalPileWall wall : this.walls) {
            if (wall.matches(state)) {
                return this.walls.remove(wall);
            }
        }
        return false;
    }
    
    @Override
    public Collection<ICharcoalPileWall> getWalls() {
        return this.walls;
    }
}
