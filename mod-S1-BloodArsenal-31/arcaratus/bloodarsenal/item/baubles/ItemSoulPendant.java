// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.baubles;

import java.util.Locale;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.MathHelper;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.creativetab.CreativeTabs;
import java.util.function.Consumer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import arcaratus.bloodarsenal.client.mesh.CustomMeshDefinitionSoulPendant;
import net.minecraft.client.renderer.ItemMeshDefinition;
import WayofTime.bloodmagic.soul.PlayerDemonWillHandler;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import java.util.Iterator;
import baubles.api.cap.IBaublesItemHandler;
import java.util.Collection;
import baubles.api.BaublesApi;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.Event;
import WayofTime.bloodmagic.soul.IDemonWill;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.common.MinecraftForge;
import baubles.api.BaubleType;
import WayofTime.bloodmagic.iface.IMultiWillTool;
import WayofTime.bloodmagic.client.IMeshProvider;
import WayofTime.bloodmagic.soul.IDemonWillGem;

public class ItemSoulPendant extends ItemBauble implements IDemonWillGem, IMeshProvider, IMultiWillTool
{
    public static String[] names;
    
    public ItemSoulPendant(final String name) {
        super(name, BaubleType.AMULET);
        this.func_77627_a(true);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onItemPickup(final EntityItemPickupEvent event) {
        final ItemStack stack = event.getItem().func_92059_d();
        if (stack.func_77973_b() instanceof IDemonWill) {
            final EntityPlayer player = event.getEntityPlayer();
            final EnumDemonWillType pickupType = ((IDemonWill)stack.func_77973_b()).getType(stack);
            final ItemStack remainder = addDemonWill(player, stack);
            if (remainder.func_190926_b() || ((IDemonWill)stack.func_77973_b()).getWill(pickupType, stack) < 1.0E-4 || isDemonWillFull(pickupType, player)) {
                stack.func_190920_e(0);
                event.setResult(Event.Result.ALLOW);
            }
        }
    }
    
    public static boolean isDemonWillFull(final EnumDemonWillType type, final EntityPlayer player) {
        final NonNullList<ItemStack> inventory = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        final IBaublesItemHandler baubles = BaublesApi.getBaublesHandler(player);
        for (int i = 0; i < baubles.getSlots(); ++i) {
            inventory.add((Object)baubles.getStackInSlot(i));
        }
        inventory.addAll((Collection)player.field_71071_by.field_70462_a);
        boolean hasGem = false;
        for (final ItemStack stack : inventory) {
            if (stack.func_77973_b() instanceof IDemonWillGem) {
                hasGem = true;
                if (((IDemonWillGem)stack.func_77973_b()).getWill(type, stack) < ((IDemonWillGem)stack.func_77973_b()).getMaxWill(type, stack)) {
                    return false;
                }
                continue;
            }
        }
        return hasGem;
    }
    
    public static ItemStack addDemonWill(final EntityPlayer player, final ItemStack willStack) {
        if (willStack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final NonNullList<ItemStack> inventory = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        final IBaublesItemHandler baubles = BaublesApi.getBaublesHandler(player);
        for (int i = 0; i < baubles.getSlots(); ++i) {
            inventory.add((Object)baubles.getStackInSlot(i));
        }
        inventory.addAll((Collection)player.field_71071_by.field_70462_a);
        for (final ItemStack stack : inventory) {
            if (stack.func_77973_b() instanceof IDemonWillGem) {
                final ItemStack newStack = ((IDemonWillGem)stack.func_77973_b()).fillDemonWillGem(stack, willStack);
                if (newStack.func_190926_b()) {
                    return ItemStack.field_190927_a;
                }
                continue;
            }
        }
        return willStack;
    }
    
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + "." + ItemSoulPendant.names[stack.func_77952_i()];
    }
    
    @Override
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (PlayerHelper.isFakePlayer(player)) {
            return super.func_77659_a(world, player, hand);
        }
        final EnumDemonWillType type = this.getCurrentType(stack);
        final double drain = Math.min(this.getWill(type, stack), this.getMaxWill(type, stack) / 10);
        final double filled = PlayerDemonWillHandler.addDemonWill(type, player, drain, stack);
        this.drainWill(type, stack, filled, true);
        return super.func_77659_a(world, player, hand);
    }
    
    @SideOnly(Side.CLIENT)
    public ItemMeshDefinition getMeshDefinition() {
        return (ItemMeshDefinition)new CustomMeshDefinitionSoulPendant("soul_pendant");
    }
    
    public void gatherVariants(final Consumer<String> variants) {
        for (final EnumDemonWillType type : EnumDemonWillType.values()) {
            variants.accept("type=petty_" + type.func_176610_l().toLowerCase());
            variants.accept("type=lesser_" + type.func_176610_l().toLowerCase());
            variants.accept("type=common_" + type.func_176610_l().toLowerCase());
            variants.accept("type=greater_" + type.func_176610_l().toLowerCase());
            variants.accept("type=grand_" + type.func_176610_l().toLowerCase());
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_150895_a(final CreativeTabs creativeTab, final NonNullList<ItemStack> list) {
        if (!this.func_194125_a(creativeTab)) {
            return;
        }
        for (int i = 0; i < ItemSoulPendant.names.length; ++i) {
            final ItemStack emptyStack = new ItemStack((Item)this, 1, i);
            list.add((Object)emptyStack);
        }
        for (final EnumDemonWillType type : EnumDemonWillType.values()) {
            for (int j = 0; j < ItemSoulPendant.names.length; ++j) {
                final ItemStack fullStack = new ItemStack((Item)this, 1, j);
                this.setWill(type, fullStack, this.getMaxWill(EnumDemonWillType.DEFAULT, fullStack));
                list.add((Object)fullStack);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (!stack.func_77942_o()) {
            return;
        }
        final EnumDemonWillType type = this.getCurrentType(stack);
        tooltip.add(TextHelper.localize("tooltip.bloodarsenal.soul_pendant." + ItemSoulPendant.names[stack.func_77952_i()], new Object[0]));
        tooltip.add(TextHelper.localize("tooltip.bloodmagic.will", new Object[] { this.getWill(type, stack) }));
        tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.currentType." + this.getCurrentType(stack).func_176610_l().toLowerCase(), new Object[0]));
        super.func_77624_a(stack, world, (List)tooltip, flag);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return true;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        final EnumDemonWillType type = this.getCurrentType(stack);
        final double maxWill = this.getMaxWill(type, stack);
        if (maxWill <= 0.0) {
            return 1.0;
        }
        return 1.0 - this.getWill(type, stack) / maxWill;
    }
    
    public int getRGBDurabilityForDisplay(final ItemStack stack) {
        final EnumDemonWillType type = this.getCurrentType(stack);
        final double maxWill = this.getMaxWill(type, stack);
        if (maxWill <= 0.0) {
            return 1;
        }
        return MathHelper.func_181758_c(Math.max(0.0f, (float)this.getWill(type, stack) / (float)maxWill) / 3.0f, 1.0f, 1.0f);
    }
    
    public ItemStack fillDemonWillGem(final ItemStack soulGemStack, final ItemStack soulStack) {
        if (soulStack.func_77973_b() instanceof IDemonWill) {
            final EnumDemonWillType thisType = this.getCurrentType(soulGemStack);
            if (thisType != ((IDemonWill)soulStack.func_77973_b()).getType(soulStack)) {
                return soulStack;
            }
            final IDemonWill soul = (IDemonWill)soulStack.func_77973_b();
            final double soulsLeft = this.getWill(thisType, soulGemStack);
            if (soulsLeft < this.getMaxWill(thisType, soulGemStack)) {
                final double newSoulsLeft = Math.min(soulsLeft + soul.getWill(thisType, soulStack), this.getMaxWill(thisType, soulGemStack));
                soul.drainWill(thisType, soulStack, newSoulsLeft - soulsLeft);
                this.setWill(thisType, soulGemStack, newSoulsLeft);
                if (soul.getWill(thisType, soulStack) <= 0.0) {
                    return ItemStack.field_190927_a;
                }
            }
        }
        return soulStack;
    }
    
    public double getWill(final EnumDemonWillType type, final ItemStack soulGemStack) {
        if (!type.equals((Object)this.getCurrentType(soulGemStack))) {
            return 0.0;
        }
        final NBTTagCompound tag = soulGemStack.func_77978_p();
        return tag.func_74769_h("souls");
    }
    
    public void setWill(final EnumDemonWillType type, final ItemStack soulGemStack, final double souls) {
        this.setCurrentType(type, soulGemStack);
        final NBTTagCompound tag = soulGemStack.func_77978_p();
        tag.func_74780_a("souls", souls);
    }
    
    public double drainWill(final EnumDemonWillType type, final ItemStack soulGemStack, final double drainAmount, final boolean doDrain) {
        final EnumDemonWillType currentType = this.getCurrentType(soulGemStack);
        if (currentType != type) {
            return 0.0;
        }
        final double souls = this.getWill(type, soulGemStack);
        final double soulsDrained = Math.min(drainAmount, souls);
        this.setWill(type, soulGemStack, souls - soulsDrained);
        return soulsDrained;
    }
    
    public int getMaxWill(final EnumDemonWillType type, final ItemStack soulGemStack) {
        final EnumDemonWillType currentType = this.getCurrentType(soulGemStack);
        if (!type.equals((Object)currentType) && currentType != EnumDemonWillType.DEFAULT) {
            return 0;
        }
        switch (soulGemStack.func_77960_j()) {
            case 0: {
                return 64;
            }
            case 1: {
                return 256;
            }
            case 2: {
                return 1024;
            }
            case 3: {
                return 4096;
            }
            case 4: {
                return 16384;
            }
            default: {
                return 64;
            }
        }
    }
    
    public EnumDemonWillType getCurrentType(final ItemStack soulGemStack) {
        NBTHelper.checkNBT(soulGemStack);
        final NBTTagCompound tag = soulGemStack.func_77978_p();
        if (!tag.func_74764_b("demonWillType")) {
            return EnumDemonWillType.DEFAULT;
        }
        return EnumDemonWillType.valueOf(tag.func_74779_i("demonWillType").toUpperCase(Locale.ENGLISH));
    }
    
    public void setCurrentType(final EnumDemonWillType type, final ItemStack soulGemStack) {
        NBTHelper.checkNBT(soulGemStack);
        final NBTTagCompound tag = soulGemStack.func_77978_p();
        if (type == EnumDemonWillType.DEFAULT) {
            if (tag.func_74764_b("demonWillType")) {
                tag.func_82580_o("demonWillType");
            }
            return;
        }
        tag.func_74778_a("demonWillType", type.toString());
    }
    
    public double fillWill(final EnumDemonWillType type, final ItemStack stack, final double fillAmount, final boolean doFill) {
        if (!type.equals((Object)this.getCurrentType(stack)) && this.getWill(this.getCurrentType(stack), stack) > 0.0) {
            return 0.0;
        }
        final double current = this.getWill(type, stack);
        final double maxWill = this.getMaxWill(type, stack);
        final double filled = Math.min(fillAmount, maxWill - current);
        if (filled > 0.0) {
            this.setWill(type, stack, filled + current);
            return filled;
        }
        return 0.0;
    }
    
    static {
        ItemSoulPendant.names = new String[] { "petty", "lesser", "common", "greater", "grand" };
    }
}
