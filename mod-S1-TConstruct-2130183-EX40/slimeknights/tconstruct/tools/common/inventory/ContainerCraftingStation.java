// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.inventory;

import org.apache.logging.log4j.LogManager;
import net.minecraft.util.NonNullList;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.math.BlockPos;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.util.EnumFacing;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraft.world.WorldServer;
import slimeknights.mantle.network.AbstractPacket;
import slimeknights.tconstruct.common.TinkerNetwork;
import slimeknights.tconstruct.tools.common.network.LastRecipeMessage;
import slimeknights.mantle.inventory.BaseContainer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import slimeknights.tconstruct.common.config.Config;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.entity.player.PlayerContainerEvent;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.inventory.InventoryCraftResult;
import slimeknights.tconstruct.shared.inventory.InventoryCraftingPersistent;
import net.minecraft.entity.player.EntityPlayer;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;
import slimeknights.tconstruct.tools.common.tileentity.TileCraftingStation;

@Mod.EventBusSubscriber
public class ContainerCraftingStation extends ContainerTinkerStation<TileCraftingStation>
{
    public static final Logger log;
    private static final int SLOT_RESULT = 0;
    private final EntityPlayer player;
    private final InventoryCraftingPersistent craftMatrix;
    private final InventoryCraftResult craftResult;
    private IRecipe lastRecipe;
    private IRecipe lastLastRecipe;
    
    @SubscribeEvent
    public static void onCraftingStationGuiOpened(final PlayerContainerEvent.Open event) {
        if (event.getContainer() instanceof ContainerCraftingStation) {
            ((ContainerCraftingStation)event.getContainer()).onCraftMatrixChanged();
        }
    }
    
    public ContainerCraftingStation(final InventoryPlayer playerInventory, final TileCraftingStation tile) {
        super((TileEntity)tile);
        this.craftResult = new InventoryCraftResult();
        this.craftMatrix = new InventoryCraftingPersistent((Container)this, (IInventory)tile, 3, 3);
        this.player = playerInventory.field_70458_d;
        this.func_75146_a((Slot)new SlotCraftingFastWorkbench(this, playerInventory.field_70458_d, this.craftMatrix, (IInventory)this.craftResult, 0, 124, 35));
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                this.func_75146_a(new Slot((IInventory)this.craftMatrix, j + i * 3, 30 + j * 18, 17 + i * 18));
            }
        }
        this.addPlayerInventory(playerInventory, 8, 84);
    }
    
    private boolean blacklisted(final Class<? extends TileEntity> clazz) {
        if (Config.craftingStationBlacklist.isEmpty()) {
            return false;
        }
        final ResourceLocation registryName = TileEntity.func_190559_a((Class)clazz);
        return (registryName != null && Config.craftingStationBlacklist.contains(registryName.toString())) || Config.craftingStationBlacklist.contains(clazz.getName());
    }
    
    public void func_190896_a(final List<ItemStack> p_190896_1_) {
        this.craftMatrix.setDoNotCallUpdates(true);
        super.func_190896_a((List)p_190896_1_);
        this.craftMatrix.setDoNotCallUpdates(false);
        this.craftMatrix.onCraftMatrixChanged();
    }
    
    public void onCraftMatrixChanged() {
        this.func_75130_a((IInventory)this.craftMatrix);
    }
    
    public void func_75130_a(final IInventory inventoryIn) {
        this.func_192389_a(this.world, this.player, this.craftMatrix, this.craftResult);
    }
    
    protected void func_192389_a(final World world, final EntityPlayer player, final InventoryCrafting inv, final InventoryCraftResult result) {
        ItemStack itemstack = ItemStack.field_190927_a;
        if (this.lastRecipe == null || !this.lastRecipe.func_77569_a(inv, world)) {
            this.lastRecipe = CraftingManager.func_192413_b(inv, world);
        }
        if (this.lastRecipe != null) {
            itemstack = this.lastRecipe.func_77572_b(inv);
        }
        result.func_70299_a(0, itemstack);
        if (!world.field_72995_K) {
            final EntityPlayerMP entityplayermp = (EntityPlayerMP)player;
            final List<EntityPlayerMP> relevantPlayers = this.getAllPlayersWithThisContainerOpen((slimeknights.mantle.inventory.BaseContainer<TileEntity>)this, entityplayermp.func_71121_q());
            this.syncResultToAllOpenWindows(itemstack, relevantPlayers);
            if (this.lastLastRecipe != this.lastRecipe) {
                this.syncRecipeToAllOpenWindows(this.lastRecipe, relevantPlayers);
                this.lastLastRecipe = this.lastRecipe;
            }
        }
    }
    
    private void syncResultToAllOpenWindows(final ItemStack stack, final List<EntityPlayerMP> players) {
        players.forEach(otherPlayer -> otherPlayer.field_71070_bA.func_75141_a(0, stack));
    }
    
    private void syncRecipeToAllOpenWindows(final IRecipe lastRecipe, final List<EntityPlayerMP> players) {
        players.forEach(otherPlayer -> {
            ((ContainerCraftingStation)otherPlayer.field_71070_bA).lastRecipe = lastRecipe;
            TinkerNetwork.sendTo(new LastRecipeMessage(lastRecipe), otherPlayer);
        });
    }
    
    private <T extends TileEntity> List<EntityPlayerMP> getAllPlayersWithThisContainerOpen(final BaseContainer<T> container, final WorldServer server) {
        return (List)server.field_73010_i.stream().filter(player -> this.hasSameContainerOpen((slimeknights.mantle.inventory.BaseContainer<TileEntity>)container, player)).map(player -> (EntityPlayerMP)player).collect(Collectors.toList());
    }
    
    private <T extends TileEntity> boolean hasSameContainerOpen(final BaseContainer<T> container, final EntityPlayer playerToCheck) {
        return playerToCheck instanceof EntityPlayerMP && playerToCheck.field_71070_bA.getClass().isAssignableFrom(container.getClass()) && this.sameGui((BaseContainer)playerToCheck.field_71070_bA);
    }
    
    public boolean func_94530_a(final ItemStack p_94530_1_, final Slot p_94530_2_) {
        return p_94530_2_.field_75224_c != this.craftResult && super.func_94530_a(p_94530_1_, p_94530_2_);
    }
    
    protected TileEntity detectInventory() {
        for (final EnumFacing dir : EnumFacing.field_176754_o) {
            final BlockPos neighbor = this.pos.func_177972_a(dir);
            boolean stationPart = false;
            for (final Pair<BlockPos, IBlockState> tinkerPos : this.tinkerStationBlocks) {
                if (((BlockPos)tinkerPos.getLeft()).equals((Object)neighbor)) {
                    stationPart = true;
                    break;
                }
            }
            if (!stationPart) {
                final TileEntity te = this.world.func_175625_s(neighbor);
                if (te != null && te.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, dir.func_176734_d()) && te.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, dir.func_176734_d()) instanceof IItemHandlerModifiable) {
                    return te;
                }
            }
        }
        return null;
    }
    
    public int getPlayerInventoryStart() {
        return this.playerInventoryStart;
    }
    
    public InventoryCrafting getCraftMatrix() {
        return this.craftMatrix;
    }
    
    public void updateLastRecipeFromServer(final IRecipe recipe) {
        this.lastRecipe = recipe;
        this.craftResult.func_70299_a(0, (recipe != null) ? recipe.func_77572_b((InventoryCrafting)this.craftMatrix) : ItemStack.field_190927_a);
    }
    
    public NonNullList<ItemStack> getRemainingItems() {
        if (this.lastRecipe != null && this.lastRecipe.func_77569_a((InventoryCrafting)this.craftMatrix, this.world)) {
            return (NonNullList<ItemStack>)this.lastRecipe.func_179532_b((InventoryCrafting)this.craftMatrix);
        }
        return (NonNullList<ItemStack>)this.craftMatrix.field_70466_a;
    }
    
    static {
        log = LogManager.getLogger("test");
    }
}
