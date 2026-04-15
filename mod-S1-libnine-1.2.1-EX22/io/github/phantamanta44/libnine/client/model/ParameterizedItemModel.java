// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client.model;

import net.minecraftforge.client.model.ModelLoaderRegistry;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Supplier;
import io.github.phantamanta44.libnine.util.ImpossibilityRealizedException;
import com.google.common.collect.Tables;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.Collections;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import com.google.gson.JsonPrimitive;
import net.minecraft.util.ResourceLocation;
import io.github.phantamanta44.libnine.util.helper.JsonUtils9;
import java.util.Iterator;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashMap;
import javax.annotation.Nullable;
import com.google.gson.JsonElement;
import com.google.common.collect.Table;
import com.google.gson.JsonObject;
import java.util.List;
import io.github.phantamanta44.libnine.util.tuple.IPair;
import java.util.Map;
import net.minecraftforge.client.model.IModel;

public class ParameterizedItemModel implements IModel
{
    private final Map<String, IPair<Integer, String[]>> mutKeyMap;
    private final List<IPair<String, String[]>> mutKeyMapInv;
    private final MutationState[] mutationSet;
    private final IModel[] models;
    
    ParameterizedItemModel(final ParameterizedItemModelLoader.ResourceInjector resourceInjector, final JsonObject archetype, @Nullable final Table<String, String, JsonElement> mutations) {
        this.mutKeyMap = new HashMap<String, IPair<Integer, String[]>>();
        this.mutKeyMapInv = new ArrayList<IPair<String, String[]>>();
        if (mutations != null) {
            final int[] maxValueIndices = new int[mutations.rowKeySet().size()];
            int totalMutCount = 1;
            int index = 0;
            for (final Map.Entry<String, Map<String, JsonElement>> keyEntry : mutations.rowMap().entrySet()) {
                final Map<String, JsonElement> valueMap = keyEntry.getValue();
                final String key = keyEntry.getKey();
                final String[] valueSet = valueMap.keySet().toArray(new String[0]);
                this.mutKeyMap.put(key, IPair.of(index, valueSet));
                this.mutKeyMapInv.add(IPair.of(key, valueSet));
                final int valueCount = valueMap.size();
                maxValueIndices[index] = valueCount - 1;
                totalMutCount *= valueCount;
                ++index;
            }
            this.mutationSet = new MutationState[totalMutCount];
            this.models = new IModel[totalMutCount];
            final int[] valueIndices = new int[maxValueIndices.length];
            index = 0;
        Block_5:
            while (true) {
                final int[] currentValueIndices = Arrays.copyOf(valueIndices, valueIndices.length);
                final MutationState mut = new MutationState(this, index, currentValueIndices);
                this.mutationSet[index] = mut;
                for (int i = 0; i < valueIndices.length && ++valueIndices[i] > maxValueIndices[i]; ++i) {
                    if (i == valueIndices.length - 1) {
                        break Block_5;
                    }
                    valueIndices[i] = 0;
                }
                ++index;
            }
            for (final MutationState mut2 : this.mutationSet) {
                mut2.cacheAdjacents();
                this.models[mut2.index] = this.mutateModel(archetype, mutations, mut2).compile(resourceInjector);
            }
        }
        else {
            this.mutationSet = new MutationState[] { new MutationState(this, 0, new int[0]) };
            this.models = new IModel[] { new IChildModel.JsonModel(archetype).compile(resourceInjector) };
        }
    }
    
    private IChildModel mutateModel(final JsonObject model, final Table<String, String, JsonElement> mutations, final MutationState mutation) {
        final JsonObject result = JsonUtils9.copy(model);
        int i = 0;
        while (i < this.mutKeyMapInv.size()) {
            final IPair<String, String[]> keyEntry = this.mutKeyMapInv.get(i);
            final JsonElement mutator = (JsonElement)mutations.get((Object)keyEntry.getA(), (Object)keyEntry.getB()[mutation.valueIndices[i]]);
            if (mutator.isJsonObject()) {
                JsonUtils9.merge(result, mutator.getAsJsonObject());
                ++i;
            }
            else {
                if (!mutator.isJsonPrimitive()) {
                    throw new IllegalArgumentException("Cannot parse mutator: " + mutator);
                }
                final JsonPrimitive mutatorPrim = mutator.getAsJsonPrimitive();
                if (!mutatorPrim.isString()) {
                    throw new IllegalArgumentException("Cannot parse mutator: " + mutator);
                }
                final String mutatorStr = mutatorPrim.getAsString();
                final int spaceIndex = mutatorStr.indexOf(32);
                if (spaceIndex == -1) {
                    throw new IllegalArgumentException("Unknown zero-arg mutator directive: " + mutatorStr);
                }
                final String arg = mutatorStr.substring(spaceIndex + 1);
                if (mutatorStr.substring(0, spaceIndex).equals("supplant")) {
                    return new IChildModel.Supplant(new ResourceLocation(arg));
                }
                throw new IllegalArgumentException("Unknown parametric mutator directive: " + mutatorStr);
            }
        }
        return new IChildModel.JsonModel(result);
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> textureBaker) {
        return (IBakedModel)new ParameterizedItemModelBakedModelDelegator(this, Arrays.stream(this.models).map(m -> m.bake(state, format, textureBaker)).toArray(IBakedModel[]::new));
    }
    
    private static boolean arrayEqualsWithChange(final int[] arr, final int changeIndex, final int changeValue, final int[] toTest) {
        for (int i = 0; i < arr.length; ++i) {
            if (toTest[i] != ((i == changeIndex) ? changeValue : arr[i])) {
                return false;
            }
        }
        return true;
    }
    
    private static class ParameterizedItemModelBakedModelDelegator implements IBakedModel
    {
        private final ParameterizedItemModel model;
        private final IBakedModel[] children;
        private final IBakedModel defaultDelegate;
        
        ParameterizedItemModelBakedModelDelegator(final ParameterizedItemModel model, final IBakedModel[] children) {
            this.model = model;
            this.children = children;
            this.defaultDelegate = children[0];
        }
        
        public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
            return this.defaultDelegate.func_188616_a(state, side, rand);
        }
        
        public boolean func_177555_b() {
            return this.defaultDelegate.func_177555_b();
        }
        
        public boolean func_177556_c() {
            return this.defaultDelegate.func_177556_c();
        }
        
        public boolean func_188618_c() {
            return this.defaultDelegate.func_188618_c();
        }
        
        public TextureAtlasSprite func_177554_e() {
            return this.defaultDelegate.func_177554_e();
        }
        
        public ItemOverrideList func_188617_f() {
            return new ParameterizedItemModelOverrideList(this);
        }
        
        private static class ParameterizedItemModelOverrideList extends ItemOverrideList
        {
            private final ParameterizedItemModelBakedModelDelegator container;
            
            ParameterizedItemModelOverrideList(final ParameterizedItemModelBakedModelDelegator container) {
                super((List)Collections.emptyList());
                this.container = container;
            }
            
            public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
                final Mutation mutation = new Mutation(this.container.model.mutationSet[0]);
                ((IContextSensitive)stack.func_77973_b()).getModelMutations(stack, world, entity, mutation);
                final IBakedModel delegate = this.container.children[mutation.state.index];
                return delegate.func_188617_f().handleItemState(delegate, stack, world, entity);
            }
        }
    }
    
    public interface IParamaterized extends IContextSensitive
    {
        void getModelMutations(final ItemStack p0, final Mutation p1);
        
        default void getModelMutations(final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase holder, final Mutation m) {
            this.getModelMutations(stack, m);
        }
    }
    
    public static class Mutation
    {
        private MutationState state;
        
        Mutation(final MutationState initialState) {
            this.state = initialState;
        }
        
        public Mutation mutate(final String key, final String value) {
            this.state = this.state.mutate(key, value);
            return this;
        }
    }
    
    private static class MutationState
    {
        private final ParameterizedItemModel model;
        private final int index;
        private final int[] valueIndices;
        private final Table<String, String, MutationState> adjTable;
        
        MutationState(final ParameterizedItemModel model, final int index, final int[] valueIndices) {
            this.model = model;
            this.index = index;
            this.valueIndices = valueIndices;
            this.adjTable = (Table<String, String, MutationState>)Tables.newCustomTable((Map)new HashMap(), HashMap::new);
        }
        
        void cacheAdjacents() {
            this.model.mutKeyMap.forEach((key, keyEntry) -> {
                final int keyIndex = keyEntry.getA();
                final String[] valueSet = keyEntry.getB();
                for (int i = 0; i < valueSet.length; ++i) {
                    final int valueIndex = i;
                    this.adjTable.put((Object)key, (Object)valueSet[valueIndex], (Object)Arrays.stream(this.model.mutationSet).filter(mut -> arrayEqualsWithChange(this.valueIndices, keyIndex, valueIndex, mut.valueIndices)).findAny().orElseThrow((Supplier<? extends Throwable>)ImpossibilityRealizedException::new));
                }
            });
        }
        
        public MutationState mutate(final String key, final String value) {
            final MutationState result = (MutationState)this.adjTable.get((Object)key, (Object)value);
            if (result == null) {
                throw new IllegalArgumentException("Invalid mutation: " + key + "=" + value);
            }
            return result;
        }
        
        @Override
        public String toString() {
            return "Mutation { " + (String)this.model.mutKeyMap.entrySet().stream().map(entry -> String.format("%s=%s", entry.getKey(), ((String[])entry.getValue().getB())[this.valueIndices[entry.getValue().getA()]])).collect(Collectors.joining(", ")) + " }";
        }
    }
    
    public interface IContextSensitive
    {
        void getModelMutations(final ItemStack p0, @Nullable final World p1, @Nullable final EntityLivingBase p2, final Mutation p3);
    }
    
    private interface IChildModel
    {
        IModel compile(final ParameterizedItemModelLoader.ResourceInjector p0);
        
        public static class JsonModel implements IChildModel
        {
            private final JsonObject src;
            
            JsonModel(final JsonObject src) {
                this.src = src;
            }
            
            @Override
            public IModel compile(final ParameterizedItemModelLoader.ResourceInjector resourceInjector) {
                final ResourceLocation injected = resourceInjector.injectResource(JsonUtils9.GSON.toJson((JsonElement)this.src));
                try {
                    return ModelLoaderRegistry.getModel(injected);
                }
                catch (final Exception e) {
                    throw new RuntimeException(e);
                }
            }
        }
        
        public static class Supplant implements IChildModel
        {
            private final ResourceLocation suppletion;
            
            Supplant(final ResourceLocation suppletion) {
                this.suppletion = suppletion;
            }
            
            @Override
            public IModel compile(final ParameterizedItemModelLoader.ResourceInjector resourceInjector) {
                try {
                    return ModelLoaderRegistry.getModel(this.suppletion);
                }
                catch (final Exception e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
