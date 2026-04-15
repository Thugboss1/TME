// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.tool;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.BlockFurnace;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.tileentity.TileEntity;
import java.util.HashMap;

public class ExternalHeaterHandler
{
    public static int defaultFurnaceEnergyCost;
    public static int defaultFurnaceSpeedupCost;
    public static HashMap<Class<? extends TileEntity>, HeatableAdapter> adapterMap;
    
    public static void registerHeatableAdapter(final Class<? extends TileEntity> c, final HeatableAdapter adapter) {
        ExternalHeaterHandler.adapterMap.put(c, adapter);
    }
    
    public static HeatableAdapter getHeatableAdapter(final Class<? extends TileEntity> c) {
        HeatableAdapter adapter = ExternalHeaterHandler.adapterMap.get(c);
        if (adapter == null && c != TileEntity.class && c.getSuperclass() != TileEntity.class) {
            adapter = getHeatableAdapter((Class<? extends TileEntity>)c.getSuperclass());
            ExternalHeaterHandler.adapterMap.put(c, adapter);
        }
        return adapter;
    }
    
    static {
        ExternalHeaterHandler.adapterMap = new HashMap<Class<? extends TileEntity>, HeatableAdapter>();
    }
    
    public abstract static class HeatableAdapter<E extends TileEntity>
    {
        public abstract int doHeatTick(final E p0, final int p1, final boolean p2);
    }
    
    public static class DefaultFurnaceAdapter extends HeatableAdapter<TileEntityFurnace>
    {
        boolean canCook(final TileEntityFurnace tileEntity) {
            final ItemStack input = tileEntity.func_70301_a(0);
            if (input.func_190926_b()) {
                return false;
            }
            final ItemStack output = FurnaceRecipes.func_77602_a().func_151395_a(input);
            if (output.func_190926_b()) {
                return false;
            }
            final ItemStack existingOutput = tileEntity.func_70301_a(2);
            if (existingOutput.func_190926_b()) {
                return true;
            }
            if (!existingOutput.func_77969_a(output)) {
                return false;
            }
            final int stackSize = existingOutput.func_190916_E() + output.func_190916_E();
            return stackSize <= tileEntity.func_70297_j_() && stackSize <= output.func_77976_d();
        }
        
        @Override
        public int doHeatTick(final TileEntityFurnace tileEntity, final int energyAvailable, final boolean redstone) {
            int energyConsumed = 0;
            final boolean canCook = this.canCook(tileEntity);
            if (canCook || redstone) {
                final boolean burning = tileEntity.func_145950_i();
                final int burnTime = tileEntity.func_174887_a_(0);
                if (burnTime < 200) {
                    final int heatAttempt = 4;
                    final int heatEnergyRatio = Math.max(1, ExternalHeaterHandler.defaultFurnaceEnergyCost);
                    final int energyToUse = Math.min(energyAvailable, heatAttempt * heatEnergyRatio);
                    final int heat = energyToUse / heatEnergyRatio;
                    if (heat > 0) {
                        tileEntity.func_174885_b(0, burnTime + heat);
                        energyConsumed += heat * heatEnergyRatio;
                        if (!burning) {
                            this.updateFurnace((TileEntity)tileEntity, tileEntity.func_174887_a_(0) > 0);
                        }
                    }
                }
                if (canCook && tileEntity.func_174887_a_(0) >= 200 && tileEntity.func_174887_a_(2) < 199) {
                    final int energyToUse2 = ExternalHeaterHandler.defaultFurnaceSpeedupCost;
                    if (energyAvailable - energyConsumed > energyToUse2) {
                        energyConsumed += energyToUse2;
                        tileEntity.func_174885_b(2, tileEntity.func_174887_a_(2) + 1);
                    }
                }
            }
            return energyConsumed;
        }
        
        public void updateFurnace(final TileEntity tileEntity, final boolean active) {
            final Block containing = tileEntity.func_145838_q();
            if (containing == Blocks.field_150460_al) {
                BlockFurnace.func_176446_a(active, tileEntity.func_145831_w(), tileEntity.func_174877_v());
            }
            final NBTTagCompound nbt = new NBTTagCompound();
            tileEntity.func_189515_b(nbt);
            nbt.func_74757_a("active", active);
            nbt.func_74757_a("Active", active);
            tileEntity.func_145839_a(nbt);
            final IBlockState state = tileEntity.func_145831_w().func_180495_p(tileEntity.func_174877_v());
            tileEntity.func_145831_w().func_184138_a(tileEntity.func_174877_v(), state, state, 3);
        }
    }
    
    public interface IExternalHeatable
    {
        int doHeatTick(final int p0, final boolean p1);
    }
}
