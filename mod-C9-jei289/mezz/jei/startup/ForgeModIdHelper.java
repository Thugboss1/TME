// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.startup;

import net.minecraft.enchantment.EnchantmentData;
import java.util.Collection;
import mezz.jei.api.ingredients.IIngredientHelper;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraft.client.entity.EntityPlayerSP;
import mezz.jei.util.Log;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.client.util.ITooltipFlag;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.util.text.TextFormatting;
import org.apache.commons.lang3.StringUtils;
import mezz.jei.config.Config;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import java.util.Map;
import javax.annotation.Nullable;

public class ForgeModIdHelper extends AbstractModIdHelper
{
    private static final String MOD_NAME_FORMAT_CODE = "%MODNAME%";
    @Nullable
    private static ForgeModIdHelper INSTANCE;
    private final Map<String, ModContainer> modMap;
    
    public static IModIdHelper getInstance() {
        if (ForgeModIdHelper.INSTANCE == null) {
            ForgeModIdHelper.INSTANCE = new ForgeModIdHelper();
        }
        return ForgeModIdHelper.INSTANCE;
    }
    
    private ForgeModIdHelper() {
        this.modMap = Loader.instance().getIndexedModList();
    }
    
    @Override
    public String getModNameForModId(final String modId) {
        final ModContainer modContainer = this.modMap.get(modId);
        if (modContainer == null) {
            return modId;
        }
        return modContainer.getName();
    }
    
    @Override
    public String getFormattedModNameForModId(final String modId) {
        final String modNameFormat = Config.getModNameFormat();
        if (modNameFormat.isEmpty()) {
            return null;
        }
        String modName = this.getModNameForModId(modId);
        modName = removeChatFormatting(modName);
        if (modNameFormat.contains("%MODNAME%")) {
            return StringUtils.replaceOnce(modNameFormat, "%MODNAME%", modName);
        }
        return modNameFormat + modName;
    }
    
    private static String removeChatFormatting(final String string) {
        final String withoutFormattingCodes = TextFormatting.func_110646_a(string);
        return (withoutFormattingCodes == null) ? "" : withoutFormattingCodes;
    }
    
    @Nullable
    @Override
    public String getModNameTooltipFormatting() {
        try {
            final ItemStack itemStack = new ItemStack(Items.field_151034_e);
            final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
            List<String> tooltip = new ArrayList<String>();
            tooltip.add("JEI Tooltip Testing for mod name formatting");
            final ItemTooltipEvent tooltipEvent = ForgeEventFactory.onItemTooltip(itemStack, (EntityPlayer)player, (List)tooltip, (ITooltipFlag)ITooltipFlag.TooltipFlags.NORMAL);
            tooltip = tooltipEvent.getToolTip();
            if (tooltip.size() > 1) {
                for (int lineNum = 1; lineNum < tooltip.size(); ++lineNum) {
                    final String line = tooltip.get(lineNum);
                    if (line.contains("Minecraft")) {
                        final String withoutFormatting = TextFormatting.func_110646_a(line);
                        if (withoutFormatting != null) {
                            if (line.equals(withoutFormatting)) {
                                return "";
                            }
                            if (line.contains(withoutFormatting)) {
                                return StringUtils.replaceOnce(line, "Minecraft", "%MODNAME%");
                            }
                        }
                    }
                }
            }
        }
        catch (final LinkageError | RuntimeException e) {
            Log.get().error("Error while Testing for mod name formatting", e);
        }
        return null;
    }
    
    @Override
    public <T> List<String> addModNameToIngredientTooltip(List<String> tooltip, final T ingredient, final IIngredientHelper<T> ingredientHelper) {
        if (Config.isDebugModeEnabled() && Minecraft.func_71410_x().field_71474_y.field_82882_x) {
            tooltip = new ArrayList<String>(tooltip);
            tooltip.add(TextFormatting.GRAY + "JEI Debug:");
            tooltip.add(TextFormatting.GRAY + "info: " + ingredientHelper.getErrorInfo(ingredient));
            tooltip.add(TextFormatting.GRAY + "uid: " + ingredientHelper.getUniqueId(ingredient));
        }
        if (Config.isModNameFormatOverrideActive() && (ingredient instanceof ItemStack || ingredient instanceof EnchantmentData)) {
            return tooltip;
        }
        return super.addModNameToIngredientTooltip(tooltip, ingredient, ingredientHelper);
    }
}
