// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.automation;

import appeng.api.storage.data.IAEStack;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import appeng.api.util.AEPartLocation;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import appeng.core.AEConfig;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumActionResult;
import net.minecraft.world.WorldServer;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import appeng.api.parts.IPartItem;
import net.minecraft.item.ItemFirework;
import net.minecraft.item.ItemSkull;
import net.minecraftforge.common.IPlantable;
import net.minecraft.item.ItemBlockSpecial;
import net.minecraft.item.ItemBlock;
import net.minecraft.world.IBlockAccess;
import appeng.api.networking.security.IActionSource;
import appeng.api.config.Actionable;
import java.util.Collections;
import java.util.ArrayList;
import appeng.api.storage.IMEInventoryHandler;
import appeng.core.sync.GuiBridge;
import appeng.util.Platform;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import net.minecraft.nbt.NBTTagCompound;
import appeng.util.inv.InvOperation;
import net.minecraftforge.items.IItemHandler;
import appeng.api.storage.data.IItemList;
import appeng.me.GridAccessException;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkCellArrayUpdate;
import appeng.util.prioritylist.PrecisePriorityList;
import appeng.util.prioritylist.IPartitionList;
import appeng.util.prioritylist.FuzzyPriorityList;
import appeng.api.config.IncludeExclude;
import appeng.api.config.Upgrades;
import appeng.api.config.AccessRestriction;
import appeng.api.config.YesNo;
import appeng.api.config.FuzzyMode;
import appeng.api.config.Settings;
import appeng.util.inv.IAEAppEngInventory;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.IMEInventory;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import net.minecraft.item.ItemStack;
import appeng.items.parts.PartModels;
import appeng.api.parts.IPartModel;
import java.util.List;
import appeng.tile.inventory.AppEngInternalAEInventory;
import appeng.me.storage.MEInventoryHandler;
import appeng.api.storage.data.IAEItemStack;

public class PartFormationPlane extends PartAbstractFormationPlane<IAEItemStack>
{
    private static final PlaneModels MODELS;
    private final MEInventoryHandler<IAEItemStack> myHandler;
    private final AppEngInternalAEInventory Config;
    
    @PartModels
    public static List<IPartModel> getModels() {
        return PartFormationPlane.MODELS.getModels();
    }
    
    public PartFormationPlane(final ItemStack is) {
        super(is);
        this.myHandler = new MEInventoryHandler<IAEItemStack>(this, AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class));
        this.Config = new AppEngInternalAEInventory(this, 63);
        this.getConfigManager().registerSetting(Settings.FUZZY_MODE, FuzzyMode.IGNORE_ALL);
        this.getConfigManager().registerSetting(Settings.PLACE_BLOCK, YesNo.YES);
        this.updateHandler();
    }
    
    @Override
    protected void updateHandler() {
        this.myHandler.setBaseAccess(AccessRestriction.WRITE);
        this.myHandler.setWhitelist((this.getInstalledUpgrades(Upgrades.INVERTER) > 0) ? IncludeExclude.BLACKLIST : IncludeExclude.WHITELIST);
        this.myHandler.setPriority(this.getPriority());
        final IItemList<IAEItemStack> priorityList = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        for (int slotsToUse = 18 + this.getInstalledUpgrades(Upgrades.CAPACITY) * 9, x = 0; x < this.Config.getSlots() && x < slotsToUse; ++x) {
            final IAEItemStack is = this.Config.getAEStackInSlot(x);
            if (is != null) {
                priorityList.add(is);
            }
        }
        if (this.getInstalledUpgrades(Upgrades.FUZZY) > 0) {
            this.myHandler.setPartitionList(new FuzzyPriorityList<IAEItemStack>(priorityList, (FuzzyMode)this.getConfigManager().getSetting(Settings.FUZZY_MODE)));
        }
        else {
            this.myHandler.setPartitionList(new PrecisePriorityList<IAEItemStack>(priorityList));
        }
        try {
            this.getProxy().getGrid().postEvent(new MENetworkCellArrayUpdate());
        }
        catch (final GridAccessException ex) {}
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removedStack, final ItemStack newStack) {
        super.onChangeInventory(inv, slot, mc, removedStack, newStack);
        if (inv == this.Config) {
            this.updateHandler();
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        super.readFromNBT(data);
        this.Config.readFromNBT(data, "config");
        this.updateHandler();
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound data) {
        super.writeToNBT(data);
        this.Config.writeToNBT(data, "config");
    }
    
    @Override
    public IItemHandler getInventoryByName(final String name) {
        if (name.equals("config")) {
            return (IItemHandler)this.Config;
        }
        return super.getInventoryByName(name);
    }
    
    @MENetworkEventSubscribe
    @Override
    public void powerRender(final MENetworkPowerStatusChange c) {
        this.stateChanged();
    }
    
    @MENetworkEventSubscribe
    public void updateChannels(final MENetworkChannelsChanged changedChannels) {
        this.stateChanged();
    }
    
    @Override
    public boolean onPartActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        if (Platform.isServer()) {
            Platform.openGUI(player, this.getHost().getTile(), this.getSide(), GuiBridge.GUI_FORMATION_PLANE);
        }
        return true;
    }
    
    @Override
    public List<IMEInventoryHandler> getCellArray(final IStorageChannel channel) {
        if (this.getProxy().isActive() && channel == AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class)) {
            final List<IMEInventoryHandler> handler = new ArrayList<IMEInventoryHandler>(1);
            handler.add(this.myHandler);
            return handler;
        }
        return (List<IMEInventoryHandler>)Collections.emptyList();
    }
    
    @Override
    public IAEItemStack injectItems(final IAEItemStack input, final Actionable type, final IActionSource src) {
        if (this.blocked || input == null || input.getStackSize() <= 0L) {
            return input;
        }
        final YesNo placeBlock = (YesNo)this.getConfigManager().getSetting(Settings.PLACE_BLOCK);
        final ItemStack is = input.createItemStack();
        final Item i = is.func_77973_b();
        long maxStorage = Math.min(input.getStackSize(), is.func_77976_d());
        boolean worked = false;
        final TileEntity te = this.getHost().getTile();
        final World w = te.func_145831_w();
        final AEPartLocation side = this.getSide();
        final BlockPos tePos = te.func_174877_v().func_177972_a(side.getFacing());
        if (w.func_180495_p(tePos).func_177230_c().func_176200_f((IBlockAccess)w, tePos)) {
            if (placeBlock == YesNo.YES && (i instanceof ItemBlock || i instanceof ItemBlockSpecial || i instanceof IPlantable || i instanceof ItemSkull || i instanceof ItemFirework || i instanceof IPartItem || i == Item.func_150898_a((Block)Blocks.field_150436_aH))) {
                final EntityPlayer player = Platform.getPlayer((WorldServer)w);
                Platform.configurePlayer(player, side, this.getTile());
                final EnumHand hand = player.func_184600_cs();
                player.func_184611_a(hand, is);
                maxStorage = is.func_190916_E();
                worked = true;
                if (type == Actionable.MODULATE) {
                    if (i instanceof IPlantable || i instanceof ItemSkull || i == Item.func_150898_a((Block)Blocks.field_150436_aH)) {
                        boolean Worked = false;
                        if (side.xOffset == 0 && side.zOffset == 0) {
                            Worked = (i.func_180614_a(player, w, tePos.func_177972_a(side.getFacing()), hand, side.getFacing().func_176734_d(), (float)side.xOffset, (float)side.yOffset, (float)side.zOffset) == EnumActionResult.SUCCESS);
                        }
                        if (!Worked && side.xOffset == 0 && side.zOffset == 0) {
                            Worked = (i.func_180614_a(player, w, tePos.func_177972_a(side.getFacing().func_176734_d()), hand, side.getFacing(), (float)side.xOffset, (float)side.yOffset, (float)side.zOffset) == EnumActionResult.SUCCESS);
                        }
                        if (!Worked && side.yOffset == 0) {
                            Worked = (i.func_180614_a(player, w, tePos.func_177972_a(EnumFacing.DOWN), hand, EnumFacing.UP, (float)side.xOffset, (float)side.yOffset, (float)side.zOffset) == EnumActionResult.SUCCESS);
                        }
                        if (!Worked) {
                            i.func_180614_a(player, w, tePos, hand, side.getFacing().func_176734_d(), (float)side.xOffset, (float)side.yOffset, (float)side.zOffset);
                        }
                        maxStorage -= is.func_190916_E();
                    }
                    else {
                        i.func_180614_a(player, w, tePos, hand, side.getFacing().func_176734_d(), (float)side.xOffset, (float)side.yOffset, (float)side.zOffset);
                        maxStorage -= is.func_190916_E();
                    }
                }
                else {
                    maxStorage = 1L;
                }
                player.func_184611_a(hand, ItemStack.field_190927_a);
            }
            else {
                worked = true;
                final int sum = this.countEntitesAround(w, tePos);
                if (sum < AEConfig.instance().getFormationPlaneEntityLimit()) {
                    if (type == Actionable.MODULATE) {
                        is.func_190920_e((int)maxStorage);
                        final double x = ((side.xOffset != 0) ? 0.0 : (0.7 * (Platform.getRandomFloat() - 0.5))) + side.xOffset + 0.5 + te.func_174877_v().func_177958_n();
                        final double y = ((side.yOffset != 0) ? 0.0 : (0.7 * (Platform.getRandomFloat() - 0.5))) + side.yOffset + 0.5 + te.func_174877_v().func_177956_o();
                        final double z = ((side.zOffset != 0) ? 0.0 : (0.7 * (Platform.getRandomFloat() - 0.5))) + side.zOffset + 0.5 + te.func_174877_v().func_177952_p();
                        Entity result;
                        final EntityItem ei = (EntityItem)(result = (Entity)new EntityItem(w, x, y, z, is.func_77946_l()));
                        ei.field_70159_w = side.xOffset * 0.2;
                        ei.field_70181_x = side.yOffset * 0.2;
                        ei.field_70179_y = side.zOffset * 0.2;
                        if (is.func_77973_b().hasCustomEntity(is)) {
                            result = is.func_77973_b().createEntity(w, (Entity)ei, is);
                            if (result != null) {
                                ei.func_70106_y();
                            }
                            else {
                                result = (Entity)ei;
                            }
                        }
                        if (!w.func_72838_d(result)) {
                            result.func_70106_y();
                            worked = false;
                        }
                    }
                }
                else {
                    worked = false;
                }
            }
        }
        this.blocked = !w.func_180495_p(tePos).func_177230_c().func_176200_f((IBlockAccess)w, tePos);
        if (!worked) {
            return input;
        }
        final IAEItemStack out = input.copy();
        out.decStackSize(maxStorage);
        if (out.getStackSize() == 0L) {
            return null;
        }
        return out;
    }
    
    @Override
    public IStorageChannel<IAEItemStack> getChannel() {
        return AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class);
    }
    
    @Override
    public IPartModel getStaticModels() {
        return PartFormationPlane.MODELS.getModel(this.getConnections(), this.isPowered(), this.isActive());
    }
    
    @Override
    public ItemStack getItemStackRepresentation() {
        return AEApi.instance().definitions().parts().formationPlane().maybeStack(1).orElse(ItemStack.field_190927_a);
    }
    
    @Override
    public GuiBridge getGuiBridge() {
        return GuiBridge.GUI_FORMATION_PLANE;
    }
    
    private int countEntitesAround(final World world, final BlockPos pos) {
        final AxisAlignedBB t = new AxisAlignedBB(pos).func_186662_g(8.0);
        final List<Entity> list = world.func_72872_a((Class)Entity.class, t);
        return list.size();
    }
    
    static {
        MODELS = new PlaneModels("part/formation_plane_", "part/formation_plane_on_");
    }
}
