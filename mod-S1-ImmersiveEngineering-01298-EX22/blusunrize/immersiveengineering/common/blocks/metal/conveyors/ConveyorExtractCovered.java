// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal.conveyors;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import com.google.common.collect.Lists;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.item.ItemStack;

public class ConveyorExtractCovered extends ConveyorExtract
{
    public ItemStack cover;
    static final AxisAlignedBB topBox;
    
    public ConveyorExtractCovered(final EnumFacing conveyorDir) {
        super(conveyorDir);
        this.cover = ItemStack.field_190927_a;
    }
    
    @Override
    public void onEntityCollision(final TileEntity tile, final Entity entity, final EnumFacing facing) {
        super.onEntityCollision(tile, entity, facing);
        if (entity instanceof EntityItem) {
            ((EntityItem)entity).func_174867_a(10);
        }
    }
    
    @Override
    public void onItemDeployed(final TileEntity tile, final EntityItem entity, final EnumFacing facing) {
        entity.func_174867_a(10);
        ConveyorHandler.applyMagnetSupression((Entity)entity, (ConveyorHandler.IConveyorTile)tile);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<BakedQuad> modifyQuads(List<BakedQuad> baseModel, @Nullable final TileEntity tile, final EnumFacing facing) {
        baseModel = super.modifyQuads(baseModel, tile, facing);
        ConveyorCovered.addCoverToQuads(baseModel, tile, facing, () -> this.cover, ConveyorHandler.ConveyorDirection.HORIZONTAL, new boolean[] { tile == null || this.renderWall(tile, facing, 0), tile == null || this.renderWall(tile, facing, 1) });
        return baseModel;
    }
    
    @Override
    public String getModelCacheKey(final TileEntity tile, final EnumFacing facing) {
        String key = super.getModelCacheKey(tile, facing);
        if (!this.cover.func_190926_b()) {
            key = key + "s" + this.cover.func_77973_b().getRegistryName() + this.cover.func_77960_j();
        }
        return key;
    }
    
    @Override
    public boolean playerInteraction(final TileEntity tile, final EntityPlayer player, final EnumHand hand, final ItemStack heldItem, final float hitX, final float hitY, final float hitZ, final EnumFacing side) {
        return super.playerInteraction(tile, player, hand, heldItem, hitX, hitY, hitZ, side) || ConveyorCovered.handleCoverInteraction(tile, player, hand, heldItem, () -> this.cover, itemStack -> this.cover = itemStack);
    }
    
    @Override
    public List<AxisAlignedBB> getColisionBoxes(final TileEntity tile, final EnumFacing facing) {
        final List<AxisAlignedBB> list = Lists.newArrayList((Object[])new AxisAlignedBB[] { ConveyorExtractCovered.conveyorBounds });
        list.add(ConveyorExtractCovered.topBox);
        return list;
    }
    
    @Override
    public List<AxisAlignedBB> getSelectionBoxes(final TileEntity tile, final EnumFacing facing) {
        return Lists.newArrayList((Object[])new AxisAlignedBB[] { Block.field_185505_j });
    }
    
    @Override
    public NBTTagCompound writeConveyorNBT() {
        final NBTTagCompound nbt = super.writeConveyorNBT();
        if (this.cover != null) {
            nbt.func_74782_a("cover", (NBTBase)this.cover.func_77955_b(new NBTTagCompound()));
        }
        return nbt;
    }
    
    @Override
    public void readConveyorNBT(final NBTTagCompound nbt) {
        super.readConveyorNBT(nbt);
        this.cover = new ItemStack(nbt.func_74775_l("cover"));
    }
    
    static {
        topBox = new AxisAlignedBB(0.0, 0.75, 0.0, 1.0, 1.0, 1.0);
    }
}
