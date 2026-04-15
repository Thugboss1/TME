// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.tinkering;

import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.SoundEvents;
import slimeknights.tconstruct.library.modifiers.TinkerGuiException;
import net.minecraft.item.EnumRarity;
import slimeknights.tconstruct.common.config.Config;
import net.minecraft.client.util.ITooltipFlag;
import java.util.Set;
import c4.conarm.lib.materials.CoreMaterialStats;
import com.google.common.collect.Sets;
import java.util.Optional;
import slimeknights.mantle.util.RecipeMatch;
import slimeknights.tconstruct.library.Util;
import slimeknights.tconstruct.library.utils.ToolBuilder;
import slimeknights.tconstruct.common.ClientProxy;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.IntFunction;
import java.util.stream.IntStream;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagString;
import c4.conarm.lib.events.ArmoryEvent;
import java.util.Collection;
import net.minecraft.nbt.NBTBase;
import net.minecraft.item.Item;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import slimeknights.tconstruct.library.materials.Material;
import java.util.ArrayList;
import net.minecraft.util.NonNullList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.item.EntityItem;
import slimeknights.tconstruct.library.tinkering.IndestructibleEntityItem;
import com.google.common.collect.ImmutableList;
import java.util.List;
import javax.annotation.Nullable;
import c4.conarm.client.models.ModelBrokenArmor;
import c4.conarm.client.models.ModelConstructsArmor;
import c4.conarm.lib.utils.ConstructUtils;
import c4.conarm.lib.materials.ArmorMaterialType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import c4.conarm.lib.client.DynamicTextureHelper;
import net.minecraft.entity.Entity;
import c4.conarm.lib.traits.IArmorTrait;
import c4.conarm.lib.armor.ArmorModifications;
import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.DamageSource;
import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;
import slimeknights.tconstruct.library.traits.ITrait;
import net.minecraft.nbt.NBTTagList;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.utils.TagUtil;
import slimeknights.tconstruct.library.utils.ToolHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.client.model.ModelBiped;
import slimeknights.tconstruct.library.tinkering.PartMaterialType;
import net.minecraftforge.common.ISpecialArmor;
import slimeknights.tconstruct.library.tinkering.IRepairable;
import c4.conarm.lib.modifiers.IArmorModifyable;
import slimeknights.tconstruct.library.tinkering.ITinkerable;
import net.minecraft.item.ItemArmor;

public abstract class TinkersArmor extends ItemArmor implements ITinkerable, IArmorModifyable, IRepairable, ISpecialArmor
{
    protected final PartMaterialType[] requiredComponents;
    protected ModelBiped model;
    protected ModelBiped brokenModel;
    private static final ItemArmor.ArmorMaterial emptyMaterial;
    
    public TinkersArmor(final EntityEquipmentSlot slotIn, final PartMaterialType... requiredComponents) {
        super(TinkersArmor.emptyMaterial, 0, slotIn);
        this.requiredComponents = requiredComponents;
        this.func_77625_d(1);
    }
    
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack itemStack) {
        if (!ToolHelper.isBroken(itemStack)) {
            final NBTTagList list = TagUtil.getTraitsTagList(itemStack);
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final ITrait trait = TinkerRegistry.getTrait(list.func_150307_f(i));
                if (trait != null) {
                    trait.onArmorTick(itemStack, world, player);
                }
            }
        }
    }
    
    public ISpecialArmor.ArmorProperties getProperties(final EntityLivingBase entity, @Nonnull final ItemStack armor, final DamageSource source, final double damage, final int slot) {
        if (!ToolHelper.isBroken(armor) && !source.func_76363_c() && entity instanceof EntityPlayer) {
            final EntityEquipmentSlot equipslot = EntityLiving.func_184640_d(armor);
            final EntityPlayer player = (EntityPlayer)entity;
            ArmorModifications mods = new ArmorModifications(ArmorHelper.getArmor(armor, equipslot.func_188454_b()), ArmorHelper.getToughness(armor));
            final NBTTagList list = TagUtil.getTraitsTagList(armor);
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final ITrait trait = TinkerRegistry.getTrait(list.func_150307_f(i));
                if (trait != null && trait instanceof IArmorTrait) {
                    final IArmorTrait armorTrait = (IArmorTrait)trait;
                    mods = armorTrait.getModifications(player, mods, armor, source, damage, slot);
                }
            }
            final float totalToughness = mods.toughness * mods.toughnessMod * mods.effective;
            final float totalArmor = mods.armor * mods.armorMod * mods.effective;
            final ISpecialArmor.ArmorProperties propertiesAfterAbsorb;
            final ISpecialArmor.ArmorProperties prop = propertiesAfterAbsorb = ArmorHelper.getPropertiesAfterAbsorb(armor, damage, totalArmor, totalToughness, this.field_77881_a);
            propertiesAfterAbsorb.Armor -= ArmorHelper.getArmor(armor, equipslot.func_188454_b());
            final ISpecialArmor.ArmorProperties armorProperties = prop;
            armorProperties.Toughness -= ArmorHelper.getToughness(armor);
            return prop;
        }
        return new ISpecialArmor.ArmorProperties(0, 0.0, 0);
    }
    
    public int getArmorDisplay(final EntityPlayer player, @Nonnull final ItemStack armor, final int slot) {
        return 0;
    }
    
    public void damageArmor(final EntityLivingBase entity, @Nonnull final ItemStack stack, final DamageSource source, final int damage, final int slot) {
        if (damage > 0 && entity instanceof EntityPlayer) {
            ArmorHelper.damageArmor(stack, source, Math.max(1, damage / 4), (EntityPlayer)entity, slot);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        final ResourceLocation resourceLocation = DynamicTextureHelper.getCachedTexture(stack);
        if (resourceLocation != null) {
            return resourceLocation.toString();
        }
        return null;
    }
    
    public abstract String getAppearanceName();
    
    @SideOnly(Side.CLIENT)
    public String getArmorModelTexture(final ItemStack stack, final String type) {
        final String base = (ToolHelper.isBroken(stack) && type.equals(ArmorMaterialType.CORE)) ? "broken_armor_core" : ("armor_" + type);
        return ConstructUtils.getResource("models/armor/" + base).toString();
    }
    
    @SideOnly(Side.CLIENT)
    @Nullable
    public ModelBiped getArmorModel(final EntityLivingBase entityLiving, final ItemStack itemStack, final EntityEquipmentSlot armorSlot, final ModelBiped _default) {
        if (this.model == null) {
            this.model = new ModelConstructsArmor(armorSlot);
        }
        if (this.brokenModel == null) {
            this.brokenModel = new ModelBrokenArmor();
        }
        if (ArmorHelper.disableRender(itemStack, entityLiving)) {
            return this.brokenModel;
        }
        return this.model;
    }
    
    public List<PartMaterialType> getRequiredComponents() {
        return (List<PartMaterialType>)ImmutableList.copyOf((Object[])this.requiredComponents);
    }
    
    public List<PartMaterialType> getArmorBuildComponents() {
        return this.getRequiredComponents();
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return true;
    }
    
    public void setDamage(final ItemStack stack, final int damage) {
        if (damage > stack.func_77958_k()) {
            stack.func_77964_b(stack.func_77958_k());
            return;
        }
        super.setDamage(stack, damage);
    }
    
    @Nonnull
    public Entity createEntity(final World world, final Entity entityIn, final ItemStack itemstack) {
        final EntityItem entity = (EntityItem)new IndestructibleEntityItem(world, entityIn.field_70165_t, entityIn.field_70163_u, entityIn.field_70161_v, itemstack);
        if (entityIn instanceof EntityItem) {
            final NBTTagCompound tag = new NBTTagCompound();
            entityIn.func_189511_e(tag);
            entity.func_174867_a((int)tag.func_74765_d("PickupDelay"));
        }
        entity.field_70159_w = entityIn.field_70159_w;
        entity.field_70181_x = entityIn.field_70181_x;
        entity.field_70179_y = entityIn.field_70179_y;
        return (Entity)entity;
    }
    
    public boolean validComponent(final int slot, final ItemStack stack) {
        return slot <= this.requiredComponents.length && slot >= 0 && this.requiredComponents[slot].isValid(stack);
    }
    
    @Nonnull
    public ItemStack buildItemFromStacks(final NonNullList<ItemStack> stacks) {
        final long itemCount = stacks.stream().filter(stack -> !stack.func_190926_b()).count();
        final List<Material> materials = new ArrayList<Material>(stacks.size());
        if (itemCount != this.requiredComponents.length) {
            return ItemStack.field_190927_a;
        }
        for (int i = 0; i < itemCount; ++i) {
            if (!this.validComponent(i, (ItemStack)stacks.get(i))) {
                return ItemStack.field_190927_a;
            }
            materials.add(TinkerUtil.getMaterialFromStack((ItemStack)stacks.get(i)));
        }
        return this.buildItem(materials);
    }
    
    @Nonnull
    public ItemStack buildItem(final List<Material> materials) {
        final ItemStack armor = new ItemStack((Item)this);
        armor.func_77982_d(this.buildItemNBT(materials));
        return armor;
    }
    
    public NBTTagCompound buildItemNBT(final List<Material> materials) {
        final NBTTagCompound basetag = new NBTTagCompound();
        final NBTTagCompound armorTag = this.buildTag(materials);
        final NBTTagCompound dataTag = this.buildData(materials);
        basetag.func_74782_a("TinkerData", (NBTBase)dataTag);
        basetag.func_74782_a("Stats", (NBTBase)armorTag);
        basetag.func_74782_a("StatsOriginal", (NBTBase)armorTag.func_74737_b());
        this.addMaterialTraits(basetag, materials);
        ArmoryEvent.OnItemBuilding.fireEvent(basetag, (ImmutableList<Material>)ImmutableList.copyOf((Collection)materials), this);
        return basetag;
    }
    
    private NBTTagCompound buildData(final List<Material> materials) {
        final NBTTagCompound base = new NBTTagCompound();
        final NBTTagList materialList = new NBTTagList();
        for (final Material material : materials) {
            materialList.func_74742_a((NBTBase)new NBTTagString(material.identifier));
        }
        final NBTTagList modifierList = new NBTTagList();
        modifierList.func_74742_a((NBTBase)new NBTTagString());
        modifierList.func_74744_a(0);
        base.func_74782_a("Materials", (NBTBase)materialList);
        base.func_74782_a("Modifiers", (NBTBase)modifierList);
        return base;
    }
    
    @Nonnull
    public ItemStack buildItemForRendering(final List<Material> materials) {
        final ItemStack armor = new ItemStack((Item)this);
        final NBTTagCompound base = new NBTTagCompound();
        base.func_74782_a("TinkerData", (NBTBase)this.buildData(materials));
        armor.func_77982_d(base);
        return armor;
    }
    
    @Nonnull
    public ItemStack buildItemForRenderingInGui() {
        final List<Material> materials = IntStream.range(0, this.getRequiredComponents().size()).mapToObj((IntFunction<?>)this::getMaterialForPartForGuiRendering).collect((Collector<? super Object, ?, List<Material>>)Collectors.toList());
        return this.buildItemForRendering(materials);
    }
    
    @SideOnly(Side.CLIENT)
    public Material getMaterialForPartForGuiRendering(final int index) {
        return ClientProxy.RenderMaterials[index % ClientProxy.RenderMaterials.length];
    }
    
    public abstract NBTTagCompound buildTag(final List<Material> p0);
    
    public boolean hasValidMaterials(final ItemStack stack) {
        final NBTTagList list = TagUtil.getBaseMaterialsTagList(stack);
        final List<Material> materials = TinkerUtil.getMaterialsFromTagList(list);
        if (materials.size() != this.requiredComponents.length) {
            return false;
        }
        for (int i = 0; i < materials.size(); ++i) {
            final Material material = materials.get(i);
            final PartMaterialType required = this.requiredComponents[i];
            if (!required.isValidMaterial(material)) {
                return false;
            }
        }
        return true;
    }
    
    public void addMaterialTraits(final NBTTagCompound root, final List<Material> materials) {
        int size = this.requiredComponents.length;
        if (materials.size() < size) {
            size = materials.size();
        }
        for (int i = 0; i < size; ++i) {
            final PartMaterialType required = this.requiredComponents[i];
            final Material material = materials.get(i);
            for (final ITrait trait : required.getApplicableTraitsForMaterial(material)) {
                ToolBuilder.addTrait(root, trait, material.materialTextColor);
            }
        }
    }
    
    public int[] getRepairParts() {
        return new int[] { 0 };
    }
    
    public float getRepairModifierForPart(final int index) {
        return 1.0f;
    }
    
    @Nonnull
    public ItemStack repair(final ItemStack repairable, final NonNullList<ItemStack> repairItems) {
        if (repairable.func_77952_i() == 0 && !ToolHelper.isBroken(repairable)) {
            return ItemStack.field_190927_a;
        }
        final List<Material> materials = TinkerUtil.getMaterialsFromTagList(TagUtil.getBaseMaterialsTagList(repairable));
        if (materials.isEmpty()) {
            return ItemStack.field_190927_a;
        }
        final NonNullList<ItemStack> items = (NonNullList<ItemStack>)Util.deepCopyFixedNonNullList((NonNullList)repairItems);
        boolean foundMatch = false;
        for (final int index : this.getRepairParts()) {
            final Material material = materials.get(index);
            if (this.repairCustom(material, items) > 0) {
                foundMatch = true;
            }
            Optional<RecipeMatch.Match> match = material.matches((NonNullList)items);
            if (match.isPresent()) {
                foundMatch = true;
                while ((match = material.matches((NonNullList)items)).isPresent()) {
                    RecipeMatch.removeMatch((NonNullList)items, (RecipeMatch.Match)match.get());
                }
            }
        }
        if (!foundMatch) {
            return ItemStack.field_190927_a;
        }
        for (int i = 0; i < repairItems.size(); ++i) {
            if (!((ItemStack)repairItems.get(i)).func_190926_b() && ItemStack.func_77989_b((ItemStack)repairItems.get(i), (ItemStack)items.get(i))) {
                return ItemStack.field_190927_a;
            }
        }
        final ItemStack item = repairable.func_77946_l();
        do {
            final int amount = this.calculateRepairAmount(materials, repairItems, EntityLiving.func_184640_d(repairable));
            if (amount <= 0) {
                break;
            }
            ArmorHelper.repairArmor(item, this.calculateRepair(item, amount));
            final NBTTagCompound tag = TagUtil.getExtraTag(item);
            tag.func_74768_a("RepairCount", tag.func_74762_e("RepairCount") + 1);
            TagUtil.setExtraTag(item, tag);
        } while (item.func_77952_i() > 0);
        return item;
    }
    
    protected int repairCustom(final Material material, final NonNullList<ItemStack> repairItems) {
        return 0;
    }
    
    protected int calculateRepairAmount(final List<Material> materials, final NonNullList<ItemStack> repairItems, final EntityEquipmentSlot slotIn) {
        final Set<Material> materialsMatched = Sets.newHashSet();
        float durability = 0.0f;
        for (final int index : this.getRepairParts()) {
            final Material material = materials.get(index);
            if (!materialsMatched.contains(material)) {
                durability += this.repairCustom(material, repairItems) * ArmorHelper.durabilityMultipliers[slotIn.func_188454_b()] * this.getRepairModifierForPart(index);
                final Optional<RecipeMatch.Match> matchOptional = material.matches((NonNullList)repairItems);
                if (matchOptional.isPresent()) {
                    final RecipeMatch.Match match = matchOptional.get();
                    final CoreMaterialStats stats = (CoreMaterialStats)material.getStats(ArmorMaterialType.CORE);
                    if (stats != null) {
                        materialsMatched.add(material);
                        durability += stats.durability * ArmorHelper.durabilityMultipliers[slotIn.func_188454_b()] * match.amount * this.getRepairModifierForPart(index) / 144.0f;
                        RecipeMatch.removeMatch((NonNullList)repairItems, match);
                    }
                }
            }
        }
        durability *= 1.0f + (materialsMatched.size() - 1.0f) / 9.0f;
        return (int)durability;
    }
    
    protected int calculateRepair(final ItemStack tool, final int amount) {
        final float origDur = (float)TagUtil.getOriginalToolStats(tool).durability;
        final float actualDur = (float)ToolHelper.getDurabilityStat(tool);
        final float durabilityFactor = actualDur / origDur;
        float increase = amount * Math.min(10.0f, durabilityFactor);
        increase = Math.max(increase, actualDur / 64.0f);
        final int modifiersUsed = TagUtil.getBaseModifiersUsed(tool.func_77978_p());
        float mods = 1.0f;
        if (modifiersUsed == 1) {
            mods = 0.95f;
        }
        else if (modifiersUsed == 2) {
            mods = 0.9f;
        }
        else if (modifiersUsed >= 3) {
            mods = 0.85f;
        }
        increase *= mods;
        final NBTTagCompound tag = TagUtil.getExtraTag(tool);
        final int repair = tag.func_74762_e("RepairCount");
        float repairDimishingReturns = (100 - repair / 2) / 100.0f;
        if (repairDimishingReturns < 0.5f) {
            repairDimishingReturns = 0.5f;
        }
        increase *= repairDimishingReturns;
        return (int)Math.ceil(increase);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final boolean shift = Util.isShiftKeyDown();
        final boolean ctrl = Util.isCtrlKeyDown();
        if (!shift && !ctrl) {
            this.getTooltip(stack, tooltip);
            tooltip.add("");
            tooltip.add(Util.translate("tooltip.tool.holdShift", new Object[0]));
            tooltip.add(Util.translate("tooltip.tool.holdCtrl", new Object[0]));
        }
        else if (Config.extraTooltips && shift) {
            this.getTooltipDetailed(stack, (List)tooltip);
        }
        else if (Config.extraTooltips && ctrl) {
            this.getTooltipComponents(stack, (List)tooltip);
        }
    }
    
    public void getTooltip(final ItemStack stack, final List<String> tooltips) {
        ArmorTooltipBuilder.addModifierTooltips(stack, tooltips);
    }
    
    @Nonnull
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.COMMON;
    }
    
    public boolean isBookEnchantable(final ItemStack stack, final ItemStack book) {
        return false;
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return false;
    }
    
    public boolean func_179215_a(final NBTTagCompound nbt) {
        if (nbt.func_74764_b("TinkerData")) {
            try {
                ArmorBuilder.rebuildArmor(nbt, this);
            }
            catch (final TinkerGuiException ex) {}
        }
        return true;
    }
    
    static {
        emptyMaterial = EnumHelper.addArmorMaterial("armory", "empty", 0, new int[] { 0, 0, 0, 0 }, 0, SoundEvents.field_187725_r, 0.0f);
    }
}
