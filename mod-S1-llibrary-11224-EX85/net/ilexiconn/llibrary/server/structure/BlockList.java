// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.structure;

import java.util.Arrays;
import java.util.Random;
import net.minecraft.block.state.IBlockState;

public class BlockList
{
    private final float[] probabilities;
    private final IBlockState[] states;
    
    public BlockList(final IBlockState blockState) {
        this(new IBlockState[] { blockState }, new float[] { 1.0f });
    }
    
    public BlockList(final IBlockState[] blockStates, final float[] probabilities) {
        this.states = blockStates;
        this.probabilities = probabilities;
    }
    
    public IBlockState getRandom(final Random rand) {
        float chosen = rand.nextFloat();
        IBlockState result = null;
        for (int index = 0; chosen >= 0.0f; chosen -= this.probabilities[index], result = this.states[index], ++index) {
            if (index >= this.states.length) {
                return null;
            }
        }
        return result;
    }
    
    public BlockList copy() {
        final IBlockState[] newStates = Arrays.copyOf(this.states, this.states.length);
        final float[] newProbabilities = Arrays.copyOf(this.probabilities, this.probabilities.length);
        return new BlockList(newStates, newProbabilities);
    }
    
    public IBlockState[] getStates() {
        return this.states;
    }
    
    public float[] getProbabilities() {
        return this.probabilities;
    }
}
