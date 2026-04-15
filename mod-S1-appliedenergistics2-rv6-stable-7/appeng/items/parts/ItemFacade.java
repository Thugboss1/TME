// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.parts;

import net.minecraft.util.BlockRenderLayer;
import appeng.api.exceptions.MissingDefinitionException;
import net.minecraft.util.ResourceLocation;
import appeng.facade.FacadePart;
import appeng.api.util.AEPartLocation;
import net.minecraft.nbt.NBTTagCompound;
import appeng.core.FacadeConfig;
import appeng.core.AELog;
import net.minecraft.init.Blocks;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import java.util.ArrayList;
import java.util.Collection;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import appeng.api.AEApi;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import java.util.List;
import appeng.api.parts.IAlphaPassItem;
import appeng.facade.IFacadeItem;
import appeng.items.AEBaseItem;

public class ItemFacade extends AEBaseItem implements IFacadeItem, IAlphaPassItem
{
    private static final String TAG_ITEM_ID = "item";
    private static final String TAG_DAMAGE = "damage";
    private List<ItemStack> subTypes;
    
    public ItemFacade() {
        this.subTypes = null;
        this.func_77627_a(true);
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        return AEApi.instance().partHelper().placeBus(player.func_184586_b(hand), pos, side, player, hand, world);
    }
    
    public String func_77653_i(final ItemStack is) {
        try {
            final ItemStack in = this.getTextureItem(is);
            if (!in.func_190926_b()) {
                return super.func_77653_i(is) + " - " + in.func_82833_r();
            }
        }
        catch (final Throwable t) {}
        return super.func_77653_i(is);
    }
    
    @Override
    protected void getCheckedSubItems(final CreativeTabs creativeTab, final NonNullList<ItemStack> itemStacks) {
        this.calculateSubTypes();
        itemStacks.addAll((Collection)this.subTypes);
    }
    
    private void calculateSubTypes() {
        if (this.subTypes == null) {
            this.subTypes = new ArrayList<ItemStack>(1000);
            for (final Object blk : Block.field_149771_c) {
                final Block b = (Block)blk;
                try {
                    final Item item = Item.func_150898_a(b);
                    if (item == Items.field_190931_a) {
                        continue;
                    }
                    final NonNullList<ItemStack> tmpList = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                    b.func_149666_a(b.func_149708_J(), (NonNullList)tmpList);
                    for (final ItemStack l : tmpList) {
                        final ItemStack facade = this.createFacadeForItem(l, false);
                        if (!facade.func_190926_b()) {
                            this.subTypes.add(facade);
                        }
                    }
                }
                catch (final Throwable t) {}
            }
        }
    }
    
    private static boolean hasSimpleModel(final IBlockState blockState) {
        return blockState.func_185901_i() == EnumBlockRenderType.MODEL && !(blockState instanceof IExtendedBlockState) && blockState.func_185917_h();
    }
    
    public ItemStack createFacadeForItem(final ItemStack itemStack, final boolean returnItem) {
        if (itemStack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final Block block = Block.func_149634_a(itemStack.func_77973_b());
        if (block == Blocks.field_150350_a || itemStack.func_77942_o()) {
            return ItemStack.field_190927_a;
        }
        final int metadata = itemStack.func_77973_b().func_77647_b(itemStack.func_77952_i());
        IBlockState blockState;
        try {
            blockState = block.func_176203_a(metadata);
        }
        catch (final Exception e) {
            AELog.debug(e, "Cannot create a facade for " + block.getRegistryName());
            return ItemStack.field_190927_a;
        }
        final boolean areTileEntitiesEnabled = FacadeConfig.instance().allowTileEntityFacades();
        final boolean isWhiteListed = FacadeConfig.instance().isWhiteListed(block, metadata);
        final boolean isModel = blockState.func_185901_i() == EnumBlockRenderType.MODEL;
        final IBlockState defaultState = block.func_176223_P();
        final boolean isTileEntity = block.hasTileEntity(defaultState);
        final boolean isFullCube = block.func_149686_d(defaultState);
        final boolean isTileEntityAllowed = !isTileEntity || (areTileEntitiesEnabled && isWhiteListed);
        final boolean isBlockAllowed = isFullCube || isWhiteListed;
        if (!isModel || !isTileEntityAllowed || !isBlockAllowed) {
            return ItemStack.field_190927_a;
        }
        if (returnItem) {
            return itemStack;
        }
        final ItemStack is = new ItemStack((Item)this);
        final NBTTagCompound data = new NBTTagCompound();
        data.func_74778_a("item", itemStack.func_77973_b().getRegistryName().toString());
        data.func_74768_a("damage", itemStack.func_77952_i());
        is.func_77982_d(data);
        return is;
    }
    
    @Override
    public FacadePart createPartFromItemStack(final ItemStack is, final AEPartLocation side) {
        final ItemStack in = this.getTextureItem(is);
        if (!in.func_190926_b()) {
            return new FacadePart(is, side);
        }
        return null;
    }
    
    @Override
    public ItemStack getTextureItem(final ItemStack is) {
        final NBTTagCompound nbt = is.func_77978_p();
        if (nbt == null) {
            return ItemStack.field_190927_a;
        }
        ResourceLocation itemId;
        int itemDamage;
        if (nbt.func_74764_b("x")) {
            final int[] data = nbt.func_74759_k("x");
            if (data.length != 2) {
                return ItemStack.field_190927_a;
            }
            final Item item = (Item)Item.field_150901_e.func_148754_a(data[0]);
            if (item == null) {
                return ItemStack.field_190927_a;
            }
            itemId = item.getRegistryName();
            itemDamage = data[1];
        }
        else {
            itemId = new ResourceLocation(nbt.func_74779_i("item"));
            itemDamage = nbt.func_74762_e("damage");
        }
        final Item baseItem = (Item)Item.field_150901_e.func_82594_a((Object)itemId);
        if (baseItem == null) {
            return ItemStack.field_190927_a;
        }
        return new ItemStack(baseItem, 1, itemDamage);
    }
    
    @Override
    public IBlockState getTextureBlockState(final ItemStack is) {
        final ItemStack baseItemStack = this.getTextureItem(is);
        if (baseItemStack.func_190926_b()) {
            return Blocks.field_150359_w.func_176223_P();
        }
        final Block block = Block.func_149634_a(baseItemStack.func_77973_b());
        if (block == Blocks.field_150350_a) {
            return Blocks.field_150359_w.func_176223_P();
        }
        final int metadata = baseItemStack.func_77973_b().getMetadata(baseItemStack);
        try {
            return block.func_176203_a(metadata);
        }
        catch (final Exception e) {
            AELog.warn("Block %s has broken getStateFromMeta method for meta %d", block.getRegistryName().toString(), baseItemStack.func_77952_i());
            return Blocks.field_150359_w.func_176223_P();
        }
    }
    
    public List<ItemStack> getFacades() {
        this.calculateSubTypes();
        return this.subTypes;
    }
    
    public ItemStack getCreativeTabIcon() {
        this.calculateSubTypes();
        if (this.subTypes.isEmpty()) {
            return new ItemStack(Items.field_151105_aU);
        }
        return this.subTypes.get(0);
    }
    
    public ItemStack createFromIDs(final int[] ids) {
        final ItemStack facadeStack = AEApi.instance().definitions().items().facade().maybeStack(1).orElseThrow(() -> new MissingDefinitionException("Tried to create a facade, while facades are being deactivated."));
        final Item item = (Item)Item.field_150901_e.func_148754_a(ids[0]);
        if (item == null) {
            return ItemStack.field_190927_a;
        }
        final NBTTagCompound facadeTag = new NBTTagCompound();
        facadeTag.func_74778_a("item", item.getRegistryName().toString());
        facadeTag.func_74768_a("damage", ids[1]);
        facadeStack.func_77982_d(facadeTag);
        return facadeStack;
    }
    
    @Override
    public boolean useAlphaPass(final ItemStack is) {
        final IBlockState blockState = this.getTextureBlockState(is);
        if (blockState == null) {
            return false;
        }
        final Block blk = blockState.func_177230_c();
        return blk.canRenderInLayer(blockState, BlockRenderLayer.TRANSLUCENT);
    }
}
