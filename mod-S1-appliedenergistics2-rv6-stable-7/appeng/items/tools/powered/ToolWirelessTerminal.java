// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.tools.powered;

import appeng.api.config.SortDir;
import appeng.api.config.ViewItems;
import appeng.api.config.SortOrder;
import appeng.api.config.Settings;
import appeng.util.ConfigManager;
import appeng.api.util.IConfigManager;
import appeng.api.config.Actionable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.translation.I18n;
import appeng.core.localization.GuiText;
import appeng.util.Platform;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumActionResult;
import appeng.api.AEApi;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import appeng.core.AEConfig;
import appeng.api.features.IWirelessTermHandler;
import appeng.items.tools.powered.powersink.AEBasePoweredItem;

public class ToolWirelessTerminal extends AEBasePoweredItem implements IWirelessTermHandler
{
    public ToolWirelessTerminal() {
        super(AEConfig.instance().getWirelessTerminalBattery());
    }
    
    public ActionResult<ItemStack> func_77659_a(final World w, final EntityPlayer player, final EnumHand hand) {
        AEApi.instance().registries().wireless().openWirelessTerminalGui(player.func_184586_b(hand), w, player);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_77662_d() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addCheckedInformation(final ItemStack stack, final World world, final List<String> lines, final ITooltipFlag advancedTooltips) {
        super.addCheckedInformation(stack, world, lines, advancedTooltips);
        if (stack.func_77942_o()) {
            final NBTTagCompound tag = Platform.openNbtData(stack);
            if (tag != null) {
                final String encKey = tag.func_74779_i("encryptionKey");
                if (encKey == null || encKey.isEmpty()) {
                    lines.add(GuiText.Unlinked.getLocal());
                }
                else {
                    lines.add(GuiText.Linked.getLocal());
                }
            }
        }
        else {
            lines.add(I18n.func_74838_a("AppEng.GuiITooltip.Unlinked"));
        }
    }
    
    @Override
    public boolean canHandle(final ItemStack is) {
        return AEApi.instance().definitions().items().wirelessTerminal().isSameAs(is);
    }
    
    @Override
    public boolean usePower(final EntityPlayer player, final double amount, final ItemStack is) {
        return this.extractAEPower(is, amount, Actionable.MODULATE) >= amount - 0.5;
    }
    
    @Override
    public boolean hasPower(final EntityPlayer player, final double amt, final ItemStack is) {
        return this.getAECurrentPower(is) >= amt;
    }
    
    @Override
    public IConfigManager getConfigManager(final ItemStack target) {
        final ConfigManager out = new ConfigManager((manager, settingName, newValue) -> {
            final NBTTagCompound data = Platform.openNbtData(target);
            manager.writeToNBT(data);
            return;
        });
        out.registerSetting(Settings.SORT_BY, SortOrder.NAME);
        out.registerSetting(Settings.VIEW_MODE, ViewItems.ALL);
        out.registerSetting(Settings.SORT_DIRECTION, SortDir.ASCENDING);
        out.readFromNBT(Platform.openNbtData(target).func_74737_b());
        return out;
    }
    
    @Override
    public String getEncryptionKey(final ItemStack item) {
        final NBTTagCompound tag = Platform.openNbtData(item);
        return tag.func_74779_i("encryptionKey");
    }
    
    @Override
    public void setEncryptionKey(final ItemStack item, final String encKey, final String name) {
        final NBTTagCompound tag = Platform.openNbtData(item);
        tag.func_74778_a("encryptionKey", encKey);
        tag.func_74778_a("name", name);
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return slotChanged;
    }
}
