// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.cloth;

import org.apache.commons.lang3.tuple.Triple;
import blusunrize.immersiveengineering.api.shader.ShaderCase;
import blusunrize.immersiveengineering.api.shader.ShaderRegistry;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.math.Vec3i;
import blusunrize.immersiveengineering.common.entities.EntityRevolvershot;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraft.item.EnumDyeColor;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.Vec3d;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import blusunrize.immersiveengineering.api.shader.IShaderItem;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.api.shader.CapabilityShader;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityConnectorStructural;

public class TileEntityBalloon extends TileEntityConnectorStructural implements IEBlockInterfaces.ILightValue, IEBlockInterfaces.IPlayerInteraction, IEBlockInterfaces.IHammerInteraction
{
    public int style;
    public int colour0;
    public int colour1;
    public CapabilityShader.ShaderWrapper_Direct shader;
    
    public TileEntityBalloon() {
        this.style = 0;
        this.colour0 = 16777215;
        this.colour1 = 16777215;
        this.shader = new CapabilityShader.ShaderWrapper_Direct("immersiveengineering:balloon");
    }
    
    @Override
    public int getLightValue() {
        return 13;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        final int nbtVersion = nbt.func_74762_e("nbtVersion");
        if (nbtVersion >= 1) {
            this.style = nbt.func_74762_e("style");
            this.colour0 = nbt.func_74762_e("colour0");
            this.colour1 = nbt.func_74762_e("colour1");
        }
        if (nbt.func_74764_b("shader")) {
            (this.shader = new CapabilityShader.ShaderWrapper_Direct("immersiveengineering:balloon")).deserializeNBT(nbt.func_74775_l("shader"));
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        nbt.func_74768_a("nbtVersion", 1);
        nbt.func_74768_a("style", this.style);
        nbt.func_74768_a("colour0", this.colour0);
        nbt.func_74768_a("colour1", this.colour1);
        nbt.func_74782_a("shader", (NBTBase)this.shader.serializeNBT());
    }
    
    @Override
    public float[] getBlockBounds() {
        return new float[] { 0.125f, 0.0f, 0.125f, 0.875f, 0.9375f, 0.875f };
    }
    
    @Override
    public boolean func_145842_c(final int id, final int arg) {
        if (id == 0) {
            this.markContainingBlockForUpdate(null);
            return true;
        }
        return super.func_145842_c(id, arg);
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityShader.SHADER_CAPABILITY || super.hasCapability(capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityShader.SHADER_CAPABILITY) {
            return (T)this.shader;
        }
        return super.getCapability(capability, facing);
    }
    
    @Override
    public String getCacheKey(final IBlockState object) {
        if (this.shader != null && !this.shader.getShaderItem().func_190926_b() && this.shader.getShaderItem().func_77973_b() instanceof IShaderItem) {
            return ((IShaderItem)this.shader.getShaderItem().func_77973_b()).getShaderName(this.shader.getShaderItem());
        }
        return this.colour0 + ":" + this.colour1 + ":" + this.style;
    }
    
    @Override
    public int getRenderColour(final IBlockState object, final String group) {
        if (this.shader != null && !this.shader.getShaderItem().func_190926_b() && this.shader.getShaderItem().func_77973_b() instanceof IShaderItem) {
            return -1;
        }
        if (this.style == 0) {
            if (group.startsWith("balloon1_")) {
                return 0xFF000000 | this.colour1;
            }
            if (group.startsWith("balloon0_")) {
                return 0xFF000000 | this.colour0;
            }
        }
        else {
            if (group.endsWith("_1")) {
                return 0xFF000000 | this.colour1;
            }
            if (group.endsWith("_0")) {
                return 0xFF000000 | this.colour0;
            }
        }
        return -1;
    }
    
    @Override
    public Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection con) {
        final int xDif = (con == null || con.start == null || con.end == null) ? 0 : ((con.start.equals((Object)this.func_174877_v()) && con.end != null) ? (con.end.func_177958_n() - this.func_174877_v().func_177958_n()) : ((con.end.equals((Object)this.func_174877_v()) && con.start != null) ? (con.start.func_177958_n() - this.func_174877_v().func_177958_n()) : 0));
        final int zDif = (con == null || con.start == null || con.end == null) ? 0 : ((con.start.equals((Object)this.func_174877_v()) && con.end != null) ? (con.end.func_177952_p() - this.func_174877_v().func_177952_p()) : ((con.end.equals((Object)this.func_174877_v()) && con.start != null) ? (con.start.func_177952_p() - this.func_174877_v().func_177952_p()) : 0));
        final int yDif = (con == null || con.start == null || con.end == null) ? 0 : ((con.start.equals((Object)this.func_174877_v()) && con.end != null) ? (con.end.func_177956_o() - this.func_174877_v().func_177956_o()) : ((con.end.equals((Object)this.func_174877_v()) && con.start != null) ? (con.start.func_177956_o() - this.func_174877_v().func_177956_o()) : 0));
        if (yDif < 0) {
            final double dist = Math.sqrt(xDif * xDif + zDif * zDif);
            if (dist / Math.abs(yDif) < 2.5) {
                return new Vec3d(0.5, 0.09375, 0.5);
            }
        }
        if (Math.abs(zDif) > Math.abs(xDif)) {
            return new Vec3d(0.5, 0.09375, (zDif > 0) ? 0.78125 : 0.21875);
        }
        return new Vec3d((xDif > 0) ? 0.78125 : 0.21875, 0.09375, 0.5);
    }
    
    @Override
    public boolean interact(final EnumFacing side, final EntityPlayer player, final EnumHand hand, final ItemStack heldItem, final float hitX, final float hitY, final float hitZ) {
        if (!heldItem.func_190926_b() && heldItem.func_77973_b() instanceof IShaderItem) {
            if (this.shader == null) {
                this.shader = new CapabilityShader.ShaderWrapper_Direct("immersiveengineering:balloon");
            }
            this.shader.setShaderItem(Utils.copyStackWithAmount(heldItem, 1));
            this.markContainingBlockForUpdate(null);
            return true;
        }
        int target = 0;
        if (side.func_176740_k() == EnumFacing.Axis.Y && this.style == 0) {
            target = (((hitX < 0.375 || hitX > 0.625) && (hitZ < 0.375 || hitZ > 0.625)) ? 1 : 0);
        }
        else if (side.func_176740_k() == EnumFacing.Axis.Z) {
            if (this.style == 0) {
                target = ((hitX < 0.375 || hitX > 0.625) ? 1 : 0);
            }
            else {
                target = ((hitY > 0.5625 && hitY < 0.75) ? 1 : 0);
            }
        }
        else if (side.func_176740_k() == EnumFacing.Axis.X) {
            if (this.style == 0) {
                target = ((hitZ < 0.375 || hitZ > 0.625) ? 1 : 0);
            }
            else {
                target = ((hitY > 0.5625 && hitY < 0.75) ? 1 : 0);
            }
        }
        final int heldDye = Utils.getDye(heldItem);
        if (heldDye == -1) {
            return false;
        }
        final int color = (int)ObfuscationReflectionHelper.getPrivateValue((Class)EnumDyeColor.class, (Object)EnumDyeColor.func_176764_b(15 - heldDye), "field_193351_w");
        if (target == 0) {
            if (this.colour0 == color) {
                return false;
            }
            this.colour0 = color;
        }
        else {
            if (this.colour1 == color) {
                return false;
            }
            this.colour1 = color;
        }
        this.markContainingBlockForUpdate(null);
        return true;
    }
    
    @Override
    public boolean hammerUseSide(final EnumFacing side, final EntityPlayer player, final float hitX, final float hitY, final float hitZ) {
        this.style = 1 - this.style;
        this.markContainingBlockForUpdate(null);
        return true;
    }
    
    public void onEntityCollision(final World world, final Entity entity) {
        if (entity instanceof EntityArrow || entity instanceof EntityRevolvershot) {
            final Vec3d pos = new Vec3d((Vec3i)this.func_174877_v()).func_72441_c(0.5, 0.5, 0.5);
            world.func_184148_a((EntityPlayer)null, pos.field_72450_a, pos.field_72448_b, pos.field_72449_c, SoundEvents.field_187619_bk, SoundCategory.BLOCKS, 1.5f, 0.7f);
            world.func_175698_g(this.func_174877_v());
            world.func_175688_a(EnumParticleTypes.EXPLOSION_NORMAL, pos.field_72450_a, pos.field_72448_b, pos.field_72449_c, 0.0, 0.05, 0.0, new int[0]);
            final Triple<ItemStack, ShaderRegistry.ShaderRegistryEntry, ShaderCase> shader = ShaderRegistry.getStoredShaderAndCase(this.shader);
            if (shader != null) {
                ((ShaderRegistry.ShaderRegistryEntry)shader.getMiddle()).getEffectFunction().execute(world, (ItemStack)shader.getLeft(), null, ((ShaderCase)shader.getRight()).getShaderType(), pos, null, 0.375f);
            }
        }
    }
}
