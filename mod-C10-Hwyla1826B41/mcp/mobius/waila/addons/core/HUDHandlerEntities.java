// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.addons.core;

import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.registry.EntityEntry;
import mcp.mobius.waila.utils.ModIdentification;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import mcp.mobius.waila.api.SpecialChars;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nonnull;
import com.google.common.base.Strings;
import mcp.mobius.waila.config.FormattingConfig;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaEntityAccessor;
import java.util.List;
import net.minecraft.entity.Entity;
import mcp.mobius.waila.api.IWailaEntityProvider;

public class HUDHandlerEntities implements IWailaEntityProvider
{
    static final IWailaEntityProvider INSTANCE;
    public static int nhearts;
    public static float maxhpfortext;
    
    @Nonnull
    @Override
    public List<String> getWailaHead(final Entity entity, final List<String> currenttip, final IWailaEntityAccessor accessor, final IWailaConfigHandler config) {
        if (!Strings.isNullOrEmpty(FormattingConfig.entityFormat)) {
            try {
                currenttip.add("§r" + String.format(FormattingConfig.entityFormat, entity.func_70005_c_()));
            }
            catch (final Exception e) {
                currenttip.add("§r" + String.format(FormattingConfig.entityFormat, "Unknown"));
            }
        }
        else {
            currenttip.add("Unknown");
        }
        return currenttip;
    }
    
    @Nonnull
    @Override
    public List<String> getWailaBody(final Entity entity, final List<String> currenttip, final IWailaEntityAccessor accessor, final IWailaConfigHandler config) {
        if (config.getConfig("general.showhp") && entity instanceof EntityLivingBase) {
            HUDHandlerEntities.nhearts = ((HUDHandlerEntities.nhearts <= 0) ? 20 : HUDHandlerEntities.nhearts);
            final float health = ((EntityLivingBase)entity).func_110143_aJ() / 2.0f;
            final float maxhp = ((EntityLivingBase)entity).func_110138_aP() / 2.0f;
            if (((EntityLivingBase)entity).func_110138_aP() > HUDHandlerEntities.maxhpfortext) {
                currenttip.add(String.format(I18n.func_74838_a("hud.msg.health") + ": %.0f / %.0f", ((EntityLivingBase)entity).func_110143_aJ(), ((EntityLivingBase)entity).func_110138_aP()));
            }
            else {
                currenttip.add(SpecialChars.getRenderString("waila.health", String.valueOf(HUDHandlerEntities.nhearts), String.valueOf(health), String.valueOf(maxhp)));
            }
        }
        return currenttip;
    }
    
    @Nonnull
    @Override
    public List<String> getWailaTail(final Entity entity, final List<String> currenttip, final IWailaEntityAccessor accessor, final IWailaConfigHandler config) {
        if (!Strings.isNullOrEmpty(FormattingConfig.modNameFormat) && !Strings.isNullOrEmpty(getEntityMod(entity))) {
            currenttip.add(String.format(FormattingConfig.modNameFormat, getEntityMod(entity)));
        }
        return currenttip;
    }
    
    private static String getEntityMod(final Entity entity) {
        final EntityEntry entityEntry = EntityRegistry.getEntry((Class)entity.getClass());
        if (entityEntry == null) {
            return "Unknown";
        }
        final ModContainer container = ModIdentification.findModContainer(entityEntry.getRegistryName().func_110624_b());
        return container.getName();
    }
    
    static {
        INSTANCE = new HUDHandlerEntities();
        HUDHandlerEntities.nhearts = 20;
        HUDHandlerEntities.maxhpfortext = 40.0f;
    }
}
