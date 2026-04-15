// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import net.minecraft.block.Block;
import java.util.Optional;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.entity.EntityLivingBase;
import com.rwtema.extrautils2.backend.model.XUBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.BlockRenderLayer;
import com.rwtema.extrautils2.backend.model.MutableModel;
import com.rwtema.extrautils2.backend.model.Transforms;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import com.rwtema.extrautils2.render.IVertexBuffer;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import com.rwtema.extrautils2.tile.tesr.ITESRHook;
import com.rwtema.extrautils2.tile.XUTile;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.utils.MCTimer;
import net.minecraft.world.World;
import net.minecraft.util.EnumBlockRenderType;
import com.rwtema.extrautils2.compatibility.StackHelper;
import javax.annotation.Nonnull;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.entries.BlockEntry;

public abstract class XUBlockTESR extends XUBlock
{
    public XUBlockTESR() {
        BlockEntry.tileToBlocksMap.put((Object)XUTESRTile.class, (Object)this);
    }
    
    public XUBlockTESR(final Material materialIn) {
        super(materialIn);
        BlockEntry.tileToBlocksMap.put((Object)XUTESRTile.class, (Object)this);
    }
    
    @Override
    public boolean getHasSubtypes() {
        return true;
    }
    
    public abstract BoxModel getWorldModel(@Nullable final ItemStack p0, final IBlockState p1, final float p2);
    
    @Nonnull
    @Override
    public BoxModel getWorldModel(final IBlockAccess world, final BlockPos pos, @Nullable IBlockState state) {
        if (state == null) {
            state = world.func_180495_p(pos);
        }
        if (world == null) {
            return this.getWorldModel(null, state, 0.0f);
        }
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (!(tileEntity instanceof XUTESRTile)) {
            return this.getWorldModel(null, state, 0.0f);
        }
        final XUTESRTile tile = (XUTESRTile)tileEntity;
        return this.getWorldModel(tile.NBTStack.getRaw(), state, 0.0f);
    }
    
    @Override
    public BoxModel getRenderModel(final IBlockAccess world, final BlockPos pos, @Nullable IBlockState state) {
        if (state == null) {
            state = world.func_180495_p(pos);
        }
        if (world == null) {
            return this.getWorldModel(null, state, 0.0f);
        }
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (!(tileEntity instanceof XUTESRTile)) {
            return this.getWorldModel(null, state, 0.0f);
        }
        final XUTESRTile tile = (XUTESRTile)tileEntity;
        final ItemStack raw = tile.NBTStack.getRaw();
        if (StackHelper.isNull(raw)) {
            return this.getWorldModel(null, state, 0.0f);
        }
        return this.getRenderModel(raw, state, 0.0f);
    }
    
    @Nonnull
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public XUTESRTile createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new XUTESRTile();
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    @Override
    public BoxModel getInventoryModel(@Nullable final ItemStack item) {
        return this.getRenderModel(item, (IBlockState)this.xuBlockState.getStateFromItemStack(item), MCTimer.renderTimer);
    }
    
    @SideOnly(Side.CLIENT)
    public abstract BoxModel getRenderModel(final ItemStack p0, final IBlockState p1, final float p2);
    
    static {
        BlockEntry.registerTile(XUTESRTile.class);
    }
    
    public static class XUTESRTile extends XUTile implements ITESRHook
    {
        public NBTSerializable.NBTStack NBTStack;
        
        public XUTESRTile() {
            this.NBTStack = this.registerNBT("stack", new NBTSerializable.NBTStack());
        }
        
        @Override
        public void handleDescriptionPacket(final XUPacketBuffer packet) {
            this.NBTStack.setStackRaw(packet.readItemStack());
        }
        
        @Override
        public void addToDescriptionPacket(final XUPacketBuffer packet) {
            packet.writeItemStack(this.NBTStack.getRaw());
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void render(final IBlockAccess world, final BlockPos pos, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final IVertexBuffer renderer, final BlockRendererDispatcher blockRenderer) {
            final MutableModel model = new MutableModel(Transforms.blockTransforms);
            XUBlockState state = this.getBlockState();
            if (state == null) {
                state = state;
                return;
            }
            if (!(state.func_177230_c() instanceof XUBlockTESR)) {
                return;
            }
            final BoxModel boxes = ((XUBlockTESR)state.func_177230_c()).getRenderModel(this.NBTStack.getRaw(), (IBlockState)state, MCTimer.renderTimer + this.hashCode() % 1024 / 1024.0f);
            boxes.loadIntoMutable(model, null);
            this.renderBakedModel(world, renderer, blockRenderer, (IBakedModel)model);
        }
        
        @Override
        public void onBlockPlacedBy(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack, final XUBlock xuBlock) {
            super.onBlockPlacedBy(worldIn, pos, state, placer, stack, xuBlock);
            if (StackHelper.isNonNull(stack)) {
                this.NBTStack.setStackCopy(ItemHandlerHelper.copyStackWithSize(stack, 1));
            }
        }
        
        @Override
        public Optional<ItemStack> getPickBlock(final EntityPlayer player, final RayTraceResult target) {
            return Optional.ofNullable(this.NBTStack.getCopy());
        }
        
        @Override
        public boolean harvestBlock(final World worldIn, final EntityPlayer player, final BlockPos pos, final XUBlock xuBlock, final IBlockState state) {
            final ItemStack copy = this.NBTStack.getCopy();
            if (StackHelper.isNonNull(copy)) {
                Block.func_180635_a(worldIn, pos, copy);
            }
            return true;
        }
    }
}
