// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.attachments.filter;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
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
import cofh.thermaldynamics.duct.tiles.TileGrid;
import cofh.thermaldynamics.duct.attachments.ConnectionBase;

public abstract class FilterBase extends ConnectionBase
{
    public FilterBase(final TileGrid tile, final byte side) {
        super(tile, side);
    }
    
    public FilterBase(final TileGrid tile, final byte side, final int type) {
        super(tile, side, type);
    }
    
    @Override
    public boolean isFilter() {
        return true;
    }
    
    @Override
    public boolean isServo() {
        return false;
    }
    
    @Override
    public boolean canSend() {
        return true;
    }
    
    @Override
    public String getName() {
        return "item.thermaldynamics.filter." + this.type + ".name";
    }
    
    @Override
    public ItemStack getPickBlock() {
        return new ItemStack((Item)TDItems.itemFilter, 1, this.type);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean render(final IBlockAccess world, final BlockRenderLayer layer, final CCRenderState ccRenderState) {
        if (layer != BlockRenderLayer.CUTOUT) {
            return false;
        }
        final Translation trans = Vector3.fromTileCenter((TileEntity)this.baseTile).translation();
        RenderDuct.modelConnection[this.stuffed ? 2 : 1][this.side].render(ccRenderState, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)new IconTransformation(TDTextures.FILTER_BASE[this.type]) });
        return true;
    }
    
    @Override
    public void writePortableData(final EntityPlayer player, final NBTTagCompound tag) {
        super.writePortableData(player, tag);
        tag.func_74778_a("DisplayType", "item.thermaldynamics.filter.0.name");
    }
}
