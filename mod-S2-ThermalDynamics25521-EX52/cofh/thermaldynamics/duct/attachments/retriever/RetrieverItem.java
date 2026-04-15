// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.attachments.retriever;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraftforge.items.IItemHandler;
import cofh.thermaldynamics.duct.item.GridItem;
import cofh.thermaldynamics.multiblock.IGridTile;
import cofh.thermaldynamics.duct.item.TravelingItem;
import cofh.thermaldynamics.multiblock.IGridTileRoute;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermaldynamics.duct.item.DuctUnitItem;
import cofh.thermaldynamics.multiblock.Route;
import cofh.thermaldynamics.duct.Attachment;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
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
import cofh.thermaldynamics.duct.AttachmentRegistry;
import net.minecraft.util.ResourceLocation;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import cofh.thermaldynamics.duct.attachments.servo.ServoItem;

public class RetrieverItem extends ServoItem
{
    boolean baseTileHasOtherOutputs;
    
    public RetrieverItem(final TileGrid tile, final byte side) {
        super(tile, side);
        this.baseTileHasOtherOutputs = false;
    }
    
    public RetrieverItem(final TileGrid tile, final byte side, final int type) {
        super(tile, side, type);
        this.baseTileHasOtherOutputs = false;
    }
    
    @Override
    public boolean canSend() {
        return false;
    }
    
    @Override
    public String getInfo() {
        return "tab.thermaldynamics.retrieverItem";
    }
    
    @Override
    public ResourceLocation getId() {
        return AttachmentRegistry.RETRIEVER_ITEM;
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
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean render(final IBlockAccess world, final BlockRenderLayer layer, final CCRenderState ccRenderState) {
        if (layer != BlockRenderLayer.CUTOUT) {
            return false;
        }
        final Translation trans = Vector3.fromTileCenter((TileEntity)this.baseTile).translation();
        RenderDuct.modelConnection[this.isPowered ? 1 : 2][this.side].render(ccRenderState, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)new IconTransformation(TDTextures.RETRIEVER_BASE[this.stuffed][this.type]) });
        return true;
    }
    
    public void postNeighborChange() {
        this.baseTileHasOtherOutputs = false;
        for (int i = 0; i < 6; ++i) {
            final Attachment attachment = this.baseTile.getAttachment(this.side);
            if ((this.itemDuct.isOutput(this.side) || this.itemDuct.isInput(this.side)) && (attachment == null || attachment.canSend())) {
                this.baseTileHasOtherOutputs = true;
                break;
            }
        }
        super.postNeighborChange();
    }
    
    @Override
    public void handleItemSending() {
        final IItemHandler simulatedInv = this.getCachedInv();
        for (final Route route : this.routesWithInsertSideList) {
            final DuctUnitItem endPoint = (DuctUnitItem)route.endPoint;
            final int i = route.getLastSide();
            final Attachment attachment = endPoint.parent.getAttachment(i);
            if (attachment != null && !attachment.canSend()) {
                continue;
            }
            final DuctUnitItem.Cache cache = ((DuctUnitItem.Cache[])endPoint.tileCache)[i];
            if (cache == null || (!endPoint.isInput(i) && !endPoint.isOutput(i))) {
                continue;
            }
            if (!endPoint.parent.getConnectionType(i).allowTransfer) {
                continue;
            }
            final IItemHandler inv = cache.getItemHandler(i ^ 0x1);
            if (inv == null) {
                continue;
            }
            for (int slot = 0; slot < inv.getSlots(); ++slot) {
                ItemStack item = inv.getStackInSlot(slot);
                if (!item.func_190926_b()) {
                    item = this.limitOutput(ItemHelper.cloneStack(item, RetrieverItem.multiStack[this.type] ? item.func_77976_d() : item.func_190916_E()));
                    if (!item.func_190926_b()) {
                        if (this.filter.matchesFilter(item)) {
                            if (cache.filter.matchesFilter(item)) {
                                final ItemStack remainder = DuctUnitItem.simulateInsertItemStackIntoInventory(simulatedInv, item.func_77946_l(), this.side ^ 0x1, this.filter.getMaxStock());
                                if (!remainder.func_190926_b()) {
                                    item.func_190918_g(remainder.func_190916_E());
                                }
                                if (item.func_190916_E() > 0) {
                                    Route route2 = endPoint.getRoute(this.itemDuct);
                                    if (route2 != null) {
                                        final int maxStackSize = item.func_190916_E();
                                        item = inv.extractItem(slot, maxStackSize, false);
                                        if (!item.func_190926_b()) {
                                            route2 = route2.copy();
                                            route2.pathDirections.add(this.side);
                                            if (RetrieverItem.multiStack[this.type] && item.func_190916_E() < maxStackSize) {
                                                while (item.func_190916_E() < maxStackSize && slot < inv.getSlots()) {
                                                    if (ItemHelper.itemsEqualWithMetadata(inv.getStackInSlot(slot), item, true)) {
                                                        final ItemStack extract = inv.extractItem(slot, maxStackSize - item.func_190916_E(), false);
                                                        if (!extract.func_190926_b()) {
                                                            item.func_190917_f(extract.func_190916_E());
                                                        }
                                                    }
                                                    ++slot;
                                                }
                                            }
                                            endPoint.insertNewItem(new TravelingItem(item, endPoint, route2, (byte)(i ^ 0x1), this.getSpeed()));
                                            this.routesWithInsertSideList.advanceCursor();
                                            return;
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
    public void handleStuffedItems() {
        final Iterator<ItemStack> iterator = this.stuffedItems.iterator();
        while (iterator.hasNext()) {
            final ItemStack stuffedItem = iterator.next();
            if (!this.filter.matchesFilter(stuffedItem)) {
                continue;
            }
            stuffedItem.func_190920_e(this.itemDuct.insertIntoInventory(stuffedItem, this.side));
            if (stuffedItem.func_190916_E() > 0) {
                continue;
            }
            iterator.remove();
        }
        super.handleStuffedItems();
    }
    
    @Override
    public void writePortableData(final EntityPlayer player, final NBTTagCompound tag) {
        super.writePortableData(player, tag);
        tag.func_74778_a("DisplayType", "item.thermaldynamics.retriever.0.name");
    }
}
