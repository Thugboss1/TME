// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.events;

import net.minecraft.advancements.CriterionProgress;
import net.minecraft.advancements.AdvancementProgress;
import com.bloodnbonesgaming.bnbgamingcore.events.AdvancementCompletionEvent;
import net.minecraft.advancements.AdvancementManager;
import java.util.List;
import java.util.Iterator;
import net.minecraft.advancements.DisplayInfo;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.util.ArrayList;
import com.bloodnbonesgaming.triumph.advancements.display.VisibilityOption;
import com.bloodnbonesgaming.triumph.advancements.display.ExtendedDisplayInfo;
import net.minecraft.advancements.PlayerAdvancements;
import com.bloodnbonesgaming.bnbgamingcore.events.AdvancementVisibilityEvent;
import com.bloodnbonesgaming.bnbgamingcore.events.GrantCriterionEvent;
import com.bloodnbonesgaming.bnbgamingcore.events.AdvancementAboutToLoadEvent;
import com.bloodnbonesgaming.triumph.advancements.criterion.trigger.CustomCriteriaTriggers;
import com.bloodnbonesgaming.bnbgamingcore.events.AdvancementCriterionCompletedEvent;
import net.minecraft.command.FunctionObject;
import com.bloodnbonesgaming.triumph.Triumph;
import com.bloodnbonesgaming.bnbgamingcore.events.FunctionReloadEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.advancements.Advancement;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import com.bloodnbonesgaming.triumph.config.ConfigurationManager;
import com.bloodnbonesgaming.triumph.advancements.RepeatableHandler;
import com.bloodnbonesgaming.triumph.advancements.criterion.PlayerDataHandler;
import com.bloodnbonesgaming.triumph.advancements.criterion.CountHandler;
import com.bloodnbonesgaming.bnbgamingcore.events.AdvancementBuildEvent;

public class CoreEventHandler
{
    public static boolean initialized;
    
    @SubscribeEvent
    public void onAdvancementBuildEventPre(final AdvancementBuildEvent.Pre event) {
        CountHandler.onAdvancementReload();
        PlayerDataHandler.onAdvancementReload();
        RepeatableHandler.cleanUp();
        CoreEventHandler.initialized = false;
        ConfigurationManager.removeModAdvancements(event.getAdvancementMap());
        ConfigurationManager.loadAdvancments(event.getAdvancementMap());
    }
    
    @SubscribeEvent
    public void onAdvancementBuildEventPost(final AdvancementBuildEvent.Post event) {
    }
    
    @SubscribeEvent
    public void onFunctionReloadEventPost(final FunctionReloadEvent.Post event) {
        if (Triumph.serverStarted) {
            ConfigurationManager.loadFunctions(event.getFunctionManager(), event.getFunctionManager().func_193066_d());
        }
        Triumph.proxy.scheduleAdvancementVisibilityUpdate();
    }
    
    @SubscribeEvent
    public void onAdvancementCriterionCompleted(final AdvancementCriterionCompletedEvent event) {
        if (event.getAdvancementProgress().func_192105_a()) {
            CustomCriteriaTriggers.COMPLETED_ADVANCEMENT.trigger(event.getPlayer(), event.getAdvancement().func_192067_g().toString());
        }
    }
    
    @SubscribeEvent
    public void onAdvancementAboutToLoad(final AdvancementAboutToLoadEvent event) {
        if (!CoreEventHandler.initialized) {
            CoreEventHandler.initialized = true;
            ConfigurationManager.init();
        }
        if (event.getLocation().func_110624_b().equals("minecraft") && ConfigurationManager.getMainConfig().shouldRemoveVanillaAdvancements()) {
            event.setCanceled(true);
        }
        else {
            final ResourceLocation location = event.getLocation();
            final String[] keepAdvancements = ConfigurationManager.getMainConfig().getKeepAdvancements();
            if (keepAdvancements.length > 0) {
                boolean remove = true;
                for (final String keep : keepAdvancements) {
                    if (keep.equals(location.func_110624_b()) || keep.equals(location.toString())) {
                        remove = false;
                        break;
                    }
                }
                if (remove) {
                    event.setCanceled(true);
                    return;
                }
            }
            final String[] removeAdvancements = ConfigurationManager.getMainConfig().getRemoveAdvancements();
            if (removeAdvancements.length > 0) {
                for (final String remove2 : removeAdvancements) {
                    if (remove2.equals(location.func_110624_b()) || remove2.equals(location.toString())) {
                        event.setCanceled(true);
                        return;
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onGrantCriterion(final GrantCriterionEvent event) {
        if (!PlayerDataHandler.test(event.getPlayerAdvancements().field_192762_j, event.getAdvancement().func_192067_g().toString(), event.getCriterionName()) || !CountHandler.increment(event.getPlayerAdvancements().field_192762_j.func_110124_au().toString(), event.getAdvancement().func_192067_g().toString(), event.getCriterionName())) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public void onAdvancementVisibilityCheck(final AdvancementVisibilityEvent event) {
        final Advancement advancement = event.getAdvancement();
        final PlayerAdvancements advancements = event.getAdvancements();
        final boolean visible = this.isChildOrSelfVisible(advancements, advancement);
        event.setCanceled(visible || this.checkParentVisibility(advancement, advancements, 0));
    }
    
    private boolean checkParentVisibility(final Advancement startAdv, final PlayerAdvancements advancements, final int currentDepth) {
        final DisplayInfo display = startAdv.func_192068_c();
        if (display != null && display instanceof ExtendedDisplayInfo) {
            final ExtendedDisplayInfo ext = (ExtendedDisplayInfo)display;
            for (final VisibilityOption option : ext.getVisibilityOptions()) {
                final Boolean visibility = option.visible(advancements);
                if (visibility != null) {
                    return visibility;
                }
            }
        }
        if (startAdv.func_192068_c() == null) {
            return false;
        }
        if (advancements.func_192747_a(startAdv).func_192105_a()) {
            return true;
        }
        if (startAdv.func_192068_c().func_193224_j()) {
            return false;
        }
        final List<Advancement> parents = new ArrayList<Advancement>();
        if (startAdv.func_192070_b() != null) {
            parents.add(startAdv.func_192070_b());
        }
        final DisplayInfo display2 = startAdv.func_192068_c();
        if (display2 != null && display2 instanceof ExtendedDisplayInfo) {
            final ExtendedDisplayInfo ext2 = (ExtendedDisplayInfo)display2;
            for (final ResourceLocation location : ext2.getExtraConnections()) {
                final AdvancementManager manager = FMLCommonHandler.instance().getMinecraftServerInstance().func_184102_h().func_191949_aK();
                final Advancement connection = manager.func_192778_a(location);
                if (connection != null) {
                    parents.add(connection);
                }
            }
        }
        for (final Advancement parent : parents) {
            final DisplayInfo display3 = parent.func_192068_c();
            if (display3 != null && display3 instanceof ExtendedDisplayInfo) {
                final ExtendedDisplayInfo ext3 = (ExtendedDisplayInfo)display3;
                for (final VisibilityOption option2 : ext3.getVisibilityOptions()) {
                    final Boolean visibility2 = option2.visible(advancements);
                    if (visibility2 != null) {
                        return visibility2;
                    }
                }
            }
            if (parent.func_192068_c() == null) {
                return false;
            }
            if (advancements.func_192747_a(parent).func_192105_a()) {
                return true;
            }
            if (parent.func_192068_c().func_193224_j()) {
                return false;
            }
            final List<Advancement> subParents = new ArrayList<Advancement>();
            if (parent.func_192070_b() != null) {
                subParents.add(parent.func_192070_b());
            }
            final DisplayInfo display4 = parent.func_192068_c();
            if (display4 != null && display4 instanceof ExtendedDisplayInfo) {
                final ExtendedDisplayInfo ext4 = (ExtendedDisplayInfo)display4;
                for (final ResourceLocation location2 : ext4.getExtraConnections()) {
                    final AdvancementManager manager2 = FMLCommonHandler.instance().getMinecraftServerInstance().func_184102_h().func_191949_aK();
                    final Advancement connection2 = manager2.func_192778_a(location2);
                    if (connection2 != null) {
                        subParents.add(connection2);
                    }
                }
            }
            for (final Advancement subParent : subParents) {
                final DisplayInfo display5 = subParent.func_192068_c();
                if (display5 != null && display5 instanceof ExtendedDisplayInfo) {
                    final ExtendedDisplayInfo ext5 = (ExtendedDisplayInfo)display5;
                    for (final VisibilityOption option3 : ext5.getVisibilityOptions()) {
                        final Boolean visibility3 = option3.visible(advancements);
                        if (visibility3 != null) {
                            return visibility3;
                        }
                    }
                }
                if (subParent.func_192068_c() == null) {
                    return false;
                }
                if (advancements.func_192747_a(subParent).func_192105_a()) {
                    return true;
                }
                if (subParent.func_192068_c().func_193224_j()) {
                    return false;
                }
            }
        }
        return false;
    }
    
    private boolean isChildOrSelfVisible(final PlayerAdvancements advancements, final Advancement advancement) {
        if (this.checkParentVisibility(advancement, advancements, 0)) {
            return true;
        }
        for (final Advancement adv : advancement.func_192069_e()) {
            if (this.isChildOrSelfVisible(advancements, adv)) {
                return true;
            }
        }
        return false;
    }
    
    @SubscribeEvent
    public void onAdvancementCompletionEvent(final AdvancementCompletionEvent event) {
        final AdvancementProgress progress = event.getAdvancementProgress();
        if (progress.field_192111_b.length == 0) {
            event.setCanceled(false);
            return;
        }
        for (final String[] astring : progress.field_192111_b) {
            boolean flag = false;
            for (final String s : astring) {
                final CriterionProgress criterionprogress = progress.func_192106_c(s);
                if (s.startsWith("!")) {
                    if (criterionprogress == null || !criterionprogress.func_192151_a()) {
                        flag = true;
                        break;
                    }
                }
                else if (criterionprogress != null && criterionprogress.func_192151_a()) {
                    flag = true;
                    break;
                }
            }
            if (!flag) {
                event.setCanceled(false);
                return;
            }
        }
        event.setCanceled(true);
    }
    
    static {
        CoreEventHandler.initialized = false;
    }
}
