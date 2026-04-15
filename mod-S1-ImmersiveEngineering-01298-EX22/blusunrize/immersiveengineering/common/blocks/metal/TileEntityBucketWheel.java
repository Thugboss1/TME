// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import java.util.HashMap;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;
import blusunrize.immersiveengineering.common.util.network.MessageTileSync;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTBase;
import java.util.Collection;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockBucketWheel;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;

public class TileEntityBucketWheel extends TileEntityMultiblockPart<TileEntityBucketWheel> implements IEBlockInterfaces.IHasObjProperty, IEBlockInterfaces.IDynamicTexture
{
    public float rotation;
    public NonNullList<ItemStack> digStacks;
    public boolean active;
    public ItemStack particleStack;
    private static final int[] size;
    static ArrayList<String> emptyDisplayList;
    @SideOnly(Side.CLIENT)
    private AxisAlignedBB renderAABB;
    
    public TileEntityBucketWheel() {
        super(TileEntityBucketWheel.size);
        this.rotation = 0.0f;
        this.digStacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(8, (Object)ItemStack.field_190927_a);
        this.active = false;
        this.particleStack = ItemStack.field_190927_a;
    }
    
    @Override
    public ItemStack getOriginalBlock() {
        if (this.field_174879_c < 0) {
            return ItemStack.field_190927_a;
        }
        final ItemStack s = (this.field_174879_c < 0) ? ItemStack.field_190927_a : MultiblockBucketWheel.instance.getStructureManual()[this.field_174879_c / 7][this.field_174879_c % 7][0];
        return (s == null) ? ItemStack.field_190927_a : s.func_77946_l();
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        final float nbtRot = nbt.func_74760_g("rotation");
        this.rotation = ((Math.abs(nbtRot - this.rotation) > 5.0 * Config.IEConfig.Machines.excavator_speed) ? nbtRot : this.rotation);
        this.digStacks = Utils.readInventory(nbt.func_150295_c("digStacks", 10), 8);
        this.active = nbt.func_74767_n("active");
        this.particleStack = (nbt.func_74764_b("particleStack") ? new ItemStack(nbt.func_74775_l("particleStack")) : ItemStack.field_190927_a);
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        nbt.func_74776_a("rotation", this.rotation);
        nbt.func_74782_a("digStacks", (NBTBase)Utils.writeInventory((Collection<ItemStack>)this.digStacks));
        nbt.func_74757_a("active", this.active);
        if (!this.particleStack.func_190926_b()) {
            nbt.func_74782_a("particleStack", (NBTBase)this.particleStack.func_77955_b(new NBTTagCompound()));
        }
    }
    
    @Override
    protected IFluidTank[] getAccessibleFluidTanks(final EnumFacing side) {
        return new IFluidTank[0];
    }
    
    @Override
    protected boolean canFillTankFrom(final int iTank, final EnumFacing side, final FluidStack resources) {
        return false;
    }
    
    @Override
    protected boolean canDrainTankFrom(final int iTank, final EnumFacing side) {
        return false;
    }
    
    public void func_73660_a() {
        ApiUtils.checkForNeedlessTicking(this);
        if (!this.formed || this.field_174879_c != 24) {
            return;
        }
        if (this.active) {
            this.rotation += (float)Config.IEConfig.Machines.excavator_speed;
            this.rotation %= 360.0f;
        }
        if (this.field_145850_b.field_72995_K) {
            if (!this.particleStack.func_190926_b()) {
                ImmersiveEngineering.proxy.spawnBucketWheelFX(this, this.particleStack);
                this.particleStack = ItemStack.field_190927_a;
            }
        }
        else if (this.active && this.field_145850_b.func_82737_E() % 20L == 0L) {
            final NBTTagCompound nbt = new NBTTagCompound();
            nbt.func_74776_a("rotation", this.rotation);
            final MessageTileSync sync = new MessageTileSync(this, nbt);
            ImmersiveEngineering.packetHandler.sendToAllAround((IMessage)sync, new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p(), 100.0));
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public HashMap<String, String> getTextureReplacements() {
        synchronized (this.digStacks) {
            final HashMap<String, String> texMap = new HashMap<String, String>();
            for (int i = 0; i < this.digStacks.size(); ++i) {
                if (!((ItemStack)this.digStacks.get(i)).func_190926_b()) {
                    final Block b = Block.func_149634_a(((ItemStack)this.digStacks.get(i)).func_77973_b());
                    final IBlockState state = (b != null) ? b.func_176203_a(((ItemStack)this.digStacks.get(i)).func_77960_j()) : Blocks.field_150348_b.func_176223_P();
                    final IBakedModel model = Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178125_b(state);
                    if (model != null && model.func_177554_e() != null) {
                        texMap.put("dig" + i, model.func_177554_e().func_94215_i());
                    }
                }
            }
            return texMap;
        }
    }
    
    @Override
    public ArrayList<String> compileDisplayList() {
        return TileEntityBucketWheel.emptyDisplayList;
    }
    
    @Override
    public void receiveMessageFromServer(final NBTTagCompound message) {
        synchronized (this.digStacks) {
            if (message.func_74764_b("fill")) {
                this.digStacks.set(message.func_74762_e("fill"), (Object)new ItemStack(message.func_74775_l("fillStack")));
            }
            if (message.func_74764_b("empty")) {
                this.digStacks.set(message.func_74762_e("empty"), (Object)ItemStack.field_190927_a);
            }
            if (message.func_74764_b("rotation")) {
                final int packetRotation = message.func_74762_e("rotation");
                if (Math.abs(packetRotation - this.rotation) > 5.0 * Config.IEConfig.Machines.excavator_speed) {
                    this.rotation = (float)packetRotation;
                }
            }
        }
    }
    
    @Override
    public boolean func_145842_c(final int id, final int arg) {
        if (id == 0) {
            this.active = (arg == 1);
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        if (this.renderAABB == null) {
            this.renderAABB = new AxisAlignedBB(this.func_174877_v().func_177982_a(-((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 3 : 0), -3, -((this.facing.func_176740_k() == EnumFacing.Axis.X) ? 3 : 0)), this.func_174877_v().func_177982_a((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 4 : 1, 4, (this.facing.func_176740_k() == EnumFacing.Axis.X) ? 4 : 1));
        }
        return this.renderAABB;
    }
    
    public float[] getBlockBounds() {
        if (this.field_174879_c == 3 || this.field_174879_c == 9 || this.field_174879_c == 11) {
            return new float[] { 0.0f, 0.25f, 0.0f, 1.0f, 1.0f, 1.0f };
        }
        if (this.field_174879_c == 45 || this.field_174879_c == 37 || this.field_174879_c == 39) {
            return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 0.75f, 1.0f };
        }
        if (this.field_174879_c == 21) {
            return new float[] { (this.facing == EnumFacing.NORTH) ? 0.25f : 0.0f, 0.0f, (this.facing == EnumFacing.WEST) ? 0.25f : 0.0f, (this.facing == EnumFacing.SOUTH) ? 0.75f : 1.0f, 1.0f, (this.facing == EnumFacing.EAST) ? 0.75f : 1.0f };
        }
        if (this.field_174879_c == 27) {
            return new float[] { (this.facing == EnumFacing.SOUTH) ? 0.25f : 0.0f, 0.0f, (this.facing == EnumFacing.EAST) ? 0.25f : 0.0f, (this.facing == EnumFacing.NORTH) ? 0.75f : 1.0f, 1.0f, (this.facing == EnumFacing.WEST) ? 0.75f : 1.0f };
        }
        if (this.field_174879_c == 15 || this.field_174879_c == 29) {
            return new float[] { (this.facing == EnumFacing.NORTH) ? 0.25f : 0.0f, 0.0f, (this.facing == EnumFacing.WEST) ? 0.25f : 0.0f, (this.facing == EnumFacing.SOUTH) ? 0.75f : 1.0f, 1.0f, (this.facing == EnumFacing.EAST) ? 0.75f : 1.0f };
        }
        if (this.field_174879_c == 19 || this.field_174879_c == 33) {
            return new float[] { (this.facing == EnumFacing.SOUTH) ? 0.25f : 0.0f, 0.0f, (this.facing == EnumFacing.EAST) ? 0.25f : 0.0f, (this.facing == EnumFacing.NORTH) ? 0.75f : 1.0f, 1.0f, (this.facing == EnumFacing.WEST) ? 0.75f : 1.0f };
        }
        return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f };
    }
    
    static {
        size = new int[] { 7, 1, 7 };
        TileEntityBucketWheel.emptyDisplayList = new ArrayList<String>();
    }
}
