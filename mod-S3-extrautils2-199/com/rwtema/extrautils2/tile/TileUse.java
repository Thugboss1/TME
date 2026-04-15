// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import com.rwtema.extrautils2.gui.backend.WidgetClickMCButtonChoiceEnum;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.rwtema.extrautils2.utils.datastructures.ThreadLocalBoolean;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.InventoryPlayer;
import java.util.Random;
import java.util.Optional;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import com.rwtema.extrautils2.blocks.BlockAdvInteractor;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.entity.EntityLivingBase;
import com.rwtema.extrautils2.compatibility.BlockCompat;
import net.minecraft.item.ItemBlock;
import com.rwtema.extrautils2.compatibility.ItemCompat;
import net.minecraft.item.ItemSeedFood;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumHand;
import net.minecraft.block.Block;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.world.WorldServer;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraft.util.EnumFacing;
import com.google.common.collect.Iterables;
import net.minecraftforge.items.IItemHandler;
import com.rwtema.extrautils2.itemhandler.InventoryHelper;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.itemhandler.XUTileItemStackHandler;
import com.rwtema.extrautils2.fakeplayer.XUFakePlayer;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import com.rwtema.extrautils2.itemhandler.StackDump;
import net.minecraftforge.items.ItemStackHandler;

public class TileUse extends TileAdvInteractor
{
    private final ItemStackHandler contents;
    private final StackDump extraStacks;
    private final NBTSerializable.NBTBoolean sneak;
    NBTSerializable.NBTEnum<Button> button;
    NBTSerializable.NBTEnum<Mode> mode;
    NBTSerializable.NBTEnum<Select> select;
    private XUFakePlayer fakePlayer;
    
    public TileUse() {
        this.contents = this.registerNBT("contents", new XUTileItemStackHandler(9, this));
        this.extraStacks = this.registerNBT("extrastacks", new StackDump());
        this.sneak = this.registerNBT("sneak", new NBTSerializable.NBTBoolean(false));
        this.button = this.registerNBT("button", new NBTSerializable.NBTEnum<Button>(Button.RIGHT_CLICK));
        this.mode = this.registerNBT("mode", new NBTSerializable.NBTEnum<Mode>(Mode.GENERIC_CLICK));
        this.select = this.registerNBT("select", new NBTSerializable.NBTEnum<Select>(Select.RANDOM_SLOT));
    }
    
    @Override
    protected Iterable<ItemStack> getDropHandler() {
        return Iterables.concat((Iterable)InventoryHelper.getItemHandlerIterator((IItemHandler)this.contents), (Iterable)this.extraStacks, (Iterable)InventoryHelper.getItemHandlerIterator((IItemHandler)this.upgrades));
    }
    
    public IItemHandler getItemHandler(final EnumFacing facing) {
        return (IItemHandler)this.contents;
    }
    
    public boolean operate() {
        if (!this.extraStacks.stacks.isEmpty()) {
            this.extraStacks.attemptDump((IItemHandler)this.contents);
            return false;
        }
        final EnumFacing side = (EnumFacing)this.getBlockState().func_177229_b((IProperty)XUBlockStateCreator.ROTATION_ALL);
        BlockPos pos = this.func_174877_v().func_177972_a(side);
        World world = this.field_145850_b;
        final TileEntity tileEntity = world.func_175625_s(pos);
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
            pos = (BlockPos)pair.getRight();
        }
        int slotNo = 0;
        ItemStack stack = null;
        switch (this.select.value) {
            case UPPER_LEFT_SLOT_ONLY: {
                slotNo = 0;
                stack = this.contents.getStackInSlot(slotNo);
                break;
            }
            case RANDOM_SLOT: {
                final int[] ind = new int[9];
                final Random rand = world.field_73012_v;
                for (int i = 1; i < ind.length; ++i) {
                    final int j = rand.nextInt(1 + i);
                    ind[i] = ind[j];
                    ind[j] = i;
                }
                final int[] array = ind;
                for (int length = array.length, n = 0; n < length; ++n) {
                    final int k = slotNo = array[n];
                    stack = this.contents.getStackInSlot(k);
                    if (StackHelper.isNonNull(stack)) {
                        break;
                    }
                }
                break;
            }
        }
        if (this.fakePlayer == null) {
            this.fakePlayer = new XUFakePlayer((WorldServer)this.field_145850_b, this.owner, Lang.getItemName(this.getXUBlock()));
        }
        this.fakePlayer.setLocationEdge(pos, side);
        this.fakePlayer.clearInventory();
        final InventoryPlayer inventory = this.fakePlayer.field_71071_by;
        for (int i = 0; i < 9; ++i) {
            inventory.func_70299_a(i, StackHelper.safeCopy(this.contents.getStackInSlot(i)));
        }
        inventory.field_70461_c = slotNo;
        this.fakePlayer.updateAttributes();
        this.fakePlayer.func_70095_a(this.sneak.value);
        final ItemStack copy = inventory.func_70301_a(slotNo);
        final IBlockState blockState = world.func_180495_p(pos);
        final float hitX = (float)(this.fakePlayer.field_70165_t - pos.func_177958_n());
        final float hitY = (float)(this.fakePlayer.field_70163_u - pos.func_177956_o());
        final float hitZ = (float)(this.fakePlayer.field_70161_v - pos.func_177952_p());
        boolean success = false;
        try {
            Label_1918: {
                switch (this.mode.value) {
                    case GENERIC_CLICK: {
                        if (StackHelper.isNonNull(copy)) {
                            switch (this.button.value) {
                                case LEFT_CLICK: {
                                    this.fakePlayer.field_71134_c.func_180784_a(pos, side);
                                    for (int l = 0; l < 20; ++l) {
                                        this.fakePlayer.field_71134_c.func_73075_a();
                                    }
                                    this.fakePlayer.field_71134_c.func_180785_a(pos);
                                    this.fakePlayer.field_71134_c.func_180238_e();
                                    success = true;
                                    break;
                                }
                                case RIGHT_CLICK: {
                                    success = (this.fakePlayer.field_71134_c.func_187250_a((EntityPlayer)this.fakePlayer, world, copy, EnumHand.MAIN_HAND) == EnumActionResult.SUCCESS);
                                    break;
                                }
                            }
                            break;
                        }
                        break;
                    }
                    case PLACE_BLOCK: {
                        if (this.button.value != Button.RIGHT_CLICK || !StackHelper.isNonNull(copy) || !blockState.func_177230_c().func_176200_f((IBlockAccess)world, pos)) {
                            break;
                        }
                        if (copy.func_77973_b() instanceof ItemSeedFood) {
                            success = (ItemCompat.invokeOnItemUse(copy, (EntityPlayer)this.fakePlayer, world, pos.func_177977_b(), EnumHand.MAIN_HAND, EnumFacing.UP, hitX, hitY, hitZ) == EnumActionResult.SUCCESS);
                            break;
                        }
                        if (copy.func_77973_b() instanceof ItemBlock) {
                            final ItemBlock itemBlock = (ItemBlock)copy.func_77973_b();
                            if (!world.field_72995_K) {
                                final int m = itemBlock.func_77647_b(copy.func_77960_j());
                                final IBlockState placedState = BlockCompat.invokeGetStateForPlacement(itemBlock.func_179223_d(), world, pos, side, hitX, hitY, hitZ, m, (EntityLivingBase)this.fakePlayer, EnumHand.MAIN_HAND, stack);
                                if (placedState.func_177230_c().func_176198_a(world, pos, side) && itemBlock.placeBlockAt(copy, (EntityPlayer)this.fakePlayer, world, pos, side, hitX, hitY, hitZ, placedState)) {
                                    success = true;
                                    StackHelper.decrease(copy);
                                }
                            }
                            break;
                        }
                        break;
                    }
                    case USE_ITEM_ON_BLOCK: {
                        switch (this.button.value) {
                            case LEFT_CLICK: {
                                final PlayerInteractEvent.LeftClickBlock event2 = ForgeHooks.onLeftClickBlock((EntityPlayer)this.fakePlayer, pos, side, ForgeHooks.rayTraceEyeHitVec((EntityLivingBase)this.fakePlayer, 2.0));
                                if (!event2.isCanceled() && event2.getUseItem() != Event.Result.DENY) {
                                    EventHandler.cancelClickBlock.set(true);
                                    this.fakePlayer.field_71134_c.func_180784_a(pos, side);
                                    EventHandler.cancelClickBlock.set(false);
                                    for (int m = 0; m < 20; ++m) {
                                        this.fakePlayer.field_71134_c.func_73075_a();
                                    }
                                    this.fakePlayer.field_71134_c.func_180785_a(pos);
                                    this.fakePlayer.field_71134_c.func_180238_e();
                                    success = true;
                                    break;
                                }
                                success = false;
                                break;
                            }
                            case RIGHT_CLICK: {
                                if (!StackHelper.isNonNull(copy)) {
                                    break;
                                }
                                final PlayerInteractEvent.RightClickBlock event3 = BlockCompat.onRightClickBlock((EntityPlayer)this.fakePlayer, EnumHand.MAIN_HAND, copy, pos, side, ForgeHooks.rayTraceEyeHitVec((EntityLivingBase)this.fakePlayer, 2.0));
                                if (!event3.isCanceled() && event3.getUseItem() != Event.Result.DENY) {
                                    success = (ItemCompat.invokeOnItemUseFirst(copy, (EntityPlayer)this.fakePlayer, world, pos, side, hitX, hitY, hitZ, EnumHand.MAIN_HAND) != EnumActionResult.PASS || copy.func_179546_a((EntityPlayer)this.fakePlayer, world, pos, EnumHand.MAIN_HAND, side, hitX, hitY, hitZ) == EnumActionResult.SUCCESS);
                                    break;
                                }
                                break;
                            }
                        }
                        break;
                    }
                    case ACTIVATE_BLOCK_WITH_ITEM: {
                        switch (this.button.value) {
                            case LEFT_CLICK: {
                                success = true;
                                final PlayerInteractEvent.LeftClickBlock event2 = ForgeHooks.onLeftClickBlock((EntityPlayer)this.fakePlayer, pos, side, ForgeHooks.rayTraceEyeHitVec((EntityLivingBase)this.fakePlayer, 2.0));
                                if (!event2.isCanceled() && event2.getUseBlock() != Event.Result.DENY) {
                                    blockState.func_177230_c().func_180649_a(world, pos, (EntityPlayer)this.fakePlayer);
                                    world.func_175719_a((EntityPlayer)null, pos, side);
                                    break;
                                }
                                break;
                            }
                            case RIGHT_CLICK: {
                                final PlayerInteractEvent.RightClickBlock event3 = BlockCompat.onRightClickBlock((EntityPlayer)this.fakePlayer, EnumHand.MAIN_HAND, copy, pos, side, ForgeHooks.rayTraceEyeHitVec((EntityLivingBase)this.fakePlayer, 2.0));
                                success = (event3.isCanceled() || event3.getUseBlock() == Event.Result.DENY || CompatHelper.activateBlock(blockState.func_177230_c(), world, pos, blockState, (EntityPlayer)this.fakePlayer, EnumHand.MAIN_HAND, copy, side, hitX, hitY, hitZ));
                                break;
                            }
                        }
                        break;
                    }
                    case USE_ITEM: {
                        success = false;
                        if (StackHelper.isNonNull(copy) && this.button.value == Button.RIGHT_CLICK) {
                            this.fakePlayer.field_71134_c.func_187250_a((EntityPlayer)this.fakePlayer, world, copy, EnumHand.MAIN_HAND);
                            break;
                        }
                        break;
                    }
                    case ENTITY: {
                        BlockAdvInteractor.Use.rayTraceFlag.set(true);
                        final Vec3d start = new Vec3d(this.fakePlayer.field_70165_t, this.fakePlayer.field_70163_u + this.fakePlayer.func_70047_e(), this.fakePlayer.field_70161_v);
                        final Vec3d vec3d1 = this.fakePlayer.getVectorForRotationPublic(this.fakePlayer.field_70125_A, this.fakePlayer.field_70177_z);
                        Vec3d end = start.func_72441_c(vec3d1.field_72450_a * 3.0, vec3d1.field_72448_b * 3.0, vec3d1.field_72449_c * 3.0);
                        final RayTraceResult trace = world.func_147447_a(start, end, false, false, true);
                        BlockAdvInteractor.Use.rayTraceFlag.set(false);
                        if (trace != null && trace.field_72307_f != null) {
                            end = trace.field_72307_f;
                        }
                        Entity entity = null;
                        final List<Entity> list = world.func_72872_a((Class)Entity.class, new AxisAlignedBB(pos));
                        if (list.isEmpty()) {
                            break;
                        }
                        double d6 = 0.0;
                        Entity fallback = null;
                        for (final Entity ent : list) {
                            if (ent.func_70067_L() && !ent.field_70145_X && (this.button.value != Button.LEFT_CLICK || (!(entity instanceof EntityItem) && !(entity instanceof EntityXPOrb) && !(entity instanceof EntityArrow)))) {
                                fallback = ent;
                                final AxisAlignedBB axisalignedbb = ent.func_174813_aQ().func_186662_g(0.30000001192092896);
                                final RayTraceResult raytraceresult1 = axisalignedbb.func_72327_a(start, end);
                                if (raytraceresult1 == null) {
                                    continue;
                                }
                                final double d7 = start.func_72436_e(raytraceresult1.field_72307_f);
                                if (d7 >= d6 && d6 != 0.0) {
                                    continue;
                                }
                                entity = ent;
                                d6 = d7;
                            }
                        }
                        if (entity == null) {
                            entity = fallback;
                        }
                        if (entity == null) {
                            break;
                        }
                        switch (this.button.value) {
                            case LEFT_CLICK: {
                                if (!(entity instanceof EntityItem) && !(entity instanceof EntityXPOrb) && !(entity instanceof EntityArrow)) {
                                    this.fakePlayer.updateCooldown();
                                    this.fakePlayer.func_71059_n(entity);
                                    break Label_1918;
                                }
                                break Label_1918;
                            }
                            case RIGHT_CLICK: {
                                CompatHelper.interactOn((EntityPlayer)this.fakePlayer, entity, EnumHand.MAIN_HAND, copy);
                                break Label_1918;
                            }
                        }
                        break;
                    }
                }
            }
        }
        catch (final Exception throwable) {
            this.fakePlayer.clearInventory();
            this.fakePlayer.func_70095_a(false);
            throw new RuntimeException("Error while interacting with block " + blockState + " with " + copy + ". Method:" + this.mode.value + "  Button:" + this.button.value, throwable);
        }
        if (StackHelper.isNonNull(copy)) {
            this.fakePlayer.func_184811_cZ().func_185145_a(copy.func_77973_b(), 0);
            this.fakePlayer.updateCooldown();
        }
        for (int l = 0; l < 9; ++l) {
            ItemStack slot = inventory.func_70301_a(l);
            if (StackHelper.isNonNull(slot) && StackHelper.isEmpty(slot)) {
                slot = StackHelper.empty();
            }
            inventory.func_70299_a(l, StackHelper.empty());
            this.contents.setStackInSlot(l, StackHelper.safeCopy(slot));
        }
        for (int l = 9; l < inventory.func_70302_i_(); ++l) {
            ItemStack stackInSlot = inventory.func_70301_a(l);
            if (StackHelper.isNonNull(stackInSlot) && StackHelper.getStacksize(stackInSlot) > 0) {
                stackInSlot = InventoryHelper.insert((IItemHandler)this.contents, stackInSlot, false);
                if (StackHelper.isNonNull(stackInSlot)) {
                    this.extraStacks.addStack(stackInSlot);
                }
            }
        }
        inventory.func_174888_l();
        this.fakePlayer.func_70095_a(false);
        this.fakePlayer.updateAttributes();
        if (tileEntity instanceof IRemoteTarget) {
            ((IRemoteTarget)tileEntity).onSuccessfulInteract(world, pos, side, success);
        }
        return true;
    }
    
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new ContainerUser(player);
    }
    
    enum Select
    {
        RANDOM_SLOT, 
        UPPER_LEFT_SLOT_ONLY;
    }
    
    enum Button
    {
        RIGHT_CLICK, 
        LEFT_CLICK;
    }
    
    enum Mode
    {
        GENERIC_CLICK, 
        PLACE_BLOCK, 
        USE_ITEM_ON_BLOCK, 
        ACTIVATE_BLOCK_WITH_ITEM, 
        USE_ITEM, 
        ENTITY;
    }
    
    private static class EventHandler
    {
        static ThreadLocalBoolean cancelClickBlock;
        
        @SubscribeEvent
        public void appropriateType(final PlayerInteractEvent.LeftClickBlock event) {
            if (EventHandler.cancelClickBlock.get()) {
                event.setUseBlock(Event.Result.DENY);
            }
        }
        
        static {
            EventHandler.cancelClickBlock = new ThreadLocalBoolean(false);
        }
    }
    
    private class ContainerUser extends DynamicContainerTile
    {
        public ContainerUser(final EntityPlayer player) {
            super(TileUse.this);
            this.addTitle("User");
            this.crop();
            this.addWidget(TileUse.this.upgrades.getSpeedUpgradeSlot(140, this.height + 4 + 36));
            for (int x = 0; x < 3; ++x) {
                for (int y = 0; y < 3; ++y) {
                    this.addWidget(new WidgetSlotItemHandler((IItemHandler)TileUse.this.contents, x + y * 3, 58 + 18 * x, this.height + 4 + 18 * y));
                }
            }
            this.addWidget(TileAdvInteractor.getRSWidget(140, this.height + 4 + 18, TileUse.this.redstone_state, TileUse.this.pulses));
            this.crop();
            IWidget w;
            this.addWidget(w = new WidgetClickMCButtonChoiceEnum<Object>(4, this.height, TileUse.this.mode));
            this.crop();
            this.addWidget(w = new WidgetClickMCButtonChoiceEnum<Object>(4, this.height, TileUse.this.button));
            this.crop();
            this.addWidget(w = new WidgetClickMCButtonChoiceEnum<Object>(4, this.height, TileUse.this.select));
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
    }
}
