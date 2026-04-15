// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.tiles;

import forestry.core.utils.NBTUtilForestry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.block.Block;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.core.owner.IOwnerHandler;
import forestry.api.genetics.IAllele;
import com.google.common.base.Preconditions;
import forestry.api.arboriculture.TreeManager;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTBase;
import forestry.arboriculture.genetics.Tree;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.owner.OwnerHandler;
import javax.annotation.Nullable;
import forestry.api.arboriculture.ITree;
import forestry.core.owner.IOwnedTile;
import forestry.core.network.IStreamable;
import net.minecraft.tileentity.TileEntity;

public abstract class TileTreeContainer extends TileEntity implements IStreamable, IOwnedTile
{
    @Nullable
    private ITree containedTree;
    private final OwnerHandler ownerHandler;
    
    public TileTreeContainer() {
        this.ownerHandler = new OwnerHandler();
    }
    
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        if (nbttagcompound.func_74764_b("ContainedTree")) {
            this.containedTree = new Tree(nbttagcompound.func_74775_l("ContainedTree"));
        }
        this.ownerHandler.readFromNBT(nbttagcompound);
    }
    
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        if (this.containedTree != null) {
            final NBTTagCompound subcompound = new NBTTagCompound();
            this.containedTree.writeToNBT(subcompound);
            nbttagcompound.func_74782_a("ContainedTree", (NBTBase)subcompound);
        }
        this.ownerHandler.writeToNBT(nbttagcompound);
        return nbttagcompound;
    }
    
    public void writeData(final PacketBufferForestry data) {
        String speciesUID = "";
        final ITree tree = this.getTree();
        if (tree != null) {
            speciesUID = tree.getIdent();
        }
        data.func_180714_a(speciesUID);
    }
    
    public void readData(final PacketBufferForestry data) {
        final String speciesUID = data.readString();
        final ITree tree = getTree(speciesUID);
        this.setTree(tree);
    }
    
    private static ITree getTree(final String speciesUID) {
        final IAllele[] treeTemplate = TreeManager.treeRoot.getTemplate(speciesUID);
        Preconditions.checkArgument(treeTemplate != null, "There is no tree template for speciesUID %s", (Object)speciesUID);
        return TreeManager.treeRoot.templateAsIndividual(treeTemplate);
    }
    
    public void setTree(final ITree tree) {
        this.containedTree = tree;
        if (this.field_145850_b != null && this.field_145850_b.field_72995_K) {
            this.field_145850_b.func_175704_b(this.func_174877_v(), this.func_174877_v());
        }
    }
    
    @Nullable
    public ITree getTree() {
        return this.containedTree;
    }
    
    public IOwnerHandler getOwnerHandler() {
        return this.ownerHandler;
    }
    
    public abstract void onBlockTick(final World p0, final BlockPos p1, final IBlockState p2, final Random p3);
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newSate) {
        return !Block.func_149680_a(oldState.func_177230_c(), newSate.func_177230_c());
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.func_174877_v(), 0, this.func_189517_E_());
    }
    
    @SideOnly(Side.CLIENT)
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        super.onDataPacket(net, pkt);
        final NBTTagCompound nbt = pkt.func_148857_g();
        this.handleUpdateTag(nbt);
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound tag = super.func_189517_E_();
        return NBTUtilForestry.writeStreamableToNbt(this, tag);
    }
    
    @SideOnly(Side.CLIENT)
    public void handleUpdateTag(final NBTTagCompound tag) {
        super.handleUpdateTag(tag);
        NBTUtilForestry.readStreamableFromNbt(this, tag);
    }
}
