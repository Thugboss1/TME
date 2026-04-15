// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.tools;

import net.minecraft.world.IBlockAccess;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import appeng.core.localization.PlayerMessages;
import appeng.api.implementations.items.MemoryCardMessages;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.localization.GuiText;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import appeng.util.Platform;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import appeng.api.util.AEColor;
import appeng.api.implementations.items.IMemoryCard;
import appeng.items.AEBaseItem;

public class ToolMemoryCard extends AEBaseItem implements IMemoryCard
{
    private static final AEColor[] DEFAULT_COLOR_CODE;
    
    public ToolMemoryCard() {
        this.func_77625_d(1);
    }
    
    @SideOnly(Side.CLIENT)
    public void addCheckedInformation(final ItemStack stack, final World world, final List<String> lines, final ITooltipFlag advancedTooltips) {
        lines.add(this.getLocalizedName(this.getSettingsName(stack) + ".name", this.getSettingsName(stack)));
        final NBTTagCompound data = this.getData(stack);
        if (data.func_74764_b("tooltip")) {
            lines.add(I18n.func_74838_a(this.getLocalizedName(data.func_74779_i("tooltip") + ".name", data.func_74779_i("tooltip"))));
        }
        if (data.func_74764_b("freq")) {
            final short freq = data.func_74765_d("freq");
            final String freqTooltip = TextFormatting.BOLD + Platform.p2p().toHexString(freq);
            lines.add(I18n.func_74837_a("gui.tooltips.appliedenergistics2.P2PFrequency", new Object[] { freqTooltip }));
        }
    }
    
    private String getLocalizedName(final String... name) {
        for (final String n : name) {
            final String l = I18n.func_74838_a(n);
            if (!l.equals(n)) {
                return l;
            }
        }
        final int length2 = name.length;
        final int n2 = 0;
        if (n2 < length2) {
            final String n = name[n2];
            return n;
        }
        return "";
    }
    
    @Override
    public void setMemoryCardContents(final ItemStack is, final String settingsName, final NBTTagCompound data) {
        final NBTTagCompound c = Platform.openNbtData(is);
        c.func_74778_a("Config", settingsName);
        c.func_74782_a("Data", (NBTBase)data);
    }
    
    @Override
    public String getSettingsName(final ItemStack is) {
        final NBTTagCompound c = Platform.openNbtData(is);
        final String name = c.func_74779_i("Config");
        return (name == null || name.isEmpty()) ? GuiText.Blank.getUnlocalized() : name;
    }
    
    @Override
    public NBTTagCompound getData(final ItemStack is) {
        final NBTTagCompound c = Platform.openNbtData(is);
        NBTTagCompound o = c.func_74775_l("Data");
        if (o == null) {
            o = new NBTTagCompound();
        }
        return o.func_74737_b();
    }
    
    @Override
    public AEColor[] getColorCode(final ItemStack is) {
        final NBTTagCompound tag = this.getData(is);
        if (tag.func_74764_b("colorCode")) {
            final int[] frequency = tag.func_74759_k("colorCode");
            final AEColor[] colorArray = AEColor.values();
            return new AEColor[] { colorArray[frequency[0]], colorArray[frequency[1]], colorArray[frequency[2]], colorArray[frequency[3]], colorArray[frequency[4]], colorArray[frequency[5]], colorArray[frequency[6]], colorArray[frequency[7]] };
        }
        return ToolMemoryCard.DEFAULT_COLOR_CODE;
    }
    
    @Override
    public void notifyUser(final EntityPlayer player, final MemoryCardMessages msg) {
        if (Platform.isClient()) {
            return;
        }
        switch (msg) {
            case SETTINGS_CLEARED: {
                player.func_145747_a(PlayerMessages.SettingCleared.get());
                break;
            }
            case INVALID_MACHINE: {
                player.func_145747_a(PlayerMessages.InvalidMachine.get());
                break;
            }
            case SETTINGS_LOADED: {
                player.func_145747_a(PlayerMessages.LoadedSettings.get());
                break;
            }
            case SETTINGS_SAVED: {
                player.func_145747_a(PlayerMessages.SavedSettings.get());
                break;
            }
            case SETTINGS_RESET: {
                player.func_145747_a(PlayerMessages.ResetSettings.get());
                break;
            }
        }
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World w, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hx, final float hy, final float hz) {
        if (player.func_70093_af()) {
            if (!w.field_72995_K) {
                this.clearCard(player, w, hand);
            }
            return EnumActionResult.SUCCESS;
        }
        return super.func_180614_a(player, w, pos, hand, side, hx, hy, hz);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World w, final EntityPlayer player, final EnumHand hand) {
        if (player.func_70093_af() && !w.field_72995_K) {
            this.clearCard(player, w, hand);
        }
        return (ActionResult<ItemStack>)super.func_77659_a(w, player, hand);
    }
    
    public boolean doesSneakBypassUse(final ItemStack itemstack, final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    private void clearCard(final EntityPlayer player, final World w, final EnumHand hand) {
        final IMemoryCard mem = (IMemoryCard)player.func_184586_b(hand).func_77973_b();
        mem.notifyUser(player, MemoryCardMessages.SETTINGS_CLEARED);
        player.func_184586_b(hand).func_77982_d((NBTTagCompound)null);
    }
    
    static {
        DEFAULT_COLOR_CODE = new AEColor[] { AEColor.TRANSPARENT, AEColor.TRANSPARENT, AEColor.TRANSPARENT, AEColor.TRANSPARENT, AEColor.TRANSPARENT, AEColor.TRANSPARENT, AEColor.TRANSPARENT, AEColor.TRANSPARENT };
    }
}
