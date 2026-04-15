// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.pipeline;

import java.util.Iterator;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import codechicken.lib.render.CCRenderState;

public class CCRenderPipeline
{
    private CCRenderState renderState;
    public boolean forceFormatAttributes;
    private ArrayList<VertexAttribute> attribs;
    private ArrayList<IVertexOperation> ops;
    private ArrayList<PipelineNode> nodes;
    private ArrayList<IVertexOperation> sorted;
    private PipelineNode loading;
    private PipelineBuilder builder;
    
    public CCRenderPipeline(final CCRenderState renderState) {
        this.forceFormatAttributes = true;
        this.attribs = new ArrayList<VertexAttribute>();
        this.ops = new ArrayList<IVertexOperation>();
        this.nodes = new ArrayList<PipelineNode>();
        this.sorted = new ArrayList<IVertexOperation>();
        this.renderState = renderState;
        this.builder = new PipelineBuilder(renderState);
    }
    
    public void setPipeline(final IVertexOperation... ops) {
        this.ops.clear();
        Collections.addAll(this.ops, ops);
        this.rebuild();
    }
    
    public void reset() {
        this.ops.clear();
        this.unbuild();
    }
    
    private void unbuild() {
        for (final VertexAttribute attrib : this.attribs) {
            attrib.active = false;
        }
        this.attribs.clear();
        this.sorted.clear();
    }
    
    public void rebuild() {
        if (this.forceFormatAttributes) {
            if (this.renderState.fmt.func_177350_b()) {
                this.addAttribute(this.renderState.normalAttrib);
            }
            if (this.renderState.fmt.func_177346_d()) {
                this.addAttribute(this.renderState.colourAttrib);
            }
            if (this.renderState.computeLighting) {
                this.addAttribute(this.renderState.lightingAttrib);
            }
        }
        if (this.ops.isEmpty() || this.renderState.model == null) {
            return;
        }
        while (this.nodes.size() < CCRenderState.operationCount()) {
            this.nodes.add(new PipelineNode());
        }
        this.unbuild();
        for (int i = 0; i < this.ops.size(); ++i) {
            final IVertexOperation op = this.ops.get(i);
            this.loading = this.nodes.get(op.operationID());
            final boolean loaded = op.load(this.renderState);
            if (loaded) {
                this.loading.op = op;
            }
            if (op instanceof VertexAttribute) {
                if (loaded) {
                    this.attribs.add((VertexAttribute)op);
                }
                else {
                    ((VertexAttribute)op).active = false;
                }
            }
        }
        for (final PipelineNode node : this.nodes) {
            node.add();
        }
    }
    
    public void addRequirement(final int opRef) {
        this.loading.deps.add(this.nodes.get(opRef));
    }
    
    public void addDependency(final VertexAttribute attrib) {
        this.loading.deps.add(this.nodes.get(attrib.operationID()));
        this.addAttribute(attrib);
    }
    
    public void addAttribute(final VertexAttribute attrib) {
        if (!attrib.active) {
            this.ops.add(attrib);
            attrib.active = true;
        }
    }
    
    public void operate() {
        for (final IVertexOperation aSorted : this.sorted) {
            aSorted.operate(this.renderState);
        }
    }
    
    public PipelineBuilder builder() {
        this.ops.clear();
        return this.builder;
    }
    
    public class PipelineBuilder
    {
        CCRenderState renderState;
        
        public PipelineBuilder(final CCRenderState renderState) {
            this.renderState = renderState;
        }
        
        public PipelineBuilder add(final IVertexOperation op) {
            CCRenderPipeline.this.ops.add(op);
            return this;
        }
        
        public PipelineBuilder add(final IVertexOperation... ops) {
            Collections.addAll(CCRenderPipeline.this.ops, ops);
            return this;
        }
        
        public void build() {
            CCRenderPipeline.this.rebuild();
        }
        
        public void render() {
            CCRenderPipeline.this.rebuild();
            this.renderState.render();
        }
    }
    
    private class PipelineNode
    {
        public ArrayList<PipelineNode> deps;
        public IVertexOperation op;
        
        private PipelineNode() {
            this.deps = new ArrayList<PipelineNode>();
        }
        
        public void add() {
            if (this.op == null) {
                return;
            }
            for (final PipelineNode dep : this.deps) {
                dep.add();
            }
            this.deps.clear();
            CCRenderPipeline.this.sorted.add(this.op);
            this.op = null;
        }
    }
}
