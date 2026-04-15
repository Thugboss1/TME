// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.cloth;

import blusunrize.immersiveengineering.common.util.ChatUtils;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.entity.EntityLivingBase;
import com.google.common.collect.Lists;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityStripCurtain extends TileEntityIEBase implements ITickable, IEBlockInterfaces.IRedstoneOutput, IEBlockInterfaces.IHammerInteraction, IEBlockInterfaces.IAdvancedCollisionBounds, IEBlockInterfaces.IAdvancedDirectionalTile, IEBlockInterfaces.IDualState, IEBlockInterfaces.IColouredTile, IEBlockInterfaces.ITileDrop
{
    public EnumFacing facing;
    public boolean ceilingAttached;
    public int colour;
    private int redstoneSignal;
    private boolean strongSignal;
    AxisAlignedBB[] bounds;
    
    public TileEntityStripCurtain() {
        this.facing = EnumFacing.NORTH;
        this.ceilingAttached = false;
        this.colour = 16777215;
        this.redstoneSignal = 0;
        this.strongSignal = false;
        this.bounds = new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.1875, 0.0625), new AxisAlignedBB(0.0, 0.0, 0.9375, 1.0, 0.1875, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 0.0625, 0.1875, 1.0), new AxisAlignedBB(0.9375, 0.0, 0.0, 1.0, 0.1875, 1.0), new AxisAlignedBB(0.0, 0.8125, 0.46875, 1.0, 1.0, 0.53125), new AxisAlignedBB(0.46875, 0.8125, 0.0, 0.53125, 1.0, 1.0) };
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && this.field_145850_b.func_82737_E() % 4L == ((this.func_174877_v().func_177958_n() ^ this.func_174877_v().func_177952_p()) & 0x3)) {
            List<Entity> entities = null;
            AxisAlignedBB aabb = this.bounds[this.ceilingAttached ? ((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 4 : 5) : ((this.facing.ordinal() - 2) % 4)];
            aabb = new AxisAlignedBB(aabb.field_72340_a, aabb.field_72338_b - 0.8125, aabb.field_72339_c, aabb.field_72336_d, aabb.field_72337_e, aabb.field_72334_f).func_186670_a(this.func_174877_v());
            entities = this.field_145850_b.func_72872_a((Class)Entity.class, aabb);
            if (!this.ceilingAttached && !entities.isEmpty() && this.redstoneSignal == 0) {
                this.redstoneSignal = 15;
                this.func_70296_d();
                this.field_145850_b.func_175685_c(this.func_174877_v(), this.func_145838_q(), false);
                this.field_145850_b.func_175685_c(this.func_174877_v().func_177972_a(this.facing), this.func_145838_q(), false);
            }
            if (entities.isEmpty() && this.redstoneSignal != 0) {
                this.redstoneSignal = 0;
                this.field_145850_b.func_175685_c(this.func_174877_v(), this.func_145838_q(), false);
                this.field_145850_b.func_175685_c(this.func_174877_v().func_177972_a(this.facing), this.func_145838_q(), false);
            }
        }
    }
    
    @Override
    public void onEntityCollision(final World world, final Entity entity) {
        if (this.ceilingAttached && !entity.field_70128_L && this.redstoneSignal == 0) {
            AxisAlignedBB aabb = this.bounds[this.ceilingAttached ? ((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 4 : 5) : ((this.facing.ordinal() - 2) % 4)];
            aabb = new AxisAlignedBB(aabb.field_72340_a, aabb.field_72338_b - 0.8125, aabb.field_72339_c, aabb.field_72336_d, aabb.field_72337_e, aabb.field_72334_f).func_186670_a(this.func_174877_v());
            if (entity.func_174813_aQ().func_72326_a(aabb)) {
                this.redstoneSignal = 15;
                this.func_70296_d();
                world.func_175685_c(this.func_174877_v(), this.func_145838_q(), false);
                world.func_175685_c(this.func_174877_v().func_177972_a(EnumFacing.UP), this.func_145838_q(), false);
            }
        }
    }
    
    public int getStrongRSOutput(final IBlockState state, final EnumFacing side) {
        if (!this.strongSignal) {
            return 0;
        }
        return this.getWeakRSOutput(state, this.facing);
    }
    
    public int getWeakRSOutput(final IBlockState state, final EnumFacing side) {
        if (side == EnumFacing.DOWN) {
            return 0;
        }
        return this.redstoneSignal;
    }
    
    public boolean canConnectRedstone(final IBlockState state, final EnumFacing side) {
        return false;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
        this.ceilingAttached = nbt.func_74767_n("ceilingAttached");
        this.colour = nbt.func_74762_e("colour");
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        if (this.facing != null) {
            nbt.func_74768_a("facing", this.facing.ordinal());
        }
        nbt.func_74757_a("ceilingAttached", this.ceilingAttached);
        nbt.func_74768_a("colour", this.colour);
    }
    
    public float[] getBlockBounds() {
        final AxisAlignedBB aabb = this.bounds[this.ceilingAttached ? ((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 4 : 5) : ((this.facing.ordinal() - 2) % 4)];
        return new float[] { (float)aabb.field_72340_a, (float)aabb.field_72338_b, (float)aabb.field_72339_c, (float)aabb.field_72336_d, (float)aabb.field_72337_e, (float)aabb.field_72334_f };
    }
    
    public List<AxisAlignedBB> getAdvancedColisionBounds() {
        return Lists.newArrayList((Object[])new AxisAlignedBB[] { this.bounds[this.ceilingAttached ? ((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 4 : 5) : ((this.facing.ordinal() - 2) % 4)] });
    }
    
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
    }
    
    public int getFacingLimitation() {
        return 2;
    }
    
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return false;
    }
    
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return false;
    }
    
    public boolean canRotate(final EnumFacing axis) {
        return false;
    }
    
    public void onDirectionalPlacement(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase placer) {
        if (side == EnumFacing.DOWN) {
            this.ceilingAttached = true;
        }
    }
    
    public boolean getIsSecondState() {
        return this.ceilingAttached;
    }
    
    public IEProperties.PropertyBoolInverted getBoolProperty(final Class<? extends IEBlockInterfaces.IUsesBooleanProperty> inf) {
        return IEProperties.BOOLEANS[0];
    }
    
    public int getRenderColour(final int tintIndex) {
        if (tintIndex == 1) {
            return this.colour;
        }
        return 16777215;
    }
    
    public ItemStack getTileDrop(final EntityPlayer player, final IBlockState state) {
        final ItemStack stack = new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state));
        if (this.colour != 16777215) {
            ItemNBTHelper.setInt(stack, "colour", this.colour);
        }
        return stack;
    }
    
    public void readOnPlacement(final EntityLivingBase placer, final ItemStack stack) {
        if (ItemNBTHelper.hasKey(stack, "colour")) {
            this.colour = ItemNBTHelper.getInt(stack, "colour");
        }
    }
    
    public boolean hammerUseSide(final EnumFacing side, final EntityPlayer player, final float hitX, final float hitY, final float hitZ) {
        this.strongSignal = !this.strongSignal;
        ChatUtils.sendServerNoSpamMessages(player, (ITextComponent)new TextComponentTranslation("chat.immersiveengineering.info.rsControl.strongSignal." + this.strongSignal, new Object[0]));
        return true;
    }
}
