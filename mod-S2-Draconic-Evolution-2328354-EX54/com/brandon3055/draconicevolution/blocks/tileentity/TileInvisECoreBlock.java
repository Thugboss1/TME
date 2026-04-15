// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import net.minecraft.util.EnumActionResult;
import java.util.Collections;
import net.minecraft.network.NetworkManager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import com.brandon3055.draconicevolution.blocks.ParticleGenerator;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.Vec3I;
import com.brandon3055.brandonscore.lib.datamanager.ManagedVec3I;
import com.brandon3055.draconicevolution.integration.funkylocomotion.IMovableStructure;
import com.brandon3055.brandonscore.blocks.TileBCBase;

public class TileInvisECoreBlock extends TileBCBase implements IMultiBlockPart, IMovableStructure
{
    public final ManagedVec3I coreOffset;
    public String blockName;
    
    public TileInvisECoreBlock() {
        this.coreOffset = (ManagedVec3I)this.register("coreOffset", (IManagedData)new ManagedVec3I(new Vec3I(0, -1, 0))).syncViaContainer().saveToTile().trigerUpdate().finish();
        this.blockName = "";
    }
    
    public boolean isStructureValid() {
        return this.getController() != null && this.getController().isStructureValid();
    }
    
    public IMultiBlockPart getController() {
        final TileEntity tile = this.field_145850_b.func_175625_s(this.getCorePos());
        if (tile instanceof IMultiBlockPart) {
            return (IMultiBlockPart)tile;
        }
        this.revert();
        return null;
    }
    
    public boolean validateStructure() {
        final IMultiBlockPart master = this.getController();
        if (master == null) {
            this.revert();
            return false;
        }
        return master.validateStructure();
    }
    
    public boolean onTileClicked(final EntityPlayer player, final IBlockState state) {
        final IMultiBlockPart controller = this.getController();
        if (controller instanceof TileEnergyCoreStabilizer) {
            ((TileEnergyCoreStabilizer)controller).onTileClicked(this.field_145850_b, this.field_174879_c, state, player);
        }
        else if (controller instanceof TileEnergyStorageCore) {
            ((TileEnergyStorageCore)controller).onStructureClicked(this.field_145850_b, this.field_174879_c, state, player);
        }
        else if (controller instanceof TileEnergyPylon) {
            ((TileEnergyPylon)controller).isOutputMode.value = !((TileEnergyPylon)controller).isOutputMode.value;
        }
        return true;
    }
    
    public void revert() {
        if (this.blockName.equals("draconicevolution:particle_generator")) {
            this.field_145850_b.func_175656_a(this.field_174879_c, DEFeatures.particleGenerator.func_176223_P().func_177226_a((IProperty)ParticleGenerator.TYPE, (Comparable)"stabilizer"));
            return;
        }
        final Block block = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation(this.blockName));
        if (block != Blocks.field_150350_a) {
            this.field_145850_b.func_175656_a(this.field_174879_c, block.func_176223_P());
        }
        else {
            this.field_145850_b.func_175698_g(this.field_174879_c);
        }
    }
    
    public void setController(final IMultiBlockPart controller) {
        this.coreOffset.vec = new Vec3I(this.field_174879_c.func_177973_b((Vec3i)((TileEntity)controller).func_174877_v()));
    }
    
    private BlockPos getCorePos() {
        return this.field_174879_c.func_177982_a(-this.coreOffset.vec.x, -this.coreOffset.vec.y, -this.coreOffset.vec.z);
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74778_a("BlockName", this.blockName);
        this.coreOffset.toNBT(compound);
        return new SPacketUpdateTileEntity(this.field_174879_c, 0, compound);
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.blockName = pkt.func_148857_g().func_74779_i("BlockName");
        this.coreOffset.fromNBT(pkt.func_148857_g());
    }
    
    public void writeExtraNBT(final NBTTagCompound compound) {
        compound.func_74778_a("BlockName", this.blockName);
    }
    
    public void readExtraNBT(final NBTTagCompound compound) {
        this.blockName = compound.func_74779_i("BlockName");
    }
    
    public Iterable<BlockPos> getBlocksForFrameMove() {
        final IMultiBlockPart controller = this.getController();
        if (controller instanceof TileEnergyCoreStabilizer) {
            return ((TileEnergyCoreStabilizer)controller).getBlocksForFrameMove();
        }
        return (Iterable<BlockPos>)Collections.emptyList();
    }
    
    public EnumActionResult canMove() {
        final IMultiBlockPart controller = this.getController();
        if (controller instanceof TileEnergyCoreStabilizer) {
            return ((TileEnergyCoreStabilizer)controller).canMove();
        }
        if (this.blockName.equals("draconicevolution:particle_generator")) {
            return EnumActionResult.FAIL;
        }
        return EnumActionResult.SUCCESS;
    }
}
