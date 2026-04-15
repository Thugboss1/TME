// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.api;

import java.util.HashMap;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.function.BiPredicate;
import net.minecraft.block.state.IBlockState;
import java.util.Map;

public class RecipesFluxConcentrator
{
    private static final Map<IBlockState, BiPredicate<World, BlockPos>> HANDLERS;
    
    public static void handle(final IBlockState src, final BiPredicate<World, BlockPos> target) {
        if (target == null) {
            throw new NullPointerException("target must not be null.");
        }
        RecipesFluxConcentrator.HANDLERS.put(src, target);
    }
    
    public static boolean handle(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        return RecipesFluxConcentrator.HANDLERS.containsKey(state) && RecipesFluxConcentrator.HANDLERS.get(state).test(world, pos);
    }
    
    public static BiPredicate<World, BlockPos> output(final IBlockState state) {
        return (world, pos) -> world.func_180501_a(pos, state, 2);
    }
    
    static {
        HANDLERS = new HashMap<IBlockState, BiPredicate<World, BlockPos>>();
    }
}
