// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.charcoal;

import com.google.common.base.Preconditions;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.Block;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import forestry.api.arboriculture.ICharcoalPileWall;

public class CharcoalPileWall implements ICharcoalPileWall
{
    @Nullable
    private final IBlockState blockState;
    @Nullable
    private final Block block;
    private final int charcoalAmount;
    
    public CharcoalPileWall(final IBlockState blockState, final int charcoalAmount) {
        this.blockState = blockState;
        this.block = null;
        this.charcoalAmount = charcoalAmount;
    }
    
    public CharcoalPileWall(final Block block, final int charcoalAmount) {
        this.blockState = null;
        this.block = block;
        this.charcoalAmount = charcoalAmount;
    }
    
    @Override
    public int getCharcoalAmount() {
        return this.charcoalAmount;
    }
    
    @Override
    public boolean matches(final IBlockState state) {
        return this.block == state.func_177230_c() || this.blockState == state;
    }
    
    @Override
    public NonNullList<ItemStack> getDisplayItems() {
        if (this.block == null) {
            Preconditions.checkNotNull((Object)this.blockState);
            return (NonNullList<ItemStack>)NonNullList.func_191197_a(1, (Object)new ItemStack(this.blockState.func_177230_c(), 1, this.blockState.func_177230_c().func_176201_c(this.blockState)));
        }
        if (this.blockState == null) {
            Preconditions.checkNotNull((Object)this.block);
            return (NonNullList<ItemStack>)NonNullList.func_191197_a(1, (Object)new ItemStack(this.block));
        }
        return (NonNullList<ItemStack>)NonNullList.func_191196_a();
    }
}
