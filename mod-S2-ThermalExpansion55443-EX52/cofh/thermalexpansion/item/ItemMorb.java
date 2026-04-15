// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.item;

import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.minecraftforge.common.config.Configuration;
import java.io.File;
import cofh.core.init.CoreProps;
import cofh.thermalfoundation.item.ItemMaterial;
import cofh.core.util.helpers.RecipeHelper;
import net.minecraft.init.Blocks;
import cofh.thermalexpansion.util.BehaviorMorbDispense;
import net.minecraft.block.BlockDispenser;
import net.minecraft.item.EnumRarity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.Map;
import net.minecraftforge.client.model.ModelLoader;
import java.util.Iterator;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityList;
import java.util.Arrays;
import cofh.core.util.CoreUtils;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import cofh.thermalexpansion.entity.projectile.EntityMorb;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.EntityEntry;
import java.util.Collection;
import net.minecraft.item.Item;
import cofh.thermalexpansion.init.TEProps;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import cofh.core.util.helpers.ItemHelper;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Set;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import cofh.core.util.ConfigHandler;
import cofh.core.render.IModelRegister;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemMulti;

public class ItemMorb extends ItemMulti implements IInitializer, IModelRegister
{
    public static final ConfigHandler CONFIG_MORBS;
    public static final int TINT_INDEX_1 = 1;
    public static final int TINT_INDEX_2 = 2;
    public static ArrayList<ItemStack> morbList;
    public static Set<String> validMobs;
    public static String[] blacklist;
    public static boolean enable;
    public static final String GENERIC = "Generic";
    public static final int REUSE_CHANCE = 25;
    public static ItemStack morbStandard;
    public static ItemStack morbReusable;
    
    public static ItemStack setTag(final ItemStack container, final String entityId, final boolean genericTag) {
        if (entityId != null && !entityId.isEmpty()) {
            container.func_77982_d(new NBTTagCompound());
            container.func_77978_p().func_74778_a("id", entityId);
            if (genericTag) {
                container.func_77978_p().func_74757_a("Generic", true);
            }
        }
        return container;
    }
    
    public ItemMorb() {
        super("thermalexpansion");
        this.func_77655_b("morb");
        this.func_77637_a(ThermalExpansion.tabMorbs);
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        tooltip.add(StringHelper.localize("info.thermalexpansion.morb.a.0"));
        if (ItemHelper.getItemDamage(stack) > 0) {
            tooltip.add(StringHelper.getNoticeText("info.thermalexpansion.morb.a.1"));
        }
        if (stack.func_77978_p() == null) {
            tooltip.add(StringHelper.localize("info.thermalexpansion.morb.b.0"));
        }
        else {
            if (stack.func_77978_p().func_74764_b("Generic")) {
                tooltip.add(StringHelper.getNoticeText("info.thermalexpansion.morb.b.2"));
            }
            tooltip.add(StringHelper.localize("info.thermalexpansion.morb.b.1"));
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (TEProps.creativeTabHideMorbs) {
            return;
        }
        if (this.func_194125_a(tab)) {
            items.add((Object)new ItemStack((Item)this, 1, 0));
            items.add((Object)new ItemStack((Item)this, 1, 1));
            items.addAll((Collection)ItemMorb.morbList);
        }
    }
    
    public String func_77653_i(final ItemStack stack) {
        String entityName = "info.cofh.empty";
        final String openParen = " (";
        final String closeParen = "§r)";
        if (stack.func_77978_p() != null) {
            final String entityId = stack.func_77978_p().func_74779_i("id");
            final EntityEntry entry = (EntityEntry)ForgeRegistries.ENTITIES.getValue(new ResourceLocation(entityId));
            if (entry != null) {
                entityName = "entity." + entry.getName() + ".name";
            }
        }
        return super.func_77653_i(stack) + openParen + StringHelper.localize(entityName) + closeParen;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (stack.func_77952_i() > 1) {
            stack.func_77964_b(1);
        }
        NBTTagCompound nbt = new NBTTagCompound();
        if (stack.func_77942_o()) {
            nbt = stack.func_77978_p();
        }
        if (!player.field_71075_bZ.field_75098_d) {
            stack.func_190918_g(1);
        }
        world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187737_v, SoundCategory.NEUTRAL, 1.0f, 1.0f / (ItemMorb.field_77697_d.nextFloat() * 0.4f + 0.8f));
        if (ServerHelper.isServerWorld(world)) {
            final EntityMorb morb = new EntityMorb(world, (EntityLivingBase)player, (byte)ItemHelper.getItemDamage(stack), nbt);
            morb.func_184538_a((Entity)player, player.field_70125_A, player.field_70177_z, 0.0f, 1.5f, 1.0f);
            world.func_72838_d((Entity)morb);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public static void addMorb(final String entityId) {
        final ItemStack morb = ItemHelper.cloneStack(ItemMorb.morbStandard);
        setTag(morb, entityId, true);
        ItemMorb.morbList.add(morb);
        ItemMorb.validMobs.add(entityId);
    }
    
    public static void dropMorb(final int type, final NBTTagCompound nbt, final World world, final BlockPos pos) {
        ItemStack stack = (type == 0) ? ItemMorb.morbStandard.func_77946_l() : ItemMorb.morbReusable.func_77946_l();
        if (nbt != null && ItemMorb.validMobs.contains(nbt.func_74779_i("id"))) {
            if (nbt.func_74764_b("Generic")) {
                stack = setTag(stack, nbt.func_74779_i("id"), true);
            }
            else {
                nbt.func_82580_o("Pos");
                nbt.func_82580_o("Motion");
                nbt.func_82580_o("Rotation");
                nbt.func_82580_o("FallDistance");
                nbt.func_82580_o("Fire");
                nbt.func_82580_o("Air");
                nbt.func_82580_o("OnGround");
                nbt.func_82580_o("Dimension");
                nbt.func_82580_o("PortalCooldown");
                nbt.func_82580_o("UUIDMost");
                nbt.func_82580_o("UUIDLeast");
                nbt.func_82580_o("Leashed");
                nbt.func_82580_o("Leash");
                stack.func_77982_d(nbt);
            }
        }
        CoreUtils.dropItemStackIntoWorldWithVelocity(stack, world, pos);
    }
    
    public static ItemStack getMorb(final int type, final NBTTagCompound nbt) {
        ItemStack stack = (type == 0) ? ItemMorb.morbStandard.func_77946_l() : ItemMorb.morbReusable.func_77946_l();
        if (nbt != null && ItemMorb.validMobs.contains(nbt.func_74779_i("id"))) {
            if (nbt.func_74764_b("Generic")) {
                stack = setTag(stack, nbt.func_74779_i("id"), true);
            }
            else {
                nbt.func_82580_o("Pos");
                nbt.func_82580_o("Motion");
                nbt.func_82580_o("Rotation");
                nbt.func_82580_o("FallDistance");
                nbt.func_82580_o("Fire");
                nbt.func_82580_o("Air");
                nbt.func_82580_o("OnGround");
                nbt.func_82580_o("Dimension");
                nbt.func_82580_o("PortalCooldown");
                nbt.func_82580_o("UUIDMost");
                nbt.func_82580_o("UUIDLeast");
                nbt.func_82580_o("Leashed");
                nbt.func_82580_o("Leash");
                stack.func_77982_d(nbt);
            }
        }
        return stack;
    }
    
    public static void parseMorbs() {
        final List<String> list = Arrays.asList(ItemMorb.blacklist);
        for (final ResourceLocation name : EntityList.func_180124_b()) {
            final Class<? extends Entity> clazz = EntityList.getClass(name);
            if (clazz != null) {
                if (!EntityLiving.class.isAssignableFrom(clazz)) {
                    continue;
                }
                if (list.contains(name.toString())) {
                    continue;
                }
                if (!EntityList.field_75627_a.containsKey(name)) {
                    continue;
                }
                addMorb(name.toString());
            }
        }
        ItemMorb.CONFIG_MORBS.cleanUp(false, true);
    }
    
    public static ItemStack getGenericMorb(final ItemStack stack) {
        final NBTTagCompound nbt = stack.func_77978_p();
        if (nbt != null && ItemMorb.validMobs.contains(nbt.func_74779_i("id"))) {
            return setTag(stack, nbt.func_74779_i("id"), false);
        }
        return ItemStack.field_190927_a;
    }
    
    public int colorMultiplier(final ItemStack stack, final int tintIndex) {
        EntityList.EntityEggInfo info = null;
        if (stack.func_77942_o()) {
            final ResourceLocation id = new ResourceLocation(stack.func_77978_p().func_74779_i("id"));
            info = EntityList.field_75627_a.get(id);
        }
        if (info != null) {
            switch (tintIndex) {
                case 1: {
                    return info.field_75611_b;
                }
                case 2: {
                    return info.field_75612_c;
                }
            }
        }
        return 16777215;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomMeshDefinition((Item)this, stack -> new ModelResourceLocation(this.getRegistryName(), String.format("full=%s,type=%s", (stack.func_77978_p() != null && stack.func_77978_p().func_74764_b("id")) ? 1 : 0, this.itemMap.get(ItemHelper.getItemDamage(stack)).name)));
        for (final Map.Entry<Integer, ItemMulti.ItemEntry> entry : this.itemMap.entrySet()) {
            for (int i = 0; i < 2; ++i) {
                ModelBakery.registerItemVariants((Item)this, new ResourceLocation[] { (ResourceLocation)new ModelResourceLocation(this.getRegistryName(), String.format("full=%s,type=%s", i, entry.getValue().name)) });
            }
        }
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("morb"));
        ThermalExpansion.proxy.addIModelRegister((IModelRegister)this);
        config();
        ItemMorb.morbStandard = this.addItem(0, "standard");
        ItemMorb.morbReusable = this.addItem(1, "reusable", EnumRarity.UNCOMMON);
        BlockDispenser.field_149943_a.func_82595_a((Object)this, (Object)new BehaviorMorbDispense());
        return true;
    }
    
    public boolean initialize() {
        if (!ItemMorb.enable) {
            return false;
        }
        final ItemStack morbStack = ItemHelper.cloneStack(ItemMorb.morbStandard, 8);
        RecipeHelper.addShapelessRecipe(morbStack, new Object[] { Blocks.field_150425_aM, "crystalSlag", "slimeball", "enderpearl" });
        RecipeHelper.addShapelessRecipe(ItemMorb.morbReusable, new Object[] { ItemMorb.morbStandard, "nuggetSignalum", "nuggetSignalum", "nuggetSignalum" });
        RecipeHelper.addShapelessRecipe(morbStack, new Object[] { Blocks.field_150425_aM, "crystalSlag", ItemMaterial.globRosin, "enderpearl" });
        return true;
    }
    
    private static void config() {
        ItemMorb.CONFIG_MORBS.setConfiguration(new Configuration(new File(CoreProps.configDir, "cofh/thermalexpansion/morbs.cfg"), true));
        String category = "General";
        String comment = "If TRUE, the recipes for Morbs are enabled. Setting this to FALSE means that you actively dislike fun things and/or Pokemon tributes.";
        ItemMorb.enable = ItemMorb.CONFIG_MORBS.getConfiguration().getBoolean("EnableRecipe", category, ItemMorb.enable, comment);
        category = "Blacklist";
        comment = "List of entities that are not allowed to be placed in Morbs. Mobs without spawn eggs are automatically disallowed.";
        ItemMorb.blacklist = ItemMorb.CONFIG_MORBS.getConfiguration().getStringList("Blacklist", category, ItemMorb.blacklist, comment);
    }
    
    static {
        CONFIG_MORBS = new ConfigHandler("5.5.4");
        ItemMorb.morbList = new ArrayList<ItemStack>();
        ItemMorb.validMobs = (Set<String>)new ObjectOpenHashSet();
        ItemMorb.blacklist = new String[0];
        ItemMorb.enable = true;
    }
}
