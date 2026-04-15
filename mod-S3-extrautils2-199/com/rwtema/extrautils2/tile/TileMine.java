// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import com.rwtema.extrautils2.items.ItemIngredients;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.google.common.collect.ImmutableList;
import java.util.List;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.entity.player.InventoryPlayer;
import java.util.LinkedList;
import net.minecraft.block.state.IBlockState;
import java.util.Optional;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.backend.model.XUBlockState;
import com.rwtema.extrautils2.eventhandlers.ItemCaptureHandler;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.block.Block;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.world.WorldServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraft.util.EnumFacing;
import com.google.common.collect.Iterables;
import com.rwtema.extrautils2.itemhandler.InventoryHelper;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Items;
import javax.annotation.Nonnull;
import net.minecraftforge.items.IItemHandlerModifiable;
import com.rwtema.extrautils2.itemhandler.PublicWrapper;
import com.rwtema.extrautils2.itemhandler.XUTileItemStackHandler;
import com.rwtema.extrautils2.fakeplayer.XUFakePlayer;
import com.rwtema.extrautils2.itemhandler.SingleStackHandler;
import com.rwtema.extrautils2.itemhandler.StackDump;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraft.item.ItemStack;

public class TileMine extends TileAdvInteractor
{
    private static final ItemStack genericDigger;
    private final ItemStackHandler contents;
    public final IItemHandler publicHandler;
    private final StackDump extraStacks;
    private ItemStack diggerTool;
    private final SingleStackHandler enchants;
    private XUFakePlayer fakePlayer;
    
    public TileMine() {
        this.contents = this.registerNBT("contents", new XUTileItemStackHandler(9, this));
        this.publicHandler = (IItemHandler)new PublicWrapper.Extract((IItemHandlerModifiable)this.contents);
        this.extraStacks = this.registerNBT("extrastacks", new StackDump());
        this.enchants = this.registerNBT("enchants", new SingleStackHandler() {
            @Override
            protected int getStackLimit(@Nonnull final ItemStack stack) {
                if (stack.func_77973_b() != Items.field_151134_bR) {
                    return 0;
                }
                final Map<Enchantment, Integer> map = EnchantmentHelper.func_82781_a(stack);
                if (map.isEmpty()) {
                    return 0;
                }
                for (final Enchantment enchantment : map.keySet()) {
                    if (enchantment.func_92089_a(TileMine.genericDigger)) {
                        return 1;
                    }
                }
                return 0;
            }
            
            @Override
            protected void onContentsChanged() {
                TileMine.this.func_70296_d();
                TileMine.this.diggerTool = null;
            }
        });
    }
    
    @Override
    protected Iterable<ItemStack> getDropHandler() {
        return Iterables.concat((Iterable)InventoryHelper.getItemHandlerIterator((IItemHandler)this.contents), (Iterable)this.extraStacks, (Iterable)InventoryHelper.getItemHandlerIterator((IItemHandler)this.enchants), (Iterable)InventoryHelper.getItemHandlerIterator((IItemHandler)this.upgrades));
    }
    
    public IItemHandler getItemHandler(final EnumFacing facing) {
        return this.publicHandler;
    }
    
    public boolean operate() {
        if (!this.extraStacks.stacks.isEmpty()) {
            this.extraStacks.attemptDump((IItemHandler)this.contents);
            return false;
        }
        boolean success = false;
        final XUBlockState state = this.getBlockState();
        final EnumFacing side = (EnumFacing)state.func_177229_b((IProperty)XUBlockStateCreator.ROTATION_ALL);
        BlockPos offset = this.func_174877_v().func_177972_a(side);
        World world = this.field_145850_b;
        final TileEntity tileEntity = world.func_175625_s(offset);
        if (tileEntity instanceof IRemoteTarget) {
            if (world.field_72995_K) {
                return true;
            }
            final Optional<Pair<World, BlockPos>> targetPos = ((IRemoteTarget)tileEntity).getTargetPos();
            if (!targetPos.isPresent()) {
                return false;
            }
            final Pair<World, BlockPos> pair = targetPos.get();
            world = (World)pair.getLeft();
            offset = (BlockPos)pair.getRight();
        }
        if (world.func_175623_d(offset)) {
            return false;
        }
        if (this.fakePlayer == null) {
            this.fakePlayer = new XUFakePlayer((WorldServer)world, this.owner, Lang.getItemName(this.getXUBlock()));
        }
        if (StackHelper.isNull(this.diggerTool)) {
            this.diggerTool = TileMine.genericDigger.func_77946_l();
            final ItemStack enchantsStack = this.enchants.getStack();
            if (StackHelper.isNonNull(enchantsStack)) {
                EnchantmentHelper.func_82782_a(EnchantmentHelper.func_82781_a(enchantsStack), this.diggerTool);
            }
        }
        final IBlockState blockState = world.func_180495_p(offset);
        if (blockState.func_185904_a().func_76224_d()) {
            return false;
        }
        final float hardness = blockState.func_185903_a((EntityPlayer)this.fakePlayer, world, offset);
        if (hardness == 0.0f) {
            return false;
        }
        this.fakePlayer.func_184611_a(EnumHand.MAIN_HAND, this.diggerTool.func_77946_l());
        this.fakePlayer.setLocationEdge(offset, side);
        ItemCaptureHandler.startCapturing();
        success = this.fakePlayer.field_71134_c.func_180237_b(offset);
        final LinkedList<ItemStack> stacks = ItemCaptureHandler.stopCapturing();
        for (final ItemStack stack : stacks) {
            InventoryHelper.insertWithRunoff((IItemHandler)this.contents, stack, this.extraStacks);
        }
        this.fakePlayer.func_184611_a(EnumHand.MAIN_HAND, StackHelper.empty());
        final InventoryPlayer inventory = this.fakePlayer.field_71071_by;
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            final ItemStack stack2 = inventory.func_70301_a(i);
            if (StackHelper.isNonNull(stack2) && StackHelper.getStacksize(stack2) > 0) {
                InventoryHelper.insertWithRunoff((IItemHandler)this.contents, stack2, this.extraStacks);
            }
        }
        this.fakePlayer.clearInventory();
        if (tileEntity instanceof IRemoteTarget) {
            ((IRemoteTarget)tileEntity).onSuccessfulInteract(world, this.field_174879_c, side, success);
        }
        return true;
    }
    
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new ContainerMiner(player);
    }
    
    static {
        genericDigger = new ItemStack(Items.field_151046_w, 1);
    }
    
    private class ContainerMiner extends DynamicContainerTile
    {
        public ContainerMiner(final EntityPlayer player) {
            super(TileMine.this);
            this.addTitle("Miner");
            this.crop();
            for (int x = 0; x < 3; ++x) {
                for (int y = 0; y < 3; ++y) {
                    this.addWidget(new WidgetSlotItemHandler((IItemHandler)TileMine.this.contents, x + y * 3, 58 + 18 * x, this.height + 4 + 18 * y));
                }
            }
            this.addWidget(new WidgetSlotItemHandler(TileMine.this.enchants, 0, this.height + 4 + 18, 4) {
                @SideOnly(Side.CLIENT)
                @Override
                public List<String> getToolTip() {
                    if (!this.func_75216_d()) {
                        return (List<String>)ImmutableList.of((Object)Lang.translate("Enchanted Book"));
                    }
                    return null;
                }
                
                @SideOnly(Side.CLIENT)
                @Override
                public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                    super.renderBackground(manager, gui, guiLeft, guiTop);
                    if (!this.func_75216_d()) {
                        final ItemStack stack = ItemIngredients.Type.ENCHANTED_BOOK_SKELETON.newStack();
                        gui.renderStack(stack, guiLeft + this.getX() + 1, guiTop + this.getY() + 1, "");
                    }
                }
            });
            this.addWidget(TileAdvInteractor.getRSWidget(140, this.height + 4 + 18, TileMine.this.redstone_state, TileMine.this.pulses));
            this.addWidget(TileMine.this.upgrades.getSpeedUpgradeSlot(140, this.height + 4 + 36));
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
    }
}
