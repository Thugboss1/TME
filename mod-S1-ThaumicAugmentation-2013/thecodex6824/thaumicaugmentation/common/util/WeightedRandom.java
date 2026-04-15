// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.util;

import java.util.Iterator;
import org.apache.commons.lang3.ArrayUtils;
import java.util.Random;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.List;
import com.google.common.collect.ImmutableList;

public class WeightedRandom<T extends Comparable<T>>
{
    private ImmutableList<T> choice;
    private int[] weight;
    
    protected WeightedRandom(final List<T> choices, final int[] calculatedWeights) {
        this.choice = (ImmutableList<T>)new ImmutableList.Builder().addAll((Iterable)choices).build();
        this.weight = calculatedWeights;
    }
    
    public WeightedRandom(final Map<T, Integer> pairs) {
        this.choice = (ImmutableList<T>)ImmutableList.copyOf((Collection)pairs.keySet());
        this.weight = new int[pairs.size()];
        final ArrayList<Integer> tempWeights = new ArrayList<Integer>(pairs.values());
        for (int i = 0; i < pairs.size(); ++i) {
            this.weight[i] = ((i > 0) ? (this.weight[i - 1] + tempWeights.get(i)) : tempWeights.get(i));
        }
    }
    
    public WeightedRandom(final List<T> choices, final List<Integer> weights) {
        if (choices.size() != weights.size()) {
            throw new IllegalArgumentException("Different amount of choices and weights");
        }
        this.choice = (ImmutableList<T>)ImmutableList.copyOf((Collection)choices);
        this.weight = new int[weights.size()];
        for (int i = 0; i < weights.size(); ++i) {
            this.weight[i] = ((i > 0) ? (this.weight[i - 1] + weights.get(i)) : weights.get(i));
        }
    }
    
    public WeightedRandom(final WeightedRandom<T> toCopy) {
        this.choice = (ImmutableList<T>)ImmutableList.copyOf((Collection)toCopy.choice);
        this.weight = Arrays.copyOf(toCopy.weight, toCopy.weight.length);
    }
    
    private int binarySearch(final double n) {
        int left = 0;
        int right = this.weight.length - 1;
        while (left < right) {
            final int check = left + (right - left) / 2;
            if (this.weight[check] <= n && this.weight[check + 1] > n) {
                return check + 1;
            }
            if (this.weight[check] <= n) {
                left = check + 1;
            }
            else {
                if (this.weight[check] <= n) {
                    continue;
                }
                right = check;
            }
        }
        if (this.weight[0] > n) {
            return 0;
        }
        return -1;
    }
    
    public boolean isEmpty() {
        return this.choice.isEmpty();
    }
    
    public boolean hasChoice(final T c) {
        return this.choice.contains((Object)c);
    }
    
    public T get(final Random rand) {
        if (this.weight.length == 0) {
            return null;
        }
        return (T)this.choice.get(this.binarySearch(rand.nextInt(this.weight[this.weight.length - 1])));
    }
    
    private int linearSearch(final List<T> toSearch, final T toFind) {
        for (int i = 0; i < toSearch.size(); ++i) {
            if (toSearch.get(i).equals(toFind)) {
                return i;
            }
        }
        return -1;
    }
    
    public WeightedRandom<T> removeChoice(final T element) {
        final ArrayList<T> newList = new ArrayList<T>((Collection<? extends T>)this.choice);
        final ArrayList<Integer> weightList = new ArrayList<Integer>(Arrays.asList(ArrayUtils.toObject(this.weight)));
        final int toRemoveIndex = this.linearSearch(newList, element);
        newList.remove(toRemoveIndex);
        final int value = (toRemoveIndex > 0) ? (weightList.remove(toRemoveIndex) - weightList.get(toRemoveIndex - 1)) : weightList.remove(toRemoveIndex);
        for (int i = toRemoveIndex; i < weightList.size(); ++i) {
            weightList.set(i, weightList.get(i) - value);
        }
        return new WeightedRandom<T>(newList, ArrayUtils.toPrimitive((Integer[])weightList.toArray(new Integer[weightList.size()])));
    }
    
    public WeightedRandom<T> removeChoice(final Collection<T> toRemove) {
        final ArrayList<T> newList = new ArrayList<T>((Collection<? extends T>)this.choice);
        final ArrayList<Integer> weightList = new ArrayList<Integer>(Arrays.asList(ArrayUtils.toObject(this.weight)));
        for (final T element : toRemove) {
            final int toRemoveIndex = this.linearSearch(newList, element);
            newList.remove(toRemoveIndex);
            final int value = (toRemoveIndex > 0) ? (weightList.remove(toRemoveIndex) - weightList.get(toRemoveIndex - 1)) : weightList.remove(toRemoveIndex);
            for (int i = toRemoveIndex; i < weightList.size(); ++i) {
                weightList.set(i, weightList.get(i) - value);
            }
        }
        return new WeightedRandom<T>(newList, ArrayUtils.toPrimitive((Integer[])weightList.toArray(new Integer[weightList.size()])));
    }
}
