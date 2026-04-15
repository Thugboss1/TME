// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.api.tool.ExternalHeaterHandler;
import net.minecraft.util.DamageSource;
import blusunrize.immersiveengineering.api.tool.ChemthrowerHandler;
import net.minecraft.potion.Potion;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.IEContent;

public class ThaumcraftHelper extends IECompatModule
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
        FMLInterModComms.sendMessage("thaumcraft", "harvestStackedCrop", new ItemStack(IEContent.blockCrop, 5));
        final Potion potion_ward = Potion.func_180142_b("thaumcraft:warpward");
        if (potion_ward != null) {
            ChemthrowerHandler.registerEffect("purifying_fluid", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, potion_ward, 100, 0));
        }
        try {
            final Class c_DamageSourceThaumcraft = Class.forName("thaumcraft.api.damagesource.DamageSourceThaumcraft");
            if (c_DamageSourceThaumcraft != null) {
                final DamageSource dmg_dissolve = (DamageSource)c_DamageSourceThaumcraft.getField("dissolve").get(null);
                ChemthrowerHandler.registerEffect("liquid_death", new ChemthrowerHandler.ChemthrowerEffect_Damage(dmg_dissolve, 4.0f));
            }
        }
        catch (final Exception ex) {}
        try {
            final Class c_TileSmelter = Class.forName("thaumcraft.common.tiles.essentia.TileSmelter");
            if (c_TileSmelter != null) {
                ExternalHeaterHandler.registerHeatableAdapter(c_TileSmelter, new AlchemyFurnaceAdapter(c_TileSmelter));
            }
        }
        catch (final Exception ex2) {}
    }
    
    @Override
    public void postInit() {
    }
    
    public static class AlchemyFurnaceAdapter extends ExternalHeaterHandler.HeatableAdapter
    {
        Class c_TileSmelter;
        Method m_canSmelt;
        Field f_furnaceBurnTime;
        Method m_isEnabled;
        Method m_setFurnaceState;
        
        public AlchemyFurnaceAdapter(final Class _class) {
            try {
                this.c_TileSmelter = _class;
                (this.m_canSmelt = this.c_TileSmelter.getDeclaredMethod("canSmelt", (Class[])new Class[0])).setAccessible(true);
                this.f_furnaceBurnTime = this.c_TileSmelter.getDeclaredField("furnaceBurnTime");
                final Class c_BlockStateUtils = Class.forName("thaumcraft.common.lib.utils.BlockStateUtils");
                this.m_isEnabled = c_BlockStateUtils.getMethod("isEnabled", IBlockState.class);
                final Class c_BlockSmelter = Class.forName("thaumcraft.common.blocks.essentia.BlockSmelter");
                this.m_setFurnaceState = c_BlockSmelter.getMethod("setFurnaceState", World.class, BlockPos.class, Boolean.TYPE);
            }
            catch (final Exception ex) {}
        }
        
        boolean canSmelt(final TileEntity tileEntity) throws Exception {
            return this.m_canSmelt != null && (boolean)this.m_canSmelt.invoke(tileEntity, new Object[0]);
        }
        
        @Override
        public int doHeatTick(final TileEntity tileEntity, final int energyAvailable, final boolean redstone) {
            int energyConsumed = 0;
            try {
                int time = this.f_furnaceBurnTime.getInt(tileEntity);
                final boolean canSmelt = redstone || this.canSmelt(tileEntity);
                if (canSmelt) {
                    if (time < 200) {
                        final int heatAttempt = Math.min(4, 200 - time);
                        final int heatEnergyRatio = Math.max(1, ExternalHeaterHandler.defaultFurnaceEnergyCost);
                        final int energyToUse = Math.min(energyAvailable, heatAttempt * heatEnergyRatio);
                        final int heat = energyToUse / heatEnergyRatio;
                        if (heat > 0) {
                            time += heat;
                            energyConsumed += heat * heatEnergyRatio;
                            final boolean enabled = (boolean)this.m_isEnabled.invoke(null, tileEntity.func_145831_w().func_180495_p(tileEntity.func_174877_v()));
                            if (!enabled) {
                                this.m_setFurnaceState.invoke(null, tileEntity.func_145831_w(), tileEntity.func_174877_v(), true);
                            }
                        }
                    }
                    this.f_furnaceBurnTime.setInt(tileEntity, time);
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            return energyConsumed;
        }
    }
}
