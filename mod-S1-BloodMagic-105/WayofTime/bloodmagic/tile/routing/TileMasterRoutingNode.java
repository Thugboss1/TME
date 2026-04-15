// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile.routing;

import net.minecraft.world.World;
import WayofTime.bloodmagic.routing.NodeHelper;
import WayofTime.bloodmagic.routing.IRoutingNode;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import java.util.Map;
import WayofTime.bloodmagic.demonAura.WorldDemonWillHandler;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import WayofTime.bloodmagic.routing.IInputFluidRoutingNode;
import WayofTime.bloodmagic.routing.IInputItemRoutingNode;
import WayofTime.bloodmagic.routing.IOutputFluidRoutingNode;
import net.minecraft.util.EnumFacing;
import WayofTime.bloodmagic.routing.IOutputItemRoutingNode;
import WayofTime.bloodmagic.routing.IFluidFilter;
import WayofTime.bloodmagic.routing.IItemFilter;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import java.util.TreeMap;
import net.minecraft.util.ITickable;
import WayofTime.bloodmagic.routing.IMasterRoutingNode;
import WayofTime.bloodmagic.tile.TileInventory;

public class TileMasterRoutingNode extends TileInventory implements IMasterRoutingNode, ITickable
{
    public static final int tickRate = 20;
    private int currentInput;
    private TreeMap<BlockPos, List<BlockPos>> connectionMap;
    private List<BlockPos> generalNodeList;
    private List<BlockPos> outputNodeList;
    private List<BlockPos> inputNodeList;
    
    public TileMasterRoutingNode() {
        super(0, "masterRoutingNode");
        this.connectionMap = new TreeMap<BlockPos, List<BlockPos>>();
        this.generalNodeList = new LinkedList<BlockPos>();
        this.outputNodeList = new LinkedList<BlockPos>();
        this.inputNodeList = new LinkedList<BlockPos>();
    }
    
    public void func_73660_a() {
        if (!this.func_145831_w().field_72995_K) {
            this.currentInput = this.func_145831_w().func_175676_y(this.field_174879_c);
        }
        if (this.func_145831_w().field_72995_K || this.func_145831_w().func_82737_E() % 20L != 0L) {
            return;
        }
        final Map<Integer, List<IItemFilter>> outputMap = new TreeMap<Integer, List<IItemFilter>>();
        final Map<Integer, List<IFluidFilter>> outputFluidMap = new TreeMap<Integer, List<IFluidFilter>>();
        for (final BlockPos outputPos : this.outputNodeList) {
            final TileEntity outputTile = this.func_145831_w().func_175625_s(outputPos);
            if (this.isConnected(new LinkedList<BlockPos>(), outputPos)) {
                if (outputTile instanceof IOutputItemRoutingNode) {
                    final IOutputItemRoutingNode outputNode = (IOutputItemRoutingNode)outputTile;
                    for (final EnumFacing facing : EnumFacing.field_82609_l) {
                        if (outputNode.isInventoryConnectedToSide(facing)) {
                            if (outputNode.isOutput(facing)) {
                                final IItemFilter filter = outputNode.getOutputFilterForSide(facing);
                                if (filter != null) {
                                    final int priority = outputNode.getPriority(facing);
                                    if (outputMap.containsKey(priority)) {
                                        outputMap.get(priority).add(filter);
                                    }
                                    else {
                                        final List<IItemFilter> filterList = new LinkedList<IItemFilter>();
                                        filterList.add(filter);
                                        outputMap.put(priority, filterList);
                                    }
                                }
                            }
                        }
                    }
                }
                if (!(outputTile instanceof IOutputFluidRoutingNode)) {
                    continue;
                }
                final IOutputFluidRoutingNode outputNode2 = (IOutputFluidRoutingNode)outputTile;
                for (final EnumFacing facing : EnumFacing.field_82609_l) {
                    if (outputNode2.isTankConnectedToSide(facing)) {
                        if (outputNode2.isFluidOutput(facing)) {
                            final IFluidFilter filter2 = outputNode2.getOutputFluidFilterForSide(facing);
                            if (filter2 != null) {
                                final int priority = outputNode2.getPriority(facing);
                                if (outputFluidMap.containsKey(priority)) {
                                    outputFluidMap.get(priority).add(filter2);
                                }
                                else {
                                    final List<IFluidFilter> filterList2 = new LinkedList<IFluidFilter>();
                                    filterList2.add(filter2);
                                    outputFluidMap.put(priority, filterList2);
                                }
                            }
                        }
                    }
                }
            }
        }
        final Map<Integer, List<IItemFilter>> inputMap = new TreeMap<Integer, List<IItemFilter>>();
        final Map<Integer, List<IFluidFilter>> inputFluidMap = new TreeMap<Integer, List<IFluidFilter>>();
        for (final BlockPos inputPos : this.inputNodeList) {
            final TileEntity inputTile = this.func_145831_w().func_175625_s(inputPos);
            if (this.isConnected(new LinkedList<BlockPos>(), inputPos)) {
                if (inputTile instanceof IInputItemRoutingNode) {
                    final IInputItemRoutingNode inputNode = (IInputItemRoutingNode)inputTile;
                    for (final EnumFacing facing2 : EnumFacing.field_82609_l) {
                        if (inputNode.isInventoryConnectedToSide(facing2)) {
                            if (inputNode.isInput(facing2)) {
                                final IItemFilter filter3 = inputNode.getInputFilterForSide(facing2);
                                if (filter3 != null) {
                                    final int priority2 = inputNode.getPriority(facing2);
                                    if (inputMap.containsKey(priority2)) {
                                        inputMap.get(priority2).add(filter3);
                                    }
                                    else {
                                        final List<IItemFilter> filterList3 = new LinkedList<IItemFilter>();
                                        filterList3.add(filter3);
                                        inputMap.put(priority2, filterList3);
                                    }
                                }
                            }
                        }
                    }
                }
                if (!(inputTile instanceof IInputFluidRoutingNode)) {
                    continue;
                }
                final IInputFluidRoutingNode inputNode2 = (IInputFluidRoutingNode)inputTile;
                for (final EnumFacing facing2 : EnumFacing.field_82609_l) {
                    if (inputNode2.isTankConnectedToSide(facing2)) {
                        if (inputNode2.isFluidInput(facing2)) {
                            final IFluidFilter filter4 = inputNode2.getInputFluidFilterForSide(facing2);
                            if (filter4 != null) {
                                final int priority2 = inputNode2.getPriority(facing2);
                                if (inputFluidMap.containsKey(priority2)) {
                                    inputFluidMap.get(priority2).add(filter4);
                                }
                                else {
                                    final List<IFluidFilter> filterList4 = new LinkedList<IFluidFilter>();
                                    filterList4.add(filter4);
                                    inputFluidMap.put(priority2, filterList4);
                                }
                            }
                        }
                    }
                }
            }
        }
        int maxTransfer = this.getMaxTransferForDemonWill(WorldDemonWillHandler.getCurrentWill(this.func_145831_w(), this.field_174879_c, EnumDemonWillType.DEFAULT));
        int maxFluidTransfer = 1000;
        for (final Map.Entry<Integer, List<IItemFilter>> outputEntry : outputMap.entrySet()) {
            final List<IItemFilter> outputList = outputEntry.getValue();
            for (final IItemFilter outputFilter : outputList) {
                for (final Map.Entry<Integer, List<IItemFilter>> inputEntry : inputMap.entrySet()) {
                    final List<IItemFilter> inputList = inputEntry.getValue();
                    for (final IItemFilter inputFilter : inputList) {
                        maxTransfer -= inputFilter.transferThroughInputFilter(outputFilter, maxTransfer);
                        if (maxTransfer <= 0) {
                            return;
                        }
                    }
                }
            }
        }
        for (final Map.Entry<Integer, List<IFluidFilter>> outputEntry2 : outputFluidMap.entrySet()) {
            final List<IFluidFilter> outputList2 = outputEntry2.getValue();
            for (final IFluidFilter outputFilter2 : outputList2) {
                for (final Map.Entry<Integer, List<IFluidFilter>> inputEntry2 : inputFluidMap.entrySet()) {
                    final List<IFluidFilter> inputList2 = inputEntry2.getValue();
                    for (final IFluidFilter inputFilter2 : inputList2) {
                        maxFluidTransfer -= inputFilter2.transferThroughInputFilter(outputFilter2, maxFluidTransfer);
                        if (maxFluidTransfer <= 0) {
                            return;
                        }
                    }
                }
            }
        }
    }
    
    public int getMaxTransferForDemonWill(final double will) {
        return 64;
    }
    
    @Override
    public NBTTagCompound serialize(final NBTTagCompound tag) {
        super.serialize(tag);
        NBTTagList tags = new NBTTagList();
        for (final BlockPos pos : this.generalNodeList) {
            final NBTTagCompound posTag = new NBTTagCompound();
            posTag.func_74768_a("xCoord", pos.func_177958_n());
            posTag.func_74768_a("yCoord", pos.func_177956_o());
            posTag.func_74768_a("zCoord", pos.func_177952_p());
            tags.func_74742_a((NBTBase)posTag);
        }
        tag.func_74782_a("generalList", (NBTBase)tags);
        tags = new NBTTagList();
        for (final BlockPos pos : this.inputNodeList) {
            final NBTTagCompound posTag = new NBTTagCompound();
            posTag.func_74768_a("xCoord", pos.func_177958_n());
            posTag.func_74768_a("yCoord", pos.func_177956_o());
            posTag.func_74768_a("zCoord", pos.func_177952_p());
            tags.func_74742_a((NBTBase)posTag);
        }
        tag.func_74782_a("inputList", (NBTBase)tags);
        tags = new NBTTagList();
        for (final BlockPos pos : this.outputNodeList) {
            final NBTTagCompound posTag = new NBTTagCompound();
            posTag.func_74768_a("xCoord", pos.func_177958_n());
            posTag.func_74768_a("yCoord", pos.func_177956_o());
            posTag.func_74768_a("zCoord", pos.func_177952_p());
            tags.func_74742_a((NBTBase)posTag);
        }
        tag.func_74782_a("outputList", (NBTBase)tags);
        return tag;
    }
    
    @Override
    public void deserialize(final NBTTagCompound tag) {
        super.deserialize(tag);
        NBTTagList tags = tag.func_150295_c("generalList", 10);
        for (int i = 0; i < tags.func_74745_c(); ++i) {
            final NBTTagCompound blockTag = tags.func_150305_b(i);
            final BlockPos newPos = new BlockPos(blockTag.func_74762_e("xCoord"), blockTag.func_74762_e("yCoord"), blockTag.func_74762_e("zCoord"));
            this.generalNodeList.add(newPos);
        }
        tags = tag.func_150295_c("inputList", 10);
        for (int i = 0; i < tags.func_74745_c(); ++i) {
            final NBTTagCompound blockTag = tags.func_150305_b(i);
            final BlockPos newPos = new BlockPos(blockTag.func_74762_e("xCoord"), blockTag.func_74762_e("yCoord"), blockTag.func_74762_e("zCoord"));
            this.inputNodeList.add(newPos);
        }
        tags = tag.func_150295_c("outputList", 10);
        for (int i = 0; i < tags.func_74745_c(); ++i) {
            final NBTTagCompound blockTag = tags.func_150305_b(i);
            final BlockPos newPos = new BlockPos(blockTag.func_74762_e("xCoord"), blockTag.func_74762_e("yCoord"), blockTag.func_74762_e("zCoord"));
            this.outputNodeList.add(newPos);
        }
    }
    
    @Override
    public boolean isConnected(final List<BlockPos> path, final BlockPos nodePos) {
        final TileEntity tile = this.func_145831_w().func_175625_s(nodePos);
        if (!(tile instanceof IRoutingNode)) {
            return false;
        }
        final IRoutingNode node = (IRoutingNode)tile;
        final List<BlockPos> connectionList = node.getConnected();
        path.add(nodePos);
        for (final BlockPos testPos : connectionList) {
            if (path.contains(testPos)) {
                continue;
            }
            if (testPos.equals((Object)this.func_174877_v()) && node.isConnectionEnabled(testPos)) {
                return true;
            }
            if (NodeHelper.isNodeConnectionEnabled(this.func_145831_w(), node, testPos) && this.isConnected(path, testPos)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isConnectionEnabled(final BlockPos testPos) {
        return this.currentInput <= 0;
    }
    
    @Override
    public void addNodeToList(final IRoutingNode node) {
        final BlockPos newPos = node.getBlockPos();
        if (!this.generalNodeList.contains(newPos)) {
            this.generalNodeList.add(newPos);
        }
        if (node instanceof IInputItemRoutingNode && !this.inputNodeList.contains(newPos)) {
            this.inputNodeList.add(newPos);
        }
        if (node instanceof IOutputItemRoutingNode && !this.outputNodeList.contains(newPos)) {
            this.outputNodeList.add(newPos);
        }
    }
    
    @Override
    public void addConnections(final BlockPos pos, final List<BlockPos> connectionList) {
        for (final BlockPos testPos : connectionList) {
            this.addConnection(pos, testPos);
        }
    }
    
    @Override
    public void addConnection(final BlockPos pos1, final BlockPos pos2) {
        if (this.connectionMap.containsKey(pos1) && !this.connectionMap.get(pos1).contains(pos2)) {
            this.connectionMap.get(pos1).add(pos2);
        }
        else {
            final List<BlockPos> list = new LinkedList<BlockPos>();
            list.add(pos2);
            this.connectionMap.put(pos1, list);
        }
        if (this.connectionMap.containsKey(pos2) && !this.connectionMap.get(pos2).contains(pos1)) {
            this.connectionMap.get(pos2).add(pos1);
        }
        else {
            final List<BlockPos> list = new LinkedList<BlockPos>();
            list.add(pos1);
            this.connectionMap.put(pos2, list);
        }
    }
    
    @Override
    public void removeConnection(final BlockPos pos1, final BlockPos pos2) {
        if (this.connectionMap.containsKey(pos1)) {
            final List<BlockPos> posList = this.connectionMap.get(pos1);
            posList.remove(pos2);
            if (posList.isEmpty()) {
                this.connectionMap.remove(pos1);
            }
        }
        if (this.connectionMap.containsKey(pos2)) {
            final List<BlockPos> posList = this.connectionMap.get(pos2);
            posList.remove(pos1);
            if (posList.isEmpty()) {
                this.connectionMap.remove(pos2);
            }
        }
    }
    
    public void connectMasterToRemainingNode(final World world, final List<BlockPos> alreadyChecked, final IMasterRoutingNode master) {
    }
    
    public BlockPos getBlockPos() {
        return this.func_174877_v();
    }
    
    public List<BlockPos> getConnected() {
        return new LinkedList<BlockPos>();
    }
    
    public BlockPos getMasterPos() {
        return this.func_174877_v();
    }
    
    public boolean isMaster(final IMasterRoutingNode master) {
        return false;
    }
    
    public void addConnection(final BlockPos pos1) {
    }
    
    public void removeConnection(final BlockPos pos1) {
        this.generalNodeList.remove(pos1);
        this.inputNodeList.remove(pos1);
        this.outputNodeList.remove(pos1);
    }
    
    public void removeAllConnections() {
        final List<BlockPos> list = this.generalNodeList.subList(0, this.generalNodeList.size());
        final Iterator<BlockPos> itr = list.iterator();
        while (itr.hasNext()) {
            final BlockPos testPos = itr.next();
            final TileEntity tile = this.func_145831_w().func_175625_s(testPos);
            if (tile instanceof IRoutingNode) {
                ((IRoutingNode)tile).removeConnection(this.field_174879_c);
                this.func_145831_w().func_184138_a(this.func_174877_v(), this.func_145831_w().func_180495_p(testPos), this.func_145831_w().func_180495_p(testPos), 3);
            }
            itr.remove();
            this.inputNodeList.remove(testPos);
            this.outputNodeList.remove(testPos);
        }
    }
}
