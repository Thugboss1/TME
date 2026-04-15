// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.attachments.retriever;

import cofh.thermaldynamics.duct.tiles.DuctUnit;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import codechicken.lib.vec.Translation;
import codechicken.lib.vec.uv.IconTransformation;
import cofh.thermaldynamics.init.TDTextures;
import codechicken.lib.render.pipeline.IVertexOperation;
import cofh.thermaldynamics.render.RenderDuct;
import net.minecraft.tileentity.TileEntity;
import codechicken.lib.vec.Vector3;
import codechicken.lib.render.CCRenderState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.Item;
import cofh.thermaldynamics.init.TDItems;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import cofh.thermaldynamics.duct.Attachment;
import java.util.Iterator;
import cofh.thermaldynamics.duct.fluid.FluidTankGrid;
import cofh.thermaldynamics.duct.fluid.DuctUnitFluid;
import cofh.thermaldynamics.duct.fluid.GridFluid;
import cofh.thermaldynamics.duct.AttachmentRegistry;
import net.minecraft.util.ResourceLocation;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import cofh.thermaldynamics.duct.attachments.servo.ServoFluid;

public class RetrieverFluid extends ServoFluid
{
    public RetrieverFluid(final TileGrid tile, final byte side) {
        super(tile, side);
    }
    
    public RetrieverFluid(final TileGrid tile, final byte side, final int type) {
        super(tile, side, type);
    }
    
    @Override
    public boolean canSend() {
        return false;
    }
    
    @Override
    public ResourceLocation getId() {
        return AttachmentRegistry.RETRIEVER_FLUID;
    }
    
    @Override
    public void tick(final int pass) {
        final GridFluid grid = ((DuctUnit<T, GridFluid, C>)this.fluidDuct).getGrid();
        if (pass != 1 || grid == null || !this.isPowered || !this.isValidInput) {
            return;
        }
        final FluidTankGrid ductGridTank = grid.myTank;
        int maxInput = (int)Math.ceil(ductGridTank.fluidThroughput * RetrieverFluid.throttle[this.type]);
        if (ductGridTank.getFluid() != null && !this.fluidPassesFiltering(ductGridTank.getFluid())) {
            return;
        }
        final Iterator<?> iterator = grid.nodeSet.iterator();
        while (iterator.hasNext() && maxInput > 0) {
            final DuctUnitFluid fluidDuct = (DuctUnitFluid)iterator.next();
            for (int k = 0; k < 6 && maxInput > 0; ++k) {
                final int i = (k + fluidDuct.internalSideCounter) % 6;
                final DuctUnitFluid.Cache cache = ((DuctUnitFluid.Cache[])fluidDuct.tileCache)[i];
                if (cache != null) {
                    if (fluidDuct.isOutput(i) || fluidDuct.isInput(i)) {
                        final Attachment attachment = fluidDuct.parent.getAttachment(this.side);
                        if (attachment == null || attachment.canSend()) {
                            final IFluidHandler handler = cache.getHandler(this.side ^ 0x1);
                            if (handler != null) {
                                final int input = ductGridTank.fill(handler.drain(maxInput, false), false);
                                if (input != 0) {
                                    FluidStack fluid = handler.drain(input, false);
                                    if (fluid != null && fluid.amount > 0 && this.fluidPassesFiltering(fluid) && handler.getTankProperties()[0].canDrainFluidType(fluid)) {
                                        fluid = handler.drain(input, true);
                                        maxInput -= ductGridTank.fill(fluid, true);
                                        if (((DuctUnit<T, GridFluid, C>)this.fluidDuct).getGrid().toDistribute > 0 && ((DuctUnit<T, GridFluid, C>)this.fluidDuct).getGrid().myTank.getFluid() != null) {
                                            final GridFluid otherGrid = ((DuctUnit<T, GridFluid, C>)fluidDuct).getGrid();
                                            if (otherGrid != null) {
                                                this.fluidDuct.transfer(this.side, Math.min(otherGrid.myTank.getFluid().amount, otherGrid.toDistribute), false, otherGrid.myTank.getFluid(), true);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public ItemStack getPickBlock() {
        return new ItemStack((Item)TDItems.itemRetriever, 1, this.type);
    }
    
    @Override
    public String getName() {
        return "item.thermaldynamics.retriever." + this.type + ".name";
    }
    
    @Override
    public boolean allowDuctConnection() {
        return true;
    }
    
    @Override
    public boolean render(final IBlockAccess world, final BlockRenderLayer layer, final CCRenderState ccRenderState) {
        if (layer != BlockRenderLayer.CUTOUT) {
            return false;
        }
        final Translation trans = Vector3.fromTileCenter((TileEntity)this.baseTile).translation();
        RenderDuct.modelConnection[this.isPowered ? 1 : 2][this.side].render(ccRenderState, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)new IconTransformation(TDTextures.RETRIEVER_BASE[this.stuffed][this.type]) });
        return true;
    }
    
    @Override
    public void writePortableData(final EntityPlayer player, final NBTTagCompound tag) {
        super.writePortableData(player, tag);
        tag.func_74778_a("DisplayType", "item.thermaldynamics.retriever.0.name");
    }
}
