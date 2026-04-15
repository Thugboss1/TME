// 
// Decompiled by Procyon v0.6.0
// 

package ink.ikx.modularassembly.core;

import java.util.Map;
import hellfirepvp.modularmachinery.common.util.BlockArray;
import net.minecraft.block.properties.IProperty;
import hellfirepvp.modularmachinery.common.block.BlockController;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import java.util.Set;
import ink.ikx.modularassembly.utils.assembly.MachineAssembly;
import java.util.Collection;
import ink.ikx.modularassembly.utils.MiscUtils;
import ink.ikx.modularassembly.utils.assembly.MachineAssemblyManager;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import hellfirepvp.modularmachinery.common.machine.DynamicMachine;
import youyihj.modularcontroller.block.BlockMMController;
import ink.ikx.modularassembly.Main;
import net.minecraft.item.ItemStack;
import hellfirepvp.modularmachinery.common.lib.ItemsMM;
import hellfirepvp.modularmachinery.common.tiles.TileMachineController;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;

public class ModularMachineryEvent
{
    public static ModularMachineryEvent INSTANCE;
    
    @SubscribeEvent
    public void onRightClickBlock(final PlayerInteractEvent.RightClickBlock event) {
        final World world = event.getWorld();
        final BlockPos blockPos = event.getPos();
        final ItemStack stack = event.getItemStack();
        final EntityPlayer player = event.getEntityPlayer();
        final TileEntity tileEntity = world.func_175625_s(blockPos);
        final Block block = world.func_180495_p(blockPos).func_177230_c();
        if (world.field_72995_K) {
            return;
        }
        Item item = Item.func_111206_d(Configuration.itemName);
        if (item == null) {
            item = Items.field_151055_y;
        }
        if (tileEntity instanceof TileMachineController && !player.func_70093_af()) {
            final TileMachineController controller = (TileMachineController)tileEntity;
            if (stack.func_77973_b().equals(ItemsMM.blueprint)) {
                if (this.getBlueprint(controller).func_190926_b()) {
                    final ItemStack copy = stack.func_77946_l();
                    copy.func_190920_e(1);
                    if (this.isPlayerNotCreative(player)) {
                        stack.func_190920_e(stack.func_190916_E() - 1);
                    }
                    controller.getInventory().setStackInSlot(0, copy);
                }
                event.setCanceled(true);
            }
            else if (stack.func_77969_a(new ItemStack(item, 1, Configuration.itemMeta))) {
                if (Main.instance.isMoCLoaded() && block instanceof BlockMMController) {
                    final BlockMMController blockMMController = (BlockMMController)block;
                    final List<DynamicMachine> machineList = blockMMController.getAssociatedMachines();
                    for (int i = 0; i < machineList.size(); ++i) {
                        final DynamicMachine machine = machineList.get(i);
                        if (machineList.size() - 1 == i) {
                            this.assemblyBefore(machine, player, blockPos, false);
                        }
                        else if (this.assemblyBefore(machine, player, blockPos, true)) {
                            break;
                        }
                    }
                }
                else {
                    final DynamicMachine blueprintMachine = controller.getBlueprintMachine();
                    this.assemblyBefore(blueprintMachine, player, blockPos, false);
                }
                event.setCanceled(true);
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onPlayerTick(final TickEvent.PlayerTickEvent event) {
        final EntityPlayer player = event.player;
        final World world = player.field_70170_p;
        if (event.phase == TickEvent.Phase.START || event.side.isClient() || world.func_72820_D() % Configuration.tickBlock != 0L) {
            return;
        }
        final Set<MachineAssembly> machineAssemblyListFromPlayer = MachineAssemblyManager.getMachineAssemblyListFromPlayer(player);
        if (MiscUtils.isNotEmpty(machineAssemblyListFromPlayer)) {
            machineAssemblyListFromPlayer.stream().filter(MachineAssembly::isFilter).forEach(MachineAssembly::assembly);
        }
    }
    
    @SubscribeEvent
    public void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals("modularassembly")) {
            ConfigManager.sync("modularassembly", Config.Type.INSTANCE);
        }
    }
    
    private boolean assemblyBefore(final DynamicMachine machine, final EntityPlayer player, final BlockPos pos, final boolean isMoc) {
        if (machine == null) {
            if (!isMoc) {
                player.func_145747_a(MiscUtils.translate(1));
            }
            return false;
        }
        final EnumFacing controllerFacing = (EnumFacing)player.field_70170_p.func_180495_p(pos).func_177229_b((IProperty)BlockController.FACING);
        final BlockArray blockArray = hellfirepvp.modularmachinery.common.util.MiscUtils.rotateYCCWNorthUntil((BlockArray)machine.getPattern(), controllerFacing);
        final MachineAssembly Machine = new MachineAssembly(pos, player, blockArray.getPattern());
        if (MachineAssemblyManager.checkMachineExist(Machine)) {
            player.func_145747_a(MiscUtils.translate(2));
            return false;
        }
        if (this.isPlayerNotCreative(player)) {
            if (!Machine.isAllItemsContains() && Configuration.needAllBlocks) {
                if (!isMoc) {
                    player.func_145747_a(MiscUtils.translate(3));
                }
                return false;
            }
            MachineAssemblyManager.addMachineAssembly(Machine);
        }
        else {
            Machine.buildWithCreative();
        }
        return true;
    }
    
    private ItemStack getBlueprint(final TileMachineController controller) {
        return controller.getInventory().getStackInSlot(0);
    }
    
    private boolean isPlayerNotCreative(final EntityPlayer player) {
        return !player.func_184812_l_();
    }
    
    static {
        ModularMachineryEvent.INSTANCE = new ModularMachineryEvent();
    }
}
