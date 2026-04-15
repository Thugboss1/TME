// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.wooden;

import com.google.common.collect.Lists;
import blusunrize.immersiveengineering.common.items.ItemEngineersBlueprint;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import blusunrize.immersiveengineering.api.tool.IConfigurableTool;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTBase;
import java.util.Collection;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.util.inventory.IIEInventory;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityModWorkbench extends TileEntityIEBase implements IIEInventory, IEBlockInterfaces.IDirectionalTile, IEBlockInterfaces.IHasDummyBlocks, IEBlockInterfaces.IGuiTile, IEBlockInterfaces.IHasObjProperty
{
    NonNullList<ItemStack> inventory;
    EnumFacing facing;
    public boolean dummy;
    public int dummyOffset;
    @SideOnly(Side.CLIENT)
    private AxisAlignedBB renderAABB;
    static ArrayList<String> normalDisplayList;
    static ArrayList<String> blueprintDisplayList;
    
    public TileEntityModWorkbench() {
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(7, (Object)ItemStack.field_190927_a);
        this.facing = EnumFacing.NORTH;
        this.dummy = false;
        this.dummyOffset = 0;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
        this.dummy = nbt.func_74767_n("dummy");
        this.dummyOffset = nbt.func_74762_e("dummyOffset");
        this.inventory = Utils.readInventory(nbt.func_150295_c("inventory", 10), 7);
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74768_a("facing", this.facing.ordinal());
        nbt.func_74757_a("dummy", this.dummy);
        nbt.func_74768_a("dummyOffset", this.dummyOffset);
        nbt.func_74782_a("inventory", (NBTBase)Utils.writeInventory((Collection<ItemStack>)this.inventory));
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        if (this.renderAABB == null) {
            this.renderAABB = new AxisAlignedBB((double)(this.func_174877_v().func_177958_n() - 1), (double)this.func_174877_v().func_177956_o(), (double)(this.func_174877_v().func_177952_p() - 1), (double)(this.func_174877_v().func_177958_n() + 2), (double)(this.func_174877_v().func_177956_o() + 2), (double)(this.func_174877_v().func_177952_p() + 2));
        }
        return this.renderAABB;
    }
    
    @Override
    public NonNullList<ItemStack> getInventory() {
        return this.inventory;
    }
    
    @Override
    public boolean isStackValid(final int slot, final ItemStack stack) {
        return true;
    }
    
    @Override
    public int getSlotLimit(final int slot) {
        return (slot == 0) ? 1 : 64;
    }
    
    @Override
    public void doGraphicalUpdates(final int slot) {
    }
    
    @Override
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    @Override
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
    }
    
    @Override
    public int getFacingLimitation() {
        return 2;
    }
    
    @Override
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return false;
    }
    
    @Override
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return false;
    }
    
    @Override
    public boolean canRotate(final EnumFacing axis) {
        return false;
    }
    
    @Override
    public void receiveMessageFromClient(final NBTTagCompound message) {
        if (!((ItemStack)this.inventory.get(0)).func_190926_b() && ((ItemStack)this.inventory.get(0)).func_77973_b() instanceof IConfigurableTool) {
            for (final String key : message.func_150296_c()) {
                if (key.startsWith("b_")) {
                    ((IConfigurableTool)((ItemStack)this.inventory.get(0)).func_77973_b()).applyConfigOption((ItemStack)this.inventory.get(0), key.substring(2), message.func_74767_n(key));
                }
                else {
                    if (!key.startsWith("f_")) {
                        continue;
                    }
                    ((IConfigurableTool)((ItemStack)this.inventory.get(0)).func_77973_b()).applyConfigOption((ItemStack)this.inventory.get(0), key.substring(2), message.func_74760_g(key));
                }
            }
        }
    }
    
    @Override
    public boolean isDummy() {
        return this.dummy;
    }
    
    @Override
    public void placeDummies(final BlockPos pos, final IBlockState state, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        EnumFacing dummyDir = (this.facing.func_176740_k() == EnumFacing.Axis.X) ? ((hitZ < 0.5) ? EnumFacing.NORTH : EnumFacing.SOUTH) : ((hitX < 0.5) ? EnumFacing.WEST : EnumFacing.EAST);
        boolean mirror = false;
        BlockPos dummyPos = pos.func_177972_a(dummyDir);
        if (!this.field_145850_b.func_180495_p(dummyPos).func_177230_c().func_176200_f((IBlockAccess)this.field_145850_b, dummyPos)) {
            dummyDir = dummyDir.func_176734_d();
            dummyPos = pos.func_177972_a(dummyDir);
        }
        mirror = (dummyDir != this.facing.func_176746_e());
        this.dummyOffset = (mirror ? -1 : 1);
        if (mirror) {
            this.dummy = true;
        }
        this.field_145850_b.func_175656_a(dummyPos, state);
        final TileEntityModWorkbench tileEntityDummy = (TileEntityModWorkbench)this.field_145850_b.func_175625_s(dummyPos);
        tileEntityDummy.facing = this.facing;
        tileEntityDummy.dummy = !mirror;
        tileEntityDummy.dummyOffset = (mirror ? -1 : 1);
    }
    
    @Override
    public void breakDummies(final BlockPos pos, final IBlockState state) {
        final EnumFacing dummyDir = this.dummy ? this.facing.func_176735_f() : this.facing.func_176746_e();
        this.field_145850_b.func_175698_g(pos.func_177972_a(dummyDir));
    }
    
    @Override
    public boolean canOpenGui() {
        return true;
    }
    
    @Override
    public int getGuiID() {
        return 4;
    }
    
    @Override
    public TileEntity getGuiMaster() {
        if (!this.dummy) {
            return this;
        }
        final EnumFacing dummyDir = this.dummy ? this.facing.func_176735_f() : this.facing.func_176746_e();
        final TileEntity tileEntityModWorkbench = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(dummyDir));
        if (tileEntityModWorkbench instanceof TileEntityModWorkbench) {
            return tileEntityModWorkbench;
        }
        return null;
    }
    
    @Override
    public ArrayList<String> compileDisplayList() {
        if (((ItemStack)this.inventory.get(0)).func_77973_b() instanceof ItemEngineersBlueprint) {
            return TileEntityModWorkbench.blueprintDisplayList;
        }
        return TileEntityModWorkbench.normalDisplayList;
    }
    
    static {
        TileEntityModWorkbench.normalDisplayList = Lists.newArrayList((Object[])new String[] { "cube0" });
        TileEntityModWorkbench.blueprintDisplayList = Lists.newArrayList((Object[])new String[] { "cube0", "blueprint" });
    }
}
