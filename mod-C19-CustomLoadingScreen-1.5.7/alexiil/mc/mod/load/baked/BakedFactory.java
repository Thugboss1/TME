// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked;

import java.util.Iterator;
import alexiil.mc.mod.load.render.MinecraftDisplayerRenderer;
import java.util.LinkedList;
import java.util.List;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableLong;

public abstract class BakedFactory extends BakedTickable
{
    public final NodeVariableLong factoryIndex;
    public final NodeVariableLong factoryCount;
    public final BakedRenderingPart[] component;
    public final List<FactoryElement> elements;
    protected int createdCount;
    
    public BakedFactory(final NodeVariableLong factoryIndex, final NodeVariableLong factoryCount, final BakedRenderingPart[] component) {
        this.elements = new LinkedList<FactoryElement>();
        this.createdCount = 0;
        this.factoryIndex = factoryIndex;
        this.factoryCount = factoryCount;
        this.component = component;
    }
    
    @Override
    public void tick(final MinecraftDisplayerRenderer renderer) {
        final Iterator<FactoryElement> iter = this.elements.iterator();
        while (iter.hasNext()) {
            final FactoryElement elem = iter.next();
            if (!elem.tick(renderer)) {
                iter.remove();
            }
        }
    }
    
    public class FactoryElement
    {
        public final int elementIndex;
        
        public FactoryElement() {
            this.elementIndex = BakedFactory.this.createdCount++;
        }
        
        protected void setVariables(final MinecraftDisplayerRenderer renderer) {
            BakedFactory.this.factoryIndex.value = this.elementIndex;
            BakedFactory.this.factoryCount.value = BakedFactory.this.createdCount;
        }
        
        public boolean tick(final MinecraftDisplayerRenderer renderer) {
            this.setVariables(renderer);
            for (final BakedRenderingPart part : BakedFactory.this.component) {
                part.tick(renderer);
            }
            return true;
        }
    }
}
