// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.impetus.node.prefab;

import thecodex6824.thaumicaugmentation.api.graph.INode;
import thecodex6824.thaumicaugmentation.api.graph.IGraph;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.impetus.node.CapabilityImpetusNode;
import net.minecraftforge.common.DimensionManager;
import java.util.Iterator;
import net.minecraft.util.math.Vec3d;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.HashSet;
import java.util.Set;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusGraph;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusNode;

public class ImpetusNode implements IImpetusNode, INBTSerializable<NBTTagCompound>
{
    protected IImpetusGraph graph;
    protected int maxInputs;
    protected int maxOutputs;
    protected DimensionalBlockPos loc;
    protected Set<DimensionalBlockPos> inputs;
    protected Set<DimensionalBlockPos> outputs;
    
    public ImpetusNode(final int totalInputs, final int totalOutputs) {
        this(totalInputs, totalOutputs, DimensionalBlockPos.INVALID);
    }
    
    public ImpetusNode(final int totalInputs, final int totalOutputs, final DimensionalBlockPos location) {
        this.maxInputs = totalInputs;
        this.maxOutputs = totalOutputs;
        this.loc = location;
        this.inputs = new HashSet<DimensionalBlockPos>();
        this.outputs = new HashSet<DimensionalBlockPos>();
        this.graph = new ImpetusGraph();
        if (!this.loc.isInvalid()) {
            ((IGraph<ImpetusNode, Self>)this.graph).addNode(this);
        }
    }
    
    public IImpetusGraph getGraph() {
        return this.graph;
    }
    
    public void setGraph(final IImpetusGraph newGraph) {
        this.graph = newGraph;
    }
    
    public int getNumInputs() {
        return this.inputs.size();
    }
    
    public int getNumOutputs() {
        return this.outputs.size();
    }
    
    public int getMaxInputs() {
        return this.maxInputs;
    }
    
    public int getMaxOutputs() {
        return this.maxOutputs;
    }
    
    public boolean hasInput(final IImpetusNode in) {
        return this.inputs.contains(in.getLocation());
    }
    
    public boolean hasOutput(final IImpetusNode out) {
        return this.outputs.contains(out.getLocation());
    }
    
    public boolean addInput(final IImpetusNode input) {
        final boolean newToUs = this.addInputLocation(input.getLocation());
        final boolean newToThem = input.addOutputLocation(this.loc);
        final boolean result = ((IGraph<IImpetusNode, Self>)this.graph).addNode(input);
        if (newToUs || result) {
            ((INode<Graph, IImpetusNode>)this).onConnected(input);
        }
        if (newToThem || result) {
            ((INode<Graph, ImpetusNode>)input).onConnected(this);
        }
        return result;
    }
    
    public boolean addOutput(final IImpetusNode output) {
        final boolean newToUs = this.addOutputLocation(output.getLocation());
        final boolean newToThem = output.addInputLocation(this.loc);
        final boolean result = ((IGraph<IImpetusNode, Self>)this.graph).addNode(output);
        if (newToUs || result) {
            ((INode<Graph, IImpetusNode>)this).onConnected(output);
        }
        if (newToThem || result) {
            ((INode<Graph, ImpetusNode>)output).onConnected(this);
        }
        return result;
    }
    
    public boolean removeInput(final IImpetusNode input) {
        final boolean removedUs = input.removeOutputLocation(this.loc);
        final boolean removedThem = this.inputs.remove(input.getLocation());
        if (removedUs) {
            ((INode<Graph, IImpetusNode>)this).onDisconnected(input);
        }
        if (removedThem) {
            ((INode<Graph, ImpetusNode>)input).onDisconnected(this);
        }
        return removedThem;
    }
    
    public boolean removeOutput(final IImpetusNode output) {
        final boolean removedUs = output.removeInputLocation(this.loc);
        final boolean removedThem = this.outputs.remove(output.getLocation());
        if (removedUs) {
            ((INode<Graph, IImpetusNode>)this).onDisconnected(output);
        }
        if (removedThem) {
            ((INode<Graph, ImpetusNode>)output).onDisconnected(this);
        }
        return removedThem;
    }
    
    @Override
    public boolean canConnectNodeAsInput(final IImpetusNode toConnect) {
        return true;
    }
    
    @Override
    public boolean canConnectNodeAsOutput(final IImpetusNode toConnect) {
        return true;
    }
    
    @Override
    public boolean canRemoveNodeAsInput(final IImpetusNode toRemove) {
        return true;
    }
    
    @Override
    public boolean canRemoveNodeAsOutput(final IImpetusNode toRemove) {
        return true;
    }
    
    @Override
    public double getMaxConnectDistance(final IImpetusNode toConnect) {
        return 8.0;
    }
    
    @Override
    public boolean addInputLocation(final DimensionalBlockPos toConnect) {
        if (this.inputs.size() == this.maxInputs && !this.inputs.contains(toConnect)) {
            throw new IndexOutOfBoundsException("Exceeded maximum amount of inputs for node (" + this.inputs.size() + ")");
        }
        return this.inputs.add(toConnect);
    }
    
    @Override
    public boolean addOutputLocation(final DimensionalBlockPos toConnect) {
        if (this.outputs.size() == this.maxOutputs && !this.outputs.contains(toConnect)) {
            throw new IndexOutOfBoundsException("Exceeded maximum amount of outputs for node (" + this.outputs.size() + ")");
        }
        return this.outputs.add(toConnect);
    }
    
    @Override
    public boolean removeInputLocation(final DimensionalBlockPos toRemove) {
        return this.inputs.remove(toRemove);
    }
    
    @Override
    public boolean removeOutputLocation(final DimensionalBlockPos toRemove) {
        return this.outputs.remove(toRemove);
    }
    
    @Override
    public Set<DimensionalBlockPos> getInputLocations() {
        return this.inputs;
    }
    
    @Override
    public Set<DimensionalBlockPos> getOutputLocations() {
        return this.outputs;
    }
    
    public Set<IImpetusNode> getInputs() {
        return this.inputs.stream().map(loc -> this.graph.findNodeByPosition(loc)).filter(Objects::nonNull).collect((Collector<? super Object, ?, Set<IImpetusNode>>)Collectors.toSet());
    }
    
    public Set<IImpetusNode> getOutputs() {
        return this.outputs.stream().map(loc -> this.graph.findNodeByPosition(loc)).filter(Objects::nonNull).collect((Collector<? super Object, ?, Set<IImpetusNode>>)Collectors.toSet());
    }
    
    @Override
    public DimensionalBlockPos getLocation() {
        return this.loc;
    }
    
    @Override
    public void setLocation(final DimensionalBlockPos location) {
        if (!this.loc.isInvalid()) {
            ((IGraph<ImpetusNode, Self>)this.graph).removeNode(this);
        }
        this.loc = location;
        ((IGraph<ImpetusNode, Self>)this.graph).addNode(this);
    }
    
    @Override
    public Vec3d getBeamEndpoint() {
        return new Vec3d(this.loc.getPos().func_177958_n() + 0.5, this.loc.getPos().func_177956_o() + 0.5, this.loc.getPos().func_177952_p() + 0.5);
    }
    
    @Override
    public boolean shouldPhysicalBeamLinkTo(final IImpetusNode other) {
        return true;
    }
    
    @Override
    public boolean shouldEnforceBeamLimitsWith(final IImpetusNode other) {
        return true;
    }
    
    @Override
    public void unload() {
        ((IGraph<ImpetusNode, Self>)this.graph).removeNode(this);
    }
    
    @Override
    public void destroy() {
        for (final IImpetusNode node : ((IGraph<ImpetusNode, Self>)this.graph).getInputs(this)) {
            this.removeInput(node);
        }
        for (final IImpetusNode node : ((IGraph<ImpetusNode, Self>)this.graph).getOutputs(this)) {
            this.removeOutput(node);
        }
        this.unload();
    }
    
    protected void initServer() {
        for (final DimensionalBlockPos pos : this.inputs) {
            final World world = (World)DimensionManager.getWorld(pos.getDimension());
            if (world != null && world.field_73011_w.getDimension() == pos.getDimension() && world.func_175667_e(pos.getPos())) {
                final TileEntity te = world.func_175625_s(pos.getPos());
                if (te == null) {
                    continue;
                }
                final IImpetusNode possible = (IImpetusNode)te.getCapability((Capability)CapabilityImpetusNode.IMPETUS_NODE, (EnumFacing)null);
                if (possible == null) {
                    continue;
                }
                this.addInput(possible);
            }
        }
        for (final DimensionalBlockPos pos : this.outputs) {
            final World world = (World)DimensionManager.getWorld(pos.getDimension());
            if (world != null && world.field_73011_w.getDimension() == pos.getDimension() && world.func_175667_e(pos.getPos())) {
                final TileEntity te = world.func_175625_s(pos.getPos());
                if (te == null) {
                    continue;
                }
                final IImpetusNode possible = (IImpetusNode)te.getCapability((Capability)CapabilityImpetusNode.IMPETUS_NODE, (EnumFacing)null);
                if (possible == null) {
                    continue;
                }
                this.addOutput(possible);
            }
        }
    }
    
    protected void initClient(final World world) {
        for (final DimensionalBlockPos pos : this.inputs) {
            if (world.field_73011_w.getDimension() == pos.getDimension() && world.func_175667_e(pos.getPos())) {
                final TileEntity te = world.func_175625_s(pos.getPos());
                if (te == null) {
                    continue;
                }
                final IImpetusNode possible = (IImpetusNode)te.getCapability((Capability)CapabilityImpetusNode.IMPETUS_NODE, (EnumFacing)null);
                if (possible == null) {
                    continue;
                }
                this.addInput(possible);
            }
        }
        for (final DimensionalBlockPos pos : this.outputs) {
            if (world.field_73011_w.getDimension() == pos.getDimension() && world.func_175667_e(pos.getPos())) {
                final TileEntity te = world.func_175625_s(pos.getPos());
                if (te == null) {
                    continue;
                }
                final IImpetusNode possible = (IImpetusNode)te.getCapability((Capability)CapabilityImpetusNode.IMPETUS_NODE, (EnumFacing)null);
                if (possible == null) {
                    continue;
                }
                this.addOutput(possible);
            }
        }
    }
    
    @Override
    public void init(final World world) {
        if (!world.field_72995_K) {
            this.initServer();
        }
        else {
            this.initClient(world);
        }
    }
    
    @Override
    public NBTTagCompound getSyncNBT() {
        return this.serializeNBT();
    }
    
    @Override
    public void readSyncNBT(final NBTTagCompound tag) {
        this.deserializeNBT(tag);
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        NBTTagList list = nbt.func_150295_c("inputs", 11);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            this.inputs.add(new DimensionalBlockPos(list.func_150306_c(i)));
        }
        list = nbt.func_150295_c("outputs", 11);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            this.outputs.add(new DimensionalBlockPos(list.func_150306_c(i)));
        }
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        final NBTTagList inputs = new NBTTagList();
        for (final DimensionalBlockPos pos : this.inputs) {
            inputs.func_74742_a((NBTBase)new NBTTagIntArray(pos.toArray()));
        }
        final NBTTagList outputs = new NBTTagList();
        for (final DimensionalBlockPos pos2 : this.outputs) {
            outputs.func_74742_a((NBTBase)new NBTTagIntArray(pos2.toArray()));
        }
        tag.func_74782_a("inputs", (NBTBase)inputs);
        tag.func_74782_a("outputs", (NBTBase)outputs);
        return tag;
    }
}
