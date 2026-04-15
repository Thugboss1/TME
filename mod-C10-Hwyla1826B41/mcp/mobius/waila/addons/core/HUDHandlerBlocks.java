// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.addons.core;

import mcp.mobius.waila.utils.ModIdentification;
import java.util.Iterator;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.IProperty;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nonnull;
import com.google.common.base.Strings;
import mcp.mobius.waila.api.impl.ConfigHandler;
import mcp.mobius.waila.config.FormattingConfig;
import net.minecraft.init.Items;
import mcp.mobius.waila.overlay.DisplayUtil;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaDataProvider;

public class HUDHandlerBlocks implements IWailaDataProvider
{
    static final IWailaDataProvider INSTANCE;
    
    @Nonnull
    @Override
    public List<String> getWailaHead(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (accessor.getBlockState().func_185904_a().func_76224_d()) {
            return currenttip;
        }
        String name = null;
        final String displayName = DisplayUtil.itemDisplayNameShort(itemStack);
        if (displayName != null && !displayName.endsWith("Unnamed")) {
            name = displayName;
        }
        if (name != null) {
            currenttip.add(name);
        }
        if (itemStack.func_77973_b() == Items.field_151137_ax) {
            final int md = accessor.getMetadata();
            String redstoneMeta = "" + md;
            if (redstoneMeta.length() < 2) {
                redstoneMeta = " " + redstoneMeta;
            }
            currenttip.set(currenttip.size() - 1, name + " " + redstoneMeta);
        }
        if (currenttip.size() == 0) {
            currenttip.add("§r" + String.format(FormattingConfig.blockFormat, "< Unnamed >"));
        }
        else if (ConfigHandler.instance().getConfig("general", "waila.cfg.metadata", true) && !Strings.isNullOrEmpty(FormattingConfig.metaFormat)) {
            currenttip.add("§r" + String.format(FormattingConfig.metaFormat, accessor.getBlock().getRegistryName().toString(), accessor.getMetadata()));
        }
        return currenttip;
    }
    
    @Nonnull
    @Override
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> tooltip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (config.getConfig("general.showstates")) {
            final IBlockState actualState = accessor.getBlockState().func_177230_c().func_176221_a(accessor.getBlockState(), (IBlockAccess)accessor.getWorld(), accessor.getPosition());
            final BlockStateContainer container = accessor.getBlock().func_176194_O();
            for (final IProperty<?> property : container.func_177623_d()) {
                final Comparable<?> value = actualState.func_177229_b((IProperty)property);
                tooltip.add(property.func_177701_a() + ": " + (Object)((property instanceof PropertyBool) ? ((value == Boolean.TRUE) ? TextFormatting.GREEN : TextFormatting.RED) : "") + value.toString());
            }
        }
        return tooltip;
    }
    
    @Nonnull
    @Override
    public List<String> getWailaTail(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (accessor.getBlockState().func_185904_a().func_76224_d()) {
            return currenttip;
        }
        final String modName = ModIdentification.nameFromStack(itemStack);
        if (!Strings.isNullOrEmpty(FormattingConfig.modNameFormat)) {
            currenttip.add(String.format(FormattingConfig.modNameFormat, modName));
        }
        return currenttip;
    }
    
    static {
        INSTANCE = new HUDHandlerBlocks();
    }
}
