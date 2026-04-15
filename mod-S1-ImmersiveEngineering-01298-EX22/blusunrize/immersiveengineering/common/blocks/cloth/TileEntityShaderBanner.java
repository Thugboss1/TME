// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.cloth;

import java.util.Collections;
import net.minecraft.block.Block;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import blusunrize.immersiveengineering.api.shader.CapabilityShader;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityShaderBanner extends TileEntityIEBase implements IEBlockInterfaces.IAdvancedCollisionBounds, IEBlockInterfaces.ITileDrop
{
    public boolean wall;
    public byte orientation;
    public CapabilityShader.ShaderWrapper_Direct shader;
    private static final List<AxisAlignedBB> COLLISION;
    
    public TileEntityShaderBanner() {
        this.wall = false;
        this.orientation = 0;
        this.shader = new CapabilityShader.ShaderWrapper_Direct("immersiveengineering:banner");
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.wall = nbt.func_74767_n("wall");
        this.orientation = nbt.func_74771_c("orientation");
        if (nbt.func_74764_b("shader")) {
            (this.shader = new CapabilityShader.ShaderWrapper_Direct("immersiveengineering:banner")).deserializeNBT(nbt.func_74775_l("shader"));
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74757_a("wall", this.wall);
        nbt.func_74774_a("orientation", this.orientation);
        nbt.func_74782_a("shader", (NBTBase)this.shader.serializeNBT());
    }
    
    public float[] getBlockBounds() {
        if (!this.wall) {
            return new float[] { 0.25f, 0.0f, 0.25f, 0.75f, 1.0f, 0.75f };
        }
        switch (this.orientation) {
            default: {
                return new float[] { 0.0f, 0.0f, 0.875f, 1.0f, 0.78125f, 1.0f };
            }
            case 3: {
                return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 0.78125f, 0.125f };
            }
            case 4: {
                return new float[] { 0.875f, 0.0f, 0.0f, 1.0f, 0.78125f, 1.0f };
            }
            case 5: {
                return new float[] { 0.0f, 0.0f, 0.0f, 0.125f, 0.78125f, 1.0f };
            }
        }
    }
    
    @Override
    public List<AxisAlignedBB> getAdvancedColisionBounds() {
        return TileEntityShaderBanner.COLLISION;
    }
    
    @Override
    public NonNullList<ItemStack> getTileDrops(@Nullable final EntityPlayer player, final IBlockState state) {
        final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_193580_a((Object)ItemStack.field_190927_a, (Object[])new ItemStack[] { new ItemStack(Items.field_179564_cE, 1, 15), this.shader.getShaderItem() });
        return list;
    }
    
    @Override
    public void readOnPlacement(@Nullable final EntityLivingBase placer, final ItemStack stack) {
    }
    
    @Override
    public boolean func_145842_c(final int id, final int arg) {
        if (id == 0) {
            this.markContainingBlockForUpdate(null);
            return true;
        }
        return super.func_145842_c(id, arg);
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityShader.SHADER_CAPABILITY || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityShader.SHADER_CAPABILITY) {
            return (T)this.shader;
        }
        return super.getCapability(capability, facing);
    }
    
    static {
        COLLISION = Collections.singletonList(Block.field_185506_k);
    }
}
