// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.oredict.OreDictionary;
import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.compatibility.XUShapedRecipe;
import net.minecraft.util.ResourceLocation;
import com.rwtema.extrautils2.crafting.PlayerSpecificCrafting;
import com.google.common.collect.Sets;
import net.minecraft.inventory.ContainerWorkbench;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import com.rwtema.extrautils2.utils.helpers.NBTHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.item.ItemTossEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import java.util.Iterator;
import net.minecraft.entity.player.InventoryPlayer;
import java.util.LinkedList;
import net.minecraft.inventory.Container;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import com.rwtema.extrautils2.utils.datastructures.GetterSetter;
import com.google.common.collect.Lists;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.item.crafting.IRecipe;
import com.rwtema.extrautils2.crafting.CraftingHelper;
import net.minecraft.entity.Entity;
import javax.annotation.Nullable;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraft.world.World;
import com.rwtema.extrautils2.utils.helpers.ColorHelper;
import com.rwtema.extrautils2.utils.MCTimer;
import org.apache.commons.lang3.Validate;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.color.BlockColors;
import net.minecraft.client.renderer.color.ItemColors;
import net.minecraftforge.common.MinecraftForge;
import java.util.HashSet;
import com.rwtema.extrautils2.backend.IRegisterItemColors;
import com.rwtema.extrautils2.backend.XUItemFlat;

public class ItemUnstableIngots extends XUItemFlat implements IRegisterItemColors
{
    public static final String[][] textures;
    public static int TIME_OUT;
    public static HashSet<Class<?>> ALLOWED_CLASSES;
    private static int cooldown;
    
    public ItemUnstableIngots() {
        MinecraftForge.EVENT_BUS.register((Object)this);
        this.func_77627_a(true);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addItemColors(final ItemColors itemColors, final BlockColors blockColors) {
        itemColors.func_186730_a(this::getColorFromItemstack, new Item[] { this });
    }
    
    @SideOnly(Side.CLIENT)
    public int getColorFromItemstack(final ItemStack stack, final int tintIndex) {
        final World world = ExtraUtils2.proxy.getClientWorld();
        if (world != null && stack.func_77960_j() == 0 && stack.func_77942_o()) {
            final NBTTagCompound tagCompound = (NBTTagCompound)Validate.notNull((Object)stack.func_77978_p());
            final long baseTime = tagCompound.func_74763_f("time");
            if (baseTime > 0L) {
                final float time = ItemUnstableIngots.TIME_OUT + baseTime - world.func_82737_E() - MCTimer.renderPartialTickTime + tintIndex * 3;
                if (time < 0.0f) {
                    return ColorHelper.colorClamp(1.0f, 0.5f + (world.field_73012_v.nextFloat() * 2.0f - 1.0f) * 0.3f, 0.0f, 1.0f);
                }
                if (time > ItemUnstableIngots.TIME_OUT) {
                    return -1;
                }
                final float v = time / ItemUnstableIngots.TIME_OUT;
                final double v2 = Math.log(v) * -15.49 * 2.0;
                final float g = 0.5f + (float)Math.cos(v2) * 0.3f + 0.2f * v;
                return ColorHelper.colorClamp(1.0f, g, g * v, 1.0f);
            }
        }
        if (tintIndex == 2) {
            return 0;
        }
        return -1;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerTextures() {
        for (final String[] texture : ItemUnstableIngots.textures) {
            Textures.register(texture);
        }
    }
    
    @Override
    public void getSubItemsBase(final Item itemIn, final CreativeTabs tab, final List<ItemStack> subItems) {
        for (int i = 0; i < 3; ++i) {
            subItems.add(new ItemStack(itemIn, 1, i));
        }
    }
    
    @Override
    public int getMaxMetadata() {
        return 2;
    }
    
    @Override
    public String getTexture(@Nullable final ItemStack itemStack, final int renderPass) {
        if (itemStack == null) {
            return ItemUnstableIngots.textures[0][0];
        }
        return ItemUnstableIngots.textures[itemStack.func_77960_j() % 2][renderPass % 2];
    }
    
    @Override
    public int getRenderLayers(@Nullable final ItemStack itemStack) {
        return 2;
    }
    
    @Override
    public boolean renderLayerIn3D(final ItemStack stack, final int renderPass) {
        return renderPass == 0;
    }
    
    public int getItemStackLimit(final ItemStack stack) {
        if (stack.func_77960_j() == 0) {
            return 1;
        }
        return 64;
    }
    
    @Override
    public int getTint(final ItemStack stack, final int i) {
        return i;
    }
    
    public void func_77663_a(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        if (stack.func_77960_j() == 0) {
            ItemUnstableIngots.cooldown = ItemUnstableIngots.TIME_OUT * 2;
        }
    }
    
    public void addRecipes() {
        CraftingHelper.addRecipe((IRecipe)new UnstableIngotRecipe(CraftingHelper.createLocation("unstable_ingot")));
        CraftingHelper.addShaped("unstable_nugget", XU2Entries.unstableIngots.newStack(1, 1), "i", "d", "s", 'i', "nuggetIron", 'd', "stickWood", 's', "gemDiamond");
        CraftingHelper.addShaped("stable_unstable_ingot", XU2Entries.unstableIngots.newStack(1, 2), "nnn", "nnn", "nnn", 'n', XU2Entries.unstableIngots.newStack(1, 1));
        CraftingHelper.addShapeless("unstable_unpack", XU2Entries.unstableIngots.newStack(9, 1), XU2Entries.unstableIngots.newStack(1, 2));
    }
    
    @SubscribeEvent
    public void checkForExplosion(final TickEvent.ServerTickEvent event) {
        if (ItemUnstableIngots.cooldown > 0) {
            --ItemUnstableIngots.cooldown;
        }
    }
    
    @SubscribeEvent
    public void checkForExplosion(final TickEvent.PlayerTickEvent event) {
        if (ItemUnstableIngots.cooldown == 0 || event.player.field_70170_p.field_72995_K) {
            return;
        }
        final Container openContainer = event.player.field_71070_bA;
        final LinkedList<GetterSetter<ItemStack>> itemStacks = Lists.newLinkedList();
        final InventoryPlayer inventory = event.player.field_71071_by;
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            itemStacks.add(new GetterSetter.InvSlot((IInventory)inventory, i));
        }
        itemStacks.add(new GetterSetter.PlayerHand(inventory));
        int windowId;
        if (openContainer == null || openContainer == event.player.field_71069_bz) {
            windowId = -1;
        }
        else {
            windowId = openContainer.field_75152_c;
            for (final Slot slot : openContainer.field_75151_b) {
                itemStacks.add(new GetterSetter.ContainerSlot(slot));
            }
        }
        final LinkedList<GetterSetter<ItemStack>> stacks = Lists.newLinkedList();
        for (final GetterSetter<ItemStack> getterSetter : itemStacks) {
            final ItemStack stack = getterSetter.get();
            if (!StackHelper.isNull(stack)) {
                if (stack.func_77973_b() != this) {
                    continue;
                }
                final NBTTagCompound tag = stack.func_77978_p();
                if (tag == null) {
                    continue;
                }
                if (!tag.func_150297_b("time", 99)) {
                    continue;
                }
                ItemUnstableIngots.cooldown = ItemUnstableIngots.TIME_OUT * 2;
                if (tag.func_74763_f("time") + ItemUnstableIngots.TIME_OUT > event.player.field_70170_p.func_82737_E() && tag.func_74762_e("dim") == event.player.field_70170_p.field_73011_w.getDimension() && tag.func_74762_e("container") == windowId) {
                    continue;
                }
                stacks.add(getterSetter);
            }
        }
        if (stacks.isEmpty()) {
            return;
        }
        for (final GetterSetter<ItemStack> stackGetterSetter : stacks) {
            final ItemStack stack = stackGetterSetter.get();
            StackHelper.setStackSize(stack, 0);
            stackGetterSetter.accept(StackHelper.empty());
        }
        this.explodePlayer(event.player);
        if (windowId != -1) {
            event.player.func_71053_j();
        }
        event.player.field_71069_bz.func_75142_b();
    }
    
    @SubscribeEvent
    public void onPlayerEvent(final PlayerEvent event) {
        ItemUnstableIngots.cooldown = ItemUnstableIngots.TIME_OUT * 20;
    }
    
    @SubscribeEvent
    public void onToss(final ItemTossEvent event) {
        final ItemStack stack = event.getEntityItem().func_92059_d();
        if (stack.func_77973_b() != this) {
            return;
        }
        final NBTTagCompound tag = stack.func_77978_p();
        if (tag == null || !tag.func_150297_b("time", 99)) {
            return;
        }
        if (!event.getEntityItem().field_70170_p.field_72995_K) {
            this.explodePlayer(event.getPlayer());
        }
        event.getEntityItem().func_92058_a(StackHelper.empty());
        event.getEntityItem().func_70106_y();
    }
    
    private void explodePlayer(final EntityPlayer player) {
        player.func_70097_a(DamageSource.func_188405_b((EntityLivingBase)player).func_76348_h().func_151518_m(), 1000.0f);
        player.field_70170_p.func_72885_a((Entity)player, player.field_70165_t, player.field_70163_u, player.field_70161_v, 6.0f, true, false);
    }
    
    public boolean onDroppedByPlayer(final ItemStack item, final EntityPlayer player) {
        return super.onDroppedByPlayer(item, player);
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return true;
    }
    
    @Nullable
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        return super.createEntity(world, location, itemstack);
    }
    
    @Override
    public void func_77622_d(final ItemStack stack, final World worldIn, final EntityPlayer playerIn) {
        if (stack.func_77960_j() == 0 && playerIn != null && playerIn.field_71070_bA != null && playerIn.field_71070_bA != playerIn.field_71069_bz) {
            final NBTTagCompound tag = NBTHelper.getOrInitTagCompound(stack);
            final NBTTagCompound profile = NBTHelper.proifleToNBT(playerIn.func_146103_bH());
            tag.func_74782_a("owner", (NBTBase)profile);
            tag.func_74768_a("container", playerIn.field_71070_bA.field_75152_c);
            tag.func_74768_a("dim", playerIn.field_70170_p.field_73011_w.getDimension());
            tag.func_74772_a("time", playerIn.field_70170_p.func_82737_E());
            stack.func_77982_d(tag);
            if (!worldIn.field_72995_K) {
                ItemUnstableIngots.cooldown = ItemUnstableIngots.TIME_OUT * 2;
            }
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + "." + stack.func_77960_j();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        if (stack.func_77960_j() == 0) {
            final World world = ExtraUtils2.proxy.getClientWorld();
            if (world != null && stack.func_77942_o()) {
                final NBTTagCompound tagCompound = (NBTTagCompound)Validate.notNull((Object)stack.func_77978_p());
                final float time = (ItemUnstableIngots.TIME_OUT + tagCompound.func_74763_f("time") - world.func_82737_E()) / 20.0f;
                if (time > 0.0f) {
                    tooltip.add(Lang.translateArgs("Explosion in %s", StringHelper.format(time)));
                }
            }
            else {
                tooltip.add(Lang.translate("ERROR: Divide by diamond"));
                tooltip.add(Lang.translate("This ingot is highly unstable and will explode after 10 seconds."));
                tooltip.add(Lang.translate("Will also explode if the crafting window is closed or the ingot is thrown on the ground."));
                tooltip.add(Lang.translate("Additionally these ingots do not stack"));
                tooltip.add(Lang.translate(" - Do not craft unless ready -"));
                tooltip.add("");
                tooltip.add(Lang.translate("Must be crafted in a vanilla crafting table."));
            }
        }
    }
    
    static {
        textures = new String[][] { { "unstable_ingot_outline", "unstable_ingot_interior", "unstable_ingot_ghost" }, { "unstable_nugget_outline", "unstable_nugget_interior", "unstable_nugget_ghost" } };
        ItemUnstableIngots.TIME_OUT = 200;
        ItemUnstableIngots.ALLOWED_CLASSES = Sets.newHashSet((Object[])new Class[] { ContainerWorkbench.class });
        ItemUnstableIngots.cooldown = 0;
    }
    
    public static class UnstableIngotRecipe extends PlayerSpecificCrafting
    {
        public UnstableIngotRecipe(final ResourceLocation location) {
            super(location, (IRecipe)new XUShapedRecipe(location, XU2Entries.unstableIngots.newStack(1, 0), new Object[] { "i", "d", "s", 'i', "ingotIron", 'd', "stickWood", 's', "gemDiamond" }));
        }
        
        @Nullable
        @Override
        public int[] getDimensions() {
            return new int[] { 1, 3 };
        }
        
        @Override
        public List<List<ItemStack>> getInputList() {
            final ImmutableList.Builder<List<ItemStack>> builder = (ImmutableList.Builder<List<ItemStack>>)ImmutableList.builder();
            builder.add((Object)OreDictionary.getOres("ingotIron"));
            builder.add((Object)OreDictionary.getOres("stickWood"));
            builder.add((Object)OreDictionary.getOres("gemDiamond"));
            return (List<List<ItemStack>>)builder.build();
        }
        
        @Override
        public ItemStack func_77571_b() {
            return super.func_77571_b();
        }
        
        @Override
        protected void updatePlayer(final EntityPlayerMP foundPlayer) {
        }
        
        @Override
        protected boolean isValidForCrafting(final EntityPlayer foundPlayer) {
            return foundPlayer.field_71070_bA != null && ItemUnstableIngots.ALLOWED_CLASSES.contains(foundPlayer.field_71070_bA.getClass());
        }
        
        @Override
        public String info() {
            return null;
        }
        
        @Override
        protected void finishedCrafting(final EntityPlayer player, final ItemStack recipeOutput) {
        }
        
        @Override
        protected void addTooltip(final ItemTooltipEvent event, final ItemStack itemStack) {
        }
    }
}
