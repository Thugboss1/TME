// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.armor;

import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.entity.SharedMonsterAttributes;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import slimeknights.tconstruct.common.config.Config;
import java.util.ArrayList;
import net.minecraft.nbt.NBTTagCompound;
import c4.conarm.lib.materials.TrimMaterialStats;
import c4.conarm.lib.materials.PlatesMaterialStats;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nonnull;
import slimeknights.tconstruct.common.ClientProxy;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import java.util.Optional;
import c4.conarm.lib.materials.CoreMaterialStats;
import net.minecraft.item.Item;
import slimeknights.mantle.util.RecipeMatch;
import net.minecraft.util.NonNullList;
import java.util.Set;
import java.util.Iterator;
import slimeknights.tconstruct.library.traits.ITrait;
import java.util.Collection;
import slimeknights.tconstruct.library.materials.IMaterialStats;
import com.google.common.collect.Sets;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import slimeknights.tconstruct.library.utils.TagUtil;
import net.minecraft.util.text.TextFormatting;
import c4.conarm.lib.tinkering.ArmorTooltipBuilder;
import slimeknights.tconstruct.library.utils.TooltipBuilder;
import java.util.List;
import slimeknights.tconstruct.library.Util;
import slimeknights.tconstruct.library.utils.ToolHelper;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.ArmoryRegistry;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.tools.IToolPart;
import c4.conarm.lib.materials.ArmorMaterialType;
import c4.conarm.common.ConstructsRegistry;
import slimeknights.tconstruct.library.tinkering.PartMaterialType;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.UUID;
import slimeknights.tconstruct.library.tinkering.IToolStationDisplay;
import c4.conarm.lib.tinkering.TinkersArmor;

public abstract class ArmorCore extends TinkersArmor implements IToolStationDisplay
{
    public static final int DEFAULT_MODIFIERS = 3;
    private static final UUID[] ARMOR_MODIFIERS;
    private final String appearanceName;
    
    public ArmorCore(final EntityEquipmentSlot slotIn, final String appearanceName, final PartMaterialType core) {
        super(slotIn, new PartMaterialType[] { core, ArmorMaterialType.plating((IToolPart)ConstructsRegistry.armorPlate), ArmorMaterialType.trim((IToolPart)ConstructsRegistry.armorTrim) });
        this.func_77637_a((CreativeTabs)TinkerRegistry.tabTools);
        this.setNoRepair();
        this.appearanceName = appearanceName;
        ArmoryRegistry.addArmor(this, slotIn);
    }
    
    public int getMaxDamage(final ItemStack stack) {
        return ToolHelper.getDurabilityStat(stack);
    }
    
    public boolean func_77645_m() {
        return true;
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return super.showDurabilityBar(stack) && !ToolHelper.isBroken(stack);
    }
    
    @Override
    public String getAppearanceName() {
        return this.appearanceName;
    }
    
    public String getLocalizedAppearanceName() {
        return Util.translate("appearance." + this.getAppearanceName() + ".name", new Object[0]);
    }
    
    public String getLocalizedToolName() {
        return Util.translate(this.func_77658_a() + ".name", new Object[0]);
    }
    
    public String getLocalizedDescription() {
        return Util.translate(this.func_77658_a() + ".desc", new Object[0]);
    }
    
    public List<String> getInformation(final ItemStack stack) {
        return this.getInformation(stack, true);
    }
    
    public List<String> getInformation(final ItemStack stack, final boolean detailed) {
        final TooltipBuilder info = new TooltipBuilder(stack);
        info.addDurability(!detailed);
        ArmorTooltipBuilder.addDefense(info, stack);
        ArmorTooltipBuilder.addToughness(info, stack);
        if (ToolHelper.getFreeModifiers(stack) > 0) {
            info.addFreeModifiers();
        }
        if (detailed) {
            info.addModifierInfo();
        }
        return info.getTooltip();
    }
    
    @Override
    public void getTooltip(final ItemStack stack, final List<String> tooltips) {
        if (ToolHelper.isBroken(stack)) {
            tooltips.add("" + TextFormatting.DARK_RED + TextFormatting.BOLD + this.getBrokenTooltip(stack));
        }
        super.getTooltip(stack, tooltips);
    }
    
    protected String getBrokenTooltip(final ItemStack itemStack) {
        return Util.translate("tooltip.tool.broken", new Object[0]);
    }
    
    public void getTooltipComponents(final ItemStack stack, final List<String> tooltips) {
        final List<Material> materials = TinkerUtil.getMaterialsFromTagList(TagUtil.getBaseMaterialsTagList(stack));
        final List<PartMaterialType> component = this.getRequiredComponents();
        if (materials.size() < component.size()) {
            return;
        }
        for (int i = 0; i < component.size(); ++i) {
            final PartMaterialType pmt = component.get(i);
            final Material material = materials.get(i);
            final Iterator<IToolPart> partIter = pmt.getPossibleParts().iterator();
            if (partIter.hasNext()) {
                final IToolPart part = partIter.next();
                final ItemStack partStack = part.getItemstackWithMaterial(material);
                if (partStack != null) {
                    tooltips.add(material.getTextColor() + TextFormatting.UNDERLINE + partStack.func_82833_r());
                    final Set<ITrait> usedTraits = Sets.newHashSet();
                    for (final IMaterialStats stats : material.getAllStats()) {
                        if (pmt.usesStat(stats.getIdentifier())) {
                            tooltips.addAll(stats.getLocalizedInfo());
                            for (final ITrait trait : pmt.getApplicableTraitsForMaterial(material)) {
                                if (!usedTraits.contains(trait)) {
                                    tooltips.add(material.getTextColor() + trait.getLocalizedName());
                                    usedTraits.add(trait);
                                }
                            }
                        }
                    }
                    tooltips.add("");
                }
            }
        }
    }
    
    @Override
    protected int repairCustom(final Material material, final NonNullList<ItemStack> repairItems) {
        final Optional<RecipeMatch.Match> matchOptional = RecipeMatch.of((Item)ConstructsRegistry.polishingKit).matches((NonNullList)repairItems);
        if (!matchOptional.isPresent()) {
            return 0;
        }
        final RecipeMatch.Match match = matchOptional.get();
        for (final ItemStack stacks : match.stacks) {
            if (ConstructsRegistry.polishingKit.getMaterial(stacks) != material) {
                return 0;
            }
        }
        RecipeMatch.removeMatch((NonNullList)repairItems, match);
        final CoreMaterialStats stats = (CoreMaterialStats)material.getStats(ArmorMaterialType.CORE);
        float durability = stats.durability * match.amount * ConstructsRegistry.polishingKit.getCost();
        durability /= 144.0f;
        return (int)durability;
    }
    
    public String getIdentifier() {
        return this.getRegistryName().func_110623_a();
    }
    
    public void func_77663_a(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        super.func_77663_a(stack, worldIn, entityIn, itemSlot, isSelected);
        this.onUpdateTraits(stack, worldIn, entityIn, itemSlot, isSelected);
    }
    
    private void onUpdateTraits(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        final NBTTagList list = TagUtil.getTraitsTagList(stack);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final ITrait trait = TinkerRegistry.getTrait(list.func_150307_f(i));
            if (trait != null) {
                trait.onUpdate(stack, worldIn, entityIn, itemSlot, isSelected);
            }
        }
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public FontRenderer getFontRenderer(final ItemStack stack) {
        return (FontRenderer)ClientProxy.fontRenderer;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean func_77636_d(final ItemStack stack) {
        return TagUtil.hasEnchantEffect(stack);
    }
    
    @Nonnull
    public String func_77653_i(@Nonnull final ItemStack stack) {
        final List<Material> materials = TinkerUtil.getMaterialsFromTagList(TagUtil.getBaseMaterialsTagList(stack));
        final Set<Material> nameMaterials = Sets.newLinkedHashSet();
        for (final int index : this.getRepairParts()) {
            if (index < materials.size()) {
                nameMaterials.add(materials.get(index));
            }
        }
        return Material.getCombinedItemName(super.func_77653_i(stack), (Collection)nameMaterials);
    }
    
    protected ArmorNBT buildDefaultTag(final List<Material> materials, final int slotIn) {
        final ArmorNBT data = new ArmorNBT();
        if (materials.size() >= 2) {
            final CoreMaterialStats core = (CoreMaterialStats)materials.get(0).getStatsOrUnknown(ArmorMaterialType.CORE);
            final PlatesMaterialStats plating = (PlatesMaterialStats)materials.get(1).getStatsOrUnknown(ArmorMaterialType.PLATES);
            data.core(slotIn, core);
            if (materials.size() >= 3) {
                final TrimMaterialStats trim = (TrimMaterialStats)materials.get(2).getStatsOrUnknown(ArmorMaterialType.TRIM);
                data.trim(slotIn, trim);
            }
            data.plating(slotIn, plating);
        }
        data.modifiers = 3;
        return data;
    }
    
    @Override
    public final NBTTagCompound buildTag(final List<Material> materials) {
        return this.buildTagData(materials).get();
    }
    
    protected ArmorNBT buildTagData(final List<Material> materials) {
        return this.buildDefaultTag(materials, this.field_77881_a.func_188454_b());
    }
    
    public void getTooltipDetailed(final ItemStack stack, final List<String> tooltips) {
        tooltips.addAll(this.getInformation(stack, false));
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            this.addDefaultSubItems((List<ItemStack>)subItems, new Material[0]);
        }
    }
    
    protected void addDefaultSubItems(final List<ItemStack> subItems, final Material... fixedMaterials) {
        for (final Material core : TinkerRegistry.getAllMaterials()) {
            final List<Material> mats = new ArrayList<Material>(this.requiredComponents.length);
            for (int i = 0; i < this.requiredComponents.length; ++i) {
                if (fixedMaterials.length > i && fixedMaterials[i] != null && this.requiredComponents[i].isValidMaterial(fixedMaterials[i])) {
                    mats.add(fixedMaterials[i]);
                }
                else {
                    mats.add(core);
                }
            }
            final ItemStack armor = this.buildItem(mats);
            if (this.hasValidMaterials(armor)) {
                subItems.add(armor);
                if (!Config.listAllToolMaterials) {
                    break;
                }
                continue;
            }
        }
    }
    
    @Nonnull
    public Multimap<String, AttributeModifier> getAttributeModifiers(@Nonnull final EntityEquipmentSlot slot, final ItemStack armor) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)HashMultimap.create();
        if (!ToolHelper.isBroken(armor)) {
            if (slot == this.field_77881_a) {
                multimap.put((Object)SharedMonsterAttributes.field_188791_g.func_111108_a(), (Object)new AttributeModifier(ArmorCore.ARMOR_MODIFIERS[slot.func_188454_b()], "Armor modifier", (double)ArmorHelper.getArmor(armor, slot.func_188454_b()), 0));
                multimap.put((Object)SharedMonsterAttributes.field_189429_h.func_111108_a(), (Object)new AttributeModifier(ArmorCore.ARMOR_MODIFIERS[slot.func_188454_b()], "Armor toughness", (double)ArmorHelper.getToughness(armor), 0));
            }
            final NBTTagList traitsList = TagUtil.getTraitsTagList(armor);
            for (int i = 0; i < traitsList.func_74745_c(); ++i) {
                final ITrait trait = TinkerRegistry.getTrait(traitsList.func_150307_f(i));
                if (trait != null) {
                    trait.getAttributeModifiers(slot, armor, (Multimap)multimap);
                }
            }
        }
        return multimap;
    }
    
    static {
        ARMOR_MODIFIERS = new UUID[] { UUID.fromString("845DB27C-C624-495F-8C9F-6020A9A58B6B"), UUID.fromString("D8499B04-0E66-4726-AB29-64469D734E0D"), UUID.fromString("9F3D476D-C118-4544-8365-64846904B48E"), UUID.fromString("2AD3F246-FEE1-4E67-B886-69FD380BB150") };
    }
}
