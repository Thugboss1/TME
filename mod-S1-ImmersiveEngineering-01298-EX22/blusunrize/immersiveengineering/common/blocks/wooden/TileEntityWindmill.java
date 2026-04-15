// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.wooden;

import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.api.energy.IRotationAcceptor;
import blusunrize.immersiveengineering.common.util.Utils;
import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityWindmill extends TileEntityIEBase implements ITickable, IEBlockInterfaces.IDirectionalTile, IEBlockInterfaces.ITileDrop, IEBlockInterfaces.IPlayerInteraction, IEBlockInterfaces.IHasObjProperty
{
    public EnumFacing facing;
    public float prevRotation;
    public float rotation;
    public float turnSpeed;
    public float perTick;
    public int sails;
    public boolean canTurn;
    @SideOnly(Side.CLIENT)
    private AxisAlignedBB renderAABB;
    static ArrayList<String> emptyDisplayList;
    
    public TileEntityWindmill() {
        this.facing = EnumFacing.NORTH;
        this.prevRotation = 0.0f;
        this.rotation = 0.0f;
        this.turnSpeed = 0.0f;
        this.perTick = 0.0f;
        this.sails = 0;
        this.canTurn = false;
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.func_82737_E() % 128L == ((this.func_174877_v().func_177958_n() ^ this.func_174877_v().func_177952_p()) & 0x7F)) {
            this.canTurn = this.checkArea();
        }
        if (!this.canTurn) {
            return;
        }
        double mod = 5.0E-5;
        if (!this.field_145850_b.func_72896_J()) {
            mod *= 0.75;
        }
        if (!this.field_145850_b.func_72911_I()) {
            mod *= 0.66;
        }
        mod *= this.getSpeedModifier();
        this.prevRotation = (float)(this.turnSpeed * mod);
        this.rotation += (float)(this.turnSpeed * mod);
        this.rotation %= 1.0f;
        this.perTick = (float)(this.turnSpeed * mod);
        if (!this.field_145850_b.field_72995_K) {
            final TileEntity tileEntity = Utils.getExistingTileEntity(this.field_145850_b, this.field_174879_c.func_177972_a(this.facing));
            if (tileEntity instanceof IRotationAcceptor) {
                final IRotationAcceptor dynamo = (IRotationAcceptor)tileEntity;
                final double power = this.turnSpeed * mod * 800.0;
                dynamo.inputRotation(Math.abs(power), this.facing);
            }
        }
    }
    
    protected float getSpeedModifier() {
        return 0.5f + this.sails * 0.125f;
    }
    
    public boolean checkArea() {
        if (this.facing.func_176740_k() == EnumFacing.Axis.Y) {
            return false;
        }
        this.turnSpeed = 0.0f;
        for (int hh = -4; hh <= 4; ++hh) {
            for (int r = (Math.abs(hh) == 4) ? 1 : ((Math.abs(hh) == 3) ? 2 : ((Math.abs(hh) == 2) ? 3 : 4)), ww = -r; ww <= r; ++ww) {
                if ((hh != 0 || ww != 0) && !this.field_145850_b.func_175623_d(this.func_174877_v().func_177982_a((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? ww : 0, hh, (this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0 : ww))) {
                    return false;
                }
            }
        }
        int blocked = 0;
        for (int hh2 = -4; hh2 <= 4; ++hh2) {
            for (int r2 = (Math.abs(hh2) == 4) ? 1 : ((Math.abs(hh2) == 3) ? 2 : ((Math.abs(hh2) == 2) ? 3 : 4)), ww2 = -r2; ww2 <= r2; ++ww2) {
                for (int dd = 1; dd < 8; ++dd) {
                    final BlockPos pos = this.func_174877_v().func_177982_a(0, hh2, 0).func_177967_a(this.facing.func_176734_d(), dd).func_177967_a(this.facing.func_176746_e(), ww2);
                    if (!this.field_145850_b.func_175667_e(pos) || this.field_145850_b.func_175623_d(pos)) {
                        ++this.turnSpeed;
                    }
                    else if (this.field_145850_b.func_175625_s(pos) instanceof TileEntityWindmill) {
                        blocked += 20;
                        this.turnSpeed -= 179.0f;
                    }
                    else {
                        ++blocked;
                    }
                }
            }
            if (blocked > 100) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
        this.sails = nbt.func_74762_e("sails");
        this.rotation = nbt.func_74760_g("rotation");
        this.turnSpeed = nbt.func_74760_g("turnSpeed");
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74768_a("facing", this.facing.ordinal());
        nbt.func_74768_a("sails", this.sails);
        nbt.func_74776_a("rotation", this.rotation);
        nbt.func_74776_a("turnSpeed", this.turnSpeed);
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        if (this.renderAABB == null) {
            this.renderAABB = new AxisAlignedBB((double)(this.func_174877_v().func_177958_n() - ((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 6 : 0)), (double)(this.func_174877_v().func_177956_o() - 6), (double)(this.func_174877_v().func_177952_p() - ((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0 : 6)), (double)(this.func_174877_v().func_177958_n() + ((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 7 : 0)), (double)(this.func_174877_v().func_177956_o() + 7), (double)(this.func_174877_v().func_177952_p() + ((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0 : 7)));
        }
        return this.renderAABB;
    }
    
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
    }
    
    public int getFacingLimitation() {
        return 6;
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
    
    public ArrayList<String> compileDisplayList() {
        return TileEntityWindmill.emptyDisplayList;
    }
    
    public boolean interact(final EnumFacing side, final EntityPlayer player, final EnumHand hand, final ItemStack heldItem, final float hitX, final float hitY, final float hitZ) {
        if (this.sails < 8 && OreDictionary.itemMatches(new ItemStack((Item)IEContent.itemMaterial, 1, 12), heldItem, false)) {
            ++this.sails;
            heldItem.func_190918_g(1);
            return true;
        }
        return false;
    }
    
    public ItemStack getTileDrop(final EntityPlayer player, final IBlockState state) {
        final ItemStack stack = new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state));
        if (this.sails > 0) {
            ItemNBTHelper.setInt(stack, "sails", this.sails);
        }
        return stack;
    }
    
    public void readOnPlacement(final EntityLivingBase placer, final ItemStack stack) {
        if (ItemNBTHelper.hasKey(stack, "sails")) {
            this.sails = ItemNBTHelper.getInt(stack, "sails");
        }
    }
    
    static {
        TileEntityWindmill.emptyDisplayList = new ArrayList<String>();
    }
}
