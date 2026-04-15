// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.item.EnumRarity;
import net.minecraft.entity.Entity;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayerMP;
import vazkii.botania.common.advancements.UseItemSuccessTrigger;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import vazkii.botania.common.core.helper.PlayerHelper;
import vazkii.botania.common.item.relic.ItemDice;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.ActionResult;
import vazkii.botania.common.core.helper.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.ArrayList;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import java.util.Iterator;
import vazkii.botania.api.lexicon.KnowledgeType;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nonnull;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import vazkii.botania.common.Botania;
import vazkii.botania.api.lexicon.ILexiconable;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.api.recipe.IElvenItem;
import vazkii.botania.api.lexicon.ILexicon;

public class ItemLexicon extends ItemMod implements ILexicon, IElvenItem
{
    private static final String TAG_KNOWLEDGE_PREFIX = "knowledge.";
    private static final String TAG_FORCED_MESSAGE = "forcedMessage";
    private static final String TAG_QUEUE_TICKS = "queueTicks";
    private boolean skipSound;
    
    public ItemLexicon() {
        super("lexicon");
        this.skipSound = false;
        this.func_77625_d(1);
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float par8, final float par9, final float par10) {
        if (player.func_70093_af()) {
            final Block block = world.func_180495_p(pos).func_177230_c();
            if (block != null) {
                if (block instanceof ILexiconable) {
                    final ItemStack stack = player.func_184586_b(hand);
                    final LexiconEntry entry = ((ILexiconable)block).getEntry(world, pos, player, stack);
                    if (entry != null && this.isKnowledgeUnlocked(stack, entry.getKnowledgeType())) {
                        Botania.proxy.setEntryToOpen(entry);
                        Botania.proxy.setLexiconStack(stack);
                        openBook(player, stack, world, false);
                        return EnumActionResult.SUCCESS;
                    }
                }
                else if (world.field_72995_K) {
                    final RayTraceResult mop = new RayTraceResult(new Vec3d((double)par8, (double)par9, (double)par10), side, pos);
                    return Botania.proxy.openWikiPage(world, block, mop) ? EnumActionResult.SUCCESS : EnumActionResult.FAIL;
                }
            }
        }
        return EnumActionResult.PASS;
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            list.add((Object)new ItemStack((Item)this));
            final ItemStack creative = new ItemStack((Item)this);
            for (final String s : BotaniaAPI.knowledgeTypes.keySet()) {
                final KnowledgeType type = BotaniaAPI.knowledgeTypes.get(s);
                this.unlockKnowledge(creative, type);
            }
            list.add((Object)creative);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack par1ItemStack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        if (GuiScreen.func_146272_n()) {
            final String edition = TextFormatting.GOLD + I18n.func_135052_a("botaniamisc.edition", new Object[] { getEdition() });
            if (!edition.isEmpty()) {
                stacks.add(edition);
            }
            final List<KnowledgeType> typesKnown = new ArrayList<KnowledgeType>();
            for (final String s : BotaniaAPI.knowledgeTypes.keySet()) {
                final KnowledgeType type = BotaniaAPI.knowledgeTypes.get(s);
                if (this.isKnowledgeUnlocked(par1ItemStack, type)) {
                    typesKnown.add(type);
                }
            }
            final String format = (typesKnown.size() == 1) ? "botaniamisc.knowledgeTypesSingular" : "botaniamisc.knowledgeTypesPlural";
            this.addStringToTooltip(I18n.func_135052_a(format, new Object[] { typesKnown.size() }), stacks);
            final Iterator<KnowledgeType> iterator2 = typesKnown.iterator();
            while (iterator2.hasNext()) {
                final KnowledgeType type = iterator2.next();
                this.addStringToTooltip(" \u2022 " + I18n.func_135052_a(type.getUnlocalizedName(), new Object[0]), stacks);
            }
        }
        else {
            this.addStringToTooltip(I18n.func_135052_a("botaniamisc.shiftinfo", new Object[0]), stacks);
        }
    }
    
    private void addStringToTooltip(final String s, final List<String> tooltip) {
        tooltip.add(s.replaceAll("&", "§"));
    }
    
    @SideOnly(Side.CLIENT)
    public static String getEdition() {
        final String version = "363";
        final int build = version.contains("GRADLE") ? 0 : Integer.parseInt(version);
        return (build == 0) ? I18n.func_135052_a("botaniamisc.devEdition", new Object[0]) : MathHelper.numberToOrdinal(build);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final String force = getForcedPage(stack);
        if (force != null && !force.isEmpty()) {
            final LexiconEntry entry = getEntryFromForce(stack);
            if (entry != null) {
                Botania.proxy.setEntryToOpen(entry);
            }
            else {
                player.func_145747_a(new TextComponentTranslation("botaniamisc.cantOpen", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
            }
            setForcedPage(stack, "");
        }
        openBook(player, stack, world, this.skipSound);
        this.skipSound = false;
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public static void openBook(final EntityPlayer player, final ItemStack stack, final World world, final boolean skipSound) {
        final ILexicon l = (ILexicon)stack.func_77973_b();
        Botania.proxy.setToTutorialIfFirstLaunch();
        if (!l.isKnowledgeUnlocked(stack, BotaniaAPI.relicKnowledge) && l.isKnowledgeUnlocked(stack, BotaniaAPI.elvenKnowledge)) {
            for (final ItemStack rstack : ItemDice.relicStacks) {
                final Item item = rstack.func_77973_b();
                if (PlayerHelper.hasItem(player, s -> s != null && s.func_77973_b() == item)) {
                    l.unlockKnowledge(stack, BotaniaAPI.relicKnowledge);
                    break;
                }
            }
        }
        Botania.proxy.setLexiconStack(stack);
        player.openGui((Object)Botania.instance, 0, world, 0, 0, 0);
        if (!world.field_72995_K) {
            if (!skipSound) {
                world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.lexiconOpen, SoundCategory.PLAYERS, 0.5f, 1.0f);
            }
            UseItemSuccessTrigger.INSTANCE.trigger((EntityPlayerMP)player, stack, (WorldServer)world, player.field_70165_t, player.field_70163_u, player.field_70161_v);
        }
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int slot, final boolean selected) {
        final int ticks = getQueueTicks(stack);
        if (ticks > 0 && entity instanceof EntityPlayer) {
            this.skipSound = (ticks < 5);
            if (ticks == 1) {
                if (selected) {
                    this.func_77659_a(world, (EntityPlayer)entity, EnumHand.MAIN_HAND);
                }
                else if (stack == ((EntityPlayer)entity).func_184592_cb()) {
                    this.func_77659_a(world, (EntityPlayer)entity, EnumHand.OFF_HAND);
                }
            }
            setQueueTicks(stack, ticks - 1);
        }
    }
    
    @Nonnull
    public EnumRarity func_77613_e(final ItemStack par1ItemStack) {
        return EnumRarity.UNCOMMON;
    }
    
    @Override
    public boolean isKnowledgeUnlocked(final ItemStack stack, final KnowledgeType knowledge) {
        return knowledge.autoUnlock || ItemNBTHelper.getBoolean(stack, "knowledge." + knowledge.id, false);
    }
    
    @Override
    public void unlockKnowledge(final ItemStack stack, final KnowledgeType knowledge) {
        ItemNBTHelper.setBoolean(stack, "knowledge." + knowledge.id, true);
    }
    
    public static void setForcedPage(final ItemStack stack, final String forced) {
        ItemNBTHelper.setString(stack, "forcedMessage", forced);
    }
    
    public static String getForcedPage(final ItemStack stack) {
        return ItemNBTHelper.getString(stack, "forcedMessage", "");
    }
    
    private static LexiconEntry getEntryFromForce(final ItemStack stack) {
        final String force = getForcedPage(stack);
        for (final LexiconEntry entry : BotaniaAPI.getAllEntries()) {
            if (entry.getUnlocalizedName().equals(force) && entry != null && ((ItemLexicon)stack.func_77973_b()).isKnowledgeUnlocked(stack, entry.getKnowledgeType())) {
                return entry;
            }
        }
        return null;
    }
    
    public static int getQueueTicks(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "queueTicks", 0);
    }
    
    public static void setQueueTicks(final ItemStack stack, final int ticks) {
        ItemNBTHelper.setInt(stack, "queueTicks", ticks);
    }
    
    public static String getTitle(final ItemStack stack) {
        String title = ModItems.lexicon.func_77653_i(ItemStack.field_190927_a);
        if (!stack.func_190926_b()) {
            title = stack.func_82833_r();
        }
        final String akashicTomeNBT = "akashictome:displayName";
        title = ItemNBTHelper.getString(stack, akashicTomeNBT, title);
        return title;
    }
    
    @Override
    public boolean isElvenItem(final ItemStack stack) {
        return this.isKnowledgeUnlocked(stack, BotaniaAPI.elvenKnowledge);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelBakery.registerItemVariants((Item)this, new ResourceLocation[] { (ResourceLocation)new ModelResourceLocation("botania:lexicon_default", "inventory"), (ResourceLocation)new ModelResourceLocation("botania:lexicon_elven", "inventory") });
        final ModelResourceLocation default3dPath = new ModelResourceLocation("botania:lexicon_3d_default", "inventory");
        final ModelResourceLocation elven3dPath = new ModelResourceLocation("botania:lexicon_3d_elven", "inventory");
        ModelLoader.setCustomMeshDefinition((Item)this, stack -> this.isElvenItem(stack) ? elven3dPath : default3dPath);
    }
}
