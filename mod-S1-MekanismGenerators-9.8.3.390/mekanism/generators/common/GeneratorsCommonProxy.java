// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common;

import mekanism.generators.common.inventory.container.ContainerReactorController;
import mekanism.common.inventory.container.ContainerNull;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.inventory.container.ContainerFilter;
import mekanism.generators.common.inventory.container.ContainerWindGenerator;
import mekanism.generators.common.inventory.container.ContainerBioGenerator;
import mekanism.generators.common.inventory.container.ContainerGasGenerator;
import mekanism.generators.common.inventory.container.ContainerSolarGenerator;
import mekanism.generators.common.inventory.container.ContainerHeatGenerator;
import net.minecraft.inventory.Container;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.generators.common.block.states.BlockStateGenerator;
import mekanism.common.Mekanism;
import mekanism.common.config.MekanismConfig;
import mekanism.generators.common.tile.TileEntityWindGenerator;
import mekanism.generators.common.tile.turbine.TileEntityTurbineVent;
import mekanism.generators.common.tile.turbine.TileEntityTurbineValve;
import mekanism.generators.common.tile.turbine.TileEntityTurbineRotor;
import mekanism.generators.common.tile.turbine.TileEntityTurbineCasing;
import mekanism.generators.common.tile.TileEntitySolarGenerator;
import mekanism.generators.common.tile.turbine.TileEntitySaturatingCondenser;
import mekanism.generators.common.tile.turbine.TileEntityRotationalComplex;
import mekanism.generators.common.tile.reactor.TileEntityReactorPort;
import mekanism.generators.common.tile.reactor.TileEntityReactorLogicAdapter;
import mekanism.generators.common.tile.reactor.TileEntityReactorLaserFocusMatrix;
import mekanism.generators.common.tile.reactor.TileEntityReactorGlass;
import mekanism.generators.common.tile.reactor.TileEntityReactorFrame;
import mekanism.generators.common.tile.reactor.TileEntityReactorController;
import mekanism.generators.common.tile.TileEntityHeatGenerator;
import mekanism.generators.common.tile.TileEntityGasGenerator;
import mekanism.generators.common.tile.turbine.TileEntityElectromagneticCoil;
import mekanism.generators.common.tile.TileEntityBioGenerator;
import mekanism.generators.common.tile.TileEntityAdvancedSolarGenerator;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.util.ResourceLocation;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.base.IGuiProvider;

public class GeneratorsCommonProxy implements IGuiProvider
{
    private static void registerTileEntity(final Class<? extends TileEntity> clazz, final String name) {
        GameRegistry.registerTileEntity((Class)clazz, new ResourceLocation("mekanismgenerators", name));
    }
    
    public void registerTileEntities() {
        registerTileEntity((Class<? extends TileEntity>)TileEntityAdvancedSolarGenerator.class, "advanced_solar_generator");
        registerTileEntity((Class<? extends TileEntity>)TileEntityBioGenerator.class, "bio_generator");
        registerTileEntity((Class<? extends TileEntity>)TileEntityElectromagneticCoil.class, "electromagnetic_coil");
        registerTileEntity((Class<? extends TileEntity>)TileEntityGasGenerator.class, "gas_generator");
        registerTileEntity((Class<? extends TileEntity>)TileEntityHeatGenerator.class, "heat_generator");
        registerTileEntity((Class<? extends TileEntity>)TileEntityReactorController.class, "reactor_controller");
        registerTileEntity((Class<? extends TileEntity>)TileEntityReactorFrame.class, "reactor_frame");
        registerTileEntity((Class<? extends TileEntity>)TileEntityReactorGlass.class, "reactor_glass");
        registerTileEntity((Class<? extends TileEntity>)TileEntityReactorLaserFocusMatrix.class, "reactor_laser_focus");
        registerTileEntity((Class<? extends TileEntity>)TileEntityReactorLogicAdapter.class, "reactor_logic_adapter");
        registerTileEntity((Class<? extends TileEntity>)TileEntityReactorPort.class, "reactor_port");
        registerTileEntity((Class<? extends TileEntity>)TileEntityRotationalComplex.class, "rotational_complex");
        registerTileEntity((Class<? extends TileEntity>)TileEntitySaturatingCondenser.class, "saturating_condenser");
        registerTileEntity((Class<? extends TileEntity>)TileEntitySolarGenerator.class, "solar_generator");
        registerTileEntity((Class<? extends TileEntity>)TileEntityTurbineCasing.class, "turbine_casing");
        registerTileEntity((Class<? extends TileEntity>)TileEntityTurbineRotor.class, "turbine_rod");
        registerTileEntity((Class<? extends TileEntity>)TileEntityTurbineValve.class, "turbine_valve");
        registerTileEntity((Class<? extends TileEntity>)TileEntityTurbineVent.class, "turbine_vent");
        registerTileEntity((Class<? extends TileEntity>)TileEntityWindGenerator.class, "wind_turbine");
    }
    
    public void registerTESRs() {
    }
    
    public void registerItemRenders() {
    }
    
    public void registerBlockRenders() {
    }
    
    public void preInit() {
    }
    
    public void loadConfiguration() {
        MekanismConfig.local().generators.load(Mekanism.configuration);
        this.setGasGeneratorMaxEnergy();
        if (Mekanism.configuration.hasChanged()) {
            Mekanism.configuration.save();
        }
    }
    
    protected void setGasGeneratorMaxEnergy() {
        BlockStateGenerator.GeneratorType.GAS_GENERATOR.maxEnergy = MekanismConfig.local().general.FROM_H2.val() * 100.0;
    }
    
    public Object getClientGui(final int ID, final EntityPlayer player, final World world, final BlockPos pos) {
        return null;
    }
    
    public Container getServerGui(final int ID, final EntityPlayer player, final World world, final BlockPos pos) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        switch (ID) {
            case 0: {
                return (Container)new ContainerHeatGenerator(player.field_71071_by, (TileEntityHeatGenerator)tileEntity);
            }
            case 1: {
                return (Container)new ContainerSolarGenerator(player.field_71071_by, (TileEntitySolarGenerator)tileEntity);
            }
            case 3: {
                return (Container)new ContainerGasGenerator(player.field_71071_by, (TileEntityGasGenerator)tileEntity);
            }
            case 4: {
                return (Container)new ContainerBioGenerator(player.field_71071_by, (TileEntityBioGenerator)tileEntity);
            }
            case 5: {
                return (Container)new ContainerWindGenerator(player.field_71071_by, (TileEntityWindGenerator)tileEntity);
            }
            case 6: {
                return (Container)new ContainerFilter(player.field_71071_by, (TileEntityContainerBlock)tileEntity);
            }
            case 7: {
                return (Container)new ContainerNull(player, (TileEntityContainerBlock)tileEntity);
            }
            case 10: {
                return (Container)new ContainerReactorController(player.field_71071_by, (TileEntityReactorController)tileEntity);
            }
            case 11:
            case 12:
            case 13:
            case 15: {
                return (Container)new ContainerNull(player, (TileEntityContainerBlock)tileEntity);
            }
            default: {
                return null;
            }
        }
    }
}
