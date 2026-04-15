// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.shader;

import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;

public class HCShaderPipeline
{
    private static int nextOperationIndex;
    private ShaderProgram program;
    private ArrayList<IShaderOperation> ops;
    private ArrayList<PipelineNode> nodes;
    private ArrayList<IShaderOperation> sorted;
    private PipelineNode loading;
    private PipelineBuilder builder;
    
    public static int registerOperation() {
        return HCShaderPipeline.nextOperationIndex++;
    }
    
    public static int operationCount() {
        return HCShaderPipeline.nextOperationIndex;
    }
    
    public HCShaderPipeline(final ShaderProgram program) {
        this.ops = new ArrayList<IShaderOperation>();
        this.nodes = new ArrayList<PipelineNode>();
        this.sorted = new ArrayList<IShaderOperation>();
        this.builder = new PipelineBuilder();
        this.program = program;
    }
    
    public void setPipeline(final IShaderOperation... ops) {
        this.ops.clear();
        Collections.addAll(this.ops, ops);
        this.rebuild();
    }
    
    public void setPipeline(final List<IShaderOperation> ops) {
        this.ops.clear();
        this.ops.addAll(ops);
        this.rebuild();
    }
    
    public void reset() {
        this.ops.clear();
        this.unbuild();
    }
    
    private void unbuild() {
        this.sorted.clear();
    }
    
    public void rebuild() {
        if (this.ops.isEmpty()) {
            return;
        }
        while (this.nodes.size() < operationCount()) {
            this.nodes.add(new PipelineNode());
        }
        this.unbuild();
        for (final IShaderOperation op : this.ops) {
            this.loading = this.nodes.get(op.operationID());
            final boolean loaded = op.load(this.program);
            if (loaded) {
                this.loading.op = op;
            }
        }
        for (final PipelineNode node : this.nodes) {
            node.add();
        }
    }
    
    public void addRequirement(final int opRef) {
        this.loading.deps.add(this.nodes.get(opRef));
    }
    
    public void operate() {
        for (final IShaderOperation op : this.sorted) {
            op.operate(this.program);
        }
    }
    
    public PipelineBuilder builder() {
        this.ops.clear();
        return this.builder;
    }
    
    public class PipelineBuilder
    {
        public PipelineBuilder add(final IShaderOperation op) {
            HCShaderPipeline.this.ops.add(op);
            return this;
        }
        
        public PipelineBuilder add(final IShaderOperation... ops) {
            Collections.addAll(HCShaderPipeline.this.ops, ops);
            return this;
        }
        
        public void build() {
            HCShaderPipeline.this.rebuild();
        }
    }
    
    private class PipelineNode
    {
        public ArrayList<PipelineNode> deps;
        public IShaderOperation op;
        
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
            HCShaderPipeline.this.sorted.add(this.op);
            this.op = null;
        }
    }
}
