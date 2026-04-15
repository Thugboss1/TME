// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.sigil;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.MathHelper;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import java.util.function.Consumer;
import net.minecraft.client.renderer.ItemMeshDefinition;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import WayofTime.bloodmagic.core.data.Binding;
import java.util.Iterator;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraft.util.ActionResult;
import WayofTime.bloodmagic.iface.IBindable;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.world.World;
import java.util.List;
import WayofTime.bloodmagic.util.helper.TextHelper;
import arcaratus.bloodarsenal.BloodArsenal;
import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.client.key.KeyBindings;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.client.IMeshProvider;
import WayofTime.bloodmagic.iface.ISigil;
import WayofTime.bloodmagic.iface.IAltarReader;
import WayofTime.bloodmagic.client.key.IKeybindable;

public class ItemSigilAugmentedHolding extends ItemSigilBase implements IKeybindable, IAltarReader, ISigil.Holding, IMeshProvider
{
    public static final int INVENTORY_SIZE = 9;
    
    public ItemSigilAugmentedHolding() {
        super("augmented_holding");
    }
    
    public void onKeyPressed(final ItemStack stack, final EntityPlayer player, final KeyBindings key, final boolean showInChat) {
        if (stack == player.func_184614_ca() && stack.func_77973_b() instanceof ItemSigilAugmentedHolding && key.equals((Object)KeyBindings.OPEN_HOLDING)) {
            Utils.setUUID(stack);
            player.openGui((Object)BloodArsenal.INSTANCE, 0, player.func_130014_f_(), (int)player.field_70165_t, (int)player.field_70163_u, (int)player.field_70161_v);
        }
    }
    
    public String getHighlightTip(final ItemStack stack, final String displayName) {
        final List<ItemStack> inv = getInternalInventory(stack);
        final int currentSlot = getCurrentItemOrdinal(stack);
        final ItemStack item = inv.get(currentSlot);
        if (item.func_190926_b()) {
            return displayName;
        }
        return TextHelper.localizeEffect("item.bloodmagic.sigil.holding.display", new Object[] { displayName, item.func_82833_r() });
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        super.func_77624_a(stack, world, tooltip, flag);
        tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.sigil.holding.press", new Object[] { KeyBindings.OPEN_HOLDING.getKey().getDisplayName() }));
        if (!stack.func_77942_o()) {
            return;
        }
        final List<ItemStack> inv = getInternalInventory(stack);
        final int currentSlot = getCurrentItemOrdinal(stack);
        final ItemStack item = inv.get(currentSlot);
        for (int i = 0; i < 9; ++i) {
            final ItemStack invStack = inv.get(i);
            if (!invStack.func_190926_b()) {
                if (!item.func_190926_b() && invStack == item) {
                    tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.sigil.holding.sigilInSlot", new Object[] { i + 1, "&o&n" + invStack.func_82833_r() }));
                }
                else {
                    tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.sigil.holding.sigilInSlot", new Object[] { i + 1, invStack.func_82833_r() }));
                }
            }
        }
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (PlayerHelper.isFakePlayer(player)) {
            return EnumActionResult.FAIL;
        }
        final int currentSlot = getCurrentItemOrdinal(stack);
        final List<ItemStack> inv = getInternalInventory(stack);
        final ItemStack itemUsing = inv.get(currentSlot);
        if (itemUsing.func_190926_b() || ((IBindable)itemUsing.func_77973_b()).getBinding(itemUsing) == null) {
            return EnumActionResult.PASS;
        }
        final EnumActionResult result = itemUsing.func_77973_b().func_180614_a(player, worldIn, pos, hand, facing, hitX, hitY, hitZ);
        this.saveInventory(stack, inv);
        return result;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (PlayerHelper.isFakePlayer(player)) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)stack);
        }
        final int currentSlot = getCurrentItemOrdinal(stack);
        final List<ItemStack> inv = getInternalInventory(stack);
        final ItemStack itemUsing = inv.get(currentSlot);
        if (itemUsing.func_190926_b() || ((IBindable)itemUsing.func_77973_b()).getBinding(itemUsing) == null) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
        }
        itemUsing.func_77973_b().func_77659_a(world, player, hand);
        this.saveInventory(stack, inv);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
    }
    
    @Nonnull
    public ItemStack getHeldItem(final ItemStack holdingStack, final EntityPlayer player) {
        return getInternalInventory(holdingStack).get(getCurrentItemOrdinal(holdingStack));
    }
    
    public void saveInventory(final ItemStack itemStack, final List<ItemStack> inventory) {
        NBTTagCompound itemTag = itemStack.func_77978_p();
        if (itemTag == null) {
            itemStack.func_77982_d(itemTag = new NBTTagCompound());
        }
        final NBTTagCompound inventoryTag = new NBTTagCompound();
        final NBTTagList itemList = new NBTTagList();
        for (int i = 0; i < 9; ++i) {
            if (!inventory.get(i).func_190926_b()) {
                final NBTTagCompound tag = new NBTTagCompound();
                tag.func_74774_a("Slot", (byte)i);
                inventory.get(i).func_77955_b(tag);
                itemList.func_74742_a((NBTBase)tag);
            }
        }
        inventoryTag.func_74782_a("Items", (NBTBase)itemList);
        itemTag.func_74782_a("itemInventory", (NBTBase)inventoryTag);
    }
    
    public void func_77663_a(final ItemStack itemStack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (itemStack.func_77942_o()) {
            this.tickInternalInventory(itemStack, world, entity, itemSlot, isSelected);
        }
    }
    
    public void tickInternalInventory(final ItemStack itemStack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        for (final ItemStack stack : getInternalInventory(itemStack)) {
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof IBindable) {
                if (!(stack.func_77973_b() instanceof ISigil)) {
                    continue;
                }
                final Binding binding = ((IBindable)stack.func_77973_b()).getBinding(stack);
                if (binding == null) {
                    continue;
                }
                stack.func_77973_b().func_77663_a(stack, world, entity, itemSlot, isSelected);
            }
        }
    }
    
    @Override
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
    }
    
    public ItemMeshDefinition getMeshDefinition() {
        return stack -> {
            if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("color")) {
                return new ModelResourceLocation(this.getRegistryName(), "type=color");
            }
            return new ModelResourceLocation(this.getRegistryName(), "type=normal");
        };
    }
    
    public void gatherVariants(final Consumer<String> variants) {
        variants.accept("type=normal");
        variants.accept("type=color");
    }
    
    public static int next(final int mode) {
        int index = mode + 1;
        if (index >= 9) {
            index = 0;
        }
        return index;
    }
    
    public static int prev(final int mode) {
        int index = mode - 1;
        if (index < 0) {
            index = 9;
        }
        return index;
    }
    
    private static void initModeTag(ItemStack stack) {
        if (!stack.func_77942_o()) {
            stack = NBTHelper.checkNBT(stack);
            stack.func_77978_p().func_74768_a("currentSigil", 9);
        }
    }
    
    public static ItemStack getItemStackInSlot(final ItemStack itemStack, final int slot) {
        if (!(itemStack.func_77973_b() instanceof ItemSigilAugmentedHolding)) {
            return ItemStack.field_190927_a;
        }
        final List<ItemStack> itemStacks = getInternalInventory(itemStack);
        if (!itemStacks.isEmpty()) {
            return itemStacks.get((slot == 9) ? 8 : slot);
        }
        return ItemStack.field_190927_a;
    }
    
    public static int getCurrentItemOrdinal(final ItemStack itemStack) {
        if (itemStack.func_77973_b() instanceof ItemSigilAugmentedHolding) {
            initModeTag(itemStack);
            int currentSigil = itemStack.func_77978_p().func_74762_e("currentSigil");
            currentSigil = MathHelper.func_76125_a(currentSigil, 0, 8);
            return currentSigil;
        }
        return 0;
    }
    
    public static List<ItemStack> getInternalInventory(final ItemStack stack) {
        initModeTag(stack);
        final NBTTagCompound tagCompound = stack.func_77978_p();
        if (tagCompound == null) {
            return (List<ItemStack>)NonNullList.func_191197_a(9, (Object)ItemStack.field_190927_a);
        }
        final NBTTagCompound inventoryTag = tagCompound.func_74775_l("itemInventory");
        final NBTTagList tagList = inventoryTag.func_150295_c("Items", 10);
        if (tagList.func_82582_d()) {
            return (List<ItemStack>)NonNullList.func_191197_a(9, (Object)ItemStack.field_190927_a);
        }
        final List<ItemStack> inv = (List<ItemStack>)NonNullList.func_191197_a(9, (Object)ItemStack.field_190927_a);
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound data = tagList.func_150305_b(i);
            final byte j = data.func_74771_c("Slot");
            if (j >= 0 && j < inv.size()) {
                inv.set(j, new ItemStack(data));
            }
        }
        return inv;
    }
    
    public static void cycleToNextSigil(final ItemStack itemStack, final int mode) {
        if (itemStack.func_77973_b() instanceof ItemSigilAugmentedHolding) {
            initModeTag(itemStack);
            int index = mode;
            if (mode == 120 || mode == -120) {
                final int currentIndex = getCurrentItemOrdinal(itemStack);
                ItemStack currentItemStack = getItemStackInSlot(itemStack, currentIndex);
                if (currentItemStack.func_190926_b()) {
                    return;
                }
                if (mode < 0) {
                    for (index = BloodArsenalUtils.next(currentIndex, 9), currentItemStack = getItemStackInSlot(itemStack, index); currentItemStack.func_190926_b(); currentItemStack = getItemStackInSlot(itemStack, index)) {
                        index = BloodArsenalUtils.next(currentIndex, 9);
                    }
                }
                else {
                    for (index = BloodArsenalUtils.prev(currentIndex, 9), currentItemStack = getItemStackInSlot(itemStack, index); currentItemStack.func_190926_b(); currentItemStack = getItemStackInSlot(itemStack, index)) {
                        index = BloodArsenalUtils.prev(currentIndex, 9);
                    }
                }
            }
            itemStack.func_77978_p().func_74768_a("currentSigil", index);
        }
    }
}
