// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile.routing;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.routing.IMasterRoutingNode;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ITickable;
import WayofTime.bloodmagic.routing.IItemRoutingNode;
import WayofTime.bloodmagic.routing.IRoutingNode;
import WayofTime.bloodmagic.tile.TileInventory;

public class TileRoutingNode extends TileInventory implements IRoutingNode, IItemRoutingNode, ITickable
{
    private int currentInput;
    private BlockPos masterPos;
    private List<BlockPos> connectionList;
    
    public TileRoutingNode(final int size, final String name) {
        super(size, name);
        this.masterPos = BlockPos.field_177992_a;
        this.connectionList = new LinkedList<BlockPos>();
    }
    
    public void func_73660_a() {
        if (!this.func_145831_w().field_72995_K) {
            this.currentInput = this.func_145831_w().func_175687_A(this.field_174879_c);
        }
    }
    
    @Override
    public NBTTagCompound serialize(final NBTTagCompound tag) {
        super.serialize(tag);
        final NBTTagCompound masterTag = new NBTTagCompound();
        masterTag.func_74768_a("xCoord", this.masterPos.func_177958_n());
        masterTag.func_74768_a("yCoord", this.masterPos.func_177956_o());
        masterTag.func_74768_a("zCoord", this.masterPos.func_177952_p());
        tag.func_74782_a("master", (NBTBase)masterTag);
        final NBTTagList tags = new NBTTagList();
        for (final BlockPos pos : this.connectionList) {
            final NBTTagCompound posTag = new NBTTagCompound();
            posTag.func_74768_a("xCoord", pos.func_177958_n());
            posTag.func_74768_a("yCoord", pos.func_177956_o());
            posTag.func_74768_a("zCoord", pos.func_177952_p());
            tags.func_74742_a((NBTBase)posTag);
        }
        tag.func_74782_a("connections", (NBTBase)tags);
        return tag;
    }
    
    @Override
    public void deserialize(final NBTTagCompound tag) {
        super.deserialize(tag);
        this.connectionList.clear();
        final NBTTagCompound masterTag = tag.func_74775_l("master");
        this.masterPos = new BlockPos(masterTag.func_74762_e("xCoord"), masterTag.func_74762_e("yCoord"), masterTag.func_74762_e("zCoord"));
        final NBTTagList tags = tag.func_150295_c("connections", 10);
        for (int i = 0; i < tags.func_74745_c(); ++i) {
            final NBTTagCompound blockTag = tags.func_150305_b(i);
            final BlockPos newPos = new BlockPos(blockTag.func_74762_e("xCoord"), blockTag.func_74762_e("yCoord"), blockTag.func_74762_e("zCoord"));
            this.connectionList.add(newPos);
        }
    }
    
    @Override
    public void removeAllConnections() {
        final TileEntity testTile = this.func_145831_w().func_175625_s(this.getMasterPos());
        if (testTile instanceof IMasterRoutingNode) {
            ((IMasterRoutingNode)testTile).removeConnection(this.field_174879_c);
        }
        for (final BlockPos testPos : this.connectionList) {
            final TileEntity tile = this.func_145831_w().func_175625_s(testPos);
            if (tile instanceof IRoutingNode) {
                ((IRoutingNode)tile).removeConnection(this.field_174879_c);
                this.func_145831_w().func_184138_a(this.func_174877_v(), this.func_145831_w().func_180495_p(testPos), this.func_145831_w().func_180495_p(testPos), 3);
            }
        }
        this.connectionList.clear();
    }
    
    @Override
    public void connectMasterToRemainingNode(final World world, final List<BlockPos> alreadyChecked, final IMasterRoutingNode master) {
        this.masterPos = master.getBlockPos();
        final List<BlockPos> connectedList = this.getConnected();
        for (final BlockPos testPos : connectedList) {
            if (alreadyChecked.contains(testPos)) {
                continue;
            }
            alreadyChecked.add(testPos);
            final TileEntity tile = world.func_175625_s(testPos);
            if (!(tile instanceof IRoutingNode)) {
                continue;
            }
            final IRoutingNode node = (IRoutingNode)tile;
            if (!node.getMasterPos().equals((Object)BlockPos.field_177992_a)) {
                continue;
            }
            master.addNodeToList(node);
            node.connectMasterToRemainingNode(world, alreadyChecked, master);
        }
        master.addConnections(this.getBlockPos(), connectedList);
    }
    
    @Override
    public BlockPos getBlockPos() {
        return this.func_174877_v();
    }
    
    @Override
    public List<BlockPos> getConnected() {
        return this.connectionList;
    }
    
    @Override
    public BlockPos getMasterPos() {
        return this.masterPos;
    }
    
    @Override
    public boolean isMaster(final IMasterRoutingNode master) {
        final BlockPos checkPos = master.getBlockPos();
        return checkPos.equals((Object)this.getMasterPos());
    }
    
    @Override
    public boolean isConnectionEnabled(final BlockPos testPos) {
        return this.currentInput <= 0;
    }
    
    @Override
    public void addConnection(final BlockPos pos1) {
        if (!this.connectionList.contains(pos1)) {
            this.func_145831_w().func_184138_a(this.func_174877_v(), this.func_145831_w().func_180495_p(this.func_174877_v()), this.func_145831_w().func_180495_p(this.func_174877_v()), 3);
            this.connectionList.add(pos1);
        }
    }
    
    @Override
    public void removeConnection(final BlockPos pos1) {
        if (this.connectionList.contains(pos1)) {
            this.connectionList.remove(pos1);
            this.func_145831_w().func_184138_a(this.func_174877_v(), this.func_145831_w().func_180495_p(this.func_174877_v()), this.func_145831_w().func_180495_p(this.func_174877_v()), 3);
        }
        if (pos1.equals((Object)this.masterPos)) {
            this.masterPos = BlockPos.field_177992_a;
        }
    }
    
    @Override
    public boolean isInventoryConnectedToSide(final EnumFacing side) {
        return false;
    }
    
    @Override
    public int getPriority(final EnumFacing side) {
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    public double func_145833_n() {
        return 10000.0;
    }
}
