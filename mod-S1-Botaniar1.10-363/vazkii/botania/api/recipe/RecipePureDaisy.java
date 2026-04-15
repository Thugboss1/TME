// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.recipe;

import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.subtile.SubTileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import com.google.common.base.Preconditions;
import net.minecraft.block.state.IBlockState;

public class RecipePureDaisy
{
    public static final int DEFAULT_TIME = 150;
    private final Object input;
    private final IBlockState outputState;
    private final int time;
    
    public RecipePureDaisy(final Object input, final IBlockState state) {
        this(input, state, 150);
    }
    
    public RecipePureDaisy(final Object input, final IBlockState state, final int time) {
        Preconditions.checkArgument(time >= 0, (Object)"Time must be nonnegative");
        this.input = input;
        this.outputState = state;
        this.time = time;
        if (input != null && !(input instanceof String) && !(input instanceof Block) && !(input instanceof IBlockState)) {
            throw new IllegalArgumentException("input must be an oredict String, Block, or IBlockState");
        }
    }
    
    public boolean matches(final World world, final BlockPos pos, final SubTileEntity pureDaisy, final IBlockState state) {
        if (this.input instanceof Block) {
            return state.func_177230_c() == this.input;
        }
        if (this.input instanceof IBlockState) {
            return state == this.input;
        }
        final ItemStack stack = new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_180651_a(state));
        final String oredict = (String)this.input;
        return this.isOreDict(stack, oredict);
    }
    
    private boolean isOreDict(final ItemStack stack, final String entry) {
        if (stack.func_190926_b()) {
            return false;
        }
        for (final ItemStack ostack : OreDictionary.getOres(entry, false)) {
            if (OreDictionary.itemMatches(ostack, stack, false)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean set(final World world, final BlockPos pos, final SubTileEntity pureDaisy) {
        if (!world.field_72995_K) {
            world.func_175656_a(pos, this.outputState);
        }
        return true;
    }
    
    public Object getInput() {
        return this.input;
    }
    
    public IBlockState getOutputState() {
        return this.outputState;
    }
    
    public int getTime() {
        return this.time;
    }
}
