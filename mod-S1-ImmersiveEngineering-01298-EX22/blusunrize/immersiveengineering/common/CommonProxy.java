// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common;

import blusunrize.immersiveengineering.common.entities.EntitySkylineHook;
import net.minecraftforge.common.property.IExtendedBlockState;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fluids.FluidStack;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBucketWheel;
import net.minecraft.util.SoundEvent;
import blusunrize.immersiveengineering.common.gui.ContainerToolboxBlock;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityToolbox;
import blusunrize.immersiveengineering.common.gui.ContainerBelljar;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBelljar;
import blusunrize.immersiveengineering.common.gui.ContainerFluidSorter;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityFluidSorter;
import blusunrize.immersiveengineering.common.gui.ContainerTurret;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTurret;
import blusunrize.immersiveengineering.common.gui.ContainerMixer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMixer;
import blusunrize.immersiveengineering.common.gui.ContainerAutoWorkbench;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityAutoWorkbench;
import blusunrize.immersiveengineering.common.gui.ContainerAssembler;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityAssembler;
import blusunrize.immersiveengineering.common.gui.ContainerArcFurnace;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityArcFurnace;
import blusunrize.immersiveengineering.common.gui.ContainerRefinery;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityRefinery;
import blusunrize.immersiveengineering.common.gui.ContainerFermenter;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityFermenter;
import blusunrize.immersiveengineering.common.gui.ContainerSqueezer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntitySqueezer;
import blusunrize.immersiveengineering.common.gui.ContainerSorter;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntitySorter;
import blusunrize.immersiveengineering.common.gui.ContainerModWorkbench;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityModWorkbench;
import blusunrize.immersiveengineering.common.gui.ContainerCrate;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityWoodenCrate;
import blusunrize.immersiveengineering.common.gui.ContainerBlastFurnace;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityBlastFurnace;
import blusunrize.immersiveengineering.common.gui.ContainerAlloySmelter;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityAlloySmelter;
import blusunrize.immersiveengineering.common.gui.ContainerCokeOven;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityCokeOven;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.common.gui.ContainerMaintenanceKit;
import blusunrize.immersiveengineering.common.items.ItemMaintenanceKit;
import blusunrize.immersiveengineering.common.gui.ContainerToolbox;
import blusunrize.immersiveengineering.common.items.ItemToolbox;
import blusunrize.immersiveengineering.common.gui.ContainerRevolver;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.items.IEItemInterfaces;
import net.minecraft.inventory.EntityEquipmentSlot;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class CommonProxy implements IGuiHandler
{
    public void preInit() {
    }
    
    public void preInitEnd() {
    }
    
    public void init() {
    }
    
    public void initEnd() {
    }
    
    public void postInit() {
    }
    
    public void postInitEnd() {
    }
    
    public void serverStarting() {
    }
    
    public void onWorldLoad() {
    }
    
    public static <T extends TileEntity & IEBlockInterfaces.IGuiTile> void openGuiForTile(@Nonnull final EntityPlayer player, @Nonnull final T tile) {
        player.openGui((Object)ImmersiveEngineering.instance, tile.getGuiID(), tile.func_145831_w(), tile.func_174877_v().func_177958_n(), tile.func_174877_v().func_177956_o(), tile.func_174877_v().func_177952_p());
    }
    
    public static void openGuiForItem(@Nonnull final EntityPlayer player, @Nonnull final EntityEquipmentSlot slot) {
        final ItemStack stack = player.func_184582_a(slot);
        if (stack.func_190926_b() || !(stack.func_77973_b() instanceof IEItemInterfaces.IGuiItem)) {
            return;
        }
        final IEItemInterfaces.IGuiItem gui = (IEItemInterfaces.IGuiItem)stack.func_77973_b();
        player.openGui((Object)ImmersiveEngineering.instance, 100 * slot.ordinal() + gui.getGuiID(stack), player.field_70170_p, (int)player.field_70165_t, (int)player.field_70163_u, (int)player.field_70161_v);
    }
    
    public Object getServerGuiElement(int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        if (ID >= 64) {
            final EntityEquipmentSlot slot = EntityEquipmentSlot.values()[ID / 100];
            ID %= 100;
            final ItemStack item = player.func_184582_a(slot);
            if (!item.func_190926_b() && item.func_77973_b() instanceof IEItemInterfaces.IGuiItem && ((IEItemInterfaces.IGuiItem)item.func_77973_b()).getGuiID(item) == ID) {
                if (ID == 65 && item.func_77973_b() instanceof IEItemInterfaces.IBulletContainer) {
                    return new ContainerRevolver(player.field_71071_by, world, slot, item);
                }
                if (ID == 66 && item.func_77973_b() instanceof ItemToolbox) {
                    return new ContainerToolbox(player.field_71071_by, world, slot, item);
                }
                if (ID == 67 && item.func_77973_b() instanceof ItemMaintenanceKit) {
                    return new ContainerMaintenanceKit(player.field_71071_by, world, slot, item);
                }
            }
        }
        else {
            final TileEntity te = world.func_175625_s(new BlockPos(x, y, z));
            if (te instanceof IEBlockInterfaces.IGuiTile) {
                Object gui = null;
                if (ID == 0 && te instanceof TileEntityCokeOven) {
                    gui = new ContainerCokeOven(player.field_71071_by, (TileEntityCokeOven)te);
                }
                if (ID == 1 && te instanceof TileEntityAlloySmelter) {
                    gui = new ContainerAlloySmelter(player.field_71071_by, (TileEntityAlloySmelter)te);
                }
                if (ID == 2 && te instanceof TileEntityBlastFurnace) {
                    gui = new ContainerBlastFurnace(player.field_71071_by, (TileEntityBlastFurnace)te);
                }
                if (ID == 3 && te instanceof TileEntityWoodenCrate) {
                    gui = new ContainerCrate(player.field_71071_by, (TileEntityWoodenCrate)te);
                }
                if (ID == 4 && te instanceof TileEntityModWorkbench) {
                    gui = new ContainerModWorkbench(player.field_71071_by, world, (TileEntityModWorkbench)te);
                }
                if (ID == 6 && te instanceof TileEntitySorter) {
                    gui = new ContainerSorter(player.field_71071_by, (TileEntitySorter)te);
                }
                if (ID == 7 && te instanceof TileEntitySqueezer) {
                    gui = new ContainerSqueezer(player.field_71071_by, (TileEntitySqueezer)te);
                }
                if (ID == 8 && te instanceof TileEntityFermenter) {
                    gui = new ContainerFermenter(player.field_71071_by, (TileEntityFermenter)te);
                }
                if (ID == 9 && te instanceof TileEntityRefinery) {
                    gui = new ContainerRefinery(player.field_71071_by, (TileEntityRefinery)te);
                }
                if (ID == 10 && te instanceof TileEntityArcFurnace) {
                    gui = new ContainerArcFurnace(player.field_71071_by, (TileEntityArcFurnace)te);
                }
                if (ID == 5 && te instanceof TileEntityAssembler) {
                    gui = new ContainerAssembler(player.field_71071_by, (TileEntityAssembler)te);
                }
                if (ID == 11 && te instanceof TileEntityAutoWorkbench) {
                    gui = new ContainerAutoWorkbench(player.field_71071_by, (TileEntityAutoWorkbench)te);
                }
                if (ID == 12 && te instanceof TileEntityMixer) {
                    gui = new ContainerMixer(player.field_71071_by, (TileEntityMixer)te);
                }
                if (ID == 13 && te instanceof TileEntityTurret) {
                    gui = new ContainerTurret(player.field_71071_by, (TileEntityTurret)te);
                }
                if (ID == 14 && te instanceof TileEntityFluidSorter) {
                    gui = new ContainerFluidSorter(player.field_71071_by, (TileEntityFluidSorter)te);
                }
                if (ID == 15 && te instanceof TileEntityBelljar) {
                    gui = new ContainerBelljar(player.field_71071_by, (TileEntityBelljar)te);
                }
                if (ID == 16 && te instanceof TileEntityToolbox) {
                    gui = new ContainerToolboxBlock(player.field_71071_by, (TileEntityToolbox)te);
                }
                if (gui != null) {
                    ((IEBlockInterfaces.IGuiTile)te).onGuiOpened(player, false);
                }
                return gui;
            }
        }
        return null;
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return null;
    }
    
    public void handleTileSound(final SoundEvent soundEvent, final TileEntity tile, final boolean tileActive, final float volume, final float pitch) {
    }
    
    public void stopTileSound(final String soundName, final TileEntity tile) {
    }
    
    public void spawnBucketWheelFX(final TileEntityBucketWheel tile, final ItemStack stack) {
    }
    
    public void spawnSparkFX(final World world, final double x, final double y, final double z, final double mx, final double my, final double mz) {
    }
    
    public void spawnRedstoneFX(final World world, final double x, final double y, final double z, final double mx, final double my, final double mz, final float size, final float r, final float g, final float b) {
    }
    
    public void spawnFluidSplashFX(final World world, final FluidStack fs, final double x, final double y, final double z, final double mx, final double my, final double mz) {
    }
    
    public void spawnBubbleFX(final World world, final FluidStack fs, final double x, final double y, final double z, final double mx, final double my, final double mz) {
    }
    
    public void spawnFractalFX(final World world, final double x, final double y, final double z, final Vec3d direction, final double scale, final int prefixColour, final float[][] colour) {
    }
    
    public void draw3DBlockCauldron() {
    }
    
    public void drawSpecificFluidPipe(final String configuration) {
    }
    
    public boolean armorHasCustomModel(final ItemStack stack) {
        return false;
    }
    
    public boolean drawConveyorInGui(final String conveyor, final EnumFacing facing) {
        return false;
    }
    
    public void drawFluidPumpTop() {
    }
    
    public String[] splitStringOnWidth(final String s, final int w) {
        return new String[] { s };
    }
    
    public World getClientWorld() {
        return null;
    }
    
    public EntityPlayer getClientPlayer() {
        return null;
    }
    
    public String getNameFromUUID(final String uuid) {
        return FMLCommonHandler.instance().getMinecraftServerInstance().func_147130_as().fillProfileProperties(new GameProfile(UUID.fromString(uuid.replaceAll("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", "$1-$2-$3-$4-$5")), (String)null), false).getName();
    }
    
    public void reInitGui() {
    }
    
    public void removeStateFromSmartModelCache(final IExtendedBlockState state) {
    }
    
    public void removeStateFromConnectionModelCache(final IExtendedBlockState state) {
    }
    
    public void clearConnectionModelCache() {
    }
    
    public void clearRenderCaches() {
    }
    
    public void startSkyhookSound(final EntitySkylineHook hook) {
    }
}
