// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.inventory.Slot;
import com.rwtema.extrautils2.gui.backend.WidgetClickMCButtonChoices;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraftforge.items.IItemHandlerModifiable;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import com.rwtema.extrautils2.itemhandler.SingleStackHandlerBase;
import com.rwtema.extrautils2.gui.backend.IWidget;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import com.rwtema.extrautils2.backend.model.Textures;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import net.minecraft.client.renderer.texture.TextureManager;
import com.rwtema.extrautils2.gui.backend.WidgetBase;
import com.rwtema.extrautils2.gui.backend.WidgetSlotGhost;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import com.mojang.realmsclient.gui.ChatFormatting;
import com.rwtema.extrautils2.compatibility.CompatHelper112;
import java.util.List;
import net.minecraft.entity.player.InventoryPlayer;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraftforge.oredict.OreDictionary;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.utils.helpers.CollectionHelper;
import com.rwtema.extrautils2.utils.helpers.NBTHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import com.rwtema.extrautils2.api.items.IItemFilter;
import com.rwtema.extrautils2.backend.XUItemFlatMetadata;

public class ItemFilterItems extends XUItemFlatMetadata implements IItemFilter, IDynamicHandler
{
    public static final int NUM_SLOTS = 16;
    public static final String NBT_KEY_FLAGS = "Flags";
    
    public ItemFilterItems() {
        super(new String[] { "filter_item" });
    }
    
    public static boolean getFlag(final ItemStack filter, final FLAG flag) {
        final NBTTagCompound nbt = filter.func_77978_p();
        final int i = (nbt == null) ? 0 : nbt.func_74762_e("Flags");
        return (i & flag.meta) != 0x0;
    }
    
    public static void setFlag(final ItemStack filter, final FLAG flag, final boolean value) {
        if (!value && !filter.func_77942_o()) {
            return;
        }
        final NBTTagCompound nbt = NBTHelper.getOrInitTagCompound(filter);
        int flags = nbt.func_74762_e("Flags");
        if (value) {
            flags ^= flag.meta;
        }
        else {
            flags &= ~flag.meta;
        }
        if (flags == 0) {
            nbt.func_82580_o("Flags");
            if (nbt.func_82582_d()) {
                filter.func_77982_d((NBTTagCompound)null);
            }
        }
        else if (flags == (byte)flags) {
            nbt.func_74774_a("Flags", (byte)flags);
        }
        else {
            nbt.func_74768_a("Flags", (int)(byte)flags);
        }
    }
    
    public static ItemStack getGhostStack(final ItemStack filter, final int i) {
        final NBTTagCompound nbt = filter.func_77978_p();
        final String stringDigit = CollectionHelper.STRING_DIGITS[i];
        if (nbt == null || !nbt.func_150297_b(stringDigit, 10)) {
            return StackHelper.empty();
        }
        return StackHelper.loadFromNBT(nbt.func_74775_l(stringDigit));
    }
    
    public static void putGhostStack(final ItemStack filter, final int i, final ItemStack result) {
        if (StackHelper.isNull(result) && !filter.func_77942_o()) {
            return;
        }
        final NBTTagCompound nbt = NBTHelper.getOrInitTagCompound(filter);
        final String stringDigit = CollectionHelper.STRING_DIGITS[i];
        if (StackHelper.isNull(result)) {
            nbt.func_82580_o(stringDigit);
            if (nbt.func_82582_d()) {
                filter.func_77982_d((NBTTagCompound)null);
            }
        }
        else {
            final NBTTagCompound nbtTagCompound = result.serializeNBT();
            nbt.func_74782_a(stringDigit, (NBTBase)nbtTagCompound);
        }
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, @Nonnull final ItemStack newStack, final boolean slotChanged) {
        return StackHelper.isNull(oldStack) || StackHelper.isNull(newStack) || oldStack.func_77973_b() != this || newStack.func_77973_b() != this;
    }
    
    @Override
    public boolean isItemFilter(@Nonnull final ItemStack filterStack) {
        return true;
    }
    
    @Override
    public boolean matches(@Nonnull final ItemStack filterStack, final ItemStack target) {
        if (!filterStack.func_77942_o()) {
            return false;
        }
        final boolean inverted = getFlag(filterStack, FLAG.INVERTED);
        if (StackHelper.isNull(target)) {
            return inverted;
        }
        final boolean useOreDic = getFlag(filterStack, FLAG.USE_ORE_DICTIONARY);
        final boolean useMeta = !getFlag(filterStack, FLAG.IGNORE_METADATA);
        final boolean useNBT = !getFlag(filterStack, FLAG.IGNORE_NBT);
        for (int i = 0; i < 16; ++i) {
            final ItemStack ghostStack = getGhostStack(filterStack, i);
            if (!StackHelper.isNull(ghostStack)) {
                final Item item = ghostStack.func_77973_b();
                if (item instanceof IItemFilter) {
                    final IItemFilter filter = (IItemFilter)item;
                    if (filter.matches(ghostStack, target) == !inverted) {
                        return !inverted;
                    }
                }
                if (useOreDic) {
                    final int[] ghostOreIDs = OreDictionary.getOreIDs(ghostStack);
                    final int[] targetOreIDs = OreDictionary.getOreIDs(ghostStack);
                    for (final int a : ghostOreIDs) {
                        for (final int b : targetOreIDs) {
                            if (a == b) {
                                return !inverted;
                            }
                        }
                    }
                }
                if (item == target.func_77973_b()) {
                    if (!useMeta || ghostStack.func_77960_j() == target.func_77960_j()) {
                        if (!useNBT || ItemStack.func_77970_a(ghostStack, target)) {
                            return !inverted;
                        }
                    }
                }
            }
        }
        return inverted;
    }
    
    @Nonnull
    @Override
    public ActionResult<ItemStack> onItemRightClickBase(@Nonnull final ItemStack itemStackIn, final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        if (!worldIn.field_72995_K) {
            this.openItemGui(playerIn);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
    }
    
    @Override
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        if (player == null) {
            return null;
        }
        final InventoryPlayer inventory = player.field_71071_by;
        final int slot = inventory.field_70461_c;
        final ItemStack heldItem = player.func_184614_ca();
        if (StackHelper.isNull(heldItem) || heldItem.func_77973_b() != this) {
            return null;
        }
        return new FilterConfigContainer(player, slot, heldItem);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        if (!stack.func_77942_o()) {
            return;
        }
        for (int i = 0; i < 16; ++i) {
            final ItemStack ghostStack = getGhostStack(stack, i);
            if (!StackHelper.isNull(ghostStack)) {
                final String resourceName = "" + Item.field_150901_e.func_177774_c((Object)ghostStack.func_77973_b());
                final List<String> list = CompatHelper112.getTooltip(ghostStack, playerIn, false);
                for (int j = 0; j < list.size(); ++j) {
                    final String s = list.get(j);
                    final String noFormatting = ChatFormatting.stripFormatting(s).trim();
                    if (!noFormatting.isEmpty()) {
                        if (!noFormatting.equals(resourceName)) {
                            if (j == 0) {
                                tooltip.add(ChatFormatting.GRAY + StringHelper.format(1 + i) + " -- " + ChatFormatting.WHITE + s);
                            }
                            else {
                                tooltip.add(ChatFormatting.GRAY + "      " + s);
                            }
                        }
                    }
                }
            }
        }
        tooltip.add("");
        for (final FLAG flag : FLAG.values()) {
            final boolean b = getFlag(stack, flag);
            if (b) {
                tooltip.add(ChatFormatting.BLUE + Lang.translate(flag.name()));
            }
        }
    }
    
    enum FLAG
    {
        INVERTED, 
        IGNORE_NBT, 
        IGNORE_METADATA, 
        USE_ORE_DICTIONARY;
        
        public final int meta;
        public final String ON_KEY;
        public final String OFF_KEY;
        
        private FLAG() {
            this.meta = 1 << this.ordinal();
            this.ON_KEY = this.name() + " ON";
            this.OFF_KEY = this.name() + " OFF";
        }
    }
    
    public class FilterConfigContainer extends DynamicContainer
    {
        private final EntityPlayer player;
        private final int slot;
        WidgetSlotGhost[] ghostSlots;
        
        public FilterConfigContainer(final EntityPlayer player, final int slot, final ItemStack heldItem) {
            this.ghostSlots = new WidgetSlotGhost[16];
            this.player = player;
            this.slot = slot;
            final int NUM_COLUMNS = (int)Math.sqrt(16.0);
            final int inner_filter_w = NUM_COLUMNS * 18;
            final int filter_w = inner_filter_w * 14 / 8;
            final int filter_h_offset = filter_w * 3 / 14 - 5;
            final WidgetBase filter_item = new WidgetBase(85 - filter_w / 2, 5, filter_w, filter_w) {
                @Override
                public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                    final TextureAtlasSprite sprite = Textures.getSprite("filter_item");
                    if (sprite == null) {
                        return;
                    }
                    manager.func_110577_a(TextureMap.field_110575_b);
                    GlStateManager.func_179147_l();
                    GlStateManager.func_179112_b(770, 771);
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.5f);
                    gui.drawTexturedModalRect(guiLeft + this.x, guiTop + this.y, (float)this.w, (float)this.h, sprite.func_94214_a(1.0), sprite.func_94207_b(1.0), sprite.func_94214_a(15.0), sprite.func_94207_b(15.0));
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                }
            };
            this.addWidget(filter_item);
            this.addTitle(Lang.getItemName(ItemFilterItems.this), false);
            for (int i = 0; i < 16; ++i) {
                final int slotX = i % NUM_COLUMNS;
                final int slotY = i / NUM_COLUMNS;
                final int dSlot = i;
                this.addWidget(this.ghostSlots[i] = new WidgetSlotGhost((IItemHandlerModifiable)new SingleStackHandlerBase() {
                    @ItemStackNonNull
                    @Override
                    public ItemStack getStack() {
                        return ItemFilterItems.getGhostStack(heldItem, dSlot);
                    }
                    
                    @Override
                    public void setStack(@ItemStackNonNull final ItemStack stack) {
                        ItemFilterItems.putGhostStack(heldItem, dSlot, stack);
                    }
                }, dSlot, 85 - NUM_COLUMNS * 9 + slotX * 18, 10 + filter_h_offset + slotY * 18));
            }
            this.crop();
            final FLAG[] values;
            final FLAG[] flagValues = values = FLAG.values();
            for (final FLAG flag : values) {
                final int j = flag.ordinal();
                final int dx = j % 2;
                final int dy = j / 2;
                int x = 5 + dx * 162 / 2;
                if (dx == 0) {
                    x = 5;
                }
                else {
                    final int w = 8 + Math.max(ExtraUtils2.proxy.apply(DynamicContainer.STRING_WIDTH_FUNCTION, Lang.translate(flag.OFF_KEY)), ExtraUtils2.proxy.apply(DynamicContainer.STRING_WIDTH_FUNCTION, Lang.translate(flag.ON_KEY)));
                    x = 162 - w;
                }
                final int y = 10 + filter_h_offset + NUM_COLUMNS * 18 + 4 + dy * 18;
                this.addWidget(new WidgetClickMCButtonChoices<Boolean>(x, y) {
                    @Override
                    protected void onSelectedServer(final Boolean marker) {
                        ItemFilterItems.setFlag(heldItem, flag, marker);
                    }
                    
                    @Override
                    public Boolean getSelectedValue() {
                        return ItemFilterItems.getFlag(heldItem, flag);
                    }
                }.addChoice(false, Lang.translate(flag.OFF_KEY), flag.OFF_KEY).addChoice(true, Lang.translate(flag.ON_KEY), flag.ON_KEY));
            }
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
        
        public boolean func_75145_c(@Nonnull final EntityPlayer playerIn) {
            final ItemStack heldItem;
            return playerIn == this.player && this.player.field_71071_by.field_70461_c == this.slot && StackHelper.isNonNull(heldItem = playerIn.func_184614_ca()) && heldItem.func_77973_b() == ItemFilterItems.this;
        }
        
        @ItemStackNonNull
        @Override
        public ItemStack func_82846_b(final EntityPlayer par1EntityPlayer, final int par2) {
            final Slot slot = this.field_75151_b.get(par2);
            if (slot instanceof WidgetSlotGhost) {
                slot.func_75215_d(StackHelper.empty());
            }
            else {
                final ItemStack slotStack = slot.func_75211_c();
                if (StackHelper.isNonNull(slotStack)) {
                    for (final WidgetSlotGhost ghostSlot : this.ghostSlots) {
                        final ItemStack stack = ghostSlot.func_75211_c();
                        if (StackHelper.isNonNull(stack) && ItemHandlerHelper.canItemStacksStack(stack, slotStack)) {
                            return StackHelper.empty();
                        }
                    }
                    for (final WidgetSlotGhost ghostSlot : this.ghostSlots) {
                        final ItemStack stack = ghostSlot.func_75211_c();
                        if (StackHelper.isNull(stack)) {
                            ghostSlot.func_75215_d(slotStack.func_77946_l());
                            break;
                        }
                    }
                }
            }
            return StackHelper.empty();
        }
    }
}
