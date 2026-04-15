// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage.items;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.inventory.Container;
import forestry.storage.gui.GuiBackpackT2;
import forestry.storage.gui.GuiBackpack;
import forestry.storage.gui.ContainerBackpack;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import java.util.Locale;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.core.utils.Translator;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import java.util.function.Predicate;
import forestry.core.inventory.StandardStackFilters;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.core.config.Config;
import net.minecraftforge.items.IItemHandler;
import forestry.core.inventory.ItemInventory;
import forestry.core.inventory.ItemHandlerInventoryManipulator;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraft.inventory.IInventory;
import forestry.api.storage.BackpackStowEvent;
import net.minecraftforge.common.MinecraftForge;
import forestry.storage.inventory.ItemInventoryBackpack;
import forestry.storage.BackpackMode;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import forestry.core.gui.IGuiHandlerItem;
import forestry.core.gui.GuiHandler;
import net.minecraft.entity.player.EntityPlayer;
import com.google.common.base.Preconditions;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.storage.EnumBackpackType;
import forestry.api.storage.IBackpackDefinition;
import forestry.core.items.IColoredItem;
import forestry.core.items.ItemWithGui;

public class ItemBackpack extends ItemWithGui implements IColoredItem
{
    private final IBackpackDefinition definition;
    private final EnumBackpackType type;
    @SideOnly(Side.CLIENT)
    private ModelResourceLocation[] models;
    
    public ItemBackpack(final IBackpackDefinition definition, final EnumBackpackType type) {
        Preconditions.checkNotNull((Object)definition, (Object)"Backpack must have a backpack definition.");
        Preconditions.checkNotNull((Object)type, (Object)"Backpack must have a backpack type.");
        this.definition = definition;
        this.type = type;
    }
    
    public IBackpackDefinition getDefinition() {
        return this.definition;
    }
    
    public boolean func_77651_p() {
        return true;
    }
    
    @Override
    protected void openGui(final EntityPlayer entityplayer) {
        GuiHandler.openGui(entityplayer, this, (short)this.type.ordinal());
    }
    
    @Override
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        if (!playerIn.func_70093_af()) {
            return super.func_77659_a(worldIn, playerIn, handIn);
        }
        final ItemStack heldItem = playerIn.func_184586_b(handIn);
        switchMode(heldItem);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)heldItem);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (getInventoryHit(worldIn, pos, facing) != null) {
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (player.func_70093_af()) {
            final ItemStack heldItem = player.func_184586_b(hand);
            return this.evaluateTileHit(heldItem, player, world, pos, side) ? EnumActionResult.PASS : EnumActionResult.FAIL;
        }
        return super.onItemUseFirst(player, world, pos, side, hitX, hitY, hitZ, hand);
    }
    
    public static void tryStowing(final EntityPlayer player, final ItemStack backpackStack, final ItemStack stack) {
        if (getMode(backpackStack) == BackpackMode.LOCKED) {
            return;
        }
        final ItemBackpack backpack = (ItemBackpack)backpackStack.func_77973_b();
        final ItemInventory inventory = new ItemInventoryBackpack(player, backpack.getBackpackSize(), backpackStack);
        if (MinecraftForge.EVENT_BUS.post((Event)new BackpackStowEvent(player, backpack.getDefinition(), (IInventory)inventory, stack))) {
            return;
        }
        if (stack.func_190926_b()) {
            return;
        }
        final IItemHandler itemHandler = inventory.getItemHandler();
        final ItemHandlerInventoryManipulator manipulator = new ItemHandlerInventoryManipulator(itemHandler);
        final ItemStack remainder = manipulator.addStack(stack);
        stack.func_190920_e((remainder == null) ? 0 : remainder.func_190916_E());
    }
    
    private static void switchMode(final ItemStack itemstack) {
        final BackpackMode mode = getMode(itemstack);
        int nextMode = mode.ordinal() + 1;
        if (!Config.enableBackpackResupply && nextMode == BackpackMode.RESUPPLY.ordinal()) {
            ++nextMode;
        }
        nextMode %= BackpackMode.values().length;
        itemstack.func_77964_b(nextMode);
    }
    
    @Nullable
    private static IItemHandler getInventoryHit(final World world, final BlockPos pos, final EnumFacing side) {
        final TileEntity targeted = TileUtil.getTile((IBlockAccess)world, pos);
        return TileUtil.getInventoryFromTile(targeted, side);
    }
    
    private boolean evaluateTileHit(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side) {
        final IItemHandler inventory = getInventoryHit(world, pos, side);
        if (inventory == null) {
            return false;
        }
        if (inventory.getSlots() <= 0) {
            return true;
        }
        if (!world.field_72995_K) {
            final ItemInventoryBackpack backpackInventory = new ItemInventoryBackpack(player, this.getBackpackSize(), stack);
            final BackpackMode mode = getMode(stack);
            if (mode == BackpackMode.RECEIVE) {
                this.receiveFromChest(backpackInventory, inventory);
            }
            else {
                transferToChest(backpackInventory, inventory);
            }
        }
        return true;
    }
    
    private static void transferToChest(final ItemInventoryBackpack backpackInventory, final IItemHandler target) {
        final ItemHandlerInventoryManipulator manipulator = new ItemHandlerInventoryManipulator(backpackInventory.getItemHandler());
        manipulator.transferStacks(target, StandardStackFilters.ALL);
    }
    
    private void receiveFromChest(final ItemInventoryBackpack backpackInventory, final IItemHandler target) {
        final ItemHandlerInventoryManipulator manipulator = new ItemHandlerInventoryManipulator(target);
        manipulator.transferStacks(backpackInventory.getItemHandler(), this.definition.getFilter());
    }
    
    public int getBackpackSize() {
        return getSlotsForType(this.type);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack itemstack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        super.func_77624_a(itemstack, world, list, flag);
        final int occupied = ItemInventory.getOccupiedSlotCount(itemstack);
        final BackpackMode mode = getMode(itemstack);
        final String infoKey = mode.getUnlocalizedInfo();
        if (infoKey != null) {
            list.add(Translator.translateToLocal(infoKey));
        }
        list.add(Translator.translateToLocal("for.gui.slots").replaceAll("%USED", String.valueOf(occupied)).replaceAll("%SIZE", String.valueOf(this.getBackpackSize())));
    }
    
    public String func_77653_i(final ItemStack itemstack) {
        return this.definition.getName(itemstack);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        final EnumBackpackType t = (this.type == EnumBackpackType.NATURALIST) ? EnumBackpackType.NORMAL : this.type;
        final String typeTag = "backpacks/" + t.toString().toLowerCase(Locale.ENGLISH);
        (this.models = new ModelResourceLocation[4])[0] = new ModelResourceLocation("forestry:" + typeTag + "_neutral", "inventory");
        this.models[1] = new ModelResourceLocation("forestry:" + typeTag + "_locked", "inventory");
        this.models[2] = new ModelResourceLocation("forestry:" + typeTag + "_receive", "inventory");
        this.models[3] = new ModelResourceLocation("forestry:" + typeTag + "_resupply", "inventory");
        ModelBakery.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation("forestry:" + typeTag + "_neutral") });
        ModelBakery.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation("forestry:" + typeTag + "_locked") });
        ModelBakery.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation("forestry:" + typeTag + "_receive") });
        ModelBakery.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation("forestry:" + typeTag + "_resupply") });
        manager.registerItemModel(item, (ItemMeshDefinition)new BackpackMeshDefinition());
    }
    
    @Override
    public int getColorFromItemstack(final ItemStack itemstack, final int j) {
        if (j == 0) {
            return this.definition.getPrimaryColour();
        }
        if (j == 1) {
            return this.definition.getSecondaryColour();
        }
        return 16777215;
    }
    
    private static int getSlotsForType(final EnumBackpackType type) {
        switch (type) {
            case NATURALIST: {
                return 125;
            }
            case WOVEN: {
                return 45;
            }
            default: {
                return 15;
            }
        }
    }
    
    public static BackpackMode getMode(final ItemStack backpack) {
        Preconditions.checkArgument(backpack.func_77973_b() instanceof ItemBackpack, (Object)"Item must be a backpack");
        final int meta = backpack.func_77952_i();
        if (meta >= 3) {
            return BackpackMode.RESUPPLY;
        }
        if (meta >= 2) {
            return BackpackMode.RECEIVE;
        }
        if (meta >= 1) {
            return BackpackMode.LOCKED;
        }
        return BackpackMode.NORMAL;
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        final Item oldItem = oldStack.func_77973_b();
        final Item newItem = newStack.func_77973_b();
        return oldItem != newItem || getMode(oldStack) != getMode(newStack);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final ItemStack heldItem, final int data) {
        if (data > EnumBackpackType.values().length) {
            return null;
        }
        final EnumBackpackType type = EnumBackpackType.values()[data];
        switch (type) {
            case NORMAL: {
                return new GuiBackpack(new ContainerBackpack(player, ContainerBackpack.Size.DEFAULT, heldItem));
            }
            case WOVEN: {
                return new GuiBackpackT2(new ContainerBackpack(player, ContainerBackpack.Size.T2, heldItem));
            }
            default: {
                return null;
            }
        }
    }
    
    @Nullable
    @Override
    public Container getContainer(final EntityPlayer player, final ItemStack heldItem, final int data) {
        if (data > EnumBackpackType.values().length) {
            return null;
        }
        final EnumBackpackType type = EnumBackpackType.values()[data];
        switch (type) {
            case NORMAL: {
                return new ContainerBackpack(player, ContainerBackpack.Size.DEFAULT, heldItem);
            }
            case WOVEN: {
                return new ContainerBackpack(player, ContainerBackpack.Size.T2, heldItem);
            }
            default: {
                return null;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    private class BackpackMeshDefinition implements ItemMeshDefinition
    {
        public ModelResourceLocation func_178113_a(final ItemStack stack) {
            final BackpackMode mode = ItemBackpack.getMode(stack);
            return ItemBackpack.this.models[mode.ordinal()];
        }
    }
}
