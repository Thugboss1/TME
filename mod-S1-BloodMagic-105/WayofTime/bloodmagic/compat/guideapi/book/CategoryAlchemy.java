// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.guideapi.book;

import java.util.Iterator;
import WayofTime.bloodmagic.compat.guideapi.page.PageAlchemyArray;
import WayofTime.bloodmagic.recipe.TartaricForgeRecipe;
import java.util.List;
import amerifrance.guideapi.page.PageText;
import WayofTime.bloodmagic.compat.guideapi.BookUtils;
import WayofTime.bloodmagic.compat.guideapi.page.PageTartaricForgeRecipe;
import WayofTime.bloodmagic.util.helper.RecipeHelper;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import WayofTime.bloodmagic.compat.guideapi.entry.EntryText;
import java.util.Collection;
import amerifrance.guideapi.api.util.PageHelper;
import WayofTime.bloodmagic.util.helper.TextHelper;
import amerifrance.guideapi.api.IPage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public class CategoryAlchemy
{
    public static Map<ResourceLocation, EntryAbstract> buildCategory() {
        final Map<ResourceLocation, EntryAbstract> entries = new LinkedHashMap<ResourceLocation, EntryAbstract>();
        final String keyBase = "guide.bloodmagic.entry.alchemy.";
        final List<IPage> introPages = new ArrayList<IPage>();
        introPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "intro.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "intro"), (EntryAbstract)new EntryText(introPages, TextHelper.localize(keyBase + "intro", new Object[0]), true));
        final List<IPage> ashPages = new ArrayList<IPage>();
        final TartaricForgeRecipe ashRecipe = RecipeHelper.getForgeRecipeForOutput(new ItemStack(RegistrarBloodMagicItems.ARCANE_ASHES));
        if (ashRecipe != null) {
            ashPages.add((IPage)new PageTartaricForgeRecipe(ashRecipe));
        }
        ashPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "ash.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "ash"), (EntryAbstract)new EntryText(ashPages, TextHelper.localize(keyBase + "ash", new Object[0]), true));
        final List<IPage> furnacePages = new ArrayList<IPage>();
        final PageAlchemyArray furnaceRecipePage = BookUtils.getAlchemyPage("furnace");
        if (furnaceRecipePage != null) {
            furnacePages.add((IPage)furnaceRecipePage);
        }
        furnacePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "furnace.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "furnace"), (EntryAbstract)new EntryText(furnacePages, TextHelper.localize(keyBase + "furnace", new Object[0]), true));
        final List<IPage> speedPages = new ArrayList<IPage>();
        final PageAlchemyArray speedRecipePage = BookUtils.getAlchemyPage("movement");
        if (speedRecipePage != null) {
            speedPages.add((IPage)speedRecipePage);
        }
        speedPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "speed.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "speed"), (EntryAbstract)new EntryText(speedPages, TextHelper.localize(keyBase + "speed", new Object[0]), true));
        final List<IPage> buffPages = new ArrayList<IPage>();
        buffPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "buff.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "buff"), (EntryAbstract)new EntryText(buffPages, TextHelper.localize(keyBase + "buff", new Object[0]), true));
        final List<IPage> fastMinerPages = new ArrayList<IPage>();
        final PageAlchemyArray fastMinerRecipePage = BookUtils.getAlchemyPage("fastMiner");
        if (fastMinerRecipePage != null) {
            fastMinerPages.add((IPage)fastMinerRecipePage);
        }
        fastMinerPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "fastMiner.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "fastMiner"), (EntryAbstract)new EntryText(fastMinerPages, TextHelper.localize(keyBase + "fastMiner", new Object[0]), true));
        final List<IPage> updraftPages = new ArrayList<IPage>();
        final PageAlchemyArray updraftRecipePage = BookUtils.getAlchemyPage("updraft");
        if (updraftRecipePage != null) {
            updraftPages.add((IPage)updraftRecipePage);
        }
        updraftPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "updraft.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "updraft"), (EntryAbstract)new EntryText(updraftPages, TextHelper.localize(keyBase + "updraft", new Object[0]), true));
        final List<IPage> turretPages = new ArrayList<IPage>();
        final PageAlchemyArray turretRecipePage = BookUtils.getAlchemyPage("skeletonTurret");
        if (turretRecipePage != null) {
            turretPages.add((IPage)turretRecipePage);
        }
        turretPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "turret.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "turret"), (EntryAbstract)new EntryText(turretPages, TextHelper.localize(keyBase + "turret", new Object[0]), true));
        final List<IPage> bouncePages = new ArrayList<IPage>();
        final PageAlchemyArray bounceRecipePage = BookUtils.getAlchemyPage("bounce");
        if (bounceRecipePage != null) {
            bouncePages.add((IPage)bounceRecipePage);
        }
        bouncePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "bounce.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "bounce"), (EntryAbstract)new EntryText(bouncePages, TextHelper.localize(keyBase + "bounce", new Object[0]), true));
        final List<IPage> teleportPages = new ArrayList<IPage>();
        final PageAlchemyArray teleportRecipePage = BookUtils.getAlchemyPage("teleport");
        if (teleportRecipePage != null) {
            teleportPages.add((IPage)teleportRecipePage);
        }
        teleportPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "teleport.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "teleport"), (EntryAbstract)new EntryText(teleportPages, TextHelper.localize(keyBase + "teleport", new Object[0]), true));
        final List<IPage> standardTurretPages = new ArrayList<IPage>();
        final PageAlchemyArray standardTurretRecipePage = BookUtils.getAlchemyPage("turret");
        if (standardTurretRecipePage != null) {
            standardTurretPages.add((IPage)standardTurretRecipePage);
        }
        standardTurretPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "standardTurret.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "standardTurret"), (EntryAbstract)new EntryText(standardTurretPages, TextHelper.localize(keyBase + "standardTurret", new Object[0]), true));
        final List<IPage> laputaPages = new ArrayList<IPage>();
        final PageAlchemyArray laputaRecipePage = BookUtils.getAlchemyPage("laputa");
        if (laputaRecipePage != null) {
            laputaPages.add((IPage)laputaRecipePage);
        }
        laputaPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "laputa.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "laputa"), (EntryAbstract)new EntryText(laputaPages, TextHelper.localize(keyBase + "laputa", new Object[0]), true));
        for (final Map.Entry<ResourceLocation, EntryAbstract> entry : entries.entrySet()) {
            for (final IPage page : entry.getValue().pageList) {
                if (page instanceof PageText) {
                    ((PageText)page).setUnicodeFlag(true);
                }
            }
        }
        return entries;
    }
}
