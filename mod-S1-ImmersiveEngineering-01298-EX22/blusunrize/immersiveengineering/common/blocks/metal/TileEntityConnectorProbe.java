// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.client.resources.I18n;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.util.math.Vec3d;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.material.Material;

public class TileEntityConnectorProbe extends TileEntityConnectorRedstone
{
    private int redstoneChannelSending;
    private int lastOutput;
    
    public TileEntityConnectorProbe() {
        this.redstoneChannelSending = 0;
        this.lastOutput = 0;
    }
    
    @Override
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && this.field_145850_b.func_82737_E() % 8L != ((this.func_174877_v().func_177958_n() ^ this.func_174877_v().func_177952_p()) & 0x8)) {
            final int out = this.getComparatorSignal();
            if (out != this.lastOutput) {
                this.lastOutput = out;
                this.rsDirty = true;
            }
        }
        super.func_73660_a();
    }
    
    @Override
    public boolean isRSInput() {
        return true;
    }
    
    @Override
    public boolean isRSOutput() {
        return true;
    }
    
    private int getComparatorSignal() {
        BlockPos pos = this.func_174877_v().func_177972_a(this.facing);
        IBlockState state = this.field_145850_b.func_180495_p(pos);
        if (state.func_185912_n()) {
            return state.func_185888_a(this.field_145850_b, pos);
        }
        if (state.func_185915_l()) {
            pos = pos.func_177972_a(this.facing);
            state = this.field_145850_b.func_180495_p(pos);
            if (state.func_185912_n()) {
                return state.func_185888_a(this.field_145850_b, pos);
            }
            if (state.func_185904_a() == Material.field_151579_a) {
                final EntityItemFrame entityitemframe = this.findItemFrame(this.field_145850_b, this.facing, pos);
                if (entityitemframe != null) {
                    return entityitemframe.func_174866_q();
                }
            }
        }
        return 0;
    }
    
    private EntityItemFrame findItemFrame(final World world, final EnumFacing facing, final BlockPos pos) {
        final List<EntityItemFrame> list = world.func_175647_a((Class)EntityItemFrame.class, new AxisAlignedBB(pos), entity -> entity != null && entity.func_174811_aO() == facing);
        return (list.size() == 1) ? list.get(0) : null;
    }
    
    @Override
    public void updateInput(final byte[] signals) {
        signals[this.redstoneChannelSending] = (byte)Math.max(this.lastOutput, signals[this.redstoneChannelSending]);
        this.rsDirty = false;
    }
    
    @Override
    public boolean hammerUseSide(final EnumFacing side, final EntityPlayer player, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            this.redstoneChannel = (this.redstoneChannel + 1) % 16;
        }
        else {
            this.redstoneChannelSending = (this.redstoneChannelSending + 1) % 16;
        }
        this.func_70296_d();
        this.wireNetwork.updateValues();
        this.onChange();
        this.markContainingBlockForUpdate(null);
        this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 254, 0);
        return true;
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        nbt.func_74768_a("redstoneChannelSending", this.redstoneChannelSending);
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.redstoneChannelSending = nbt.func_74762_e("redstoneChannelSending");
    }
    
    @Override
    public Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection con) {
        final EnumFacing side = this.facing.func_176734_d();
        final double conRadius = con.cableType.getRenderDiameter() / 2.0;
        return new Vec3d(0.5 + side.func_82601_c() * (0.375 - conRadius), 0.5 + side.func_96559_d() * (0.375 - conRadius), 0.5 + side.func_82599_e() * (0.375 - conRadius));
    }
    
    @Override
    public float[] getBlockBounds() {
        final float wMin = 0.28125f;
        final float wMax = 0.71875f;
        switch (this.facing.func_176734_d()) {
            case UP:
            case DOWN: {
                return new float[] { wMin, 0.0f, wMin, wMax, 1.0f, wMax };
            }
            case SOUTH:
            case NORTH: {
                return new float[] { wMin, wMin, 0.0f, wMax, wMax, 1.0f };
            }
            case EAST:
            case WEST: {
                return new float[] { 0.0f, wMin, wMin, 1.0f, wMax, wMax };
            }
            default: {
                return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f };
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean shouldRenderGroup(final IBlockState object, final String group) {
        if ("glass".equals(group)) {
            return MinecraftForgeClient.getRenderLayer() == BlockRenderLayer.TRANSLUCENT;
        }
        return MinecraftForgeClient.getRenderLayer() == BlockRenderLayer.CUTOUT;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public int getRenderColour(final IBlockState object, final String group) {
        if ("colour_in".equals(group)) {
            return 0xFF000000 | EnumDyeColor.func_176764_b(this.redstoneChannel).func_193350_e();
        }
        if ("colour_out".equals(group)) {
            return 0xFF000000 | EnumDyeColor.func_176764_b(this.redstoneChannelSending).func_193350_e();
        }
        return -1;
    }
    
    @Override
    public String getCacheKey(final IBlockState object) {
        return this.redstoneChannel + ";" + this.redstoneChannelSending;
    }
    
    @Override
    public String[] getOverlayText(final EntityPlayer player, final RayTraceResult mop, final boolean hammer) {
        if (!hammer) {
            return null;
        }
        return new String[] { I18n.func_135052_a("desc.immersiveengineering.info.redstoneChannel.rec", new Object[] { I18n.func_135052_a("item.fireworksCharge." + EnumDyeColor.func_176764_b(this.redstoneChannel).func_176762_d(), new Object[0]) }), I18n.func_135052_a("desc.immersiveengineering.info.redstoneChannel.send", new Object[] { I18n.func_135052_a("item.fireworksCharge." + EnumDyeColor.func_176764_b(this.redstoneChannelSending).func_176762_d(), new Object[0]) }) };
    }
    
    @Override
    public boolean useNixieFont(final EntityPlayer player, final RayTraceResult mop) {
        return false;
    }
}
