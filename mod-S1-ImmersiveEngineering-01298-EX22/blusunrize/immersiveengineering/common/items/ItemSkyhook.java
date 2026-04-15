// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import blusunrize.immersiveengineering.common.gui.IESlot;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import java.util.Objects;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.util.SkylineHelper;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.common.util.IELogger;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.CapabilitySkyhookData;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.Item;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.tool.ITool;

public class ItemSkyhook extends ItemUpgradeableTool implements ITool
{
    private static final String LIMIT_SPEED = "limitSpeed";
    
    public ItemSkyhook() {
        super("skyhook", 1, "SKYHOOK", new String[0]);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        if (shouldLimitSpeed(stack)) {
            list.add(I18n.func_135052_a("desc.immersiveengineering.flavour.skyhook.speedLimit", new Object[0]));
        }
        else {
            list.add(I18n.func_135052_a("desc.immersiveengineering.flavour.skyhook.noLimit", new Object[0]));
        }
        list.add(I18n.func_135052_a("desc.immersiveengineering.flavour.skyhook", new Object[0]));
    }
    
    public static boolean shouldLimitSpeed(final ItemStack stack) {
        return ItemNBTHelper.getBoolean(stack, "limitSpeed");
    }
    
    public static void setLimitSpeed(final ItemStack stack, final boolean doLimit) {
        ItemNBTHelper.setBoolean(stack, "limitSpeed", doLimit);
    }
    
    public static boolean toggleSpeedLimit(final ItemStack stack) {
        final NBTTagCompound nbt = ItemNBTHelper.getTag(stack);
        final boolean wasActive = nbt.func_74767_n("limitSpeed");
        nbt.func_74757_a("limitSpeed", !wasActive);
        return !wasActive;
    }
    
    @Override
    public void func_77663_a(final ItemStack stack, final World world, final Entity ent, final int slot, final boolean inHand) {
        super.func_77663_a(stack, world, ent, slot, inHand);
        if (this.getUpgrades(stack).func_74767_n("fallBoost")) {
            final float dmg = (float)Math.ceil(ent.field_70143_R / 5.0f);
            ItemNBTHelper.setFloat(stack, "fallDamageBoost", dmg);
        }
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_184811_cZ().func_185141_a((Item)this)) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
        if (player.func_70093_af()) {
            final boolean limitSpeed = toggleSpeedLimit(stack);
            if (limitSpeed) {
                player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.immersiveengineering.info.skyhookLimited", new Object[0]), true);
            }
            else {
                player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.immersiveengineering.info.skyhookUnlimited", new Object[0]), true);
            }
        }
        else {
            final CapabilitySkyhookData.SkyhookUserData data = (CapabilitySkyhookData.SkyhookUserData)player.getCapability((Capability)CapabilitySkyhookData.SKYHOOK_USER_DATA, EnumFacing.UP);
            assert data != null;
            if (data.hook != null && !world.field_72995_K) {
                data.dismount();
                IELogger.logger.info("Player left voluntarily");
            }
            else {
                data.startHolding();
                player.func_184598_c(hand);
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase player, final int count) {
        super.onUsingTick(stack, player, count);
        final CapabilitySkyhookData.SkyhookUserData data = (CapabilitySkyhookData.SkyhookUserData)player.getCapability((Capability)CapabilitySkyhookData.SKYHOOK_USER_DATA, EnumFacing.UP);
        assert data != null;
        if (data.getStatus() != CapabilitySkyhookData.SkyhookStatus.HOLDING_CONNECTING) {
            return;
        }
        final World world = player.field_70170_p;
        TileEntity connector = null;
        ImmersiveNetHandler.Connection line = null;
        final ImmersiveNetHandler.Connection con = ApiUtils.getConnectionMovedThrough(world, player);
        if (con != null) {
            connector = world.func_175625_s(con.start);
            line = con;
        }
        if (line != null && connector != null) {
            SkylineHelper.spawnHook(player, connector, line, player.func_184600_cs(), shouldLimitSpeed(stack));
        }
    }
    
    public void func_77615_a(final ItemStack stack, final World worldIn, final EntityLivingBase player, final int timeLeft) {
        super.func_77615_a(stack, worldIn, player, timeLeft);
        if (!worldIn.field_72995_K) {
            Objects.requireNonNull(player.getCapability((Capability)CapabilitySkyhookData.SKYHOOK_USER_DATA, EnumFacing.UP)).release();
        }
    }
    
    public float getSkylineSpeed(final ItemStack stack) {
        return 3.0f + this.getUpgrades(stack).func_74760_g("speed");
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 72000;
    }
    
    @Override
    public boolean canModify(final ItemStack stack) {
        return true;
    }
    
    @Override
    public Slot[] getWorkbenchSlots(final Container container, final ItemStack stack) {
        final IItemHandler inv = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        return new Slot[] { (Slot)new IESlot.Upgrades(container, inv, 0, 102, 42, "SKYHOOK", stack, true), (Slot)new IESlot.Upgrades(container, inv, 1, 102, 22, "SKYHOOK", stack, true) };
    }
    
    @Override
    public int getSlotCount(final ItemStack stack) {
        return 2;
    }
    
    @Override
    public boolean isTool(final ItemStack item) {
        return true;
    }
}
