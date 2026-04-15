// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.BlockRenderLayer;
import com.rwtema.extrautils2.backend.model.BoxModel;
import com.rwtema.extrautils2.backend.model.MutableModel;
import com.rwtema.extrautils2.backend.model.Transforms;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraft.world.IBlockAccess;
import com.rwtema.extrautils2.utils.helpers.PlayerHelper;
import com.rwtema.extrautils2.keyhandler.ConstantRightClickHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import com.rwtema.extrautils2.power.IWorldPowerMultiplier;
import com.rwtema.extrautils2.tile.tesr.ITESRHook;
import net.minecraft.util.ITickable;

public class TilePowerHandCrank extends TilePassiveGenerator implements ITickable, ITESRHook, IWorldPowerMultiplier
{
    public final double DELTA_OFFSET = 0.3141592653589793;
    public final NBTSerializable.Float TIME;
    float renderOffset;
    
    public TilePowerHandCrank() {
        this.TIME = this.registerNBT("time", new NBTSerializable.Float());
    }
    
    public void func_73660_a() {
        if (this.TIME.value > 0.0f) {
            if (this.field_145850_b.field_72995_K) {
                this.renderOffset += (float)(this.TIME.value * 0.3141592653589793);
            }
            final NBTSerializable.Float time = this.TIME;
            time.value -= (float)0.05;
            if (this.TIME.value < 0.0f) {
                this.TIME.value = 0.0f;
            }
        }
    }
    
    @Override
    public IWorldPowerMultiplier getMultiplier() {
        return this;
    }
    
    public boolean onBlockActivated(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (worldIn.field_72995_K) {
            this.TIME.value = 1.0f;
            ConstantRightClickHandler.setPlayerRightClicking(worldIn, pos);
        }
        else if (PlayerHelper.isPlayerReal(playerIn)) {
            this.TIME.value = 1.0f;
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void render(final IBlockAccess world, final BlockPos pos, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final IVertexBuffer renderer, final BlockRendererDispatcher blockRenderer) {
        final double v = this.renderOffset + partialTicks * Math.max(Math.min(this.TIME.value, 0.5f) - 0.05 * partialTicks, 0.0) * 0.3141592653589793;
        final MutableModel model = new MutableModel(Transforms.blockTransforms);
        final BoxModel boxes = new BoxModel();
        boxes.addBoxI(6, 6, 6, 10, 10, 10, "redstone_gear");
        boxes.addBoxI(2, 7, 7, 14, 9, 9, "redstone_gear");
        boxes.addBoxI(7, 7, 2, 9, 9, 14, "redstone_gear");
        boxes.addBoxI(1, 7, 1, 15, 9, 15, "redstone_gear").setInvisible(-4);
        boxes.addBoxI(1, 6, 7, 15, 10, 9, "redstone_gear").setInvisible(-13);
        boxes.addBoxI(7, 6, 1, 9, 10, 15, "redstone_gear").setInvisible(-49);
        boxes.loadIntoMutable(model, null);
        model.rotateY(0.5f, 0.5f, (float)v);
        this.renderBakedModel(world, renderer, blockRenderer, (IBakedModel)model);
    }
    
    public void preRender(final int destroyStage) {
    }
    
    public void postRender(final int destroyStage) {
    }
    
    public float multiplier(final World world) {
        return Math.min(this.TIME.value, 0.5f) * 30.0f;
    }
}
