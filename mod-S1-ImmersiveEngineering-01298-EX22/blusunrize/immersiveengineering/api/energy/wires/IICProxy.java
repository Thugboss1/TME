// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.energy.wires;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import blusunrize.immersiveengineering.api.TargetingInfo;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.common.util.IELogger;
import net.minecraftforge.fml.common.FMLCommonHandler;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;

public class IICProxy implements IImmersiveConnectable
{
    private boolean canEnergyPass;
    private int dim;
    private BlockPos pos;
    
    public IICProxy(final boolean allowPass, final int dimension, final BlockPos _pos) {
        this.canEnergyPass = allowPass;
        this.dim = dimension;
        this.pos = _pos;
    }
    
    public IICProxy(final TileEntity te) {
        if (!(te instanceof IImmersiveConnectable)) {
            throw new IllegalArgumentException("Can't create an IICProxy for a null/non-IIC TileEntity");
        }
        this.dim = te.func_145831_w().field_73011_w.getDimension();
        this.canEnergyPass = ((IImmersiveConnectable)te).allowEnergyToPass(null);
        this.pos = Utils.toCC(te);
    }
    
    @Override
    public boolean allowEnergyToPass(final ImmersiveNetHandler.Connection c) {
        return this.canEnergyPass;
    }
    
    public BlockPos getPos() {
        return this.pos;
    }
    
    public int getDimension() {
        return this.dim;
    }
    
    @Override
    public void removeCable(final ImmersiveNetHandler.Connection connection) {
        final World w = (World)FMLCommonHandler.instance().getMinecraftServerInstance().func_71218_a(this.dim);
        if (w == null) {
            IELogger.warn((Object)("Tried to remove a wire in dimension " + this.dim + " which does not exist"));
            return;
        }
        final TileEntity te = w.func_175625_s(this.pos);
        if (!(te instanceof IImmersiveConnectable)) {
            return;
        }
        ((IImmersiveConnectable)te).removeCable(connection);
    }
    
    @Override
    public boolean canConnect() {
        return false;
    }
    
    @Override
    public boolean isEnergyOutput() {
        return false;
    }
    
    @Override
    public int outputEnergy(final int amount, final boolean simulate, final int energyType) {
        return 0;
    }
    
    @Override
    public boolean canConnectCable(final WireType cableType, final TargetingInfo target, final Vec3i offset) {
        return false;
    }
    
    @Override
    public void connectCable(final WireType cableType, final TargetingInfo target, final IImmersiveConnectable other) {
    }
    
    @Override
    public WireType getCableLimiter(final TargetingInfo target) {
        return null;
    }
    
    @Override
    public void onEnergyPassthrough(final int amount) {
    }
    
    @Override
    public Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection con) {
        return null;
    }
    
    public static IICProxy readFromNBT(final NBTTagCompound nbt) {
        return new IICProxy(nbt.func_74767_n("pass"), nbt.func_74762_e("dim"), new BlockPos(nbt.func_74762_e("x"), nbt.func_74762_e("y"), nbt.func_74762_e("z")));
    }
    
    public NBTTagCompound writeToNBT() {
        final NBTTagCompound ret = new NBTTagCompound();
        ret.func_74768_a("dim", this.dim);
        ret.func_74768_a("x", this.pos.func_177958_n());
        ret.func_74768_a("y", this.pos.func_177956_o());
        ret.func_74768_a("z", this.pos.func_177952_p());
        ret.func_74757_a("pass", this.canEnergyPass);
        return ret;
    }
    
    @Override
    public BlockPos getConnectionMaster(final WireType cableType, final TargetingInfo target) {
        return this.pos;
    }
}
