// 
// Decompiled by Procyon v0.6.0
// 

package appeng.thirdparty.codechicken.lib.model.pipeline;

import java.util.function.Consumer;
import java.util.LinkedList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import appeng.thirdparty.codechicken.lib.model.CachedFormat;
import net.minecraft.client.renderer.vertex.VertexFormat;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import appeng.thirdparty.codechicken.lib.model.Quad;
import java.util.Map;
import appeng.thirdparty.codechicken.lib.model.ISmartVertexConsumer;

public class BakedPipeline implements ISmartVertexConsumer
{
    private PipelineElement[] elements;
    private Map<String, PipelineElement> nameLookup;
    private IPipelineConsumer first;
    private Quad unpacker;
    
    private BakedPipeline(final PipelineElement[] elements) {
        this.unpacker = new Quad();
        this.elements = elements;
        this.nameLookup = Arrays.stream(elements).collect((Collector<? super PipelineElement, ?, Map<String, PipelineElement>>)Collectors.toMap(e -> e.name, e -> e));
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    public void reset(final VertexFormat format) {
        this.reset(CachedFormat.lookup(format));
    }
    
    public void reset(final CachedFormat format) {
        this.unpacker.reset(format);
        for (final PipelineElement element : this.elements) {
            element.reset(format);
        }
        this.first = null;
    }
    
    public <T extends IPipelineConsumer> T getElement(final String name, final Class<T> clazz) {
        final PipelineElement element = this.nameLookup.get(name);
        if (element == null) {
            throw new IllegalArgumentException("Element with name " + name + " does not exist.");
        }
        if (!clazz.isAssignableFrom(element.consumer.getClass())) {
            throw new IllegalArgumentException("Element with name " + name + " is not assignable from reference class.");
        }
        return clazz.cast(element.consumer);
    }
    
    public void enableElement(final String name) {
        this.setElementState(name, true);
    }
    
    public void disableElement(final String name) {
        this.setElementState(name, false);
    }
    
    public void setElementState(final String name, final boolean enabled) {
        final PipelineElement element = this.nameLookup.get(name);
        if (element != null) {
            element.isEnabled = enabled;
            return;
        }
        throw new IllegalArgumentException("Element with name " + name + " does not exist.");
    }
    
    public void prepare(final IVertexConsumer collector) {
        IPipelineConsumer next = null;
        for (final PipelineElement element : this.elements) {
            if (element.isEnabled) {
                if (this.first == null) {
                    this.first = element.consumer;
                }
                else {
                    next.setParent((IVertexConsumer)element.consumer);
                }
                next = element.consumer;
            }
        }
        next.setParent(collector);
    }
    
    public VertexFormat getVertexFormat() {
        this.check();
        return this.first.getVertexFormat();
    }
    
    public void setQuadTint(final int tint) {
        this.check();
        this.unpacker.setQuadTint(tint);
    }
    
    public void setQuadOrientation(final EnumFacing orientation) {
        this.check();
        this.unpacker.setQuadOrientation(orientation);
    }
    
    public void setApplyDiffuseLighting(final boolean diffuse) {
        this.check();
        this.unpacker.setApplyDiffuseLighting(diffuse);
    }
    
    public void setTexture(final TextureAtlasSprite texture) {
        this.check();
        this.unpacker.setTexture(texture);
    }
    
    public void put(final int element, final float... data) {
        this.check();
        this.unpacker.put(element, data);
        if (this.unpacker.full) {
            this.onFull();
        }
    }
    
    @Override
    public void put(final Quad quad) {
        this.check();
        this.unpacker.put(quad);
    }
    
    private void check() {
        if (this.first == null) {
            throw new IllegalStateException("Pipeline used before prepare was called.");
        }
    }
    
    private void onFull() {
        this.first.setInputQuad(this.unpacker);
        this.first.put(this.unpacker);
    }
    
    public static class PipelineElement<T extends IPipelineConsumer>
    {
        public String name;
        public boolean defaultState;
        public T consumer;
        public boolean isEnabled;
        
        public void reset(final CachedFormat format) {
            this.isEnabled = this.defaultState;
            this.consumer.setParent(null);
            this.consumer.reset(format);
        }
    }
    
    public static class Builder
    {
        private LinkedList<PipelineElement> elements;
        
        public Builder() {
            this.elements = new LinkedList<PipelineElement>();
        }
        
        public Builder addFirst(final String name, final IPipelineElementFactory<?> factory) {
            return this.addFirst(name, factory, true);
        }
        
        public Builder addFirst(final String name, final IPipelineElementFactory<?> factory, final boolean defaultState) {
            return this.addFirst(name, factory, defaultState, e -> {});
        }
        
        public <T extends IPipelineConsumer> Builder addFirst(final String name, final IPipelineElementFactory<T> factory, final boolean defaultState, final Consumer<T> defaultsSetter) {
            final PipelineElement<T> element = this.makeElement(name, factory, defaultState);
            defaultsSetter.accept(element.consumer);
            this.elements.addFirst(element);
            return this;
        }
        
        public Builder addElement(final String name, final IPipelineElementFactory<?> factory) {
            return this.addElement(name, factory, true);
        }
        
        public Builder addElement(final String name, final IPipelineElementFactory<?> factory, final boolean defaultState) {
            return this.addElement(name, factory, defaultState, e -> {});
        }
        
        public <T extends IPipelineConsumer> Builder addElement(final String name, final IPipelineElementFactory<T> factory, final boolean defaultState, final Consumer<T> defaultsSetter) {
            final PipelineElement<T> element = this.makeElement(name, factory, defaultState);
            defaultsSetter.accept(element.consumer);
            this.elements.add(element);
            return this;
        }
        
        private <T extends IPipelineConsumer> PipelineElement<T> makeElement(final String name, final IPipelineElementFactory<T> factory, final boolean defaultState) {
            if (this.elements.stream().anyMatch(p -> p.name.equals(name))) {
                throw new IllegalArgumentException("Unable to add element with duplicate name: " + name);
            }
            final PipelineElement<T> element = new PipelineElement<T>();
            element.name = name;
            element.consumer = factory.create();
            element.defaultState = defaultState;
            return element;
        }
        
        public BakedPipeline build() {
            return new BakedPipeline(this.elements.toArray(new PipelineElement[0]), null);
        }
    }
}
