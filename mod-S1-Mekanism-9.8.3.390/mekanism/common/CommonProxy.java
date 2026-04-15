// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

import net.minecraft.util.EnumFacing;
import mekanism.api.Pos3D;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import java.lang.ref.WeakReference;
import net.minecraft.world.WorldServer;
import mekanism.common.voice.VoiceServerManager;
import mekanism.api.MekanismAPI;
import net.minecraft.init.Blocks;
import net.minecraftforge.fml.relauncher.FMLInjectionData;
import java.io.File;
import net.minecraft.entity.player.EntityPlayerMP;
import mekanism.common.inventory.container.ContainerFuelwoodHeater;
import mekanism.common.tile.TileEntityFuelwoodHeater;
import mekanism.common.inventory.container.ContainerSecurityDesk;
import mekanism.common.tile.TileEntitySecurityDesk;
import mekanism.common.inventory.container.ContainerFormulaicAssemblicator;
import mekanism.common.tile.TileEntityFormulaicAssemblicator;
import mekanism.common.inventory.container.ContainerResistiveHeater;
import mekanism.common.tile.TileEntityResistiveHeater;
import mekanism.common.inventory.container.ContainerOredictionificator;
import mekanism.common.tile.TileEntityOredictionificator;
import mekanism.common.inventory.container.ContainerInductionMatrix;
import mekanism.common.tile.TileEntityInductionCasing;
import mekanism.common.inventory.container.ContainerSolarNeutronActivator;
import mekanism.common.tile.TileEntitySolarNeutronActivator;
import mekanism.common.inventory.container.ContainerQuantumEntangloporter;
import mekanism.common.tile.TileEntityQuantumEntangloporter;
import mekanism.common.inventory.container.ContainerLaserTractorBeam;
import mekanism.common.tile.TileEntityLaserTractorBeam;
import mekanism.common.inventory.container.ContainerLaserAmplifier;
import mekanism.common.tile.TileEntityLaserAmplifier;
import mekanism.common.inventory.container.ContainerUpgradeManagement;
import mekanism.common.base.IUpgradeTile;
import mekanism.common.inventory.container.ContainerFluidicPlenisher;
import mekanism.common.tile.TileEntityFluidicPlenisher;
import mekanism.common.inventory.container.ContainerFluidTank;
import mekanism.common.tile.TileEntityFluidTank;
import mekanism.common.inventory.container.ContainerPRC;
import mekanism.common.tile.TileEntityPRC;
import mekanism.common.inventory.container.ContainerSeismicVibrator;
import mekanism.common.tile.TileEntitySeismicVibrator;
import mekanism.common.inventory.container.ContainerChemicalCrystallizer;
import mekanism.common.tile.TileEntityChemicalCrystallizer;
import mekanism.common.inventory.container.ContainerChemicalWasher;
import mekanism.common.tile.TileEntityChemicalWasher;
import mekanism.common.inventory.container.ContainerChemicalDissolutionChamber;
import mekanism.common.tile.TileEntityChemicalDissolutionChamber;
import mekanism.common.inventory.container.ContainerChanceMachine;
import mekanism.common.tile.TileEntityChanceMachine;
import mekanism.common.inventory.container.ContainerThermalEvaporationController;
import mekanism.common.tile.TileEntityThermalEvaporationController;
import mekanism.common.inventory.container.ContainerElectrolyticSeparator;
import mekanism.common.tile.TileEntityElectrolyticSeparator;
import mekanism.common.inventory.container.ContainerChemicalInfuser;
import mekanism.common.tile.TileEntityChemicalInfuser;
import mekanism.common.inventory.container.ContainerChemicalOxidizer;
import mekanism.common.tile.TileEntityChemicalOxidizer;
import mekanism.common.inventory.container.ContainerFilter;
import mekanism.common.tile.TileEntityPersonalChest;
import mekanism.common.inventory.container.ContainerDynamicTank;
import mekanism.common.tile.TileEntityDynamicTank;
import mekanism.common.inventory.container.ContainerElectricPump;
import mekanism.common.tile.TileEntityElectricPump;
import mekanism.common.inventory.container.ContainerTeleporter;
import mekanism.common.tile.TileEntityTeleporter;
import mekanism.common.inventory.container.ContainerMetallurgicInfuser;
import mekanism.common.tile.TileEntityMetallurgicInfuser;
import mekanism.common.inventory.container.ContainerFactory;
import mekanism.common.tile.TileEntityFactory;
import mekanism.common.inventory.container.ContainerGasTank;
import mekanism.common.tile.TileEntityGasTank;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.inventory.container.ContainerEnergyCube;
import mekanism.common.tile.TileEntityEnergyCube;
import mekanism.common.inventory.container.ContainerRotaryCondensentrator;
import mekanism.common.tile.TileEntityRotaryCondensentrator;
import mekanism.common.inventory.container.ContainerDoubleElectricMachine;
import mekanism.common.tile.prefab.TileEntityDoubleElectricMachine;
import mekanism.common.inventory.container.ContainerAdvancedElectricMachine;
import mekanism.common.tile.prefab.TileEntityAdvancedElectricMachine;
import mekanism.common.inventory.container.ContainerElectricMachine;
import mekanism.common.tile.prefab.TileEntityElectricMachine;
import mekanism.common.inventory.container.ContainerDigitalMiner;
import mekanism.common.tile.TileEntityDigitalMiner;
import net.minecraft.entity.Entity;
import mekanism.common.inventory.container.robit.ContainerRobitRepair;
import mekanism.common.inventory.container.robit.ContainerRobitSmelting;
import mekanism.common.inventory.container.robit.ContainerRobitInventory;
import mekanism.common.inventory.container.robit.ContainerRobitCrafting;
import mekanism.common.inventory.container.robit.ContainerRobitMain;
import mekanism.common.entity.EntityRobit;
import net.minecraft.item.ItemStack;
import mekanism.common.item.ItemSeismicReader;
import net.minecraft.inventory.IInventory;
import mekanism.common.inventory.container.ContainerPersonalChest;
import mekanism.common.inventory.InventoryPersonalChest;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.inventory.container.ContainerNull;
import mekanism.common.item.ItemPortableTeleporter;
import mekanism.common.inventory.container.ContainerDictionary;
import mekanism.common.item.ItemDictionary;
import net.minecraft.util.EnumHand;
import net.minecraft.inventory.Container;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.client.SparkleAnimation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.RayTraceResult;
import mekanism.api.Coord4D;
import net.minecraftforge.common.MinecraftForge;
import mekanism.common.config.MekanismConfig;
import mekanism.common.network.PacketPortableTeleporter;
import mekanism.common.base.IGuiProvider;

public class CommonProxy implements IGuiProvider
{
    protected final String[] API_PRESENT_MESSAGE;
    
    public CommonProxy() {
        this.API_PRESENT_MESSAGE = new String[] { "Mekanism API jar detected (Mekanism-<version>-api.jar),", "please delete it from your mods folder and restart the game." };
    }
    
    public void registerTESRs() {
    }
    
    public void handleTeleporterUpdate(final PacketPortableTeleporter.PortableTeleporterMessage message) {
    }
    
    public void registerItemRenders() {
    }
    
    public void registerBlockRenders() {
    }
    
    public void loadConfiguration() {
        MekanismConfig.local().general.load(Mekanism.configuration);
        MekanismConfig.local().usage.load(Mekanism.configuration);
        MekanismConfig.local().storage.load(Mekanism.configuration);
        if (Mekanism.configuration.hasChanged()) {
            Mekanism.configuration.save();
        }
    }
    
    public void init() {
        MinecraftForge.EVENT_BUS.register((Object)Mekanism.worldTickHandler);
    }
    
    public boolean isPaused() {
        return false;
    }
    
    public void addHitEffects(final Coord4D coord, final RayTraceResult mop) {
    }
    
    public void doMultiblockSparkle(final TileEntity tileEntity, final BlockPos corner1, final BlockPos corner2, final SparkleAnimation.INodeChecker checker) {
    }
    
    public void doMultiblockSparkle(final TileEntity tileEntity, final BlockPos renderLoc, final int length, final int width, final int height, final SparkleAnimation.INodeChecker checker) {
    }
    
    @Override
    public Object getClientGui(final int ID, final EntityPlayer player, final World world, final BlockPos pos) {
        return null;
    }
    
    private Container getServerItemGui(final EntityPlayer player, final BlockPos pos) {
        final int currentItem = pos.func_177958_n();
        final int handOrdinal = pos.func_177956_o();
        if (currentItem < 0 || currentItem >= player.field_71071_by.field_70462_a.size() || handOrdinal < 0 || handOrdinal >= EnumHand.values().length) {
            return null;
        }
        final ItemStack stack = player.field_71071_by.func_70301_a(currentItem);
        if (stack.func_190926_b()) {
            return null;
        }
        final EnumHand hand = EnumHand.values()[handOrdinal];
        final int guiID = pos.func_177952_p();
        switch (guiID) {
            case 0: {
                if (stack.func_77973_b() instanceof ItemDictionary) {
                    return new ContainerDictionary(player.field_71071_by);
                }
                break;
            }
            case 14: {
                if (stack.func_77973_b() instanceof ItemPortableTeleporter) {
                    return new ContainerNull();
                }
            }
            case 19: {
                if (BlockStateMachine.MachineType.get(stack) == BlockStateMachine.MachineType.PERSONAL_CHEST) {
                    return new ContainerPersonalChest(player.field_71071_by, (IInventory)new InventoryPersonalChest(stack, hand));
                }
                break;
            }
            case 38: {
                if (stack.func_77973_b() instanceof ItemSeismicReader) {
                    return new ContainerNull();
                }
                break;
            }
        }
        return null;
    }
    
    private Container getServerEntityGui(final EntityPlayer player, final World world, final BlockPos pos) {
        final int entityID = pos.func_177958_n();
        final Entity entity = world.func_73045_a(entityID);
        if (entity == null) {
            return null;
        }
        final int guiID = pos.func_177956_o();
        switch (guiID) {
            case 21: {
                if (entity instanceof EntityRobit) {
                    return new ContainerRobitMain(player.field_71071_by, (EntityRobit)entity);
                }
                break;
            }
            case 22: {
                if (entity instanceof EntityRobit) {
                    return (Container)new ContainerRobitCrafting(player.field_71071_by, (EntityRobit)entity);
                }
                break;
            }
            case 23: {
                if (entity instanceof EntityRobit) {
                    return new ContainerRobitInventory(player.field_71071_by, (EntityRobit)entity);
                }
                break;
            }
            case 24: {
                if (entity instanceof EntityRobit) {
                    return new ContainerRobitSmelting(player.field_71071_by, (EntityRobit)entity);
                }
                break;
            }
            case 25: {
                if (entity instanceof EntityRobit) {
                    return (Container)new ContainerRobitRepair(player.field_71071_by, (EntityRobit)entity);
                }
                break;
            }
        }
        return null;
    }
    
    @Override
    public Container getServerGui(final int ID, final EntityPlayer player, final World world, final BlockPos pos) {
        if (ID == 0) {
            return this.getServerItemGui(player, pos);
        }
        if (ID == 1) {
            return this.getServerEntityGui(player, world, pos);
        }
        final TileEntity tileEntity = world.func_175625_s(pos);
        switch (ID) {
            case 2: {
                return new ContainerDigitalMiner(player.field_71071_by, (TileEntityDigitalMiner)tileEntity);
            }
            case 3: {
                return new ContainerElectricMachine<Object>(player.field_71071_by, (TileEntityElectricMachine<?>)tileEntity);
            }
            case 4: {
                return new ContainerAdvancedElectricMachine<Object>(player.field_71071_by, (TileEntityAdvancedElectricMachine<?>)tileEntity);
            }
            case 5: {
                return new ContainerDoubleElectricMachine<Object>(player.field_71071_by, (TileEntityDoubleElectricMachine<?>)tileEntity);
            }
            case 6: {
                return new ContainerElectricMachine<Object>(player.field_71071_by, (TileEntityElectricMachine<?>)tileEntity);
            }
            case 7: {
                return new ContainerRotaryCondensentrator(player.field_71071_by, (TileEntityRotaryCondensentrator)tileEntity);
            }
            case 8: {
                return new ContainerEnergyCube(player.field_71071_by, (TileEntityEnergyCube)tileEntity);
            }
            case 9: {
                return new ContainerNull(player, (TileEntityContainerBlock)tileEntity);
            }
            case 10: {
                return new ContainerGasTank(player.field_71071_by, (TileEntityGasTank)tileEntity);
            }
            case 11: {
                return new ContainerFactory(player.field_71071_by, (TileEntityFactory)tileEntity);
            }
            case 12: {
                return new ContainerMetallurgicInfuser(player.field_71071_by, (TileEntityMetallurgicInfuser)tileEntity);
            }
            case 13: {
                return new ContainerTeleporter(player.field_71071_by, (TileEntityTeleporter)tileEntity);
            }
            case 15: {
                return new ContainerAdvancedElectricMachine<Object>(player.field_71071_by, (TileEntityAdvancedElectricMachine<?>)tileEntity);
            }
            case 16: {
                return new ContainerElectricMachine<Object>(player.field_71071_by, (TileEntityElectricMachine<?>)tileEntity);
            }
            case 17: {
                return new ContainerElectricPump(player.field_71071_by, (TileEntityElectricPump)tileEntity);
            }
            case 18: {
                return new ContainerDynamicTank(player.field_71071_by, (TileEntityDynamicTank)tileEntity);
            }
            case 19: {
                return new ContainerPersonalChest(player.field_71071_by, (TileEntityPersonalChest)tileEntity);
            }
            case 26: {
                return new ContainerNull(player, (TileEntityContainerBlock)tileEntity);
            }
            case 27: {
                return new ContainerFilter(player.field_71071_by, (TileEntityContainerBlock)tileEntity);
            }
            case 28: {
                return new ContainerFilter(player.field_71071_by, (TileEntityContainerBlock)tileEntity);
            }
            case 29: {
                return new ContainerChemicalOxidizer(player.field_71071_by, (TileEntityChemicalOxidizer)tileEntity);
            }
            case 30: {
                return new ContainerChemicalInfuser(player.field_71071_by, (TileEntityChemicalInfuser)tileEntity);
            }
            case 31: {
                return new ContainerAdvancedElectricMachine<Object>(player.field_71071_by, (TileEntityAdvancedElectricMachine<?>)tileEntity);
            }
            case 32: {
                return new ContainerElectrolyticSeparator(player.field_71071_by, (TileEntityElectrolyticSeparator)tileEntity);
            }
            case 33: {
                return new ContainerThermalEvaporationController(player.field_71071_by, (TileEntityThermalEvaporationController)tileEntity);
            }
            case 34: {
                return new ContainerChanceMachine<Object>(player.field_71071_by, (TileEntityChanceMachine<?>)tileEntity);
            }
            case 35: {
                return new ContainerChemicalDissolutionChamber(player.field_71071_by, (TileEntityChemicalDissolutionChamber)tileEntity);
            }
            case 36: {
                return new ContainerChemicalWasher(player.field_71071_by, (TileEntityChemicalWasher)tileEntity);
            }
            case 37: {
                return new ContainerChemicalCrystallizer(player.field_71071_by, (TileEntityChemicalCrystallizer)tileEntity);
            }
            case 39: {
                return new ContainerSeismicVibrator(player.field_71071_by, (TileEntitySeismicVibrator)tileEntity);
            }
            case 40: {
                return new ContainerPRC(player.field_71071_by, (TileEntityPRC)tileEntity);
            }
            case 41: {
                return new ContainerFluidTank(player.field_71071_by, (TileEntityFluidTank)tileEntity);
            }
            case 42: {
                return new ContainerFluidicPlenisher(player.field_71071_by, (TileEntityFluidicPlenisher)tileEntity);
            }
            case 43: {
                return new ContainerUpgradeManagement(player.field_71071_by, (IUpgradeTile)tileEntity);
            }
            case 44: {
                return new ContainerLaserAmplifier(player.field_71071_by, (TileEntityLaserAmplifier)tileEntity);
            }
            case 45: {
                return new ContainerLaserTractorBeam(player.field_71071_by, (TileEntityLaserTractorBeam)tileEntity);
            }
            case 46: {
                return new ContainerQuantumEntangloporter(player.field_71071_by, (TileEntityQuantumEntangloporter)tileEntity);
            }
            case 47: {
                return new ContainerSolarNeutronActivator(player.field_71071_by, (TileEntitySolarNeutronActivator)tileEntity);
            }
            case 48: {
                return new ContainerNull(player, (TileEntityContainerBlock)tileEntity);
            }
            case 49: {
                return new ContainerInductionMatrix(player.field_71071_by, (TileEntityInductionCasing)tileEntity);
            }
            case 50: {
                return new ContainerNull(player, (TileEntityContainerBlock)tileEntity);
            }
            case 51: {
                return new ContainerNull(player, (TileEntityContainerBlock)tileEntity);
            }
            case 52: {
                return new ContainerOredictionificator(player.field_71071_by, (TileEntityOredictionificator)tileEntity);
            }
            case 53: {
                return new ContainerResistiveHeater(player.field_71071_by, (TileEntityResistiveHeater)tileEntity);
            }
            case 54: {
                return new ContainerFilter(player.field_71071_by, (TileEntityContainerBlock)tileEntity);
            }
            case 55: {
                return new ContainerNull(player, (TileEntityContainerBlock)tileEntity);
            }
            case 56: {
                return new ContainerFormulaicAssemblicator(player.field_71071_by, (TileEntityFormulaicAssemblicator)tileEntity);
            }
            case 57: {
                return new ContainerSecurityDesk(player.field_71071_by, (TileEntitySecurityDesk)tileEntity);
            }
            case 58: {
                return new ContainerFuelwoodHeater(player.field_71071_by, (TileEntityFuelwoodHeater)tileEntity);
            }
            case 59: {
                return new ContainerNull(player, (TileEntityContainerBlock)tileEntity);
            }
            default: {
                return null;
            }
        }
    }
    
    public void preInit() {
    }
    
    public double getReach(final EntityPlayer player) {
        if (player instanceof EntityPlayerMP) {
            return player.func_110148_a(EntityPlayer.REACH_DISTANCE).func_111126_e();
        }
        return 0.0;
    }
    
    public File getMinecraftDir() {
        return (File)FMLInjectionData.data()[6];
    }
    
    public void onConfigSync(final boolean fromPacket) {
        if (MekanismConfig.current().general.cardboardSpawners.val()) {
            MekanismAPI.removeBoxBlacklist(Blocks.field_150474_ac, 32767);
        }
        else {
            MekanismAPI.addBoxBlacklist(Blocks.field_150474_ac, 32767);
        }
        if (MekanismConfig.current().general.voiceServerEnabled.val() && Mekanism.voiceManager == null) {
            Mekanism.voiceManager = new VoiceServerManager();
        }
        if (fromPacket) {
            Mekanism.logger.info("Received config from server.");
        }
    }
    
    public final WeakReference<EntityPlayer> getDummyPlayer(final WorldServer world) {
        return MekFakePlayer.getInstance(world);
    }
    
    public final WeakReference<EntityPlayer> getDummyPlayer(final WorldServer world, final double x, final double y, final double z) {
        return MekFakePlayer.getInstance(world, x, y, z);
    }
    
    public final WeakReference<EntityPlayer> getDummyPlayer(final WorldServer world, final BlockPos pos) {
        return this.getDummyPlayer(world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    public EntityPlayer getPlayer(final MessageContext context) {
        return (EntityPlayer)context.getServerHandler().field_147369_b;
    }
    
    public void handlePacket(final Runnable runnable, final EntityPlayer player) {
        if (player instanceof EntityPlayerMP) {
            ((WorldServer)player.field_70170_p).func_152344_a(runnable);
        }
    }
    
    public int getGuiId(final Block block, final int metadata) {
        if (BlockStateMachine.MachineType.get(block, metadata) != null) {
            return BlockStateMachine.MachineType.get(block, metadata).guiId;
        }
        if (block == MekanismBlocks.GasTank) {
            return 10;
        }
        if (block == MekanismBlocks.EnergyCube) {
            return 8;
        }
        return -1;
    }
    
    public void renderLaser(final World world, final Pos3D from, final Pos3D to, final EnumFacing direction, final double energy) {
    }
    
    public Object getFontRenderer() {
        return null;
    }
    
    public void throwApiPresentException() {
        throw new RuntimeException(String.join(" ", (CharSequence[])this.API_PRESENT_MESSAGE));
    }
}
