// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.addons.minecraft;

import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayerMP;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import mcp.mobius.waila.cbcore.LangUtil;
import net.minecraft.entity.passive.EntityVillager;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaEntityAccessor;
import java.util.List;
import net.minecraft.entity.Entity;
import mcp.mobius.waila.api.IWailaEntityProvider;

public class HUDHandlerVillager implements IWailaEntityProvider
{
    static IWailaEntityProvider INSTANCE;
    
    @Nonnull
    @Override
    public List<String> getWailaBody(final Entity entity, final List<String> currenttip, final IWailaEntityAccessor accessor, final IWailaConfigHandler config) {
        final EntityVillager villager = (EntityVillager)entity;
        final int careerId = accessor.getNBTData().func_74762_e("careerId");
        final VillagerRegistry.VillagerCareer career = villager.getProfessionForge().getCareer(careerId);
        currenttip.add(LangUtil.translateG("hud.msg.career", LangUtil.translateG("entity.Villager." + career.getName(), new Object[0])));
        return currenttip;
    }
    
    @Nonnull
    @Override
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final Entity ent, final NBTTagCompound tag, final World world) {
        final int careerId = (int)ReflectionHelper.getPrivateValue((Class)EntityVillager.class, (Object)ent, new String[] { "field_175563_bv", "careerId" });
        tag.func_74768_a("careerId", careerId - 1);
        return tag;
    }
    
    static {
        HUDHandlerVillager.INSTANCE = new HUDHandlerVillager();
    }
}
