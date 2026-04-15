// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.ingredients;

import java.util.Collection;
import java.util.Iterator;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.ingredients.IIngredientRegistry;
import java.util.ArrayList;
import mezz.jei.Internal;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import mezz.jei.api.recipe.IIngredientType;
import java.util.Map;
import mezz.jei.api.ingredients.IIngredients;

public class Ingredients implements IIngredients
{
    private final Map<IIngredientType, List<List>> inputs;
    private final Map<IIngredientType, List<List>> outputs;
    
    public Ingredients() {
        this.inputs = new IdentityHashMap<IIngredientType, List<List>>();
        this.outputs = new IdentityHashMap<IIngredientType, List<List>>();
    }
    
    @Override
    public <T> void setInput(final IIngredientType<T> ingredientType, final T input) {
        this.setInputs(ingredientType, (List<T>)Collections.singletonList((T)input));
    }
    
    @Deprecated
    @Override
    public <T> void setInput(final Class<? extends T> ingredientClass, final T input) {
        final IngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
        final IIngredientType<T> ingredientType = ingredientRegistry.getIngredientType(ingredientClass);
        this.setInput(ingredientType, input);
    }
    
    @Override
    public <T> void setInputLists(final IIngredientType<T> ingredientType, final List<List<T>> inputs) {
        final IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
        final IIngredientHelper<T> ingredientHelper = ingredientRegistry.getIngredientHelper(ingredientType);
        final List<List> expandedInputs = new ArrayList<List>();
        for (final List<T> input : inputs) {
            final List<T> itemStacks = ingredientHelper.expandSubtypes(input);
            expandedInputs.add(itemStacks);
        }
        this.inputs.put(ingredientType, expandedInputs);
    }
    
    @Deprecated
    @Override
    public <T> void setInputLists(final Class<? extends T> ingredientClass, final List<List<T>> inputs) {
        final IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
        final IIngredientType<T> ingredientType = ingredientRegistry.getIngredientType(ingredientClass);
        this.setInputLists(ingredientType, inputs);
    }
    
    @Override
    public <T> void setInputs(final IIngredientType<T> ingredientType, final List<T> inputs) {
        final IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
        final IIngredientHelper<T> ingredientHelper = ingredientRegistry.getIngredientHelper(ingredientType);
        final List<List> expandedInputs = new ArrayList<List>();
        for (final T input : inputs) {
            final List<T> expandedInput = ingredientHelper.expandSubtypes(Collections.singletonList(input));
            expandedInputs.add(expandedInput);
        }
        this.inputs.put(ingredientType, expandedInputs);
    }
    
    @Deprecated
    @Override
    public <T> void setInputs(final Class<? extends T> ingredientClass, final List<T> input) {
        final IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
        final IIngredientType<T> ingredientType = ingredientRegistry.getIngredientType(ingredientClass);
        this.setInputs(ingredientType, input);
    }
    
    @Override
    public <T> void setOutput(final IIngredientType<T> ingredientType, final T output) {
        this.setOutputs(ingredientType, (List<T>)Collections.singletonList((T)output));
    }
    
    @Deprecated
    @Override
    public <T> void setOutput(final Class<? extends T> ingredientClass, final T output) {
        final IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
        final IIngredientType<T> ingredientType = ingredientRegistry.getIngredientType(ingredientClass);
        this.setOutput(ingredientType, output);
    }
    
    @Override
    public <T> void setOutputs(final IIngredientType<T> ingredientType, final List<T> outputs) {
        final IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
        final IIngredientHelper<T> ingredientHelper = ingredientRegistry.getIngredientHelper(ingredientType);
        final List<List> expandedOutputs = new ArrayList<List>();
        for (final T output : outputs) {
            final List<T> expandedOutput = ingredientHelper.expandSubtypes(Collections.singletonList(output));
            expandedOutputs.add(expandedOutput);
        }
        this.outputs.put(ingredientType, expandedOutputs);
    }
    
    @Deprecated
    @Override
    public <T> void setOutputs(final Class<? extends T> ingredientClass, final List<T> outputs) {
        final IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
        final IIngredientType<T> ingredientType = ingredientRegistry.getIngredientType(ingredientClass);
        this.setOutputs(ingredientType, outputs);
    }
    
    @Override
    public <T> void setOutputLists(final IIngredientType<T> ingredientType, final List<List<T>> outputs) {
        final IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
        final IIngredientHelper<T> ingredientHelper = ingredientRegistry.getIngredientHelper(ingredientType);
        final List<List> expandedOutputs = new ArrayList<List>();
        for (final List<T> output : outputs) {
            final List<T> itemStacks = ingredientHelper.expandSubtypes(output);
            expandedOutputs.add(itemStacks);
        }
        this.outputs.put(ingredientType, expandedOutputs);
    }
    
    @Deprecated
    @Override
    public <T> void setOutputLists(final Class<? extends T> ingredientClass, final List<List<T>> outputs) {
        final IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
        final IIngredientType<T> ingredientType = ingredientRegistry.getIngredientType(ingredientClass);
        this.setOutputLists(ingredientType, outputs);
    }
    
    @Override
    public <T> List<List<T>> getInputs(final IIngredientType<T> ingredientType) {
        final List<List<T>> inputs = (List<List<T>>)this.inputs.get(ingredientType);
        if (inputs == null) {
            return Collections.emptyList();
        }
        return inputs;
    }
    
    @Deprecated
    @Override
    public <T> List<List<T>> getInputs(final Class<? extends T> ingredientClass) {
        final IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
        final IIngredientType<T> ingredientType = ingredientRegistry.getIngredientType(ingredientClass);
        return this.getInputs(ingredientType);
    }
    
    @Override
    public <T> List<List<T>> getOutputs(final IIngredientType<T> ingredientType) {
        final List<List<T>> outputs = (List<List<T>>)this.outputs.get(ingredientType);
        if (outputs == null) {
            return Collections.emptyList();
        }
        return outputs;
    }
    
    @Deprecated
    @Override
    public <T> List<List<T>> getOutputs(final Class<? extends T> ingredientClass) {
        final IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
        final IIngredientType<T> ingredientType = ingredientRegistry.getIngredientType(ingredientClass);
        return this.getOutputs(ingredientType);
    }
    
    public Map<IIngredientType, List> getInputIngredients() {
        final Map<IIngredientType, List> inputIngredients = new IdentityHashMap<IIngredientType, List>();
        for (final Map.Entry<IIngredientType, List<List>> entry : this.inputs.entrySet()) {
            final List<Object> flatIngredients = new ArrayList<Object>();
            for (final List ingredients : entry.getValue()) {
                flatIngredients.addAll(ingredients);
            }
            inputIngredients.put(entry.getKey(), flatIngredients);
        }
        return inputIngredients;
    }
    
    public Map<IIngredientType, List> getOutputIngredients() {
        final Map<IIngredientType, List> outputIngredients = new IdentityHashMap<IIngredientType, List>();
        for (final Map.Entry<IIngredientType, List<List>> entry : this.outputs.entrySet()) {
            final List<Object> flatIngredients = new ArrayList<Object>();
            for (final List ingredients : entry.getValue()) {
                flatIngredients.addAll(ingredients);
            }
            outputIngredients.put(entry.getKey(), flatIngredients);
        }
        return outputIngredients;
    }
}
